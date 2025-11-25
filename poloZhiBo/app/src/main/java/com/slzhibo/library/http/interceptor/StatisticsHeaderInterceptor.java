package com.slzhibo.library.http.interceptor;

//import android.support.annotation.NonNull;
//import com.eclipsesource.v8.Platform;
import androidx.annotation.NonNull;

import com.slzhibo.library.utils.UserInfoManager;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes2.dex */
public class StatisticsHeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request.Builder newBuilder = chain.request().newBuilder();
        newBuilder.header("deviceType", "ANDROID");
        newBuilder.header("appId", UserInfoManager.getInstance().getAppId());
        return chain.proceed(newBuilder.build());
    }
}
