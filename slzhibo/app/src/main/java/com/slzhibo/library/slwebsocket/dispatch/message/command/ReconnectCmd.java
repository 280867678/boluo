package com.slzhibo.library.slwebsocket.dispatch.message.command;

/* loaded from: classes8.dex */
public class ReconnectCmd extends Command {
    private long retryCount;

    public ReconnectCmd(long j) {
        super(3);
        this.retryCount = j;
    }

    public long getRetryCount() {
        return this.retryCount;
    }

    public void setRetryCount(long j) {
        this.retryCount = j;
    }
}
