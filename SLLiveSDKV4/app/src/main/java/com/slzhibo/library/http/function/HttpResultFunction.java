package com.slzhibo.library.http.function;

import com.slzhibo.library.http.exception.ExceptionEngine;
import io.reactivex.Observable;
import io.reactivex.functions.Function;

/* loaded from: classes3.dex */
public class HttpResultFunction<T> implements Function<Throwable, Observable<T>> {
    public Observable<T> apply(Throwable th) {
        return Observable.error(ExceptionEngine.handleException(th));
    }
}
