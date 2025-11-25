package com.slzhibo.library.analytics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: e.t.a.d.u */
/* loaded from: classes2.dex */
public class TrackTaskManagerThread implements Runnable {

    /* renamed from: b */
    public p067e.slzhibo.library.analytics.TrackTaskManager f17570b;

    /* renamed from: c */
    public ExecutorService f17571c;

    /* renamed from: d */
    public boolean f17572d = false;

    public TrackTaskManagerThread() {
        try {
            this.f17570b = p067e.slzhibo.library.analytics.TrackTaskManager.m4494b();
            this.f17571c = Executors.newFixedThreadPool(1);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.f17572d) {
            try {
                Runnable a = this.f17570b.m4496a();
                if (a != null) {
                    this.f17571c.execute(a);
                } else {
                    try {
                        Thread.sleep(300L);
                    } catch (InterruptedException unused) {
                    }
                }
            } catch (Exception unused2) {
                return;
            }
        }
        if (this.f17572d) {
            Runnable a2 = this.f17570b.m4496a();
            while (a2 != null) {
                this.f17571c.execute(a2);
                a2 = this.f17570b.m4496a();
            }
            this.f17571c.shutdown();
        }
    }
}
