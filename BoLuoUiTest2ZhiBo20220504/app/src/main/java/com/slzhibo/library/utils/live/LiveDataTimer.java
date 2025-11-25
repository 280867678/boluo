package com.slzhibo.library.utils.live;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: e.t.a.i.k0.j */
/* loaded from: classes2.dex */
public class LiveDataTimer {

    /* renamed from: b */
    public static LiveDataTimer f20210b;

    /* renamed from: a */
    public ScheduledExecutorService f20211a;

    /* compiled from: LiveDataTimer.java */
    /* renamed from: e.t.a.i.k0.j$a */
    /* loaded from: classes2.dex */
    public static class ThreadFactoryC6022a implements ThreadFactory {

        /* renamed from: b */
        public final String f20212b;

        public ThreadFactoryC6022a(String str) {
            this.f20212b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.f20212b);
        }
    }

    /* renamed from: c */
    public static LiveDataTimer m1318c() {
        if (f20210b == null) {
            f20210b = new LiveDataTimer();
        }
        return f20210b;
    }

    /* renamed from: a */
    public void m1320a(Runnable runnable, long j, long j2) {
        if (m1321a()) {
            this.f20211a = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC6022a("SA.AppEndDataSaveTimerThread"));
            this.f20211a.scheduleAtFixedRate(runnable, j, j2, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: b */
    public void m1319b() {
        ScheduledExecutorService scheduledExecutorService = this.f20211a;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    /* renamed from: a */
    public final boolean m1321a() {
        ScheduledExecutorService scheduledExecutorService = this.f20211a;
        return scheduledExecutorService == null || scheduledExecutorService.isShutdown();
    }
}
