package com.example.boluouitest2zhibo.Fragment.xinlei.utils;

//package com.jess.arms.integration;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Message;
import android.os.Process;
import androidx.annotation.Nullable;
import com.google.android.material.snackbar.Snackbar;
import com.jess.arms.base.Platform;
import com.jess.arms.utils.ArmsUtils;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import timber.log.Timber;

/* loaded from: classes7.dex */
public final class AppManager {
    public static final String IS_NOT_ADD_ACTIVITY_LIST = "is_not_add_activity_list";
    private static volatile AppManager sAppManager;
    protected final String TAG = AppManager.class.getSimpleName();
    private List<Activity> mActivityList;
    private Application mApplication;
    private Activity mCurrentActivity;
    private AppManager.HandleListener mHandleListener;

    @Deprecated
    /* loaded from: classes7.dex */
    public interface HandleListener {
        void handleMessage(AppManager appManager, Message message);
    }

    private AppManager() {
    }

    public static AppManager getAppManager() {
        if (sAppManager == null) {
            synchronized (AppManager.class) {
                if (sAppManager == null) {
                    sAppManager = new AppManager();
                }
            }
        }
        return sAppManager;
    }

    public AppManager init(Application application) {
        this.mApplication = application;
        return sAppManager;
    }

    public Application getApp() {
        return this.mApplication;
    }

    @Deprecated
    public void onReceive(Message message) {
        AppManager.HandleListener handleListener = this.mHandleListener;
        if (handleListener != null) {
            handleListener.handleMessage(this, message);
        }
    }

    @Deprecated
    public AppManager.HandleListener getHandleListener() {
        return this.mHandleListener;
    }

    @Deprecated
    public void setHandleListener(AppManager.HandleListener handleListener) {
        this.mHandleListener = handleListener;
    }

    @Deprecated
    public static void post(Message message) {
        getAppManager().onReceive(message);
    }

