package com.slzhibo.library.http;

import com.slzhibo.library.http.utils.CustomGsonConverterFactory;
import com.slzhibo.library.http.utils.HttpsUtils;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.g.l.d;
import e.t.a.i.o0.g;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* loaded from: classes2.dex */
public class ApiRetrofit {
    public ApiService mApiService;

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final ApiRetrofit f3115a = new ApiRetrofit();
    }

    public static /* synthetic */ boolean a(String str, SSLSession sSLSession) {
        return true;
    }

    public static ApiRetrofit getInstance() {
        return b.f3115a;
    }

    public ApiService getApiService() {
        return this.mApiService;
    }

    public boolean isApiService() {
        return this.mApiService != null;
    }

    public ApiRetrofit() {
        this.mApiService = null;
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.mApiService = (ApiService) new Retrofit.Builder().baseUrl(AppUtils.getApiURl()).addConverterFactory(CustomGsonConverterFactory.create()).addCallAdapterFactory(g.a()).client(new OkHttpClient.Builder().addInterceptor(new e.t.a.g.l.b()).addInterceptor(new e.t.a.g.l.a()).addInterceptor(new d()).connectTimeout(6L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).hostnameVerifier(e.t.a.g.a.f11853a).build()).build().create(ApiService.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
