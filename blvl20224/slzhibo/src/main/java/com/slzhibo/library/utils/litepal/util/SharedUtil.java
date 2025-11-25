package com.slzhibo.library.utils.litepal.util;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.slzhibo.library.utils.litepal.LitePalApplication;
import com.slzhibo.library.utils.litepal.util.Const;

/* loaded from: classes2.dex */
public class SharedUtil {
    public static final String LITEPAL_PREPS = "local_litepal_prefs";
    public static final String VERSION = "litepal_version";

    public static int getLastVersion(String str) {
        SharedPreferences sharedPreferences = LitePalApplication.getContext().getSharedPreferences(LITEPAL_PREPS, 0);
        if (TextUtils.isEmpty(str)) {
            return sharedPreferences.getInt(VERSION, 0);
        }
        if (str.endsWith(Const.Config.DB_NAME_SUFFIX)) {
            str = str.replace(Const.Config.DB_NAME_SUFFIX, "");
        }
        return sharedPreferences.getInt("litepal_version_" + str, 0);
    }

    public static void removeVersion(String str) {
        SharedPreferences.Editor edit = LitePalApplication.getContext().getSharedPreferences(LITEPAL_PREPS, 0).edit();
        if (TextUtils.isEmpty(str)) {
            edit.remove(VERSION);
        } else {
            if (str.endsWith(Const.Config.DB_NAME_SUFFIX)) {
                str = str.replace(Const.Config.DB_NAME_SUFFIX, "");
            }
            edit.remove("litepal_version_" + str);
        }
        edit.apply();
    }

    public static void updateVersion(String str, int i2) {
        SharedPreferences.Editor edit = LitePalApplication.getContext().getSharedPreferences(LITEPAL_PREPS, 0).edit();
        if (TextUtils.isEmpty(str)) {
            edit.putInt(VERSION, i2);
        } else {
            if (str.endsWith(Const.Config.DB_NAME_SUFFIX)) {
                str = str.replace(Const.Config.DB_NAME_SUFFIX, "");
            }
            edit.putInt("litepal_version_" + str, i2);
        }
        edit.apply();
    }
}
