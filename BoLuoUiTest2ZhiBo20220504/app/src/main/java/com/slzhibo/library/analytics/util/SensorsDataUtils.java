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
import android.support.p004v7.widget.ActivityChooserModel;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

import com.shuyu.gsyvideoplayer.utils.NetInfoModule;

import org.json.JSONObject;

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

import p067e.slzhibo.library.analytics.ScreenAutoTracker;
import p067e.slzhibo.library.analytics.SensorsDataAutoTrackAppViewScreenUrl;
import p067e.slzhibo.library.analytics.SensorsDataSDKRemoteConfig;

/* loaded from: classes2.dex */
public final class SensorsDataUtils {

    /* renamed from: a */
    public static final Map<String, String> f4597a = new HashMap<String, String>() { // from class: com.slzhibo.library.analytics.util.SensorsDataUtils.1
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

    /* renamed from: b */
    public static final List<String> f4598b = new ArrayList<String>() { // from class: com.slzhibo.library.analytics.util.SensorsDataUtils.2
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

    /* renamed from: a */
    public static int m18435a(int i, int i2, int i3) {
        return (i == 0 || i == 2) ? i3 : i2;
    }

    /* renamed from: a */
    public static SensorsDataSDKRemoteConfig m18429a(String str) {
        SensorsDataSDKRemoteConfig rVar = new SensorsDataSDKRemoteConfig();
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                rVar.m4503a(jSONObject.optString("v"));
                if (!TextUtils.isEmpty(jSONObject.optString("configs"))) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString("configs"));
                    rVar.m4502a(jSONObject2.optBoolean("disableDebugMode", false));
                    rVar.m4499b(jSONObject2.optBoolean("disableSDK", false));
                    rVar.m4500b(jSONObject2.optInt("autoTrackMode", -1));
                } else {
                    rVar.m4502a(false);
                    rVar.m4499b(false);
                    rVar.m4500b(-1);
                }
            }
        } catch (Exception unused) {
        }
        return rVar;
    }

    /* renamed from: b */
    public static int m18424b(int i, int i2, int i3) {
        return (i == 0 || i == 2) ? i2 : i3;
    }

    /* renamed from: b */
    public static String m18425b() {
        String str = Build.MANUFACTURER;
        String trim = str == null ? NetInfoModule.CONNECTION_TYPE_UNKNOWN : str.trim();
        try {
            if (!TextUtils.isEmpty(trim)) {
                for (String str2 : f4598b) {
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
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m18421c(Context context) {
        TelephonyManager telephonyManager;
        String str;
        try {
            if (m18432a(context, "android.permission.READ_PHONE_STATE") && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                String simOperator = telephonyManager.getSimOperator();
                if (Build.VERSION.SDK_INT >= 28) {
                    CharSequence simCarrierIdName = telephonyManager.getSimCarrierIdName();
                    if (!TextUtils.isEmpty(simCarrierIdName)) {
                        str = simCarrierIdName.toString();
                        if (TextUtils.isEmpty(str)) {
                            str = telephonyManager.getSimState() == 5 ? telephonyManager.getSimOperatorName() : "未知";
                        }
                        if (!TextUtils.isEmpty(simOperator)) {
                            return m18431a(context, simOperator, str);
                        }
                    }
                }
                str = null;
                if (TextUtils.isEmpty(str)) {
                }
                if (!TextUtils.isEmpty(simOperator)) {
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: d */
    public static String m18420d(Context context) {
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

    /* renamed from: e */
    public static String m18419e(Context context) {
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
    /* renamed from: b */
    public static ArrayList<String> m18423b(Context context) {
        IOException e;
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
                        } catch (IOException e2) {
                            e = e2;
                            bufferedReader = bufferedReader2;
                            e.toString().contains("FileNotFoundException");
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
            } catch (IOException e3) {
                e = e3;
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static String m18428a(String str, Context context) {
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

    /* renamed from: b */
    public static boolean m18422b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String d = m18420d(context.getApplicationContext());
        return TextUtils.isEmpty(d) || str.equals(d);
    }

    /* renamed from: a */
    public static String m18431a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        if (f4597a.containsKey(str)) {
            return f4597a.get(str);
        }
        String a = m18428a("sa_mcc_mnc_mini.json", context);
        if (TextUtils.isEmpty(a)) {
            f4597a.put(str, str2);
            return str2;
        }
        String a2 = m18427a(new JSONObject(a), str);
        if (!TextUtils.isEmpty(a2)) {
            f4597a.put(str, a2);
            return a2;
        }
        return str2;
    }

    /* renamed from: a */
    public static String m18427a(JSONObject jSONObject, String str) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return jSONObject.optString(str);
    }

    @TargetApi(11)
    /* renamed from: a */
    public static String m18434a(Activity activity) {
        Object invoke;
        CharSequence charSequence;
        if (!"com.tencent.connect.common.AssistActivity".equals(activity.getClass().getCanonicalName())) {
            ActionBar actionBar = activity.getActionBar();
            if (actionBar == null) {
                Class<?> a = m18436a();
                if (!(a == null || !a.isInstance(activity) || (invoke = activity.getClass().getMethod("getSupportActionBar", new Class[0]).invoke(activity, new Object[0])) == null || (charSequence = (CharSequence) invoke.getClass().getMethod("getTitle", new Class[0]).invoke(invoke, new Object[0])) == null)) {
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

    /* renamed from: a */
    public static Class<?> m18436a() {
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

    /* renamed from: a */
    public static void m18426a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject.get(next);
                if (!(obj instanceof Date) || "$time".equals(next)) {
                    jSONObject2.put(next, obj);
                } else {
                    jSONObject2.put(next, DateFormatUtils.m4449a((Date) obj, Locale.CHINA));
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static boolean m18432a(Context context, String str) {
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
    /* renamed from: a */
    public static String m18433a(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m18430a(Object obj) {
        String str = null;
        if (obj == null) {
            return null;
        }
        try {
            if (obj instanceof ScreenAutoTracker) {
                str = ((ScreenAutoTracker) obj).m4555a();
            } else {
                SensorsDataAutoTrackAppViewScreenUrl mVar = (SensorsDataAutoTrackAppViewScreenUrl) obj.getClass().getAnnotation(SensorsDataAutoTrackAppViewScreenUrl.class);
                if (mVar != null) {
                    str = mVar.url();
                }
            }
        } catch (Exception unused) {
        }
        return str == null ? obj.getClass().getCanonicalName() : str;
    }
}
