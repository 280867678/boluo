package com.blmvl.blvl.comd;



import android.app.Activity;
import android.app.Application;
import android.content.Context;
//import android.support.multidex.MultiDex;

import androidx.multidex.MultiDex;

import java.util.Stack;

public class BaseAppContext extends Application {

    /* renamed from: b */
    public static BaseAppContext f1509b;

    /* renamed from: c */
    public static Stack<Activity> f1510c = new Stack<>();

    /* renamed from: a */
    public static BaseAppContext m2071a() {
        return f1509b;
    }

    public void attachBaseContext(Context context) {
        MultiDex.install(this);
        super.attachBaseContext(context);
    }

    /* renamed from: b */
    public void mo11465b(Activity activity) {
        if (activity != null) {
            try {
                if (f1510c != null) {
                    f1510c.remove(activity);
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
        f1509b = this;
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
            if (f1510c == null) {
                f1510c = new Stack<>();
            }
            f1510c.add(activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
