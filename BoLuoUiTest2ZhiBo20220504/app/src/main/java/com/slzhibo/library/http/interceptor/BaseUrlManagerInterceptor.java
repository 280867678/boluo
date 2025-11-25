package com.slzhibo.library.http.interceptor;

//package p067e.slzhibo.library.http.interceptor;

//import android.support.annotation.NonNull;
import android.text.TextUtils;

import androidx.annotation.NonNull;

//import com.lzy.okgo.db.DBHelper;
import com.slzhibo.library.utils.AppUtils;
import java.io.IOException;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: e.t.a.g.l.b */
/* loaded from: classes2.dex */
public class BaseUrlManagerInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        HttpUrl url = request.url();
        Request.Builder newBuilder = request.newBuilder();
        HttpUrl parse = HttpUrl.parse(AppUtils.getApiURl());
        if (parse == null) {
            return chain.proceed(chain.request());
        }
        List<String> headers = request.headers("urlName");
        if (headers != null && headers.size() > 0) {
            newBuilder.removeHeader("urlName");
            if (TextUtils.equals("upload", headers.get(0))) {
                parse = HttpUrl.parse(AppUtils.getImgUploadUrl());
            }
        }
        if (parse == null) {
            return chain.proceed(chain.request());
        }
        return chain.proceed(newBuilder.url(url.newBuilder().scheme(parse.scheme()).host(parse.host()).port(parse.port()).build()).build());
    }
}

