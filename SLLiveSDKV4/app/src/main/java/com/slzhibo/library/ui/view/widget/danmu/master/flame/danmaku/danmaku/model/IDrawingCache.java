package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

/* loaded from: classes3.dex */
public interface IDrawingCache<T> {
    void decreaseReference();

    void destroy();

    T get();

    boolean hasReferences();

    int height();

    int size();

    int width();
}
