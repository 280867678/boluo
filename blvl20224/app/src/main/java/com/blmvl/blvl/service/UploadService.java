package com.blmvl.blvl.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.support.annotation.Nullable;
import e.c.a.j.b;
import e.f.a.d.t;

/* loaded from: classes.dex */
public class UploadService extends Service {

    /* renamed from: b  reason: collision with root package name */
    public static b f922b;

    public static b a() {
        return f922b;
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f922b = new b(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        t.a("------UploadService-----onDestroy------------");
        b bVar = f922b;
        if (bVar != null) {
            bVar.b();
            f922b = null;
        }
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i2) {
        super.onStart(intent, i2);
        if (f922b == null) {
            f922b = new b(this);
        }
    }
}
