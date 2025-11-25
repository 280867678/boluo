package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

public final class BasePopupSDK {
    private static volatile Application mApplicationContext;
    private WeakReference<Activity> mTopActivity;

    /* access modifiers changed from: private */
    public static class SingletonHolder {
        private static final BasePopupSDK INSTANCE = new BasePopupSDK();
    }

    private BasePopupSDK() {
    }

    public synchronized void init(Context context) {
        if (mApplicationContext == null) {
            mApplicationContext = (Application) context.getApplicationContext();
            regLifeCallback();
        }
    }

    public Activity getTopActivity() {
        WeakReference<Activity> weakReference = this.mTopActivity;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    private void regLifeCallback() {
        mApplicationContext.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
            /* class com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupSDK.AnonymousClass1 */

            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            public void onActivityDestroyed(Activity activity) {
            }

            public void onActivityPaused(Activity activity) {
            }

            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            public void onActivityStarted(Activity activity) {
            }

            public void onActivityStopped(Activity activity) {
            }

            public void onActivityResumed(Activity activity) {
                if (BasePopupSDK.this.mTopActivity != null) {
                    BasePopupSDK.this.mTopActivity.clear();
                }
                BasePopupSDK.this.mTopActivity = new WeakReference(activity);
            }
        });
    }

    public static BasePopupSDK getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public static Application getApplication() {
        return mApplicationContext;
    }
}
