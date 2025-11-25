package com.slzhibo.library.ui.view.widget.pop.util.log;

import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PopupLog {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicBoolean f5508a = new AtomicBoolean(false);

    /* loaded from: classes2.dex */
    public enum LogMethod {
        i,
        d,
        w,
        e,
        v
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5512a = new int[LogMethod.values().length];

        static {
            try {
                f5512a[LogMethod.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5512a[LogMethod.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5512a[LogMethod.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5512a[LogMethod.v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5512a[LogMethod.w.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static void a(LogMethod logMethod, String str, Object... objArr) {
        if (b()) {
            try {
                String b2 = b(objArr);
                if (b2.length() <= 4000) {
                    a(logMethod, str, b2);
                    return;
                }
                while (b2.length() > 4000) {
                    b2 = b2.replace(b2.substring(0, 4000), "");
                    a(logMethod, str, b2);
                }
                a(logMethod, str, b2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static String b(Object... objArr) {
        return b(e.t.a.h.f.k.y.c.e.a.a(objArr));
    }

    public static void c(String str, Object... objArr) {
        a(LogMethod.i, str, objArr);
    }

    public static String b(String str) {
        String str2;
        int i2;
        StackTraceElement a2 = a();
        String str3 = "unknown";
        if (a2 != null) {
            str3 = a2.getFileName();
            str2 = a2.getMethodName();
            i2 = a2.getLineNumber();
        } else {
            i2 = -1;
            str2 = str3;
        }
        StringBuilder sb = new StringBuilder();
        String a3 = a(str);
        sb.append("  (");
        sb.append(str3);
        sb.append(":");
        sb.append(i2);
        sb.append(") #");
        sb.append(str2);
        sb.append("：");
        sb.append('\n');
        sb.append(a3);
        return sb.toString();
    }

    public static void a(LogMethod logMethod, String str, String str2) {
        if (b()) {
            int i2 = a.f5512a[logMethod.ordinal()];
            if (i2 == 1) {
                Log.d(str, str2);
            } else if (i2 == 2) {
                Log.e(str, str2);
            } else if (i2 == 3) {
                Log.i(str, str2);
            } else if (i2 == 4) {
                Log.v(str, str2);
            } else if (i2 != 5) {
                Log.i(str, str2);
            } else {
                Log.w(str, str2);
            }
        }
    }

    public static StackTraceElement a() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int a2 = a(stackTrace, PopupLog.class);
        if (a2 == -1 && (a2 = a(stackTrace, Logger.class)) == -1 && (a2 = a(stackTrace, Log.class)) == -1) {
            return null;
        }
        return stackTrace[a2];
    }

    public static boolean b() {
        return f5508a.get();
    }

    public static void b(String str, Object... objArr) {
        a(LogMethod.e, str, objArr);
    }

    public static int a(StackTraceElement[] stackTraceElementArr, Class cls) {
        int i2 = -1;
        for (int i3 = 0; i3 < stackTraceElementArr.length; i3++) {
            if (TextUtils.equals(stackTraceElementArr[i3].getClassName(), cls.getName())) {
                i2 = i3;
            } else if (i2 > -1) {
                break;
            }
        }
        if (i2 == -1) {
            return i2;
        }
        int i4 = i2 + 1;
        return i4 >= stackTraceElementArr.length ? stackTraceElementArr.length - 1 : i4;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "json为空";
        }
        try {
            if (str.startsWith("{")) {
                str = "\n================JSON================\n" + new JSONObject(str).toString(2) + "\n================JSON================\n";
            } else if (str.startsWith("[")) {
                str = "\n================JSONARRAY================\n" + new JSONArray(str).toString(4) + "\n================JSONARRAY================\n";
            }
        } catch (JSONException unused) {
        }
        return str;
    }

    public static void a(Object obj) {
        c("BasePopup", obj);
    }

    public static void a(String str, Object... objArr) {
        a(LogMethod.d, str, objArr);
    }

    public static void a(Object... objArr) {
        b("BasePopup", objArr);
    }
}
