package com.slzhibo.library.http.function;

import com.slzhibo.library.http.exception.ExceptionEngine;
import f.a.a0.h;
import f.a.m;

/* loaded from: classes2.dex */
public class HttpResultFunction<T> implements h<Throwable, m<T>> {
    public m<T> apply(Throwable th) {
        return m.a((Throwable) ExceptionEngine.handleException(th));
    }
}
