package com.slzhibo.library.analytics;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.slzhibo.library.analytics.data.DbAdapter;
import com.slzhibo.library.analytics.data.PersistentLoader;
import com.slzhibo.library.analytics.data.persistent.PersistentRemoteSDKConfig;
import com.slzhibo.library.analytics.data.persistent.PersistentSuperProperties;
import com.slzhibo.library.analytics.exceptions.InvalidDataException;
import com.slzhibo.library.analytics.internal.FragmentAPI;
import com.slzhibo.library.analytics.internal.IFragmentAPI;
import com.slzhibo.library.analytics.util.SensorsDataUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SensorsDataAPI implements ISensorsDataAPI {
    private static SAConfigOptions mSAConfigOptions;
    private static SensorsDataSDKRemoteConfig mSDKRemoteConfig;
    private SensorsDataActivityLifecycleCallbacks lifecycleCallbacks;
    private boolean mAutoTrack;
    private List<Integer> mAutoTrackIgnoredActivities;
    private boolean mClearReferrerWhenAppEnd;
    private final Context mContext;
    private CustomProperties mCustomProperties;
    private SensorsDataDynamicSuperProperties mDynamicSuperProperties;
    private boolean mEnableNetworkRequest;
    private IFragmentAPI mFragmentAPI;
    private JSONObject mLastScreenTrackProperties;
    private String mLastScreenUrl;
    private String mMainProcessName;
    private final AnalyticsMessages mMessages;
    private SensorsDataScreenOrientationDetector mOrientationDetector;
    private final PersistentRemoteSDKConfig mPersistentRemoteSDKConfig;
    private boolean mSDKConfigInit;
    private final PersistentSuperProperties mSuperProperties;
    private TrackTaskManager mTrackTaskManager;
    private TrackTaskManagerThread mTrackTaskManagerThread;
    private final Map<String, EventTimer> mTrackTimer;
    private static final Map<Context, SensorsDataAPI> sInstanceMap = new HashMap();
    static boolean mIsMainProcess = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public interface InstanceProcessor {
        void process(SensorsDataAPI sensorsDataAPI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void assertKey(String str) throws InvalidDataException {
    }

    public void enableLog(boolean z) {
    }

    public void identify(String str) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SensorsDataAPI() {
        new ArrayList();
        DebugMode debugMode = DebugMode.DEBUG_OFF;
        this.mEnableNetworkRequest = true;
        this.mClearReferrerWhenAppEnd = false;
        this.mContext = null;
        this.mMessages = null;
        this.mSuperProperties = null;
        this.mPersistentRemoteSDKConfig = null;
        this.mTrackTimer = null;
        this.mMainProcessName = null;
    }

    SensorsDataAPI(Context context, DebugMode debugMode) {
        new ArrayList();
        DebugMode debugMode2 = DebugMode.DEBUG_OFF;
        this.mEnableNetworkRequest = true;
        this.mClearReferrerWhenAppEnd = false;
        this.mContext = context;
        setDebugMode(debugMode);
        String packageName = context.getApplicationContext().getPackageName();
        this.mAutoTrackIgnoredActivities = new ArrayList();
        new ArrayList();
        new ArrayList();
        PersistentLoader.initLoader(context);
        this.mSuperProperties = (PersistentSuperProperties) PersistentLoader.loadPersistent("super_properties");
        this.mPersistentRemoteSDKConfig = (PersistentRemoteSDKConfig) PersistentLoader.loadPersistent("sensorsdata_sdk_configuration");
        this.mTrackTaskManager = TrackTaskManager.getInstance();
        this.mTrackTaskManagerThread = new TrackTaskManagerThread();
        new Thread(this.mTrackTaskManagerThread, "SA.TaskQueueThread").start();
        SensorsDataExceptionHandler.init();
        initSAConfig(packageName);
        DbAdapter.getInstance(context, packageName);
        this.mMessages = AnalyticsMessages.getInstance(this.mContext);
        SensorsDataUtils.getAndroidID(this.mContext);
        applySDKConfigFromCache();
        if (Build.VERSION.SDK_INT >= 14) {
            Application application = (Application) context.getApplicationContext();
            this.lifecycleCallbacks = new SensorsDataActivityLifecycleCallbacks(this, context);
            application.registerActivityLifecycleCallbacks(this.lifecycleCallbacks);
            application.registerActivityLifecycleCallbacks(AppSateManager.getInstance());
        }
        this.mTrackTimer = new HashMap();
        this.mFragmentAPI = new FragmentAPI(context);
    }

    public static SensorsDataAPI sharedInstance(Context context) {
        if (isSDKDisabled()) {
            return new SensorsDataAPIEmptyImplementation();
        }
        if (context == null) {
            return new SensorsDataAPIEmptyImplementation();
        }
        synchronized (sInstanceMap) {
            SensorsDataAPI sensorsDataAPI = sInstanceMap.get(context.getApplicationContext());
            if (sensorsDataAPI != null) {
                return sensorsDataAPI;
            }
            return new SensorsDataAPIEmptyImplementation();
        }
    }

    public static void startWithConfigOptions(Context context, SAConfigOptions sAConfigOptions) {
        if (context == null || sAConfigOptions == null) {
            throw new NullPointerException("Context、SAConfigOptions 不可以为 null");
        }
        mSAConfigOptions = sAConfigOptions;
        SensorsDataAPI sensorsDataAPI = getInstance(context, DebugMode.DEBUG_OFF);
        if (!sensorsDataAPI.mSDKConfigInit) {
            sensorsDataAPI.applySAConfigOptions();
        }
    }

    private static SensorsDataAPI getInstance(Context context, DebugMode debugMode) {
        SensorsDataAPI sensorsDataAPI;
        if (context == null) {
            return new SensorsDataAPIEmptyImplementation();
        }
        synchronized (sInstanceMap) {
            Context applicationContext = context.getApplicationContext();
            sensorsDataAPI = sInstanceMap.get(applicationContext);
            if (sensorsDataAPI == null) {
                sensorsDataAPI = new SensorsDataAPI(applicationContext, debugMode);
                sInstanceMap.put(applicationContext, sensorsDataAPI);
            }
        }
        return sensorsDataAPI;
    }

    public static SensorsDataAPI sharedInstance() {
        if (isSDKDisabled()) {
            return new SensorsDataAPIEmptyImplementation();
        }
        synchronized (sInstanceMap) {
            if (sInstanceMap.size() > 0) {
                Iterator<SensorsDataAPI> it2 = sInstanceMap.values().iterator();
                if (it2.hasNext()) {
                    return it2.next();
                }
            }
            return new SensorsDataAPIEmptyImplementation();
        }
    }

    public static boolean isSDKDisabled() {
        SensorsDataSDKRemoteConfig sensorsDataSDKRemoteConfig = mSDKRemoteConfig;
        if (sensorsDataSDKRemoteConfig == null) {
            return false;
        }
        return sensorsDataSDKRemoteConfig.isDisableSDK();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void allInstances(InstanceProcessor instanceProcessor) {
        synchronized (sInstanceMap) {
            for (SensorsDataAPI sensorsDataAPI : sInstanceMap.values()) {
                instanceProcessor.process(sensorsDataAPI);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void applySDKConfigFromCache() {
        try {
            SensorsDataSDKRemoteConfig sDKRemoteConfig = SensorsDataUtils.toSDKRemoteConfig(this.mPersistentRemoteSDKConfig.get());
            if (sDKRemoteConfig == null) {
                sDKRemoteConfig = new SensorsDataSDKRemoteConfig();
            }
            if (sDKRemoteConfig.isDisableDebugMode()) {
                setDebugMode(DebugMode.DEBUG_OFF);
            }
            if (sDKRemoteConfig.getAutoTrackEventType() != 0) {
                enableAutoTrack(sDKRemoteConfig.getAutoTrackEventType());
            }
            if (sDKRemoteConfig.isDisableSDK()) {
                try {
                    flush();
                } catch (Exception unused) {
                }
            }
            mSDKRemoteConfig = sDKRemoteConfig;
        } catch (Exception unused2) {
        }
    }

    public long getMaxCacheSize() {
        return mSAConfigOptions.mMaxCacheSize;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getFlushNetworkPolicy() {
        return mSAConfigOptions.mNetworkTypePolicy;
    }

    public int getFlushInterval() {
        return mSAConfigOptions.mFlushInterval;
    }

    public void setFlushInterval(int i) {
        mSAConfigOptions.setFlushInterval(i);
    }

    public int getSessionIntervalTime() {
        if (DbAdapter.getInstance() == null) {
            return 30000;
        }
        return DbAdapter.getInstance().getSessionIntervalTime();
    }

    public void enableTrackScreenOrientation(boolean z) {
        try {
            if (z) {
                if (this.mOrientationDetector == null) {
                    this.mOrientationDetector = new SensorsDataScreenOrientationDetector(this.mContext, 3);
                }
                this.mOrientationDetector.enable();
            } else if (this.mOrientationDetector != null) {
                this.mOrientationDetector.disable();
                this.mOrientationDetector = null;
            }
        } catch (Exception unused) {
        }
    }

    public void resumeTrackScreenOrientation() {
        try {
            if (this.mOrientationDetector != null) {
                this.mOrientationDetector.enable();
            }
        } catch (Exception unused) {
        }
    }

    public void stopTrackScreenOrientation() {
        try {
            if (this.mOrientationDetector != null) {
                this.mOrientationDetector.disable();
            }
        } catch (Exception unused) {
        }
    }

    private void enableAutoTrack(int i) {
        if (i > 0 && i <= 15) {
            try {
                this.mAutoTrack = true;
                mSAConfigOptions.setAutoTrackEventType(i | mSAConfigOptions.mAutoTrackEventType);
            } catch (Exception unused) {
            }
        }
    }

    public boolean isAutoTrackEnabled() {
        if (isSDKDisabled()) {
            return false;
        }
        SensorsDataSDKRemoteConfig sensorsDataSDKRemoteConfig = mSDKRemoteConfig;
        if (sensorsDataSDKRemoteConfig != null) {
            if (sensorsDataSDKRemoteConfig.getAutoTrackMode() == 0) {
                return false;
            }
            if (mSDKRemoteConfig.getAutoTrackMode() > 0) {
                return true;
            }
        }
        return this.mAutoTrack;
    }

    @Override // com.slzhibo.library.analytics.internal.IFragmentAPI
    public void trackFragmentAppViewScreen() {
        this.mFragmentAPI.trackFragmentAppViewScreen();
    }

    public boolean isActivityAutoTrackAppViewScreenIgnored(Class<?> cls) {
        if (cls == null) {
            return false;
        }
        List<Integer> list = this.mAutoTrackIgnoredActivities;
        return ((list == null || !list.contains(Integer.valueOf(cls.hashCode()))) && cls.getAnnotation(SensorsDataIgnoreTrackAppViewScreenAndAppClick.class) == null && cls.getAnnotation(SensorsDataIgnoreTrackAppViewScreen.class) == null) ? false : true;
    }

    public boolean isAutoTrackEventTypeIgnored(AutoTrackEventType autoTrackEventType) {
        if (autoTrackEventType == null) {
            return false;
        }
        return isAutoTrackEventTypeIgnored(autoTrackEventType.eventValue);
    }

    public boolean isAutoTrackEventTypeIgnored(int i) {
        SensorsDataSDKRemoteConfig sensorsDataSDKRemoteConfig = mSDKRemoteConfig;
        if (sensorsDataSDKRemoteConfig == null || sensorsDataSDKRemoteConfig.getAutoTrackMode() == -1) {
            int i2 = mSAConfigOptions.mAutoTrackEventType;
            return (i | i2) != i2;
        } else if (mSDKRemoteConfig.getAutoTrackMode() == 0) {
            return true;
        } else {
            return mSDKRemoteConfig.isAutoTrackEventTypeIgnored(i);
        }
    }

    public void track(final String str, final JSONObject jSONObject) {
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.slzhibo.library.analytics.SensorsDataAPI.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SensorsDataAPI.this.trackEvent(EventType.TRACK, str, jSONObject);
                } catch (Exception unused) {
                }
            }
        });
    }

    public void track(final String str) {
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.slzhibo.library.analytics.SensorsDataAPI.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SensorsDataAPI.this.trackEvent(EventType.TRACK, str, null);
                } catch (Exception unused) {
                }
            }
        });
    }

    @Deprecated
    public void trackTimer(final String str, final TimeUnit timeUnit) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.slzhibo.library.analytics.SensorsDataAPI.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SensorsDataAPI.this.assertKey(str);
                    synchronized (SensorsDataAPI.this.mTrackTimer) {
                        SensorsDataAPI.this.mTrackTimer.put(str, new EventTimer(timeUnit, elapsedRealtime));
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    public String trackTimerStart(String str) {
        try {
            String format = String.format("%s_%s_%s", str, UUID.randomUUID().toString().replace("-", "_"), "SATimer");
            trackTimerBegin(format, TimeUnit.SECONDS);
            trackTimerBegin(str, TimeUnit.SECONDS);
            return format;
        } catch (Exception unused) {
            return "";
        }
    }

    @Deprecated
    public void trackTimerBegin(String str, TimeUnit timeUnit) {
        trackTimer(str, timeUnit);
    }

    public void trackTimerEnd(final String str, final JSONObject jSONObject) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (str != null) {
            synchronized (this.mTrackTimer) {
                EventTimer eventTimer = this.mTrackTimer.get(str);
                if (eventTimer != null) {
                    eventTimer.setEndTime(elapsedRealtime);
                }
            }
        }
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.slzhibo.library.analytics.SensorsDataAPI.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SensorsDataAPI.this.trackEvent(EventType.TRACK, str, jSONObject);
                } catch (Exception unused) {
                }
            }
        });
    }

    public void clearLastScreenUrl() {
        if (this.mClearReferrerWhenAppEnd) {
            this.mLastScreenUrl = null;
        }
    }

    @Deprecated
    public void trackViewScreen(final String str, final JSONObject jSONObject) {
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.slzhibo.library.analytics.SensorsDataAPI.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!TextUtils.isEmpty(str) || jSONObject != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        SensorsDataAPI.this.mLastScreenTrackProperties = jSONObject;
                        if (SensorsDataAPI.this.mLastScreenUrl != null) {
                            jSONObject2.put("referrer", SensorsDataAPI.this.mLastScreenUrl);
                        }
                        jSONObject2.put("url", str);
                        SensorsDataAPI.this.mLastScreenUrl = str;
                        if (jSONObject != null) {
                            SensorsDataUtils.mergeJSONObject(jSONObject, jSONObject2);
                        }
                        SensorsDataAPI.this.track("AppViewScreen", jSONObject2);
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void appEnterBackground() {
        EventTimer value;
        synchronized (this.mTrackTimer) {
            try {
                for (Map.Entry<String, EventTimer> entry : this.mTrackTimer.entrySet()) {
                    if (entry != null && !"AppEnd".equals(entry.getKey().toString()) && (value = entry.getValue()) != null && !value.isPaused()) {
                        value.setEventAccumulatedDuration(((value.getEventAccumulatedDuration() + SystemClock.elapsedRealtime()) - value.getStartTime()) - getSessionIntervalTime());
                        value.setStartTime(SystemClock.elapsedRealtime());
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void appBecomeActive() {
        EventTimer value;
        synchronized (this.mTrackTimer) {
            try {
                for (Map.Entry<String, EventTimer> entry : this.mTrackTimer.entrySet()) {
                    if (!(entry == null || (value = entry.getValue()) == null)) {
                        value.setStartTime(SystemClock.elapsedRealtime());
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public void flush() {
        this.mMessages.flush();
    }

    public void flushSync() {
        this.mTrackTaskManager.addTrackEventTask(new Runnable() { // from class: com.slzhibo.library.analytics.SensorsDataAPI.12
            @Override // java.lang.Runnable
            public void run() {
                SensorsDataAPI.this.mMessages.flush();
            }
        });
    }

    public void setCustomExtraProperties(CustomProperties customProperties) {
        this.mCustomProperties = customProperties;
        this.lifecycleCallbacks.setCustomProperties(customProperties);
    }

    public void deleteAll() {
        this.mMessages.deleteAll();
    }

    public boolean isNetworkRequestEnable() {
        return this.mEnableNetworkRequest;
    }

    void setDebugMode(DebugMode debugMode) {
        if (debugMode == DebugMode.DEBUG_OFF) {
            enableLog(false);
        } else {
            enableLog(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackEvent(EventType eventType, String str, JSONObject jSONObject) {
        EventTimer eventTimer;
        JSONObject dynamicSuperProperties;
        JSONObject appPublicProperties;
        try {
            if (!TextUtils.isEmpty(str)) {
                synchronized (this.mTrackTimer) {
                    eventTimer = this.mTrackTimer.get(str);
                    this.mTrackTimer.remove(str);
                }
                if (str.endsWith("_SATimer") && str.length() > 45) {
                    str = str.substring(0, str.length() - 45);
                }
            } else {
                eventTimer = null;
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (!(this.mCustomProperties == null || (appPublicProperties = this.mCustomProperties.getAppPublicProperties(str)) == null)) {
                        SensorsDataUtils.mergeJSONObject(appPublicProperties, jSONObject2);
                    }
                } catch (Exception unused) {
                }
                synchronized (this.mSuperProperties) {
                    SensorsDataUtils.mergeJSONObject(this.mSuperProperties.get(), jSONObject2);
                }
                try {
                    if (!(this.mDynamicSuperProperties == null || (dynamicSuperProperties = this.mDynamicSuperProperties.getDynamicSuperProperties()) == null)) {
                        SensorsDataUtils.mergeJSONObject(dynamicSuperProperties, jSONObject2);
                    }
                } catch (Exception unused2) {
                }
                try {
                    if (TextUtils.isEmpty(jSONObject2.optString("carrier"))) {
                        String carrier = SensorsDataUtils.getCarrier(this.mContext);
                        if (!TextUtils.isEmpty(carrier)) {
                            jSONObject2.put("carrier", carrier);
                        }
                    }
                } catch (Exception unused3) {
                }
                if (eventTimer != null) {
                    try {
                        Double valueOf = Double.valueOf(eventTimer.duration());
                        if (valueOf.doubleValue() > 0.0d) {
                            jSONObject.put("duration", valueOf);
                        }
                    } catch (Exception unused4) {
                    }
                }
                if (this.mCustomProperties != null) {
                    this.mCustomProperties.dealRawProperties(str, jSONObject);
                }
                jSONObject2.put("eventId", str);
                jSONObject2.put("data", jSONObject);
                this.mMessages.enqueueEventMessage(jSONObject2);
            } catch (JSONException unused5) {
                throw new InvalidDataException("Unexpected property");
            }
        } catch (Exception unused6) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isMultiProcess() {
        return mSAConfigOptions.enableMultiProcess;
    }

    private void initSAConfig(String str) {
        Bundle bundle;
        try {
            bundle = this.mContext.getApplicationContext().getPackageManager().getApplicationInfo(str, 128).metaData;
        } catch (PackageManager.NameNotFoundException unused) {
            bundle = null;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (mSAConfigOptions == null) {
            this.mSDKConfigInit = false;
            mSAConfigOptions = new SAConfigOptions();
        } else {
            this.mSDKConfigInit = true;
        }
        if (mSAConfigOptions.mEnableTrackAppCrash) {
            SensorsDataExceptionHandler.enableAppCrash();
        }
        SAConfigOptions sAConfigOptions = mSAConfigOptions;
        if (sAConfigOptions.mFlushInterval == 0) {
            sAConfigOptions.setFlushInterval(bundle.getInt("com.sensorsdata.analytics.android.FlushInterval", 15000));
        }
        SAConfigOptions sAConfigOptions2 = mSAConfigOptions;
        if (sAConfigOptions2.mFlushBulkSize == 0) {
            sAConfigOptions2.setFlushBulkSize(bundle.getInt("com.sensorsdata.analytics.android.FlushBulkSize", 100));
        }
        SAConfigOptions sAConfigOptions3 = mSAConfigOptions;
        if (sAConfigOptions3.mMaxCacheSize == 0) {
            sAConfigOptions3.setMaxCacheSize(33554432L);
        }
        this.mAutoTrack = bundle.getBoolean("com.sensorsdata.analytics.android.AutoTrack", false);
        int i = mSAConfigOptions.mAutoTrackEventType;
        if (i != 0) {
            enableAutoTrack(i);
            this.mAutoTrack = true;
        }
        enableTrackScreenOrientation(mSAConfigOptions.mTrackScreenOrientationEnabled);
        if (!TextUtils.isEmpty(mSAConfigOptions.mAnonymousId)) {
            identify(mSAConfigOptions.mAnonymousId);
        }
        bundle.getBoolean("com.sensorsdata.analytics.android.ShowDebugInfoView", true);
        bundle.getBoolean("com.sensorsdata.analytics.android.DisableDefaultRemoteConfig", false);
        this.mMainProcessName = SensorsDataUtils.getMainProcessName(this.mContext);
        if (TextUtils.isEmpty(this.mMainProcessName)) {
            this.mMainProcessName = bundle.getString("com.sensorsdata.analytics.android.MainProcessName");
        }
        mIsMainProcess = SensorsDataUtils.isMainProcess(this.mContext, this.mMainProcessName);
        bundle.getBoolean("com.sensorsdata.analytics.android.DisableTrackDeviceId", false);
    }

    private void applySAConfigOptions() {
        if (mSAConfigOptions.mEnableTrackAppCrash) {
            SensorsDataExceptionHandler.enableAppCrash();
        }
        if (mSAConfigOptions.mAutoTrackEventType != 0) {
            this.mAutoTrack = true;
        }
        enableLog(false);
        enableTrackScreenOrientation(mSAConfigOptions.mTrackScreenOrientationEnabled);
        if (!TextUtils.isEmpty(mSAConfigOptions.mAnonymousId)) {
            identify(mSAConfigOptions.mAnonymousId);
        }
    }

    public void setAnalyticsDataListener(GetAnalyticsDataListener getAnalyticsDataListener) {
        AnalyticsMessages.getInstance(this.mContext).setAnalyticsDataListener(getAnalyticsDataListener);
    }

    /* loaded from: classes3.dex */
    public enum DebugMode {
        DEBUG_OFF(false, false),
        DEBUG_ONLY(true, false),
        DEBUG_AND_TRACK(true, true);
        
        private final boolean debugMode;
        private final boolean debugWriteData;

        DebugMode(boolean z, boolean z2) {
            this.debugMode = z;
            this.debugWriteData = z2;
        }

        boolean isDebugMode() {
            return this.debugMode;
        }

        boolean isDebugWriteData() {
            return this.debugWriteData;
        }
    }

    /* loaded from: classes3.dex */
    public enum AutoTrackEventType {
        APP_START(1),
        APP_END(2),
        APP_CLICK(4),
        APP_VIEW_SCREEN(8);
        
        private final int eventValue;

        AutoTrackEventType(int i) {
            this.eventValue = i;
        }

        static AutoTrackEventType autoTrackEventTypeFromEventName(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            char c = 65535;
            switch (str.hashCode()) {
                case 401582162:
                    if (str.equals("AppViewScreen")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1206381575:
                    if (str.equals("AppClick")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1221389025:
                    if (str.equals("AppStart")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1967735578:
                    if (str.equals("AppEnd")) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                return APP_START;
            }
            if (c == 1) {
                return APP_END;
            }
            if (c == 2) {
                return APP_CLICK;
            }
            if (c != 3) {
                return null;
            }
            return APP_VIEW_SCREEN;
        }

        static boolean isAutoTrackType(String str) {
            if (!TextUtils.isEmpty(str)) {
                char c = 65535;
                switch (str.hashCode()) {
                    case 401582162:
                        if (str.equals("AppViewScreen")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1206381575:
                        if (str.equals("AppClick")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1221389025:
                        if (str.equals("AppStart")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 1967735578:
                        if (str.equals("AppEnd")) {
                            c = 1;
                            break;
                        }
                        break;
                }
                if (c == 0 || c == 1 || c == 2 || c == 3) {
                    return true;
                }
            }
            return false;
        }

        int getEventValue() {
            return this.eventValue;
        }
    }
}
