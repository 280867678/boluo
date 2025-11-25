package com.example.fengli;

import android.content.Context;
import android.util.Log;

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
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import Utils.StringUtils;

public class MyDown {

    /**
     *
     * 解决java不支持AES/CBC/PKCS7Padding模式解密
     *
     */
    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    //自定义请求头
    public static Map<String, Object> requestHeaderMap = new HashMap<>();
    /**
     * 模拟http请求获取内容
     *
     * @param urls  http链接
     *
     * @return 内容
     */
    public static StringBuffer getM3u8TxT(String urls) throws IOException {

        HttpURLConnection httpURLConnection = null;
        StringBuffer content = new StringBuffer();
       try{
                URL url = new URL(urls);
                httpURLConnection = (HttpURLConnection) url.openConnection();

                httpURLConnection.setConnectTimeout((int) 1000L);
                httpURLConnection.setReadTimeout((int) 1000L);
                httpURLConnection.setRequestProperty("User-Agent","dd");
                httpURLConnection.setRequestProperty("Referer","https://play.nbaidu.com");
                httpURLConnection.setRequestProperty("X-JSL-API-AUTH", "md5|1643173563|X502nv26|256568c7496604ac9dba81b67c2dcf06");
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                for (Map.Entry<String, Object> entry : requestHeaderMap.entrySet())
                    httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue().toString());
                String line;
                InputStream inputStream = httpURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                //System.out.println("rrrrrrrrrrrrrrrr:");
                //ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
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
                while ((line = bufferedReaders.readLine()) != null)
                    content.append(line).append("\n");
                bufferedReaders.close();
                bufferedReaders.close();
                // Log.i(content);




            } catch (Exception e) {
                //Log.d("第" + count + "获取链接重试！\t" + urls);

//                    e.printStackTrace();
            } finally {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            }

