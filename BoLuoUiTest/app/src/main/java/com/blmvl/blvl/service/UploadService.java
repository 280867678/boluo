package com.blmvl.blvl.service;



import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

import androidx.annotation.Nullable;


import com.lzy.okgo.db.UploadManager;

//import p068e.p104c.p105a.p113j.UploadManager;
//import p068e.p131f.p132a.p136d.L;

public class UploadService extends Service {

    /* renamed from: b */
    public static UploadManager f1466b;

    /* renamed from: a */
    public static UploadManager m2059a() {
        return f1466b;
    }

    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    public void onCreate() {
        super.onCreate();
//        f1466b = new UploadManager(this);
    }

    public void onDestroy() {
        super.onDestroy();
//        L.m15779a("------UploadService-----onDestroy------------");
        UploadManager bVar = f1466b;
        if (bVar != null) {
//            bVar.mo34885b();
            f1466b = null;
        }
    }

    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        if (f1466b == null) {
//            f1466b = new UploadManager(this);
        }
    }
}