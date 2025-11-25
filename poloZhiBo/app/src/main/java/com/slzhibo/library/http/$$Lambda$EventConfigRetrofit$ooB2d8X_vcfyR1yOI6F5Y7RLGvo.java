package com.slzhibo.library.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.http.-$$Lambda$EventConfigRetrofit$ooB2d8X_vcfyR1yOI6F5Y7RLGvo  reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class $$Lambda$EventConfigRetrofit$ooB2d8X_vcfyR1yOI6F5Y7RLGvo implements HostnameVerifier {
    public static final /* synthetic */ $$Lambda$EventConfigRetrofit$ooB2d8X_vcfyR1yOI6F5Y7RLGvo INSTANCE = new $$Lambda$EventConfigRetrofit$ooB2d8X_vcfyR1yOI6F5Y7RLGvo();

    private /* synthetic */ $$Lambda$EventConfigRetrofit$ooB2d8X_vcfyR1yOI6F5Y7RLGvo() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return EventConfigRetrofit.lambda$new$0(str, sSLSession);
    }
}
