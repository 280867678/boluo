package com.slzhibo.library.utils;

import android.util.Log;

/* loaded from: classes3.dex */
public class LogManager {
    static boolean isDebug;

    public static void s(String str) {
        if (isDebug) {
            Log.i("debug_s", str);
        }
    }

    public static void t(String str) {
        if (isDebug) {
            Log.i("debug_t", str);
        }
    }
}
