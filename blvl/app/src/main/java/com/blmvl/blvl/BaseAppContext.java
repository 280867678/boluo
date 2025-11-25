package com.blmvl.blvl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;

import java.util.Stack;

public class BaseAppContext extends Application {
    /* renamed from: b */
    public static BaseAppContext f1499b;

    /* renamed from: c */
    public static Stack<Activity> f1500c = new Stack<>();

    /* renamed from: a */
    public static BaseAppContext m2065a() {
        return f1499b;
    }

    public void attachBaseContext(Context context) {
        MultiDex.install(this);
        super.attachBaseContext(context);
    }

    /* renamed from: b */
    public void mo11465b(Activity activity) {
        if (activity != null) {
            try {
                if (f1500c != null) {
                    f1500c.remove(activity);
                }
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void onCreate() {
        super.onCreate();
        f1499b = this;
    }

    public void onLowMemory() {
        super.onLowMemory();
    }

    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
    }

    /* renamed from: a */
    public void mo11462a(Activity activity) {
        try {
            if (f1500c == null) {
                f1500c = new Stack<>();
            }
            f1500c.add(activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

}
