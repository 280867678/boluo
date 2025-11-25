package com.slzhibo.library.slwebsocket.dispatch.message.event;

/* loaded from: classes8.dex */
public class OnRetryEvent extends Event {
    private long delayMillSec;
    private long retryCount;

    public OnRetryEvent(long j, long j2) {
        super(6);
        this.retryCount = j;
        this.delayMillSec = j2;
    }

    public long getRetryCount() {
        return this.retryCount;
    }

    public void setRetryCount(long j) {
        this.retryCount = j;
    }

    public long getDelayMillSec() {
        return this.delayMillSec;
    }

    public void setDelayMillSec(long j) {
        this.delayMillSec = j;
    }
}
