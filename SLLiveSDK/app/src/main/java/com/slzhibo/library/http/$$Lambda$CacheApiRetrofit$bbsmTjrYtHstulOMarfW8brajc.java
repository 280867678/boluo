package com.slzhibo.library.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* renamed from: com.slzhibo.library.http.-$$Lambda$CacheApiRetrofit$bbsmTjrYtHstulOMar-fW8brajc  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$CacheApiRetrofit$bbsmTjrYtHstulOMarfW8brajc implements HostnameVerifier {
    public static final /* synthetic */ $$Lambda$CacheApiRetrofit$bbsmTjrYtHstulOMarfW8brajc INSTANCE = new $$Lambda$CacheApiRetrofit$bbsmTjrYtHstulOMarfW8brajc();

    private /* synthetic */ $$Lambda$CacheApiRetrofit$bbsmTjrYtHstulOMarfW8brajc() {
    }

    public final boolean verify(String str, SSLSession sSLSession) {
        return CacheApiRetrofit.lambda$new$0(str, sSLSession);
    }
}
