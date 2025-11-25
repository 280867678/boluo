package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller;

import android.content.Context;

/* loaded from: classes11.dex */
public interface IDanmakuViewController {
    void clear();

    long drawDanmakus();

    Context getContext();

    int getViewHeight();

    int getViewWidth();

    boolean isDanmakuDrawingCacheEnabled();

    boolean isHardwareAccelerated();

    boolean isViewReady();
}
