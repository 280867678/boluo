package com.slzhibo.library.analytics.util;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: e.t.a.d.x.e */
/* loaded from: classes2.dex */
public class SensorsDataTimer {

    /* renamed from: b */
    public static SensorsDataTimer f17602b;

    /* renamed from: a */
    public ScheduledExecutorService f17603a;

    /* compiled from: SensorsDataTimer.java */
    /* renamed from: e.t.a.d.x.e$a */
    /* loaded from: classes2.dex */
    public static class ThreadFactoryC4799a implements ThreadFactory {

        /* renamed from: b */
        public final String f17604b;

        public ThreadFactoryC4799a(String str) {
            this.f17604b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.f17604b);
        }
    }

    /* renamed from: c */
    public static SensorsDataTimer m4438c() {
        if (f17602b == null) {
            f17602b = new SensorsDataTimer();
        }
        return f17602b;
    }

    /* renamed from: a */
    public void m4440a(Runnable runnable, long j, long j2) {
        if (m4441a()) {
            this.f17603a = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC4799a("SA.AppEndDataSaveTimerThread"));
            this.f17603a.scheduleAtFixedRate(runnable, j, j2, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: b */
    public void m4439b() {
        ScheduledExecutorService scheduledExecutorService = this.f17603a;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }

    /* renamed from: a */
    public final boolean m4441a() {
        ScheduledExecutorService scheduledExecutorService = this.f17603a;
        return scheduledExecutorService == null || scheduledExecutorService.isShutdown();
    }
}
