package com.slzhibo.library.utils.rxlifecycle2;

import f.a.m;

/* loaded from: classes.dex */
public interface LifecycleProvider<E> {
    <T> LifecycleTransformer<T> bindToLifecycle();

    <T> LifecycleTransformer<T> bindUntilEvent(E e2);

    m<E> lifecycle();
}
