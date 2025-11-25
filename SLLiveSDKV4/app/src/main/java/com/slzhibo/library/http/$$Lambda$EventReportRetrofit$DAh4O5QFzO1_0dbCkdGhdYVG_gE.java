package com.slzhibo.library.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.http.-$$Lambda$EventReportRetrofit$DAh4O5QFzO1_0dbCkdGhdYVG_gE  reason: invalid class name */
/* loaded from: classes3.dex */
public final /* synthetic */ class $$Lambda$EventReportRetrofit$DAh4O5QFzO1_0dbCkdGhdYVG_gE implements HostnameVerifier {
    public static final /* synthetic */ $$Lambda$EventReportRetrofit$DAh4O5QFzO1_0dbCkdGhdYVG_gE INSTANCE = new $$Lambda$EventReportRetrofit$DAh4O5QFzO1_0dbCkdGhdYVG_gE();

    private /* synthetic */ $$Lambda$EventReportRetrofit$DAh4O5QFzO1_0dbCkdGhdYVG_gE() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return EventReportRetrofit.lambda$new$0(str, sSLSession);
    }
}
