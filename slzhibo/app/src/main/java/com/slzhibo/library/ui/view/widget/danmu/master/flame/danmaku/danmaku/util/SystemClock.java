package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util;

/* loaded from: classes11.dex */
public class SystemClock {
    public static final long uptimeMillis() {
        return android.os.SystemClock.elapsedRealtime();
    }

    public static final void sleep(long j) {
        android.os.SystemClock.sleep(j);
    }
}
