package com.slzhibo.library.analytics.util;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.slzhibo.library.analytics.ScreenAutoTracker;
import com.slzhibo.library.utils.ConstantUtils;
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

    public static JSONObject buildTitleAndScreenName(Activity activity) {
        JSONObject trackProperties;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("screenName", activity.getClass().getCanonicalName());
            String activityTitle = getActivityTitle(activity);
            if (!TextUtils.isEmpty(activityTitle)) {
                jSONObject.put(ConstantUtils.WEB_VIEW_TITLE, activityTitle);
            }
            if ((activity instanceof ScreenAutoTracker) && (trackProperties = ((ScreenAutoTracker) activity).getTrackProperties()) != null) {
                if (trackProperties.has("screenName")) {
                    jSONObject.put("screenName", trackProperties.optString("screenName"));
                }
                if (trackProperties.has(ConstantUtils.WEB_VIEW_TITLE)) {
                    jSONObject.put(ConstantUtils.WEB_VIEW_TITLE, trackProperties.optString(ConstantUtils.WEB_VIEW_TITLE));
                }
            }
            return jSONObject;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    private static String getActivityTitle(Activity activity) {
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
                    String toolbarTitle = SensorsDataUtils.getToolbarTitle(activity);
                    if (!TextUtils.isEmpty(toolbarTitle)) {
                        str = toolbarTitle;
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
