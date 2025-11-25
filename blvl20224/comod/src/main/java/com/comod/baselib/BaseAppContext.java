package com.comod.baselib;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.support.multidex.MultiDex;
import java.util.Stack;

/* loaded from: classes.dex */
public class BaseAppContext extends Application {

    /* renamed from: b  reason: collision with root package name */
    public static BaseAppContext f938b;

    /* renamed from: c  reason: collision with root package name */
    public static Stack<Activity> f939c = new Stack<>();

    public static BaseAppContext a() {
        return f938b;
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        MultiDex.install(this);
        super.attachBaseContext(context);
    }

    public void b(Activity activity) {
        if (activity != null) {
            try {
                if (f939c != null) {
                    f939c.remove(activity);
                }
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f938b = this;
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
    }

    public void a(Activity activity) {
        try {
            if (f939c == null) {
                f939c = new Stack<>();
            }
            f939c.add(activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
