package com.slzhibo.library.analytics.util;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActionBar;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.support.v7.widget.ActivityChooserModel;
import android.text.TextUtils;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import e.t.a.d.j;
import e.t.a.d.m;
import e.t.a.d.r;
import e.t.a.d.x.a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class SensorsDataUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, String> f3097a = new HashMap<String, String>() { // from class: com.slzhibo.library.analytics.util.SensorsDataUtils.1
        {
            put("46000", "中国移动");
            put("46002", "中国移动");
            put("46007", "中国移动");
            put("46008", "中国移动");
            put("46001", "中国联通");
            put("46006", "中国联通");
            put("46009", "中国联通");
            put("46003", "中国电信");
            put("46005", "中国电信");
            put("46011", "中国电信");
            put("46004", "中国卫通");
            put("46020", "中国铁通");
        }
    };

    /* renamed from: b  reason: collision with root package name */
    public static final List<String> f3098b = new ArrayList<String>() { // from class: com.slzhibo.library.analytics.util.SensorsDataUtils.2
        {
            add("HUAWEI");
            add("OPPO");
            add("vivo");
        }
    };

    static {
        new HashSet();
        new ArrayList<String>() { // from class: com.slzhibo.library.analytics.util.SensorsDataUtils.3
            {
                add("9774d56d682e549c");
                add("0123456789abcdef");
            }
        };
    }

    public static int a(int i2, int i3, int i4) {
        return (i2 == 0 || i2 == 2) ? i4 : i3;
    }

    public static r a(String str) {
        r rVar = new r();
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                rVar.a(jSONObject.optString("v"));
                if (!TextUtils.isEmpty(jSONObject.optString("configs"))) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString("configs"));
                    rVar.a(jSONObject2.optBoolean("disableDebugMode", false));
                    rVar.b(jSONObject2.optBoolean("disableSDK", false));
                    rVar.b(jSONObject2.optInt("autoTrackMode", -1));
                } else {
                    rVar.a(false);
                    rVar.b(false);
                    rVar.b(-1);
                }
            }
        } catch (Exception unused) {
        }
        return rVar;
    }

    public static int b(int i2, int i3, int i4) {
        return (i2 == 0 || i2 == 2) ? i3 : i4;
    }

    public static String b() {
        String str = Build.MANUFACTURER;
        String trim = str == null ? NetInfoModule.CONNECTION_TYPE_UNKNOWN : str.trim();
        try {
            if (!TextUtils.isEmpty(trim)) {
                for (String str2 : f3098b) {
                    if (str2.equalsIgnoreCase(trim)) {
                        return str2;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return trim;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033 A[Catch: Exception -> 0x004c, TryCatch #0 {Exception -> 0x004c, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x0013, B:9:0x001d, B:11:0x0027, B:13:0x002d, B:15:0x0033, B:17:0x003a, B:19:0x0041, B:21:0x0047), top: B:25:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047 A[Catch: Exception -> 0x004c, TRY_LEAVE, TryCatch #0 {Exception -> 0x004c, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x0013, B:9:0x001d, B:11:0x0027, B:13:0x002d, B:15:0x0033, B:17:0x003a, B:19:0x0041, B:21:0x0047), top: B:25:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static String c(Context r5) {
        /*
            r0 = 0
            java.lang.String r1 = "android.permission.READ_PHONE_STATE"
            boolean r1 = a(r5, r1)     // Catch: Exception -> 0x004c
            if (r1 == 0) goto L_0x004c
            java.lang.String r1 = "phone"
            java.lang.Object r1 = r5.getSystemService(r1)     // Catch: Exception -> 0x004c
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch: Exception -> 0x004c
            if (r1 == 0) goto L_0x004c
            java.lang.String r2 = r1.getSimOperator()     // Catch: Exception -> 0x004c
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: Exception -> 0x004c
            r4 = 28
            if (r3 < r4) goto L_0x002c
            java.lang.CharSequence r3 = r1.getSimCarrierIdName()     // Catch: Exception -> 0x004c
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: Exception -> 0x004c
            if (r4 != 0) goto L_0x002c
            java.lang.String r3 = r3.toString()     // Catch: Exception -> 0x004c
            goto L_0x002d
        L_0x002c:
            r3 = r0
        L_0x002d:
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: Exception -> 0x004c
            if (r4 == 0) goto L_0x0041
            int r3 = r1.getSimState()     // Catch: Exception -> 0x004c
            r4 = 5
            if (r3 != r4) goto L_0x003f
            java.lang.String r3 = r1.getSimOperatorName()     // Catch: Exception -> 0x004c
            goto L_0x0041
        L_0x003f:
            java.lang.String r3 = "未知"
        L_0x0041:
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch: Exception -> 0x004c
            if (r1 != 0) goto L_0x004c
            java.lang.String r5 = a(r5, r2, r3)     // Catch: Exception -> 0x004c
            return r5
        L_0x004c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.util.SensorsDataUtils.c(android.content.Context):java.lang.String");
    }

    public static String d(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            int myPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
            if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null)) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo != null && runningAppProcessInfo.pid == myPid) {
                        return runningAppProcessInfo.processName;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String e(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getApplicationContext().getApplicationInfo().processName;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static ArrayList<String> b(Context context) {
        IOException e2;
        ArrayList<String> arrayList = new ArrayList<>();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(context.getAssets().open("sa_autotrack_fragment.config")));
                    while (true) {
                        try {
                            String readLine = bufferedReader2.readLine();
                            if (readLine == null) {
                                break;
                            }
                            bufferedReader = TextUtils.isEmpty(readLine);
                            if (bufferedReader == 0 && (bufferedReader = readLine.startsWith("#")) == 0) {
                                arrayList.add(readLine);
                            }
                        } catch (IOException e3) {
                            e2 = e3;
                            bufferedReader = bufferedReader2;
                            e2.toString().contains("FileNotFoundException");
                            if (bufferedReader != null) {
                                bufferedReader.close();
                                bufferedReader = bufferedReader;
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused) {
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                    bufferedReader = bufferedReader;
                } catch (IOException unused2) {
                }
            } catch (IOException e4) {
                e2 = e4;
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String a(String str, Context context) {
        Throwable th;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    } catch (IOException unused) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return sb.toString();
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
            } catch (IOException unused3) {
            }
        } catch (IOException unused4) {
        } catch (Throwable th3) {
            th = th3;
        }
        return sb.toString();
    }

    public static boolean b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String d2 = d(context.getApplicationContext());
        return TextUtils.isEmpty(d2) || str.equals(d2);
    }

    public static String a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        if (f3097a.containsKey(str)) {
            return f3097a.get(str);
        }
        String a2 = a("sa_mcc_mnc_mini.json", context);
        if (TextUtils.isEmpty(a2)) {
            f3097a.put(str, str2);
            return str2;
        }
        String a3 = a(new JSONObject(a2), str);
        if (!TextUtils.isEmpty(a3)) {
            f3097a.put(str, a3);
            return a3;
        }
        return str2;
    }

    public static String a(JSONObject jSONObject, String str) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return jSONObject.optString(str);
    }

    @TargetApi(11)
    public static String a(Activity activity) {
        Object invoke;
        CharSequence charSequence;
        if (!"com.tencent.connect.common.AssistActivity".equals(activity.getClass().getCanonicalName())) {
            ActionBar actionBar = activity.getActionBar();
            if (actionBar == null) {
                Class<?> a2 = a();
                if (!(a2 == null || !a2.isInstance(activity) || (invoke = activity.getClass().getMethod("getSupportActionBar", new Class[0]).invoke(activity, new Object[0])) == null || (charSequence = (CharSequence) invoke.getClass().getMethod("getTitle", new Class[0]).invoke(invoke, new Object[0])) == null)) {
                    return charSequence.toString();
                }
            } else if (!TextUtils.isEmpty(actionBar.getTitle())) {
                return actionBar.getTitle().toString();
            }
            return null;
        } else if (!TextUtils.isEmpty(activity.getTitle())) {
            return activity.getTitle().toString();
        } else {
            return null;
        }
    }

    public static Class<?> a() {
        Class<?> cls;
        try {
            cls = Class.forName("android.support.v7.app.AppCompatActivity");
        } catch (Exception unused) {
            cls = null;
        }
        if (cls != null) {
            return cls;
        }
        try {
            return Class.forName("androidx.appcompat.app.AppCompatActivity");
        } catch (Exception unused2) {
            return cls;
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject.get(next);
                if (!(obj instanceof Date) || "$time".equals(next)) {
                    jSONObject2.put(next, obj);
                } else {
                    jSONObject2.put(next, a.a((Date) obj, Locale.CHINA));
                }
            }
        } catch (Exception unused) {
        }
    }

    public static boolean a(Context context, String str) {
        Class<?> cls;
        try {
            cls = Class.forName("android.support.v4.content.ContextCompat");
        } catch (Exception unused) {
            cls = null;
        }
        if (cls == null) {
            try {
                cls = Class.forName("androidx.core.content.ContextCompat");
            } catch (Exception unused2) {
            }
        }
        if (cls == null) {
            return true;
        }
        return ((Integer) cls.getMethod("checkSelfPermission", Context.class, String.class).invoke(null, context, str)).intValue() == 0;
    }

    @SuppressLint({"HardwareIds"})
    public static String a(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
            return "";
        }
    }

    public static String a(Object obj) {
        String str = null;
        if (obj == null) {
            return null;
        }
        try {
            if (obj instanceof j) {
                str = ((j) obj).a();
            } else {
                m mVar = (m) obj.getClass().getAnnotation(m.class);
                if (mVar != null) {
                    str = mVar.url();
                }
            }
        } catch (Exception unused) {
        }
        return str == null ? obj.getClass().getCanonicalName() : str;
    }
}
