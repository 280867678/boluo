package com.slzhibo.library.http.function;

//package com.slzhibo.library.http.function;

import com.slzhibo.library.http.exception.ExceptionEngine;
import io.reactivex.Observable;
import io.reactivex.functions.Function;

/* loaded from: classes2.dex */
public class HttpResultFunction<T> implements Function<Throwable, Observable<T>> {
    public Observable<T> apply(Throwable th) {
        return Observable.error((Throwable) ExceptionEngine.handleException(th));
    }
}