    @SuppressLint("TimberArgCount")
    public void showSnackbar(final String str, final boolean z) {
        if (getCurrentActivity() == null && getTopActivity() == null) {
            Timber.tag(this.TAG).w("mCurrentActivity == null when showSnackbar(String,boolean)", new Object[0]);
        } else {
            Completable.fromAction(new Action() { // from class: AppManager.1
                @Override // io.reactivex.functions.Action
                public void run() throws Exception {
                    if (Platform.DEPENDENCY_SUPPORT_DESIGN) {
                        Snackbar.make((AppManager.this.getCurrentActivity() == null ? AppManager.this.getTopActivity() : AppManager.this.getCurrentActivity()).getWindow().getDecorView().findViewById(16908290), str, z ? 0 : -1).show();
                    } else {
                        ArmsUtils.makeText(AppManager.this.mApplication, str);
                    }
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).subscribe();
        }
    }

    @SuppressLint("TimberArgCount")
    public void startActivity(Intent intent) {
        if (getTopActivity() == null) {
            Timber.tag(this.TAG).w("mCurrentActivity == null when startActivity(Intent)", new Object[0]);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            this.mApplication.startActivity(intent);
            return;
        }
        getTopActivity().startActivity(intent);
    }

    public void startActivity(Class cls) {
        startActivity(new Intent(this.mApplication, cls));
    }

    public void release() {
        this.mActivityList.clear();
        this.mHandleListener = null;
        this.mActivityList = null;
        this.mCurrentActivity = null;
        this.mApplication = null;
    }

    public void setCurrentActivity(Activity activity) {
        this.mCurrentActivity = activity;
    }

    @Nullable
    public Activity getCurrentActivity() {
        return this.mCurrentActivity;
    }

    @SuppressLint("TimberArgCount")
    @Nullable
    public Activity getTopActivity() {
        List<Activity> list = this.mActivityList;
        if (list == null) {
            Timber.tag(this.TAG).w("mActivityList == null when getTopActivity()", new Object[0]);
            return null;
        } else if (list.size() <= 0) {
            return null;
        } else {
            List<Activity> list2 = this.mActivityList;
            return list2.get(list2.size() - 1);
        }
    }

    public List<Activity> getActivityList() {
        if (this.mActivityList == null) {
            this.mActivityList = new LinkedList();
        }
        return this.mActivityList;
    }

    public void addActivity(Activity activity) {
        synchronized (AppManager.class) {
            List<Activity> activityList = getActivityList();
            if (!activityList.contains(activity)) {
                activityList.add(activity);
            }
        }
    }

    @SuppressLint("TimberArgCount")
    public void removeActivity(Activity activity) {
        if (this.mActivityList == null) {
            Timber.tag(this.TAG).w("mActivityList == null when removeActivity(Activity)", new Object[0]);
            return;
        }
        synchronized (AppManager.class) {
            if (this.mActivityList.contains(activity)) {
                this.mActivityList.remove(activity);
            }
        }
    }

    @SuppressLint("TimberArgCount")
    public Activity removeActivity(int i) {
        if (this.mActivityList == null) {
            Timber.tag(this.TAG).w("mActivityList == null when removeActivity(int)", new Object[0]);
            return null;
        }
        synchronized (AppManager.class) {
            if (i > 0) {
                if (i < this.mActivityList.size()) {
                    return this.mActivityList.remove(i);
                }
            }
            return null;
        }
    }

    @SuppressLint("TimberArgCount")
    public void killActivity(Class<?> cls) {
        if (this.mActivityList == null) {
            Timber.tag(this.TAG).w("mActivityList == null when killActivity(Class)", new Object[0]);
            return;
        }
        synchronized (AppManager.class) {
            Iterator<Activity> it2 = getActivityList().iterator();
            while (it2.hasNext()) {
                Activity next = it2.next();
                if (next.getClass().equals(cls)) {
                    it2.remove();
                    next.finish();
                }
            }
        }
    }

    @SuppressLint("TimberArgCount")
    public boolean activityInstanceIsLive(Activity activity) {
        List<Activity> list = this.mActivityList;
        if (list != null) {
            return list.contains(activity);
        }
        Timber.tag(this.TAG).w("mActivityList == null when activityInstanceIsLive(Activity)", new Object[0]);
        return false;
    }

    @SuppressLint("TimberArgCount")
    public boolean activityClassIsLive(Class<?> cls) {
        List<Activity> list = this.mActivityList;
        if (list == null) {
            Timber.tag(this.TAG).w("mActivityList == null when activityClassIsLive(Class)", new Object[0]);
            return false;
        }
        for (Activity activity : list) {
            if (activity.getClass().equals(cls)) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint("TimberArgCount")
    public Activity findActivity(Class<?> cls) {
        List<Activity> list = this.mActivityList;
        if (list == null) {
            Timber.tag(this.TAG).w("mActivityList == null when findActivity(Class)", new Object[0]);
            return null;
        }
        for (Activity activity : list) {
            if (activity.getClass().equals(cls)) {
                return activity;
            }
        }
        return null;
    }

    public void killAll() {
        synchronized (AppManager.class) {
            Iterator<Activity> it2 = getActivityList().iterator();
            while (it2.hasNext()) {
                it2.remove();
                it2.next().finish();
            }
        }
    }

    public void killAll(Class<?>... clsArr) {
        List asList = Arrays.asList(clsArr);
        synchronized (AppManager.class) {
            Iterator<Activity> it2 = getActivityList().iterator();
            while (it2.hasNext()) {
                Activity next = it2.next();
                if (!asList.contains(next.getClass())) {
                    it2.remove();
                    next.finish();
                }
            }
        }
    }

    public void killAll(String... strArr) {
        List asList = Arrays.asList(strArr);
        synchronized (AppManager.class) {
            Iterator<Activity> it2 = getActivityList().iterator();
            while (it2.hasNext()) {
                Activity next = it2.next();
                if (!asList.contains(next.getClass().getName())) {
                    it2.remove();
                    next.finish();
                }
            }
        }
    }

    public void appExit() {
        try {
            killAll();
            Process.killProcess(Process.myPid());
            System.exit(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

