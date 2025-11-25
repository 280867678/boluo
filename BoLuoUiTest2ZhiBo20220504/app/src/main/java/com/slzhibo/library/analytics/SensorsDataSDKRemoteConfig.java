package com.slzhibo.library.analytics;

/* renamed from: e.t.a.d.r */
/* loaded from: classes2.dex */
public class SensorsDataSDKRemoteConfig {

    /* renamed from: a */
    public String f17563a;

    /* renamed from: e */
    public int f17567e;

    /* renamed from: b */
    public boolean f17564b = false;

    /* renamed from: d */
    public boolean f17566d = false;

    /* renamed from: c */
    public int f17565c = -1;

    /* renamed from: a */
    public void m4503a(String str) {
        this.f17563a = str;
    }

    /* renamed from: b */
    public void m4499b(boolean z) {
        this.f17566d = z;
    }

    /* renamed from: c */
    public boolean m4498c() {
        return this.f17564b;
    }

    /* renamed from: d */
    public boolean m4497d() {
        return this.f17566d;
    }

    public String toString() {
        return "{ v=" + this.f17563a + ", disableDebugMode=" + this.f17564b + ", disableSDK=" + this.f17566d + ", autoTrackMode=" + this.f17565c + "}";
    }

    /* renamed from: a */
    public void m4502a(boolean z) {
        this.f17564b = z;
    }

    /* renamed from: b */
    public int m4501b() {
        return this.f17565c;
    }

    /* renamed from: a */
    public int m4505a() {
        return this.f17567e;
    }

    /* renamed from: b */
    public void m4500b(int i) {
        this.f17565c = i;
        int i2 = this.f17565c;
        if (i2 == -1 || i2 == 0) {
            this.f17567e = 0;
            return;
        }
        if ((i2 & 1) == 1) {
            this.f17567e |= 1;
        }
        if ((this.f17565c & 2) == 2) {
            this.f17567e |= 2;
        }
        if ((this.f17565c & 4) == 4) {
            this.f17567e |= 4;
        }
        if ((this.f17565c & 8) == 8) {
            this.f17567e |= 8;
        }
    }

    /* renamed from: a */
    public boolean m4504a(int i) {
        int i2 = this.f17565c;
        if (i2 == -1) {
            return false;
        }
        if (i2 == 0) {
            return true;
        }
        int i3 = this.f17567e;
        return (i | i3) != i3;
    }
}
