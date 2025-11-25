package com.cdme.blmv.Utils;

import android.content.Context;
import android.icu.math.BigDecimal;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.RequiresApi;

import com.cdme.blmv.PlayerActivity;

import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Security;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

@RequiresApi(api = Build.VERSION_CODES.N)
public class DownLoad {

    /**
     *
     * 解决java不支持AES/CBC/PKCS7Padding模式解密
     *
     */
    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    public static String filName ="boluo";

    //自定义请求头
    public static Map<String, Object> requestHeaderMap = new HashMap<>();

    //重试次数
    public static int retryCount = 10;
    /**
     * 模拟http请求获取内容
     *
     * @param urls  http链接
     *
     * @return 内容
     */

    public static StringBuffer getM3u8TxT(String urls) throws IOException {
        requestHeaderMap.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/78.0.3904.108 Safari/537.36");
        int count = 1;
        HttpURLConnection httpURLConnection = null;
        StringBuffer content = new StringBuffer();

        while (count <= retryCount){
            try{
                URL url = new URL(urls);
                httpURLConnection = (HttpURLConnection) url.openConnection();

                httpURLConnection.setConnectTimeout((int) 1000L);
                httpURLConnection.setReadTimeout((int) 1000L);
                httpURLConnection.setRequestProperty("User-Agent","dd");
                httpURLConnection.setRequestProperty("Referer","https://play.nbaidu.com");
                httpURLConnection.setRequestProperty("X-JSL-API-AUTH", FilmeHeadMD5.b(urls));
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                for (Map.Entry<String, Object> entry : requestHeaderMap.entrySet()) {
                    httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue().toString());
                }
                String line;
                InputStream inputStream = httpURLConnection.getInputStream();

                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                byte[] a = jiema.m20985a("e79465cfbbimgkcusimcuekd3b066aae", byteArrayOutputStream.toByteArray());
                if (a == null) {
                    return null;
                }

                ByteArrayInputStream tInputStringStream = new ByteArrayInputStream(a);
                BufferedReader bufferedReaders = new BufferedReader(new InputStreamReader(tInputStringStream));
                while ((line = bufferedReaders.readLine()) != null) {
                    content.append(line).append("\n");

                }
                bufferedReaders.close();
                bufferedReaders.close();
                // Log.i(content);

//                System.out.println("$$$$$$$$$$$%%%%%%%%%%%############@@@@@@@@@@@@$$$$$$$$$$$%%%%%%%%%%%############@@@@@@@@@@@@$$$$$$$$$$$%%%%%%%%%%%############@@@@@@@@@@@@$$$$$$$$$$$%%%%%%%%%%%############@@@@@@@@@@@@");
//                System.out.println(content);
//                System.out.println("$$$$$$$$$$$%%%%%%%%%%%############@@@@@@@@@@@@$$$$$$$$$$$%%%%%%%%%%%############@@@@@@@@@@@@$$$$$$$$$$$%%%%%%%%%%%############@@@@@@@@@@@@$$$$$$$$$$$%%%%%%%%%%%############@@@@@@@@@@@@");
                return content;

            } catch (Exception e) {
                //Log.d("第" + count + "获取链接重试！\t" + urls);

//                    e.printStackTrace();
            } finally {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            }



        }

        if (count > retryCount) {
            //自定义异常
            //throw new M3u8Exception("连接超时！");
            Log.e("连接超时！","连接超时！");
        }

//                Log.i(urls + "下载完毕！\t已完成" + finishedCount + "个，还剩" + (tsSet.size() - finishedCount) + "个！");


