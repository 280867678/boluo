package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import java.io.IOException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;


/* loaded from: classes10.dex */
public class HttpUtil {
    private static final long CONNECT_TIMEOUT = 30;
    private static final long READ_TIMEOUT = 120;
    private static final long WRITE_TIMEOUT = 120;
    static ExecutorService executorService = new ThreadPoolExecutor(0, 128, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkHttp Dispatcher", false));
    private static HttpUtil mInstance = null;
    public static final int maximumPoolSize = 128;
    public OkHttpClient mOkHttpClientSSl = getUnsafeOkHttpClient();
    public OkHttpClient mOkHttpClient = getOkHttpClient();

    public void downloadFileByRange(String str, long j, long j2, Callback callback) throws IOException {
        String str2 = "bytes=" + j + "-";
        if (j2 > j) {
            str2 = str2 + "" + j2;
        }
        doAsync(new Request.Builder().addHeader("RANGE", str2).addHeader("Accept-Encoding", "identity").url(str).build(), callback);
    }

    public void downFile(String str, Callback callback) {
        doAsync(new Request.Builder().url(str).build(), callback);
    }

    public long getHttpFileLenght(String str) throws IOException {
        Response doSync = doSync(new Request.Builder().url(str).head().build());
        long contentLength = doSync.body().contentLength();
        doSync.close();
        return contentLength;
    }

    public Response doGetSync(String str) throws IOException {
        return doSync(new Request.Builder().url(str).build());
    }

    private void doAsync(Request request, Callback callback) {
        Call call = getCall(request);
        if (call != null) {
            call.enqueue(callback);
        }
    }

    private Call getCall(Request request) {
        if (request.url().toString().startsWith("https://")) {
            return this.mOkHttpClientSSl.newCall(request);
        }
        return this.mOkHttpClient.newCall(request);
    }

    private Response doSync(Request request) throws IOException {
        Call call = getCall(request);
        if (call != null) {
            return call.execute();
        }
        return null;
    }

    public static HttpUtil getInstance() {
        if (mInstance == null) {
            synchronized (HttpUtil.class) {
                if (mInstance == null) {
                    mInstance = new HttpUtil();
                }
            }
        }
        return mInstance;
    }

    private HttpUtil() {
    }

    private static OkHttpClient getOkHttpClient() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.protocols(Arrays.asList(Protocol.HTTP_1_1, Protocol.HTTP_2));
        builder.connectTimeout(30L, TimeUnit.SECONDS).dispatcher(new Dispatcher()).writeTimeout(120L, TimeUnit.SECONDS).readTimeout(120L, TimeUnit.SECONDS);
        return builder.build();
    }

    private static OkHttpClient getUnsafeOkHttpClient() {
        try {
            TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.seven.movie.commonsdk.utils.HttpUtil.1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }};
            SSLContext instance = SSLContext.getInstance("SSL");
            instance.init(null, trustManagerArr, new SecureRandom());
            SSLSocketFactory socketFactory = instance.getSocketFactory();
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.protocols(Arrays.asList(Protocol.HTTP_1_1, Protocol.HTTP_2));
            builder.sslSocketFactory(socketFactory);
            builder.dispatcher(new Dispatcher(executorService));
            builder.hostnameVerifier(new HostnameVerifier() { // from class: com.seven.movie.commonsdk.utils.HttpUtil.2
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
            return builder.connectTimeout(30L, TimeUnit.SECONDS).writeTimeout(120L, TimeUnit.SECONDS).readTimeout(120L, TimeUnit.SECONDS).build();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

