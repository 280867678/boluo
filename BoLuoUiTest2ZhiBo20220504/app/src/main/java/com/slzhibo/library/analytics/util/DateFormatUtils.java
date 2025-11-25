package com.slzhibo.library.analytics.util;

import android.text.TextUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: e.t.a.d.x.a */
/* loaded from: classes2.dex */
public class DateFormatUtils {

    /* renamed from: a */
    public static Map<String, ThreadLocal<SimpleDateFormat>> f17599a = new HashMap();

    /* compiled from: DateFormatUtils.java */
    /* renamed from: e.t.a.d.x.a$a */
    /* loaded from: classes2.dex */
    public static class C4798a extends ThreadLocal<SimpleDateFormat> {

        /* renamed from: a */
        public final /* synthetic */ Locale f17600a;

        /* renamed from: b */
        public final /* synthetic */ String f17601b;

        public C4798a(Locale locale, String str) {
            this.f17600a = locale;
            this.f17601b = str;
        }

        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            SimpleDateFormat simpleDateFormat;
            try {
                if (this.f17600a == null) {
                    simpleDateFormat = new SimpleDateFormat(this.f17601b, Locale.getDefault());
                } else {
                    simpleDateFormat = new SimpleDateFormat(this.f17601b, this.f17600a);
                }
                return simpleDateFormat;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* renamed from: a */
    public static synchronized SimpleDateFormat m4451a(String str, Locale locale) {
        SimpleDateFormat simpleDateFormat;
        synchronized (DateFormatUtils.class) {
            ThreadLocal<SimpleDateFormat> threadLocal = f17599a.get(str);
            if (threadLocal == null) {
                threadLocal = new C4798a(locale, str);
                if (threadLocal.get() != null) {
                    f17599a.put(str, threadLocal);
                }
            }
            simpleDateFormat = threadLocal.get();
        }
        return simpleDateFormat;
    }

    /* renamed from: a */
    public static String m4452a(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "yyyy-MM-dd HH:mm:ss.SSS";
        }
        SimpleDateFormat a = m4451a(str, Locale.getDefault());
        if (a == null) {
            return "";
        }
        try {
            return a.format(Long.valueOf(j));
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m4449a(Date date, Locale locale) {
        return m4450a(date, "yyyy-MM-dd HH:mm:ss.SSS", locale);
    }

    /* renamed from: a */
    public static String m4450a(Date date, String str, Locale locale) {
        if (TextUtils.isEmpty(str)) {
            str = "yyyy-MM-dd HH:mm:ss.SSS";
        }
        SimpleDateFormat a = m4451a(str, locale);
        if (a == null) {
            return "";
        }
        try {
            return a.format(date);
        } catch (IllegalArgumentException unused) {
            return "";
        }
    }
}
