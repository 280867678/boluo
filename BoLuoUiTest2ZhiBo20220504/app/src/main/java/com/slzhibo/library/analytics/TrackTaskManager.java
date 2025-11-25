package com.slzhibo.library.analytics;

import java.util.LinkedList;

/* renamed from: e.t.a.d.t */
/* loaded from: classes2.dex */
public class TrackTaskManager {

    /* renamed from: b */
    public static TrackTaskManager f17568b;

    /* renamed from: a */
    public final LinkedList<Runnable> f17569a = new LinkedList<>();

    /* renamed from: b */
    public static synchronized TrackTaskManager m4494b() {
        TrackTaskManager tVar;
        synchronized (TrackTaskManager.class) {
            try {
                if (f17568b == null) {
                    f17568b = new TrackTaskManager();
                }
            } catch (Exception unused) {
            }
            tVar = f17568b;
        }
        return tVar;
    }

    /* renamed from: a */
    public void m4495a(Runnable runnable) {
        try {
            synchronized (this.f17569a) {
                this.f17569a.addLast(runnable);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public Runnable m4496a() {
        try {
            synchronized (this.f17569a) {
                if (this.f17569a.size() <= 0) {
                    return null;
                }
                return this.f17569a.removeFirst();
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
