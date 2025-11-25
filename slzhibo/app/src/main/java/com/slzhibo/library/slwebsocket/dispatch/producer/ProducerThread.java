package com.slzhibo.library.slwebsocket.dispatch.producer;

import com.slzhibo.library.slwebsocket.dispatch.message.Message;
import com.slzhibo.library.slwebsocket.dispatch.queue.MessageQueue;

/* loaded from: classes8.dex */
public class ProducerThread<E extends Message> extends Thread implements Producer<E> {
    private volatile boolean isAlive = true;
    private MessageQueue<E> queue;

    public ProducerThread(String str, MessageQueue<E> messageQueue) {
        super(str);
        this.queue = messageQueue;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        do {
        } while (this.isAlive);
    }

    public void shutdown() {
        this.isAlive = false;
        interrupt();
    }

    @Override // com.slzhibo.library.slwebsocket.dispatch.producer.Producer
    public void sendMessage(E e) {
        this.queue.offer((MessageQueue<E>) e);
    }

    @Override // com.slzhibo.library.slwebsocket.dispatch.producer.Producer
    public void sendMessageDelay(E e, long j) {
        this.queue.offer((MessageQueue<E>) e, j);
    }
}
