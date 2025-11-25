package com.slzhibo.library.http;

/* loaded from: classes2.dex */
public interface ResultCallBack<T> {
    void onError(int i2, String str);

    void onSuccess(T t);
}
