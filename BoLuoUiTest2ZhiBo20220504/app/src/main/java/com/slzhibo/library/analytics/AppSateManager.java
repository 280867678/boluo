package com.slzhibo.library.analytics;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

import java.lang.ref.WeakReference;

@SuppressLint({"NewApi"})
/* renamed from: e.t.a.d.c */
/* loaded from: classes2.dex */
public class AppSateManager implements Application.ActivityLifecycleCallbacks {

    /* renamed from: c */
    public static volatile AppSateManager f17534c;

    /* renamed from: b */
    public int f17535b;

    public AppSateManager() {
        new WeakReference(null);
    }

    /* renamed from: a */
    public static AppSateManager m4572a() {
        if (f17534c == null) {
            synchronized (AppSateManager.class) {
                if (f17534c == null) {
                    f17534c = new AppSateManager();
                }
            }
        }
        return f17534c;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        m4571a(activity);
        activity.isChild();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.isChild();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        m4571a(activity);
        if (!activity.isChild()) {
            activity.getWindow().getDecorView().hashCode();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f17535b++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.f17535b--;
    }

    /* renamed from: a */
    public void m4571a(Activity activity) {
        new WeakReference(activity);
    }
}
