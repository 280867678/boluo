package com.slzhibo.library.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.http.-$$Lambda$ApiRetrofit$ZejJ_20QRiAZSj6DWCodAw1LqGE  reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class $$Lambda$ApiRetrofit$ZejJ_20QRiAZSj6DWCodAw1LqGE implements HostnameVerifier {
    public static final /* synthetic */ $$Lambda$ApiRetrofit$ZejJ_20QRiAZSj6DWCodAw1LqGE INSTANCE = new $$Lambda$ApiRetrofit$ZejJ_20QRiAZSj6DWCodAw1LqGE();

    private /* synthetic */ $$Lambda$ApiRetrofit$ZejJ_20QRiAZSj6DWCodAw1LqGE() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return ApiRetrofit.lambda$new$0(str, sSLSession);
    }
}
