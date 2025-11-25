package com.slzhibo.library.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.http.-$$Lambda$ApiRetrofit$7G5XB_nLxqelYrV-yKz0RS2rUGk  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$ApiRetrofit$7G5XB_nLxqelYrVyKz0RS2rUGk implements HostnameVerifier {
    public static final /* synthetic */ $$Lambda$ApiRetrofit$7G5XB_nLxqelYrVyKz0RS2rUGk INSTANCE = new $$Lambda$ApiRetrofit$7G5XB_nLxqelYrVyKz0RS2rUGk();

    private /* synthetic */ $$Lambda$ApiRetrofit$7G5XB_nLxqelYrVyKz0RS2rUGk() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return ApiRetrofit.lambda$initApiService$0(str, sSLSession);
    }
}
