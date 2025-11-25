package com.example.boluouitest2zhibo.Fragment.xinlei.service;



/* loaded from: classes10.dex */
public interface NetModelCallback<T> {

    /* renamed from: com.seven.movie.commonservice.common.NetModelCallback$-CC  reason: invalid class name */
    /* loaded from: classes10.dex */
    public final /* synthetic */ class CC {
        public static void $default$onError(NetModelCallback netModelCallback, Throwable th) {
        }

        public static void $default$onFail(NetModelCallback netModelCallback, String str, String str2) {
        }
    }

    void onError(Throwable th);

    void onFail(String str);

    void onFail(String str, String str2);

    void onSuccess(T t);
}

