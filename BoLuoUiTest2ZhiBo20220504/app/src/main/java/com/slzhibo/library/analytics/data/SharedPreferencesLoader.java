package com.slzhibo.library.analytics.data;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: e.t.a.d.v.f */
/* loaded from: classes2.dex */
public class SharedPreferencesLoader {

    /* renamed from: a */
    public final Executor f17591a = Executors.newSingleThreadExecutor();

    /* compiled from: SharedPreferencesLoader.java */
    /* renamed from: e.t.a.d.v.f$a */
    /* loaded from: classes2.dex */
    public static class CallableC4790a implements Callable<SharedPreferences> {

        /* renamed from: b */
        public final Context f17592b;

        /* renamed from: c */
        public final String f17593c;

        public CallableC4790a(Context context, String str) {
            this.f17592b = context;
            this.f17593c = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public SharedPreferences call() {
            return this.f17592b.getSharedPreferences(this.f17593c, 0);
        }
    }

    /* renamed from: a */
    public Future<SharedPreferences> m4463a(Context context, String str) {
        FutureTask futureTask = new FutureTask(new CallableC4790a(context, str));
        this.f17591a.execute(futureTask);
        return futureTask;
    }
}
