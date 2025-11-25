package com.example.boluouitest2zhibo.service;



import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.Nullable;


/* loaded from: classes.dex */
public class UploadService extends Service {

    /* renamed from: b */
    public static UploadManager f1466b;

    /* renamed from: a */
    public static UploadManager m20178a() {
        return f1466b;
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f1466b = new UploadManager(this);
    }

    @SuppressLint("LongLogTag")
    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Log.e("------UploadService-----onDestroy------------","");
        UploadManager bVar = f1466b;
        if (bVar != null) {
            bVar.m9625b();
            f1466b = null;
        }
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        if (f1466b == null) {
            f1466b = new UploadManager(this);
        }
    }
}

