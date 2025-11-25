package com.slzhibo.library.analytics.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.slzhibo.library.analytics.data.persistent.PersistentAppEndData;
import com.slzhibo.library.analytics.data.persistent.PersistentAppPaused;
import com.slzhibo.library.analytics.data.persistent.PersistentAppStartTime;
import com.slzhibo.library.analytics.data.persistent.PersistentIdentity;
import com.slzhibo.library.analytics.data.persistent.PersistentRemoteSDKConfig;
import com.slzhibo.library.analytics.data.persistent.PersistentSessionIntervalTime;
import com.slzhibo.library.analytics.data.persistent.PersistentSuperProperties;
import java.util.concurrent.Future;

/* loaded from: classes2.dex */
public class PersistentLoader {
    private static volatile PersistentLoader instance;
    private static Future<SharedPreferences> storedPreferences;

    private PersistentLoader(Context context) {
        context.getApplicationContext();
        storedPreferences = new SharedPreferencesLoader().loadPreferences(context, "com.slzhibo.live.analytics.SensorsDataAPI");
    }

    public static PersistentLoader initLoader(Context context) {
        if (instance == null) {
            instance = new PersistentLoader(context);
        }
        return instance;
    }

    public static PersistentIdentity loadPersistent(String str) {
        if (instance == null) {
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
                return new PersistentAppEndData(storedPreferences);
            }
            if (c == 1) {
                return new PersistentAppPaused(storedPreferences);
            }
            if (c == 2) {
                return new PersistentSessionIntervalTime(storedPreferences);
            }
            if (c == 3) {
                return new PersistentAppStartTime(storedPreferences);
            }
            if (c == 4) {
                return new PersistentRemoteSDKConfig(storedPreferences);
            }
            if (c != 5) {
                return null;
            }
            return new PersistentSuperProperties(storedPreferences);
        }
    }
}
