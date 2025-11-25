package com.slzhibo.library.utils.rxlifecycle2;

import io.reactivex.Observable;

/* loaded from: classes3.dex */
public interface LifecycleProvider<E> {
    <T> LifecycleTransformer<T> bindToLifecycle();

    <T> LifecycleTransformer<T> bindUntilEvent(E e);

    Observable<E> lifecycle();
}
