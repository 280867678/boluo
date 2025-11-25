package com.slzhibo.library.utils;

//package p067e.slzhibo.library.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
//import android.support.annotation.StringRes;
//import android.support.p004v7.widget.ActivityChooserModel;
import android.view.View;

import androidx.annotation.StringRes;

import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.slzhibo.library.SLLiveSDK;
import java.util.List;

/* renamed from: e.t.a.i.e0 */
/* loaded from: classes2.dex */
public class SystemUtils {
    /* renamed from: a */
    public static String m1599a(@StringRes int i) {
        Application application = SLLiveSDK.getSingleton().getApplication();
        return application != null ? application.getResources().getString(i) : "";
    }

    /* renamed from: b */
    public static float m1595b(float f) {
        return f * Resources.getSystem().getDisplayMetrics().scaledDensity;
    }

    /* renamed from: b */
    public static int m1596b() {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: a */
    public static boolean m1597a(Context context) {
        ComponentName componentName;
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE)).getRunningTasks(1);
        return runningTasks != null && !runningTasks.isEmpty() && (componentName = runningTasks.get(0).topActivity) != null && !componentName.getPackageName().equals(context.getPackageName());
    }

    /* renamed from: a */
    public static float m1600a(float f) {
        return (f * Resources.getSystem().getDisplayMetrics().density) + 0.5f;
    }

    /* renamed from: a */
    public static int m1598a(int i, Activity activity) {
        @SuppressLint("ResourceType") View findViewById = activity.findViewById(16908290);
        if (findViewById == null) {
            return i;
        }
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(findViewById.getBottom() - rect.bottom);
        if (abs <= m1596b() + m1601a()) {
            return 0;
        }
        return abs;
    }

    /* renamed from: a */
    public static int m1601a() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }
}

