package com.slzhibo.library.slwebsocket.dispatch.queue;

/* loaded from: classes8.dex */
public interface Queue<E> {
    void offer(E e);

    void offer(E e, long j);

    E poll() throws InterruptedException;
}
