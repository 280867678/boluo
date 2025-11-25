package com.blmvl.blvl;

import android.util.Log;

public class DaoLog {
    /* renamed from: a */
    public static int m26344a(String str) {
        return Log.d("greenDAO", str);
    }

    /* renamed from: b */
    public static int m26346b(String str) {
        return Log.w("greenDAO", str);
    }

    /* renamed from: a */
    public static int m26345a(String str, Throwable th) {
        return Log.e("greenDAO", str, th);
    }
}
