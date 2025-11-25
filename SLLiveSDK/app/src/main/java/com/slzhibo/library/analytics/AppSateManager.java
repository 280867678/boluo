package com.slzhibo.library.analytics;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

@SuppressLint({"NewApi"})
public class AppSateManager implements Application.ActivityLifecycleCallbacks {
    private static volatile AppSateManager mSingleton;
    private int mActivityCount;

    public void onActivityDestroyed(Activity activity) {
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    private AppSateManager() {
        new WeakReference(null);
    }

    public static AppSateManager getInstance() {
        if (mSingleton == null) {
            synchronized (AppSateManager.class) {
                if (mSingleton == null) {
                    mSingleton = new AppSateManager();
                }
            }
        }
        return mSingleton;
    }

    public void setForegroundActivity(Activity activity) {
        new WeakReference(activity);
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        setForegroundActivity(activity);
        activity.isChild();
    }

    public void onActivityStarted(Activity activity) {
        this.mActivityCount++;
    }

    public void onActivityResumed(Activity activity) {
        setForegroundActivity(activity);
        if (!activity.isChild()) {
            activity.getWindow().getDecorView().hashCode();
        }
    }

    public void onActivityPaused(Activity activity) {
        activity.isChild();
    }

    public void onActivityStopped(Activity activity) {
        this.mActivityCount--;
    }
}
