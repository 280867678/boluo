package com.slzhibo.library.analytics.data;

import android.net.Uri;

/* renamed from: e.t.a.d.v.b */
/* loaded from: classes2.dex */
public class DbParams {

    /* renamed from: g */
    public static DbParams f17580g;

    /* renamed from: a */
    public final Uri f17581a;

    /* renamed from: b */
    public final Uri f17582b;

    /* renamed from: c */
    public final Uri f17583c;

    /* renamed from: d */
    public final Uri f17584d;

    /* renamed from: e */
    public final Uri f17585e;

    /* renamed from: f */
    public final Uri f17586f;

    public DbParams(String str) {
        this.f17581a = Uri.parse("content://" + str + ".SensorsDataContentProvider/events");
        this.f17582b = Uri.parse("content://" + str + ".SensorsDataContentProvider/activity_started_count");
        this.f17583c = Uri.parse("content://" + str + ".SensorsDataContentProvider/app_start_time");
        this.f17585e = Uri.parse("content://" + str + ".SensorsDataContentProvider/app_end_data");
        this.f17584d = Uri.parse("content://" + str + ".SensorsDataContentProvider/app_end_time");
        this.f17586f = Uri.parse("content://" + str + ".SensorsDataContentProvider/session_interval_time");
        Uri.parse("content://" + str + ".SensorsDataContentProvider/events_login_id");
    }

    /* renamed from: a */
    public static DbParams m4473a(String str) {
        if (f17580g == null) {
            f17580g = new DbParams(str);
        }
        return f17580g;
    }

    /* renamed from: g */
    public static DbParams m4467g() {
        DbParams bVar = f17580g;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("The static method getInstance(String packageName) should be called before calling getInstance()");
    }

    /* renamed from: b */
    public Uri m4472b() {
        return this.f17585e;
    }

    /* renamed from: c */
    public Uri m4471c() {
        return this.f17584d;
    }

    /* renamed from: d */
    public Uri m4470d() {
        return this.f17583c;
    }

    /* renamed from: e */
    public Uri m4469e() {
        return this.f17581a;
    }

    /* renamed from: f */
    public Uri m4468f() {
        return this.f17586f;
    }

    /* renamed from: a */
    public Uri m4474a() {
        return this.f17582b;
    }
}
