package com.slzhibo.library.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.http.-$$Lambda$CacheApiRetrofit$bbsmTjrYtHstulOMar-fW8brajc  reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class $$Lambda$CacheApiRetrofit$bbsmTjrYtHstulOMarfW8brajc implements HostnameVerifier {
    public static final /* synthetic */ $$Lambda$CacheApiRetrofit$bbsmTjrYtHstulOMarfW8brajc INSTANCE = new $$Lambda$CacheApiRetrofit$bbsmTjrYtHstulOMarfW8brajc();

    private /* synthetic */ $$Lambda$CacheApiRetrofit$bbsmTjrYtHstulOMarfW8brajc() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return CacheApiRetrofit.lambda$new$0(str, sSLSession);
    }
}