        return content;
    }



    String path= Environment.getExternalStorageDirectory() + "/.cacheboluo/";

    //已完成ts片段个数
    public static int finishedCount = 0;
    public static String dirPath= Environment.getExternalStorageDirectory() + "/.cacheboluo/";
    public static List<String> tslist = new ArrayList<>();
    public static String  iv="";

    /**
     * 下载视频
     */
    public static void startDownload(Context context) {
        //线程池
        final ExecutorService threadPoolExecutor = Executors.newFixedThreadPool(3);
        //创建基本线程池
//            final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10,10,10, TimeUnit.SECONDS,
//                    new LinkedBlockingQueue<Runnable>(100));
        //final ExecutorService threadPoolExecutor = Executors.newCachedThreadPool();
        //dirPath=path;
        int i = 0;
        //如果生成目录不存在，则创建
        File file1 = new File(dirPath);
        if (!file1.exists()) {
            file1.mkdirs();
        }
        //执行多线程下载
        String fileNames;

        for (String s : tslist) {
            //fileNames=s.split("/")[4]+"_"+i;
            //fileNames=s.substring(s.indexOf("watch4/")+7,s.indexOf("watch4/")+39)+"_"+i;
            //fileName =s.substring(s.indexOf("watch4/")+7,s.indexOf("watch4/")+39);

            //s="https://p.opkinou.cn/watch7/e57c78a50735c79381a97a972721b790/e57c78a50735c79381a97a972721b7901.ts?t=1644345251&k=7d7068ee75dd26a05989dec222d4e427";

                threadPoolExecutor.execute(getThread(context,s,i));
            i++;

        }
        threadPoolExecutor.shutdown();
//        //下载过程监视
        new Thread(new Runnable() {
            @Override
            public void run() {


                int consume = 0;
                //轮询是否下载成功
                while (!threadPoolExecutor.isTerminated()) {
                    try {
                        consume++;
                        BigDecimal bigDecimal = new BigDecimal(downloadBytes.toString());
                        Thread.sleep(1000L);
                        //Log.i("已用时" + consume + "秒！\t下载速度：" + StringUtils.convertToDownloadSpeed(new BigDecimal(downloadBytes.toString()).subtract(bigDecimal), 3) + "/s");
                        //Log.i("\t已完成" + finishedCount + "个，还剩" + (tsSet.size() - finishedCount) + "个！");
                        //Log.i(new BigDecimal(finishedCount).divide(new BigDecimal(tsSet.size()), 4, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP) + "%");
                        PlayerActivity playerActivity=(PlayerActivity)context;
                        int finalConsume = consume;
                        playerActivity.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {

                                playerActivity.tvDownInfo.setText("已用时" + finalConsume + "秒！\t下载速度：" + StringUtils.convertToDownloadSpeed(new BigDecimal(downloadBytes.toString()).subtract(bigDecimal), 3) + "/s");
                                playerActivity.tvDownInfo2.setText("\t已完成" + finishedCount + "个，还剩" + (tslist.size() - finishedCount) + "个！");
                                playerActivity.tvInfo.setText(new BigDecimal(finishedCount).divide(new BigDecimal(tslist.size()), 4, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP) + "%");
                            }
                        });
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                //Log.i("下载完成，正在合并文件！共" + finishedFiles.size() + "个！" + StringUtils.convertToDownloadSpeed(downloadBytes, 3));
                //开始合并视频
                PlayerActivity playerActivity=(PlayerActivity)context;
                playerActivity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(context.getApplicationContext(), "下载完成，正在合并文件！共" + finishedFiles.size() + "个！" + StringUtils.convertToDownloadSpeed(downloadBytes, 3),Toast.LENGTH_LONG).show();
                    }
                });
                mergeTs();

                playerActivity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(context.getApplicationContext(), "删除多余的ts片段",Toast.LENGTH_LONG).show();
                    }
                });

                //删除多余的ts片段
                deleteFiles();
                //Log.i("视频合并完成，欢迎使用!");
                playerActivity.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(context.getApplicationContext(), "视频合并完成，欢迎使用!",Toast.LENGTH_LONG).show();
                    }
                });

            }
        }).start();
        //startListener(fixedThreadPool);
    }

