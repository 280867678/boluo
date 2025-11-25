package com.blmvl.blvl.util;

import android.content.Context;
import android.text.TextUtils;

public class VersionUtil {

    public static String f13202a;

    /* renamed from: a */
    public static String m9100a(Context context) {
        if (TextUtils.isEmpty(f13202a)) {
            try {
                f13202a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return f13202a;
    }
}
