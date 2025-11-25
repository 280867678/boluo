package com.example.boluouitest2zhibo.Fragment.xinlei.service;



/* loaded from: classes10.dex */
public interface BizCallback<T> {
    public static final int ERROR_FILE_NOT_EXIST = 11;
    public static final int ERROR_NET_REQUEST = 10;

    /* renamed from: com.seven.movie.commonservice.common.BizCallback$-CC  reason: invalid class name */
    /* loaded from: classes10.dex */
    public final /* synthetic */ class CC {
        public static void $default$onError(BizCallback bizCallback) {
        }

        public static void $default$onError(BizCallback bizCallback, int i) {
        }

        public static void $default$onError(BizCallback bizCallback, String str) {
        }

        public static void $default$onProgress(BizCallback bizCallback) {
        }

        public static void $default$onSuccess(BizCallback bizCallback) {
        }

        public static void $default$onSuccess(BizCallback bizCallback, Object obj) {
        }
    }

    void onError();

    void onError(int i);

    void onError(String str);

    void onProgress();

    void onSuccess();

    void onSuccess(T t);
}