//        private void startListener(ExecutorService fixedThreadPool) {
//            new Thread(() -> {
//                for (DownloadListener downloadListener : listenerSet) {
//                    downloadListener.start();
//                }
//                //轮询是否下载成功
//                while (!fixedThreadPool.isTerminated()) {
//                    try {
//                        Thread.sleep(interval);
//                        for (DownloadListener downloadListener : listenerSet)
//                            downloadListener.process(DOWNLOADURL, finishedCount, tsSet.size(), new BigDecimal(finishedCount).divide(new BigDecimal(tsSet.size()), 4, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP).floatValue());
//                    } catch (InterruptedException e) {
//                        e.printStackTrace();
//                    }
//                }
//                for (DownloadListener downloadListener : listenerSet) {
//                    downloadListener.end();
//                }
//            }).start();
//            new Thread(() -> {
//                while (!fixedThreadPool.isTerminated()) {
//                    try {
//                        BigDecimal bigDecimal = new BigDecimal(downloadBytes.toString());
//                        Thread.sleep(1000L);
//                        for (DownloadListener downloadListener : listenerSet)
//                            downloadListener.speed(StringUtils.convertToDownloadSpeed(new BigDecimal(downloadBytes.toString()).subtract(bigDecimal), 3) + "/s");
//                    } catch (InterruptedException e) {
//                        e.printStackTrace();
//                    }
//                }
//            }).start();
//        }

    //密钥字节
    public static  byte[] keyBytes = new byte[16];
    //已经下载的文件大小
    public static  BigDecimal downloadBytes = new BigDecimal(0);
    //优化内存占用
    //public static  final BlockingQueue<byte[]> BLOCKING_QUEUE = new LinkedBlockingQueue<>();
    //解密后的片段
    public static Set<File> finishedFiles = new ConcurrentSkipListSet<>(Comparator.comparingInt(o -> Integer.parseInt(o.getName().replace(".xyz", ""))));
    //文件分隔符，在window中为\\，在linux中为/
    public static final String FILESEPARATOR = System.getProperty("file.separator");
    /**
     * 开启下载线程
     *
     * @param urls ts片段链接
     * @param fileNames    ts片段序号  name
     * @return 线程
     */
    public static Thread getThread(Context context, String urls, int fileNames) {
        return new Thread(new Runnable() {

            @Override
            public void run() {
                int count = 1;

                HttpURLConnection httpURLConnection = null;
                //xy为未解密的ts片段，如果存在，则删除
                File file2 = new File(dirPath + fileNames + ".xy");
                if (file2.exists())
                    file2.delete();
                OutputStream outputStream = null;
                InputStream inputStream1 = null;
                FileOutputStream outputStream1 = null;
                byte[] bytes= new byte[40960];
                //重试次数判断
                while (count <= retryCount) {
                    try {
                        //模拟http请求获取ts片段文件
                        URL url = new URL(urls);
                        httpURLConnection = (HttpURLConnection) url.openConnection();
                        httpURLConnection.setConnectTimeout((int) 1000L);
                        for (Map.Entry<String, Object> entry : requestHeaderMap.entrySet()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue().toString());
                        }
                        httpURLConnection.setRequestProperty("User-Agent","dd");
                        httpURLConnection.setRequestProperty("Referer","https://play.nbaidu.com");
                        httpURLConnection.setRequestProperty("X-JSL-API-AUTH", FilmeHeadMD5.b(urls));
                        //System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%MD5%%%%"+FilmeHeadMD5.b(urls));
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setReadTimeout((int) 1000L);
                        httpURLConnection.setDoInput(true);

                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            outputStream = new FileOutputStream(file2);
                        } catch (FileNotFoundException e) {
                            e.printStackTrace();
                            continue;
                        }
                        int len;
                        //将未解密的ts片段写入文件
                        while ((len = inputStream.read(bytes)) != -1) {
                            outputStream.write(bytes, 0, len);
                            synchronized (this) {
                                downloadBytes = downloadBytes.add(new BigDecimal(len));
                            }
                        }
                        outputStream.flush();
                        inputStream.close();
                        inputStream1 = new FileInputStream(file2);
                        int available = inputStream1.available();
                        if (bytes.length < available)
                            bytes = new byte[available];
                        inputStream1.read(bytes);
                        File file = new File(dirPath + fileNames + ".xyz");
                        outputStream1 = new FileOutputStream(file);
                        //开始解密ts片段，这里我们把ts后缀改为了xyz，改不改都一样
                        byte[] decrypt = decrypt(bytes, available,  iv);
                        if (decrypt == null)
                            outputStream1.write(bytes, 0, available);
                        else outputStream1.write(decrypt);
                        finishedFiles.add(file);
                        break;
                    } catch (Exception e) {
                        if (e instanceof InvalidKeyException || e instanceof InvalidAlgorithmParameterException) {
                            //Log.e("解密失败！");
                            break;
                        }
                        //Log.d("第" + count + "获取链接重试！\t" + urls);
                        count++;
//                        e.printStackTrace();
                    } finally {
                        try {
                            if (inputStream1 != null)
                                inputStream1.close();
                            if (outputStream1 != null)
                                outputStream1.close();
                            if (outputStream != null)
                                outputStream.close();
                            //BLOCKING_QUEUE.put(bytes);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    }
                }
                if (count > retryCount) {
                    //自定义异常
                    //throw new M3u8Exception("连接超时！");
                }
                finishedCount++;
//                Log.i(urls + "下载完毕！\t已完成" + finishedCount + "个，还剩" + (tsSet.size() - finishedCount) + "个！");






            }
        }
        );
    }


    /**
     *
     * @param urls 密钥链接
     * @return 密钥字节
     * @throws IOException
     */
    public static byte[] getKeyByte(String urls) throws IOException {

        HttpURLConnection httpURLConnection = null;
                //模拟http请求获取ts片段文件
                URL url = new URL(urls);
                httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setConnectTimeout((int) 1000L);
                httpURLConnection.setReadTimeout((int) 1000L);
                httpURLConnection.setRequestProperty("User-Agent","dd");
                httpURLConnection.setRequestProperty("Referer","https://play.nbaidu.com");
                httpURLConnection.setRequestProperty("X-JSL-API-AUTH", FilmeHeadMD5.b(urls));
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                for (Map.Entry<String, Object> entry : requestHeaderMap.entrySet()) {
                    httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue().toString());
                }
                InputStream inputStream = httpURLConnection.getInputStream();

        byte[] bytes = new byte[128];
        int len;
        len = inputStream.read(bytes);
        //byteArrayOutputStream.write(bytes, 0, len);//////////////////////////////
        if (len == 1 << 4) {
            keyBytes = Arrays.copyOf(bytes, 16);
        }
                inputStream.close();
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        return keyBytes;


    }


    /**
     * 解密ts
     *
     * @param sSrc   ts文件字节数组
     * @param //length
     * @param //sKey   密钥
     * @return 解密后的字节数组
     */
    private static byte[] decrypt(byte[] sSrc,int length, String iv) throws Exception {
        Security.addProvider(new BouncyCastleProvider());
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "AES");
        byte[] ivByte;
        if (iv.startsWith("0x")) {
            ivByte = StringUtils.hexStringToByteArray(iv.substring(2));
        }
        else {
            ivByte = iv.getBytes();
        }
        if (ivByte.length != 16) {
            ivByte = new byte[16];
        }


        //如果m3u8有IV标签，那么IvParameterSpec构造函数就把IV标签后的内容转成字节数组传进去
        AlgorithmParameterSpec paramSpec = new IvParameterSpec(ivByte);
        cipher.init(Cipher.DECRYPT_MODE, keySpec, paramSpec);
        return cipher.doFinal(sSrc, 0, length);
    }



    /**
     * 合并下载好的ts片段
     */
    private static void mergeTs() {
        //System.out.println("209$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$合并下载好的ts片段"+"mergeTs");
        try {
            File file = new File(dirPath+filName + ".mp4");
            System.gc();
            if (file.exists()) {
                file.delete();
            }
            else {file.createNewFile();}
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] b = new byte[4096];
            for (File f : finishedFiles) {
                FileInputStream fileInputStream = new FileInputStream(f);
                int len;
                while ((len = fileInputStream.read(b)) != -1) {
                    fileOutputStream.write(b, 0, len);
                }
                fileInputStream.close();
                fileOutputStream.flush();
            }
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 删除下载好的片段
     */
    private static void deleteFiles() {
        //System.out.println("236$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$删除下载好的片段"+"deleteFiles");
        File file = new File(dirPath);
        for (File f : file.listFiles()) {
            if (f.getName().endsWith(".xy") || f.getName().endsWith(".xyz"))
                f.delete();
        }

        downloadBytes = new BigDecimal(0);
        finishedFiles.clear();
        finishedCount=0;
        tslist.clear();
    }







}


