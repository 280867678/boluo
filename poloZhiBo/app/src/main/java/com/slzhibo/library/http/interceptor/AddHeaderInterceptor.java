package com.slzhibo.library.http.interceptor;

//import android.support.annotation.NonNull;
import androidx.annotation.NonNull;

import com.blankj.utilcode.util.DeviceUtils;
//import com.eclipsesource.v8.Platform;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes2.dex */
public class AddHeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request.Builder newBuilder = chain.request().newBuilder();
        newBuilder.header("deviceType", "ANDROID");
        newBuilder.header("appId", UserInfoManager.getInstance().getAppId());
        newBuilder.header("appKey", SLLiveSDK.getSingleton().APP_KEY);
        newBuilder.header("sdkVersion", "3.6.0");
        newBuilder.header("osVersion", DeviceUtils.getSDKVersionName());
        newBuilder.header("deviceName", DeviceUtils.getModel());
        newBuilder.header("timeStampStr", String.valueOf(System.currentTimeMillis() / 1000));
        newBuilder.header("randomStr", StringUtils.getRandomString(16));
        newBuilder.header("deviceId", DeviceUtils.getAndroidID());
        newBuilder.header("openId", UserInfoManager.getInstance().getAppOpenId());
        newBuilder.header("token", UserInfoManager.getInstance().getToken());
        newBuilder.header("userId", UserInfoManager.getInstance().getUserId());
        return chain.proceed(newBuilder.build());
    }
}
