package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.Poolable;

/* loaded from: classes11.dex */
public interface Pool<T extends Poolable<T>> {
    T acquire();

    void release(T t);
}
