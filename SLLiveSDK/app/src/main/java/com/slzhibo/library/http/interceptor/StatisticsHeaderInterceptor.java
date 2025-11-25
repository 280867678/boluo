package com.slzhibo.library.http.interceptor;

//import android.support.annotation.NonNull;

import androidx.annotation.NonNull;

import com.eclipsesource.v8.Platform;
import com.slzhibo.library.utils.UserInfoManager;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class StatisticsHeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request.Builder newBuilder = chain.request().newBuilder();
        newBuilder.header("deviceType", "android");
        newBuilder.header("appId", UserInfoManager.getInstance().getAppId());
        return chain.proceed(newBuilder.build());
    }
}
