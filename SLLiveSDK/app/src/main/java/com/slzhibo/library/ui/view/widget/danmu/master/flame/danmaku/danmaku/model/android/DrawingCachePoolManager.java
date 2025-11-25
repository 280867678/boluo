package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.PoolableManager;

public class DrawingCachePoolManager implements PoolableManager<DrawingCache> {
    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.objectpool.PoolableManager
    public DrawingCache newInstance() {
        return null;
    }

    public void onAcquired(DrawingCache drawingCache) {
    }

    public void onReleased(DrawingCache drawingCache) {
    }
}
