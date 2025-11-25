package com.slzhibo.library.slwebsocket.dispatch.producer;

import com.slzhibo.library.slwebsocket.dispatch.message.Message;

/* loaded from: classes8.dex */
public interface Producer<E extends Message> {
    void sendMessage(E e);

    void sendMessageDelay(E e, long j);
}
