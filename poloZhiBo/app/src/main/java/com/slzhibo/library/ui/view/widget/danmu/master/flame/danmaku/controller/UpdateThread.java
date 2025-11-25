package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller;

/* loaded from: classes2.dex */
public class UpdateThread extends Thread {
    volatile boolean mIsQuited;

    public UpdateThread(String str) {
        super(str);
    }

    public void quit() {
        this.mIsQuited = true;
    }

    public boolean isQuited() {
        return this.mIsQuited;
    }
}
