package com.slzhibo.library.utils;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.blankj.utilcode.util.DeviceUtils;
import com.blankj.utilcode.util.SPUtils;
import com.eclipsesource.v8.Platform;
import com.slzhibo.library.analytics.util.DateFormatUtils;
import com.slzhibo.library.analytics.util.SensorsDataUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class SASystemUtils {
    public static String getLibVersion() {
        return "3.6.0";
    }

    public static String getAppVersionName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Map<String, Object> getDeviceInfo(Context context) {
        int i;
        int i2;
        HashMap hashMap = new HashMap();
        hashMap.put("platformType", Platform.ANDROID);
        hashMap.put("os", Platform.ANDROID);
        String str = Build.VERSION.RELEASE;
        if (str == null) {
            str = "UNKNOWN";
        }
        hashMap.put("osVersion", str);
        hashMap.put("mf", SensorsDataUtils.getManufacturer());
        if (TextUtils.isEmpty(Build.MODEL)) {
            hashMap.put("model", "UNKNOWN");
        } else {
            hashMap.put("model", Build.MODEL.trim());
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            int rotation = defaultDisplay.getRotation();
            Point point = new Point();
            if (Build.VERSION.SDK_INT >= 17) {
                defaultDisplay.getRealSize(point);
                i2 = point.x;
                i = point.y;
            } else if (Build.VERSION.SDK_INT >= 13) {
                defaultDisplay.getSize(point);
                i2 = point.x;
                i = point.y;
            } else {
                int width = defaultDisplay.getWidth();
                i = defaultDisplay.getHeight();
                i2 = width;
            }
            hashMap.put("screenWidth", Integer.valueOf(SensorsDataUtils.getNaturalWidth(rotation, i2, i)));
            hashMap.put("screenHeight", Integer.valueOf(SensorsDataUtils.getNaturalHeight(rotation, i2, i)));
        } catch (Exception unused) {
            if (context.getResources() != null) {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                hashMap.put("screenWidth", Integer.valueOf(displayMetrics.widthPixels));
                hashMap.put("screenHeight", Integer.valueOf(displayMetrics.heightPixels));
            }
        }
        String carrier = SensorsDataUtils.getCarrier(context);
        if (!TextUtils.isEmpty(carrier)) {
            hashMap.put("carrier", carrier);
        }
        hashMap.put("did", DeviceUtils.getAndroidID());
        return hashMap;
    }

    public static int isFirstDay() {
        long j = SPUtils.getInstance().getLong("isFirstDay");
        if (j < 0) {
            SPUtils.getInstance().put("isFirstDay", System.currentTimeMillis());
            return 1;
        } else if (TextUtils.equals(DateFormatUtils.formatTime(j, "yyyy-MM-dd"), DateFormatUtils.formatTime(System.currentTimeMillis(), "yyyy-MM-dd"))) {
            return 0;
        } else {
            SPUtils.getInstance().put("isFirstDay", System.currentTimeMillis());
            return 1;
        }
    }
}
