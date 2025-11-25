package com.cdme.blmv.Utils;



import static com.cdme.blmv.Utils.Constant.FILESEPARATOR;

import android.icu.math.BigDecimal;
import android.os.Build;
import android.util.Log;

import androidx.annotation.RequiresApi;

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
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Security;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class M3u8DownloadFactory {
    private static final String M3U8URLs ="https://m3u8.ihunl.com/watch4/be775a9e9f83df2a8228d3871aa264c7/be775a9e9f83df2a8228d3871aa264c7.m3u8?auth_key=1643186239-0-0-5e70b30c0fbc8ed15c8270a69371bd77";
    private static final String M3U8URL = "https://m3u8.ihunl.com/watch7/9c8be3dfb81fc11d5571c7ceae2f3cf2/9c8be3dfb81fc11d5571c7ceae2f3cf2.m3u8?auth_key=1643184891-0-0-294fc7052d2e5ee9d780d496c26085de";
    private static final String url="https://video.dious.cc/20200617/fYdT3OVu/1000kb/hls/index.m3u8";
    static String ur="https://m3u8.ihunl.com/watch5/5bd312ff7e18fa7443305c55388d41f4/5bd312ff7e18fa7443305c55388d41f4.m3u8?auth_key=1643184891-0-0-74f4d63354f586c6b4c3d440603034c0";
    static StringBuilder contentsss = new StringBuilder();


    private static M3u8Download m3u8Download;

    /**
     *
     * 解决java不支持AES/CBC/PKCS7Padding模式解密
     *
     */
    static {
        Security.addProvider(new BouncyCastleProvider());
    }



    /**
     *
     * 解决java不支持AES/CBC/PKCS7Padding模式解密
     *
     */
    static {
        Security.addProvider(new BouncyCastleProvider());
    }


    /**
     * 获取实例
     *
     * @param downloadUrl 要下载的链接
     * @return 返回m3u8下载实例
     */
    @RequiresApi(api = Build.VERSION_CODES.N)
    public static M3u8Download getInstance(String downloadUrl) {
        if (m3u8Download == null) {
            synchronized (M3u8Download.class) {
                if (m3u8Download == null)
                    m3u8Download = new M3u8Download(downloadUrl);
            }
        }
        return m3u8Download;
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    public static class M3u8Download implements Serializable {




        public static void destroied() {
            m3u8Download = null;
        }




        public String getDOWNLOADURL() {
            return DOWNLOADURL;
        }

        public int getThreadCount() {
            return threadCount;
        }

        public void setThreadCount(int threadCount) {
            if (BLOCKING_QUEUE.size() < threadCount) {
                for (int i = BLOCKING_QUEUE.size(); i < threadCount * Constant.FACTOR; i++) {
                    try {
                        BLOCKING_QUEUE.put(new byte[Constant.BYTE_COUNT]);
                    } catch (InterruptedException ignored) {
                    }
                }
            }
            this.threadCount = threadCount;
        }




        public int getRetryCount() {
            return retryCount;
        }

        public void setRetryCount(int retryCount) {
            this.retryCount = retryCount;
        }

        public long getTimeoutMillisecond() {
            return timeoutMillisecond;
        }

        public void setTimeoutMillisecond(long timeoutMillisecond) {
            this.timeoutMillisecond = timeoutMillisecond;
        }

        public String getDir() {
            return dir;
        }

        public void setDir(String dir) {
            this.dir = dir;
        }

        public String getFileName() {
            return fileName;
        }

        public void setFileName(String fileName) {
            this.fileName = fileName;
        }

        public int getFinishedCount() {
            return finishedCount;
        }

        public void setLogLevel(int level) {
            //Log.setLevel(level);
        }

        public Map<String, Object> getRequestHeaderMap() {
            return requestHeaderMap;
        }

        public void addRequestHeaderMap(Map<String, Object> requestHeaderMap) {
            this.requestHeaderMap.putAll(requestHeaderMap);
        }

        public void setInterval(long interval) {
            this.interval = interval;
        }

        public void addListener(DownloadListener downloadListener) {
            listenerSet.add(downloadListener);
        }

        private M3u8Download(String DOWNLOADURL) {
            this.DOWNLOADURL = DOWNLOADURL;
            requestHeaderMap.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/78.0.3904.108 Safari/537.36");
        }

        public Proxy getProxy() {
            return proxy;
        }



        public void setProxy(String address, int port) {
            this.proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(address, port));
        }

        public void setProxy(Proxy.Type type, String address, int port) {
            this.proxy = new Proxy(type, new InetSocketAddress(address, port));
        }



        //要下载的m3u8链接
        private final String DOWNLOADURL;

        //优化内存占用
        private static final BlockingQueue<byte[]> BLOCKING_QUEUE = new LinkedBlockingQueue<>();

        //线程数
        private int threadCount = 1;

        //重试次数
        private int retryCount = 30;

        //链接连接超时时间（单位：毫秒）
        private long timeoutMillisecond = 1000L;

        //合并后的文件存储目录
        private String dir;

        //合并后的视频文件名称
        private String fileName;

        //已完成ts片段个数
        public int finishedCount = 0;

        //解密算法名称
        private String method;

        //密钥
        private String key = "";

        //密钥字节
        private byte[] keyBytes = new byte[16];

        //key是否为字节
        private boolean isByte = false;

        //IV
        private String iv = "";

        //所有ts片段下载链接
        public Set<String> tsSet = new LinkedHashSet<>();

        //解密后的片段
        public Set<File> finishedFiles = new ConcurrentSkipListSet<>(Comparator.comparingInt(o -> Integer.parseInt(o.getName().replace(".xyz", ""))));

        //已经下载的文件大小
        public BigDecimal downloadBytes = new BigDecimal(0);

        //监听间隔
        private volatile long interval = 0L;

        //自定义请求头
        private Map<String, Object> requestHeaderMap = new HashMap<>();
        ;

        //监听事件
        private Set<DownloadListener> listenerSet = new HashSet<>(5);

        //代理设置
        private Proxy proxy;


        /**
         * 开始下载视频
         */
        public void start() {
            checkField();
            String tsUrl = getTsUrl();
            if (StringUtils.isEmpty(tsUrl)){
                Log.e("不需要解密","");
            }
            startDownload();

//            for(File str:finishedFiles){
//            	System.out.println("999999999999999999999"+str.getPath());
//            }
//            System.out.println("999999999999999999999key"+key);
//            System.out.println("999999999999999999999"+dir);
//            System.out.println("999999999999999999999"+fileName);
//            System.out.println("999999999999999999999"+keyBytes.toString());
//            System.out.println("999999999999999999999"+fileName);
//            System.out.println("999999999999999999999"+fileName);//finishedFiles

        }

//        public void downLoad(){
//
//            //System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&"+tsSet.size());
//        }


        /**
         * 下载视频
         */
        private void startDownload() {
            //线程池
            final ExecutorService fixedThreadPool = Executors.newCachedThreadPool();//.newFixedThreadPool(threadCount);
            int i = 0;
            //如果生成目录不存在，则创建
            File file1 = new File(dir);
            if (!file1.exists())
                file1.mkdirs();
            //执行多线程下载
            for (String s : tsSet) {
                i++;
                fixedThreadPool.execute(getThread(s, i));
            }
            fixedThreadPool.shutdown();
            //下载过程监视
            new Thread(new Runnable() {
                @Override
                public void run() {
                    int consume = 0;
                    //轮询是否下载成功
                    while (!fixedThreadPool.isTerminated()) {
                        try {
                            consume++;
                            BigDecimal bigDecimal = new BigDecimal(downloadBytes.toString());
                            Thread.sleep(1000L);
                            Log.e("已用时" + consume + "秒！\t下载速度：" + StringUtils.convertToDownloadSpeed(new BigDecimal(downloadBytes.toString()).subtract(bigDecimal), 3) + "/s","");
                            Log.e("\t已完成" + finishedCount + "个，还剩" + (tsSet.size() - finishedCount) + "个！","");
                            Log.e(new BigDecimal(finishedCount).divide(new BigDecimal(tsSet.size()), 4, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP) + "%","");
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    Log.e("下载完成，正在合并文件！共" + finishedFiles.size() + "个！" + StringUtils.convertToDownloadSpeed(downloadBytes, 3),"");

                   // if((tsSet.size() - finishedCount) == 0){
                        //开始合并视频
//                        mergeTs();
//                        //删除多余的ts片段
//                        deleteFiles();
//                    tsSet.clear();
//                    finishedFiles.clear();
//                    finishedCount = 0;
                   // }


                    Log.e("视频合并完成，欢迎使用!","");
                }
            }).start();
            startListener(fixedThreadPool);
        }

        private void startListener(ExecutorService fixedThreadPool) {
            new Thread(new Runnable() {
                @Override
                public void run() {
                    for (DownloadListener downloadListener : listenerSet)
                        downloadListener.start();
                    //轮询是否下载成功
                    while (!fixedThreadPool.isTerminated()) {
                        try {
                            Thread.sleep(interval);
                            for (DownloadListener downloadListener : listenerSet)
                                downloadListener.process(DOWNLOADURL, finishedCount, tsSet.size(), new BigDecimal(finishedCount).divide(new BigDecimal(tsSet.size()), 4, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(2, BigDecimal.ROUND_HALF_UP).floatValue());
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    for (DownloadListener downloadListener : listenerSet)
                        downloadListener.end();
                }
            }).start();
            new Thread(new Runnable() {
                @Override
                public void run() {
                    while (!fixedThreadPool.isTerminated()) {
                        try {
                            BigDecimal bigDecimal = new BigDecimal(downloadBytes.toString());
                            Thread.sleep(1000L);
                            for (DownloadListener downloadListener : listenerSet)
                                downloadListener.speed(StringUtils.convertToDownloadSpeed(new BigDecimal(downloadBytes.toString()).subtract(bigDecimal), 3) + "/s");
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }).start();
        }

        /**
         * 合并下载好的ts片段
         */
        public void mergeTs() {
            try {
                File file = new File(dir + FILESEPARATOR + fileName + ".mp4");
                System.gc();
                if (file.exists()) {
                    file.delete();
                }
                else {
                    file.createNewFile();
                }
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
        public void deleteFiles() {
            File file = new File(dir);
            for (File f : file.listFiles()) {
                if (f.getName().endsWith(".xy") || f.getName().endsWith(".xyz"))
                    f.delete();
            }
        }

        /**
         * 开启下载线程
         *
         * @param urls ts片段链接
         * @param i    ts片段序号
         * @return 线程
         */
        private Thread getThread(String urls, int i) {
            return new Thread(new Runnable() {
                @Override
                public void run() {

                    int count = 1;
                    HttpURLConnection httpURLConnection = null;
                    //xy为未解密的ts片段，如果存在，则删除
                    System.out.println("*********************************"+dir + FILESEPARATOR + i + ".xy");
                    File file2 = new File(dir + FILESEPARATOR + i + ".xy");
                    if (file2.exists())
                        file2.delete();
                    OutputStream outputStream = null;
                    InputStream inputStream1 = null;
                    FileOutputStream outputStream1 = null;
                    byte[] bytes;
                    try {
                        bytes = BLOCKING_QUEUE.take();
                    } catch (InterruptedException e) {
                        bytes = new byte[Constant.BYTE_COUNT];
                    }
                    //重试次数判断
                    while (count <= retryCount) {
                        try {
                            //模拟http请求获取ts片段文件
                            URL url = new URL(urls);
                            if (proxy ==null) {
                                httpURLConnection = (HttpURLConnection) url.openConnection();
                            }else {
                                httpURLConnection = (HttpURLConnection) url.openConnection(proxy);
                            }
                            httpURLConnection.setConnectTimeout((int) timeoutMillisecond);
                            for (Map.Entry<String, Object> entry : requestHeaderMap.entrySet())
                                httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue().toString());
                            httpURLConnection.setUseCaches(false);
                            httpURLConnection.setReadTimeout((int) timeoutMillisecond);
                            httpURLConnection.setRequestProperty("User-Agent","dd");
                            httpURLConnection.setRequestProperty("Referer","https://play.nbaidu.com");
                            httpURLConnection.setRequestProperty("X-JSL-API-AUTH", FilmeHeadMD5.b(urls));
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
                            File file = new File(dir + FILESEPARATOR + i + ".xyz");
                            outputStream1 = new FileOutputStream(file);
                            //开始解密ts片段，这里我们把ts后缀改为了xyz，改不改都一样
                            byte[] decrypt = decrypt(bytes, available, key, iv, method);
                            if (decrypt == null)
                                outputStream1.write(bytes, 0, available);
                            else outputStream1.write(decrypt);
                            finishedFiles.add(file);
                            break;
                        } catch (Exception e) {
                            if (e instanceof InvalidKeyException || e instanceof InvalidAlgorithmParameterException) {
                                Log.e("解密失败！","");
                                break;
                            }
                            Log.d("第" + count + "获取链接重试！\t" + urls,"");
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
                                BLOCKING_QUEUE.put(bytes);
                            } catch (IOException | InterruptedException e) {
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
                        Log.e("连接超时！","");
                    }
                    finishedCount++;
//                Log.i(urls + "下载完毕！\t已完成" + finishedCount + "个，还剩" + (tsSet.size() - finishedCount) + "个！");
                }
            });
        }

        /**
         * 获取所有的ts片段下载链接
         *
         * @return 链接是否被加密，null为非加密
         */
        private String getTsUrl() {
            StringBuilder content = getUrlCon(DOWNLOADURL, false);
            //判断是否是m3u8链接
            //System.out.print("352获取所有的ts片段下载链接22222:"+content);
            if (!content.toString().contains("#EXTM3U")){
                //throw new M3u8Exception(DOWNLOADURL + "不是m3u8链接！");
            }

            String[] split = content.toString().split("\\n");
            String keyUrl = "";
            boolean isKey = false;
            for (String s : split) {
                //System.out.print("361获取所有的ts片段下载链接22222:"+s);
                //如果含有此字段，则说明只有一层m3u8链接
                if (s.contains("#EXT-X-KEY") || s.contains("#EXTINF")) {
                    isKey = true;
                    keyUrl = DOWNLOADURL;
                    //System.out.print("366获取所有的ts片段下载链接22222:"+DOWNLOADURL);
                    break;
                }
                //如果含有此字段，则说明ts片段链接需要从第二个m3u8链接获取
                if (s.contains(".m3u8")) {
                    if (StringUtils.isUrl(s)){
                        //System.out.print("372获取所有的ts片段下载链接22222:"+s);
                        return s;
                    }
                    String relativeUrl = DOWNLOADURL.substring(0, DOWNLOADURL.lastIndexOf("/") + 1);
                    //System.out.print("37获取所有的ts片段下载链接22222:"+DOWNLOADURL);
                    if (s.startsWith("/")){
                        s = s.replaceFirst("/", "");
                    }
                    keyUrl = mergeUrl(relativeUrl, s);

                    break;
                }
            }
            if (StringUtils.isEmpty(keyUrl)){
                //throw new M3u8Exception("未发现key链接！");
            }
            //获取密钥
            String key1 = isKey ? getKey(keyUrl, content) : getKey(keyUrl, null);
            //System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!"+key1);
            if (StringUtils.isNotEmpty(key1)){
                key = key1;
            }
            else {key = null;}

            //System.out.println("386获取所有的ts片段下载链接22222:"+DOWNLOADURL);
            //System.out.println("386获取所有的ts片段下载链接22222:"+DOWNLOADURL);
            return key;
        }

        private String mergeUrl(String start, String end) {
            if (end.startsWith("/"))
                end = end.replaceFirst("/", "");
            int position = 0;
            String subEnd, tempEnd = end;
            while ((position = end.indexOf("/", position)) != -1) {
                subEnd = end.substring(0, position + 1);
                if (start.endsWith(subEnd)) {
                    tempEnd = end.replaceFirst(subEnd, "");
                    break;
                }
                ++position;
            }
            return start + tempEnd;
        }

        /**
         * 获取ts解密的密钥，并把ts片段加入set集合
         *
         * @param url     密钥链接，如果无密钥的m3u8，则此字段可为空
         * @param content 内容，如果有密钥，则此字段可以为空
         * @return ts是否需要解密，null为不解密
         */
        private String getKey(String url, StringBuilder content) {
            StringBuilder urlContent;
            if (content == null || StringUtils.isEmpty(content.toString()))
                urlContent = getUrlCon(url, false);
            else urlContent = content;
            if (!urlContent.toString().contains("#EXTM3U")) {
                //throw new M3u8Exception(DOWNLOADURL + "不是m3u8链接！");
            }
            String[] split = urlContent.toString().split("\\n");
            for (String s : split) {
                //如果含有此字段，则获取加密算法以及获取密钥的链接
                if (s.contains("EXT-X-KEY")) {
                    String[] split1 = s.split(",");
                    for (String s1 : split1) {
                        if (s1.contains("METHOD")) {
                            method = s1.split("=", 2)[1];
                            continue;
                        }
                        if (s1.contains("URI")) {
                            key = s1.split("=", 2)[1];

                            continue;
                        }
                        if (s1.contains("IV")){
                            iv = s1.split("=", 2)[1];
                            System.out.print("445!!!!!!!!!!!!!!!!!0x9ec78edbd447ef31f0e26736ce9f702c#"+iv);
                        }
                    }
                }
            }
            String relativeUrl = url.substring(0, url.lastIndexOf("/") + 1);
            //将ts片段链接加入set集合
            for (int i = 0; i < split.length; i++) {
                String s = split[i];
                if (s.contains("#EXTINF")) {
                    String s1 = split[++i];
                    tsSet.add(StringUtils.isUrl(s1) ? s1 : mergeUrl(relativeUrl, s1));
                    System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&"+tsSet.size());
                }

            }
            if (!StringUtils.isEmpty(key)) {
                key = key.replace("\"", "");

                String str= StringUtils.isUrl(key) ? key : mergeUrl(relativeUrl, key);
//                System.out.println("444*********************** "+str);
//                System.out.println("444*********************** "+getUrlContent(StringUtils.isUrl(key) ? key : mergeUrl(relativeUrl, key), true).toString().replaceAll("\\s+", ""));
                return getUrlCon(StringUtils.isUrl(key) ? key : mergeUrl(relativeUrl, key), true).toString().replaceAll("\\s+", "");
            }
            return null;
        }


        private void getUrlContents(String urls, boolean isKey){
            new Thread(new Runnable() {
                @Override
                public void run() {
                    contentsss=getUrlContent( urls, isKey);
                }
            }).start();
        }

        private StringBuilder getUrlCon(String urls, boolean isKey){
            getUrlContents( urls, isKey);
            return contentsss;
        }
        /**
         * 模拟http请求获取内容
         *
         * @param urls  http链接
         * @param isKey 这个url链接是否用于获取key
         * @return 内容
         */
        int i=0;
        private StringBuilder getUrlContent(String urls, boolean isKey) {
            //System.out.println("FFFFFFFFFFFFFFFFFFFFFFFFFFFF:"+urls);
            int count = 1;
            HttpURLConnection httpURLConnection = null;
            StringBuilder content = new StringBuilder();
            while (count <= retryCount) {
                try {
                    URL url = new URL(urls);
                    if (proxy ==null) {
                        httpURLConnection = (HttpURLConnection) url.openConnection();
                    }else {
                        httpURLConnection = (HttpURLConnection) url.openConnection(proxy);
                    }
                    httpURLConnection.setConnectTimeout((int) timeoutMillisecond);
                    httpURLConnection.setReadTimeout((int) timeoutMillisecond);
                    httpURLConnection.setRequestProperty("User-Agent","dd");
                    httpURLConnection.setRequestProperty("Referer","https://play.nbaidu.com");
                    httpURLConnection.setRequestProperty("X-JSL-API-AUTH", FilmeHeadMD5.b(urls));
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setDoInput(true);
                    for (Map.Entry<String, Object> entry : requestHeaderMap.entrySet())
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue().toString());
                    String line;
                    InputStream inputStream = httpURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    //System.out.println("rrrrrrrrrrrrrrrr:");
                    //ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);

                    if (isKey) {

                        byte[] bytes = new byte[128];

                        int len;

                        len = inputStream.read(bytes);
                        //byteArrayOutputStream.write(bytes, 0, len);//////////////////////////////
                        isByte = true;
                        if (len == 1 << 4) {
                            keyBytes = Arrays.copyOf(bytes, 16);
                            System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&1"+bytes.length);
                            String u=new String(keyBytes,"utf-8");
                            System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&2"+u);
                            System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&3"+keyBytes.length);
                            String uu=new String(bytes,"utf-8");
                            System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&4"+uu);
                            content.append("isByte");
                        } else{
                            System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&"+"false");
                            content.append(new String(Arrays.copyOf(bytes, len)));
                        }
                        ///////////////////////////////////////////////////////////////////////////
                        //将byte转换为16进制字符串
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < bytes.length; i++) {
                            int v = bytes[i] & 0xff;
                            String hv = Integer.toHexString(v);
                            if (hv.length() < 2) {
                                sb.append("0");
                            }
                            sb.append(hv);
                        }
                        //将byte转换为16进制字符串
                        StringBuilder sbs = new StringBuilder();
                        for (int i = 0; i < keyBytes.length; i++) {
                            int v = keyBytes[i] & 0xff;
                            String hv = Integer.toHexString(v);
                            if (hv.length() < 2) {
                                sbs.append("0");
                            }
                            sbs.append(hv);
                        }

                        System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@  "+sb.toString());//byteToHexString
                        System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@  "+sbs.toString());
                        System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@  "+byteToHexString(keyBytes));
                        return content;
                    }

                    //byteArrayOutputStream.flush();
                    //byteArrayOutputStream.close();
                    //System.out.println("486:"+content);
                    //System.out.println("487:"+line);
                    //byte[] a = jiema.m20985a("e79465cfbbimgkcusimcuekd3b066aae", byteArrayOutputStream.toByteArray());
                    //System.out.println("490::::"+new String(a));

















//                    URL url = new URL(urls);
//                	HttpURLConnection httpURLConnection = null;
//                	  if (proxy ==null) {
//                        httpURLConnection = (HttpURLConnection) url.openConnection();
//                    }else {
//                        httpURLConnection = (HttpURLConnection) url.openConnection(proxy);
//                    }
//                    httpURLConnection.setConnectTimeout((int) timeoutMillisecond);
//                    httpURLConnection.setReadTimeout((int) timeoutMillisecond);
//                    httpURLConnection.setUseCaches(false);
//                    httpURLConnection.setDoInput(true);
//                    InputStream inputStream = httpURLConnection.getInputStream();
//
//                    byte[] by = new byte[10240];//此数字不唯一哦；
//
//                    String line  ;
//                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
//                    while(  ( line= bufferedReader.readLine()) != null ){ //len就是得出的字节流了。
//                    	System.out.print("ffffffasaaaaffff"+line);
//
//                    }
//                    inputStream.close();
//                    by= jiema.m20985a("e79465cfbbimgkcusimcuekd3b066aae", by);
//
//                    String str=new String(by);
//                    System.out.println("ddddddddddddddddddd:"+str);
//                    return new StringBuilder(str);
//                    ByteArrayInputStream tInputStringStream = new ByteArrayInputStream("".getBytes());
//                    InputStream in=tInputStringStream;
//                    BufferedReader bufferedReaders = new BufferedReader(new InputStreamReader(inputStream));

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
//                    System.out.println("!!!!!!!!!!!!!!!!!599!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
//                    System.out.println(new String(a));
//                    System.out.println("!!!!!!!!!!!!!!!!!601!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                    if (a == null) {
                        return null;
                    }
                    ByteArrayInputStream tInputStringStream = new ByteArrayInputStream(a);
                    BufferedReader bufferedReaders = new BufferedReader(new InputStreamReader(tInputStringStream));
                    while ((line = bufferedReaders.readLine()) != null){
                        content.append(line).append("\n");
//                        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!606"+line);
                    }
                    bufferedReaders.close();
                    bufferedReaders.close();
                    Log.e("",content.toString());



                    break;
                } catch (Exception e) {
                    Log.e("第" + count + "获取链接重试！\t" + urls,"");
                    count++;
//                    e.printStackTrace();
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
            if (count > retryCount) {
                //throw new M3u8Exception("连接超时！");
                Log.e("连接超时！","");
            }
            return content;
        }




        /**
         * 解密ts
         *
         * @param sSrc   ts文件字节数组
         * @param length
         * @param sKey   密钥
         * @return 解密后的字节数组
         */
        private byte[] decrypt(byte[] sSrc, int length, String sKey, String iv, String method) throws Exception {
            System.out.println("639$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$ts解密iv:"+iv+"#");
            if (StringUtils.isNotEmpty(method) && !method.contains("AES")){
                //throw new M3u8Exception("未知的算法！");
                Log.e("未知的算法！","");
            }
            // 判断Key是否正确
            if (StringUtils.isEmpty(sKey)){
                return null;
            }
            // 判断Key是否为16位
            if (sKey.length() != 16 && !isByte) {
                //throw new M3u8Exception("Key长度不是16位！");
                Log.e("Key长度不是16位！","");
            }
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            String s=isByte ? "AAAAAAA" :"BBBBBB";
            System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!647 "+s);
            SecretKeySpec keySpec = new SecretKeySpec(isByte ? keyBytes : sKey.getBytes(StandardCharsets.UTF_8), "AES");
            byte[] ivByte;
            if (iv.startsWith("0x"))
                ivByte = StringUtils.hexStringToByteArray(iv.substring(2));
            else ivByte = iv.getBytes();
            if (ivByte.length != 16)
                ivByte = new byte[16];
            //如果m3u8有IV标签，那么IvParameterSpec构造函数就把IV标签后的内容转成字节数组传进去
            AlgorithmParameterSpec paramSpec = new IvParameterSpec(ivByte);
            cipher.init(Cipher.DECRYPT_MODE, keySpec, paramSpec);
            return cipher.doFinal(sSrc, 0, length);
        }

        /**
         * 字段校验
         */
        private void checkField() {
            if ("m3u8".compareTo(MediaFormat.getMediaFormat(DOWNLOADURL)) != 0) {
//                throw new M3u8Exception(DOWNLOADURL + "不是一个完整m3u8链接！");
                Log.e("","不是一个完整m3u8链接！");
            }
            if (threadCount <= 0){
//                throw new M3u8Exception("同时下载线程数只能大于0！");
                Log.e("","同时下载线程数只能大于0！");
            }
            if (retryCount < 0) {
//                throw new M3u8Exception("重试次数不能小于0！");
                Log.e("","重试次数不能小于0！");
            }
            if (timeoutMillisecond < 0) {
//                throw new M3u8Exception("超时时间不能小于0！");
                Log.e("","超时时间不能小于0！");
            }
            if (StringUtils.isEmpty(dir)){
//                throw new M3u8Exception("视频存储目录不能为空！");
                Log.e("","视频存储目录不能为空！");
                if (StringUtils.isEmpty(fileName)) {
//                throw new M3u8Exception("视频名称不能为空！");
                    Log.e("","视频名称不能为空！");
                }
                finishedCount = 0;
                method = "";
                key = "";
                isByte = false;
                iv = "";
                tsSet.clear();
                finishedFiles.clear();
                downloadBytes = new BigDecimal(0);

                //System.out.println("642字段校验11111111111:::"+DOWNLOADURL);
            }







        }








        /**
         * 将byte转换为16进制字符串
         *
         * @param src
         * @return
         */
        public static String byteToHexString(byte[] src) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < src.length; i++) {
                int v = src[i] & 0xff;
                String hv = Integer.toHexString(v);
                if (hv.length() < 2) {
                    sb.append("0");
                }
                sb.append(hv);
            }
            return sb.toString();
        }



    }
}