        return content;
    }




    /**
     * 下载视频
     */
    public static void startDownload(Context context,String dir, List<String> tsSet,String iv) {
        //线程池
        //final ExecutorService fixedThreadPool = Executors.newFixedThreadPool(threadCount);
        //创建基本线程池
//            final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10,10,10, TimeUnit.SECONDS,
//                    new LinkedBlockingQueue<Runnable>(100));
        final ExecutorService threadPoolExecutor = Executors.newCachedThreadPool();

        int i = 0;
        //如果生成目录不存在，则创建
        File file1 = new File(dir);
        if (!file1.exists()) {
            file1.mkdirs();
        }
        //执行多线程下载
        String fileNames;
        for (String s : tsSet) {
            fileNames=s.split("/")[4]+"_"+i;
            //fileNames=s.substring(s.indexOf("watch4/")+7,s.indexOf("watch4/")+39)+"_"+i;
            //fileName =s.substring(s.indexOf("watch4/")+7,s.indexOf("watch4/")+39);
            i++;
            threadPoolExecutor.execute(getThread(context,s, dir+fileNames,iv));
        }
        threadPoolExecutor.shutdown();
//        //下载过程监视
//        new Thread(new Runnable() {
//            @Override
//            public void run() {
//
//
//                int consume = 0;
//                //轮询是否下载成功
//                while (!threadPoolExecutor.isTerminated()) {
//                    try {
//                        consume++;
//                        //BigDecimal bigDecimal = new BigDecimal(downloadBytes.toString());
//                        Thread.sleep(1000L);
//                        //Log.i("已用时" + consume + "秒！\t下载速度：" + StringUtils.convertToDownloadSpeed(new BigDecimal(downloadBytes.toString()).subtract(bigDecimal), 3) + "/s");
//                        //Log.i("\t已完成" + finishedCount + "个，还剩" + (tsSet.size() - finishedCount) + "个！");
//                        //Log.i(new BigDecimal(finishedCount).divide(new BigDecimal(tsSet.size()), 4, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP) + "%");
//                    } catch (InterruptedException e) {
//                        e.printStackTrace();
//                    }
//                }
//                //Log.i("下载完成，正在合并文件！共" + finishedFiles.size() + "个！" + StringUtils.convertToDownloadSpeed(downloadBytes, 3));
//                //开始合并视频
//                //mergeTs();
//                //删除多余的ts片段
//                //deleteFiles();
//                //Log.i("视频合并完成，欢迎使用!");
//
//
//            }
//        }).start();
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


    /**
     * 开启下载线程
     *
     * @param urls ts片段链接
     * @param fileNames    ts片段序号  name
     * @return 线程
     */
    public static Thread getThread(Context context,String urls, String fileNames,String iv) {
        return new Thread(new Runnable() {
            @Override
            public void run() {



                int count = 1;
                HttpURLConnection httpURLConnection = null;
                //xy为未解密的ts片段，如果存在，则删除
                File file2;
                if(urls.contains("key")){
                    file2 = new File(fileNames + ".key");
                }else {
                    file2 = new File(fileNames + ".ts");
                }

                //Log.e("410开启下载线程",dir+fileNames + ".ts");


//                Message message =new Message();
//                message.obj="410开启下载线程"+dir+fileNames + ".ts";
//                message.what=00000;
                // handler.sendMessage(message);
                //Toast.makeText(MainActivity.this,"410开启下载线程"+dir+fileNames + ".ts",Toast.LENGTH_LONG);
                ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
                if (file2.exists()) {
                    file2.delete();
                }

                OutputStream outputStream = null;
                InputStream inputStream1 = null;
                FileOutputStream outputStream1 = null;
                byte[] bytes= new byte[40960];
                ////密钥字节
                byte[] keybytes= new byte[16];
                //重试次数判断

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
                        httpURLConnection.setRequestProperty("X-JSL-API-AUTH", "md5|1643173563|X502nv26|256568c7496604ac9dba81b67c2dcf06");
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setReadTimeout((int) 1000L);
                        httpURLConnection.setDoInput(true);
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            outputStream = new FileOutputStream(file2);
                        } catch (FileNotFoundException e) {
                            e.printStackTrace();

                        }

                        if (urls.contains("key")) {
                            byte[] bytess = new byte[128];

                            int len;
                            len = inputStream.read(bytess);
                            //byteArrayOutputStream.write(bytes, 0, len);//////////////////////////////

                            if (len == 1 << 4) {
                                keybytes = Arrays.copyOf(bytess, 16);
                                System.out.println("KEYKEYKEYKEYKEYKEYKEYKEYKEYKEYKEYKEY"+new String(keybytes));
                            } else{
                                //content.append(new String(Arrays.copyOf(bytes, len)));
                            }

                        }



                        int len;

                        //将未解密的ts片段写入文件
                        while ((len = inputStream.read(bytes)) != -1) {

//                            synchronized (this) {
//                                downloadBytes = downloadBytes.add(new BigDecimal(len));
//                            }
                            //判断是否是密钥
                            if(urls.contains("key")){
                                //len = inputStream.read(bytes);
//                                outputStream.write(keybytes, 0, len);
//
//                                if (len == 1 << 4) {
//                                    keybytes = Arrays.copyOf(bytes, 16);
//
//                                }


                            }else{
                                outputStream.write(bytes, 0, len);
                            }
                        }
                        outputStream.flush();
                        inputStream.close();

                        //开始解密
                        inputStream1 = new FileInputStream(file2);
                        int available = inputStream1.available();
                        if (bytes.length < available)
                            bytes = new byte[available];
                        inputStream1.read(bytes);
                        File file = new File(fileNames + ".mp4");
                        Log.e("462开始解密ts片段",fileNames + ".temp");

                        outputStream1 = new FileOutputStream(file);
                        //开始解密ts片段，这里我们把ts后缀改为了xyz，改不改都一样

                        byte[] decrypt = decrypt(bytes, keybytes,  iv,available);
                        if (decrypt == null) {
                            outputStream1.write(bytes, 0, available);
                        }
                        else {outputStream1.write(decrypt);}
                        //finishedFiles.add(file.toString());/////////////////////////////////////////////////////////////////////////////////////////////

                    } catch (Exception e) {
                        if (e instanceof InvalidKeyException || e instanceof InvalidAlgorithmParameterException) {
                            Log.e("解密失败！","解密失败！");
                            System.out.println("解密失败！");

                        }
                        Log.e("获取链接重试","第" + count + "获取链接重试！\t" + urls);
                        System.out.println("获取链接重试");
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


//                Log.i(urls + "下载完毕！\t已完成" + finishedCount + "个，还剩" + (tsSet.size() - finishedCount) + "个！");




            }
        }
        );
    }




    /**
     * 解密ts
     *
     * @param sSrc   ts文件字节数组
     * @param //length
     * @param sKey   密钥
     * @return 解密后的字节数组
     */
    private static byte[] decrypt(byte[] sSrc, byte[] sKey, String iv,int length) throws Exception {
        //String key="isByte";
// 判断Key是否正确
//        if (StringUtils.isEmpty(key)){
//            return null;
//        }
//        // 判断Key是否为16位
//        if (key.length() != 16  ) {
//            return null;
//        }
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        SecretKeySpec keySpec = new SecretKeySpec(sKey, "AES");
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







}
