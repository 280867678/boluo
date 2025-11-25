package com.slzhibo.library.analytics.util;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;

import org.json.JSONObject;

import java.util.ArrayList;

import com.slzhibo.library.analytics.ScreenAutoTracker;

/* loaded from: classes2.dex */
public class AopUtil {
    static {
        new ArrayList<String>() { // from class: com.slzhibo.library.analytics.util.AopUtil.1
            {
                add("android##widget");
                add("android##support##v7##widget");
                add("android##support##design##widget");
                add("android##support##text##emoji##widget");
                add("androidx##appcompat##widget");
                add("androidx##emoji##widget");
                add("androidx##cardview##widget");
                add("com##google##android##material");
            }
        };
    }

    /* renamed from: a */
    public static JSONObject m18438a(Activity activity) {
        JSONObject b;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("screenName", activity.getClass().getCanonicalName());
            String b2 = m18437b(activity);
            if (!TextUtils.isEmpty(b2)) {
                jSONObject.put("title", b2);
            }
            if ((activity instanceof ScreenAutoTracker) && (b = ((ScreenAutoTracker) activity).m4554b()) != null) {
                if (b.has("screenName")) {
                    jSONObject.put("screenName", b.optString("screenName"));
                }
                if (b.has("title")) {
                    jSONObject.put("title", b.optString("title"));
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    /* renamed from: b */
    public static String m18437b(Activity activity) {
        String str;
        PackageManager packageManager;
        if (activity != null) {
            try {
                if (!TextUtils.isEmpty(activity.getTitle())) {
                    str = activity.getTitle().toString();
                } else {
                    str = null;
                }
                if (Build.VERSION.SDK_INT >= 11) {
                    String a = SensorsDataUtils.m18434a(activity);
                    if (!TextUtils.isEmpty(a)) {
                        str = a;
                    }
                }
                if (!TextUtils.isEmpty(str) || (packageManager = activity.getPackageManager()) == null) {
                    return str;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(activity.getComponentName(), 0);
                return !TextUtils.isEmpty(activityInfo.loadLabel(packageManager)) ? activityInfo.loadLabel(packageManager).toString() : str;
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
