package com.slzhibo.library.analytics.util;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import e.t.a.d.j;
import java.util.ArrayList;
import org.json.JSONObject;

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

    public static JSONObject a(Activity activity) {
        JSONObject b2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("screenName", activity.getClass().getCanonicalName());
            String b3 = b(activity);
            if (!TextUtils.isEmpty(b3)) {
                jSONObject.put("title", b3);
            }
            if ((activity instanceof j) && (b2 = ((j) activity).b()) != null) {
                if (b2.has("screenName")) {
                    jSONObject.put("screenName", b2.optString("screenName"));
                }
                if (b2.has("title")) {
                    jSONObject.put("title", b2.optString("title"));
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static String b(Activity activity) {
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
                    String a2 = SensorsDataUtils.a(activity);
                    if (!TextUtils.isEmpty(a2)) {
                        str = a2;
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
