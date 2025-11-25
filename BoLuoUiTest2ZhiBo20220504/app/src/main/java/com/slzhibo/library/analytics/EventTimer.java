package com.slzhibo.library.analytics;

import android.os.SystemClock;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: e.t.a.d.e */
/* loaded from: classes2.dex */
public class EventTimer {

    /* renamed from: a */
    public final TimeUnit f17536a;

    /* renamed from: b */
    public long f17537b;

    /* renamed from: e */
    public boolean f17540e = false;

    /* renamed from: d */
    public long f17539d = 0;

    /* renamed from: c */
    public long f17538c = -1;

    public EventTimer(TimeUnit timeUnit, long j) {
        this.f17537b = j;
        this.f17536a = timeUnit;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005a A[Catch: Exception -> 0x0076, TryCatch #0 {Exception -> 0x0076, blocks: (B:13:0x002c, B:15:0x0032, B:16:0x0034, B:18:0x003c, B:19:0x003f, B:21:0x0047, B:22:0x0049, B:23:0x004b, B:25:0x0051, B:28:0x005a, B:29:0x005f, B:31:0x0071), top: B:35:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005f A[Catch: Exception -> 0x0076, TryCatch #0 {Exception -> 0x0076, blocks: (B:13:0x002c, B:15:0x0032, B:16:0x0034, B:18:0x003c, B:19:0x003f, B:21:0x0047, B:22:0x0049, B:23:0x004b, B:25:0x0051, B:28:0x005a, B:29:0x005f, B:31:0x0071), top: B:35:0x0022 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m4570a() {
        float f;
        float f2;
        if (this.f17540e) {
            this.f17538c = this.f17537b;
        } else {
            long j = this.f17538c;
            if (j < 0) {
                j = SystemClock.elapsedRealtime();
            }
            this.f17538c = j;
        }
        long j2 = (this.f17538c - this.f17537b) + this.f17539d;
        try {
            if (j2 < 0 || j2 > 86400000) {
                return String.valueOf(0);
            }
            if (this.f17536a != TimeUnit.MILLISECONDS) {
                if (this.f17536a == TimeUnit.SECONDS) {
                    f = ((float) j2) / 1000.0f;
                } else {
                    if (this.f17536a == TimeUnit.MINUTES) {
                        f2 = ((float) j2) / 1000.0f;
                    } else if (this.f17536a == TimeUnit.HOURS) {
                        f2 = (((float) j2) / 1000.0f) / 60.0f;
                    }
                    f = f2 / 60.0f;
                }
                return f >= 0.0f ? String.valueOf(0) : String.format(Locale.CHINA, "%.3f", Float.valueOf(f));
            }
            f = (float) j2;
            if (f >= 0.0f) {
            }
        } catch (Exception unused) {
            return String.valueOf(0);
        }
    }

    /* renamed from: b */
    public long m4568b() {
        return this.f17539d;
    }

    /* renamed from: c */
    public long m4566c() {
        return this.f17537b;
    }

    /* renamed from: d */
    public boolean m4564d() {
        return this.f17540e;
    }

    /* renamed from: b */
    public void m4567b(long j) {
        this.f17539d = j;
    }

    /* renamed from: c */
    public void m4565c(long j) {
        this.f17537b = j;
    }

    /* renamed from: a */
    public void m4569a(long j) {
        this.f17538c = j;
    }
}
