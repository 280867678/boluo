package com.slzhibo.library.analytics.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

import java.util.concurrent.Future;

import p067e.slzhibo.library.analytics.data.persistent.PersistentAppEndData;
import p067e.slzhibo.library.analytics.data.persistent.PersistentAppPaused;
import p067e.slzhibo.library.analytics.data.persistent.PersistentAppStartTime;
import p067e.slzhibo.library.analytics.data.persistent.PersistentIdentity;
import p067e.slzhibo.library.analytics.data.persistent.PersistentRemoteSDKConfig;
import p067e.slzhibo.library.analytics.data.persistent.PersistentSessionIntervalTime;
import p067e.slzhibo.library.analytics.data.persistent.PersistentSuperProperties;

/* renamed from: e.t.a.d.v.d */
/* loaded from: classes2.dex */
public class PersistentLoader {

    /* renamed from: a */
    public static volatile PersistentLoader f17587a;

    /* renamed from: b */
    public static Future<SharedPreferences> f17588b;

    public PersistentLoader(Context context) {
        context.getApplicationContext();
        f17588b = new SharedPreferencesLoader().m4463a(context, "com.slzhibo.live.analytics.SensorsDataAPI");
    }

    /* renamed from: a */
    public static PersistentLoader m4465a(Context context) {
        if (f17587a == null) {
            f17587a = new PersistentLoader(context);
        }
        return f17587a;
    }

    /* renamed from: a */
    public static PersistentIdentity m4464a(String str) {
        if (f17587a == null) {
            throw new RuntimeException("you should call 'PersistentLoader.initLoader(Context)' first");
        } else if (TextUtils.isEmpty(str)) {
            return null;
        } else {
            char c = 65535;
            switch (str.hashCode()) {
                case -1173524450:
                    if (str.equals("session_interval_time")) {
                        c = 2;
                        break;
                    }
                    break;
                case -951089033:
                    if (str.equals("super_properties")) {
                        c = 5;
                        break;
                    }
                    break;
                case 791585128:
                    if (str.equals("app_start_time")) {
                        c = 3;
                        break;
                    }
                    break;
                case 947194773:
                    if (str.equals("sensorsdata_sdk_configuration")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1521941740:
                    if (str.equals("app_end_data")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1522425871:
                    if (str.equals("app_end_time")) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                return new PersistentAppEndData(f17588b);
            }
            if (c == 1) {
                return new PersistentAppPaused(f17588b);
            }
            if (c == 2) {
                return new PersistentSessionIntervalTime(f17588b);
            }
            if (c == 3) {
                return new PersistentAppStartTime(f17588b);
            }
            if (c == 4) {
                return new PersistentRemoteSDKConfig(f17588b);
            }
            if (c != 5) {
                return null;
            }
            return new PersistentSuperProperties(f17588b);
        }
    }
}
