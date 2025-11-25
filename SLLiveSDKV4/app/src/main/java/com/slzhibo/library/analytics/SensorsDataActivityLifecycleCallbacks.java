package com.slzhibo.library.analytics;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.slzhibo.library.analytics.SensorsDataAPI;
import com.slzhibo.library.analytics.data.DbAdapter;
import com.slzhibo.library.analytics.data.DbParams;
import com.slzhibo.library.analytics.util.AopUtil;
import com.slzhibo.library.analytics.util.SASystemUtils;
import com.slzhibo.library.analytics.util.SensorsDataTimer;
import com.slzhibo.library.analytics.util.SensorsDataUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Locale;
import org.json.JSONObject;

@TargetApi(14)
/* loaded from: classes3.dex */
class SensorsDataActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private Handler handler;
    private boolean isMultiProcess;
    private Context mContext;
    private CustomProperties mCustomProperties;
    private final SensorsDataAPI mSensorsDataInstance;
    private int startActivityCount;
    private int startTimerCount;
    private boolean resumeFromBackground = false;
    private JSONObject activityProperty = new JSONObject();
    private JSONObject endDataProperty = new JSONObject();
    private long messageReceiveTime = 0;
    private Runnable timer = new Runnable() { // from class: com.slzhibo.library.analytics.SensorsDataActivityLifecycleCallbacks.1
        @Override // java.lang.Runnable
        public void run() {
            if (SensorsDataActivityLifecycleCallbacks.this.mSensorsDataInstance.isAutoTrackEnabled() && SensorsDataActivityLifecycleCallbacks.this.isAutoTrackAppEnd()) {
                SensorsDataActivityLifecycleCallbacks.this.generateAppEndData();
            }
        }
    };
    private DbAdapter mDbAdapter = DbAdapter.getInstance();
    private int sessionTime = this.mDbAdapter.getSessionIntervalTime();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SensorsDataActivityLifecycleCallbacks(SensorsDataAPI sensorsDataAPI, Context context) {
        this.mSensorsDataInstance = sensorsDataAPI;
        this.mContext = context;
        this.isMultiProcess = this.mSensorsDataInstance.isMultiProcess();
        initHandler();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        try {
            this.activityProperty = AopUtil.buildTitleAndScreenName(activity);
            if (this.mCustomProperties != null) {
                String ruleString = this.mCustomProperties.getRuleString();
                if (!TextUtils.isEmpty(ruleString) && !TextUtils.isEmpty(this.activityProperty.optString("screenName")) && !this.activityProperty.optString("screenName").startsWith(ruleString)) {
                    this.activityProperty.put("screenName", "unknown");
                    this.activityProperty.put(ConstantUtils.WEB_VIEW_TITLE, "unknown");
                }
            }
            SensorsDataUtils.mergeJSONObject(this.activityProperty, this.endDataProperty);
            if (this.isMultiProcess) {
                this.startActivityCount = this.mDbAdapter.getActivityCount();
                DbAdapter dbAdapter = this.mDbAdapter;
                int i = this.startActivityCount + 1;
                this.startActivityCount = i;
                dbAdapter.commitActivityCount(i);
            } else {
                this.startActivityCount++;
            }
            if (this.startActivityCount == 1) {
                this.handler.removeMessages(0);
                if (isSessionTimeOut()) {
                    this.handler.sendMessage(generateMessage(false));
                    try {
                        this.mSensorsDataInstance.appBecomeActive();
                    } catch (Exception unused) {
                    }
                    if (this.resumeFromBackground) {
                        this.mSensorsDataInstance.applySDKConfigFromCache();
                        this.mSensorsDataInstance.resumeTrackScreenOrientation();
                    }
                    try {
                        if (this.mSensorsDataInstance.isAutoTrackEnabled() && !this.mSensorsDataInstance.isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_START)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("resumeFromBackground", SASystemUtils.booleanToString(this.resumeFromBackground));
                            SensorsDataUtils.mergeJSONObject(this.activityProperty, jSONObject);
                            this.mSensorsDataInstance.track("AppStart", jSONObject);
                        }
                        try {
                            this.mDbAdapter.commitAppStartTime(SystemClock.elapsedRealtime());
                        } catch (Exception unused2) {
                            this.mDbAdapter.commitAppStartTime(SystemClock.elapsedRealtime());
                        }
                    } catch (Exception unused3) {
                    }
                    this.resumeFromBackground = true;
                }
            }
            int i2 = this.startTimerCount;
            this.startTimerCount = i2 + 1;
            if (i2 == 0) {
                SensorsDataTimer.getInstance().timer(this.timer, 0L, 10000L);
            }
        } catch (Exception unused4) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        JSONObject trackProperties;
        try {
            if (this.mSensorsDataInstance.isAutoTrackEnabled() && !this.mSensorsDataInstance.isActivityAutoTrackAppViewScreenIgnored(activity.getClass()) && !this.mSensorsDataInstance.isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN)) {
                JSONObject jSONObject = new JSONObject();
                SensorsDataUtils.mergeJSONObject(this.activityProperty, jSONObject);
                jSONObject.put("resumeFromBackground", SASystemUtils.booleanToString(this.resumeFromBackground));
                if ((activity instanceof ScreenAutoTracker) && (trackProperties = ((ScreenAutoTracker) activity).getTrackProperties()) != null) {
                    SensorsDataUtils.mergeJSONObject(trackProperties, jSONObject);
                }
                String screenUrl = SensorsDataUtils.getScreenUrl(activity);
                if (this.mCustomProperties != null) {
                    String ruleString = this.mCustomProperties.getRuleString();
                    if (!TextUtils.isEmpty(ruleString) && !TextUtils.isEmpty(screenUrl) && !screenUrl.startsWith(ruleString)) {
                        return;
                    }
                }
                this.mSensorsDataInstance.trackViewScreen(screenUrl, jSONObject);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i;
        try {
            this.startTimerCount--;
            if (this.startTimerCount == 0) {
                SensorsDataTimer.getInstance().shutdownTimerTask();
            }
            if (this.mSensorsDataInstance.isMultiProcess()) {
                this.startActivityCount = this.mDbAdapter.getActivityCount();
                if (this.startActivityCount > 0) {
                    i = this.startActivityCount - 1;
                    this.startActivityCount = i;
                } else {
                    i = 0;
                }
                this.startActivityCount = i;
                this.mDbAdapter.commitActivityCount(this.startActivityCount);
            } else {
                this.startActivityCount--;
            }
            if (this.startActivityCount <= 0) {
                generateAppEndData();
                this.handler.sendMessageDelayed(generateMessage(true), this.sessionTime);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackAppEnd(long j, long j2, String str) {
        try {
            if (this.mSensorsDataInstance.isAutoTrackEnabled() && isAutoTrackAppEnd() && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                long optLong = jSONObject.optLong("event_timer");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("screenName", jSONObject.optString("screenName"));
                jSONObject2.put(ConstantUtils.WEB_VIEW_TITLE, jSONObject.optString(ConstantUtils.WEB_VIEW_TITLE));
                jSONObject2.put("duration", duration(j, optLong));
                this.mSensorsDataInstance.track("AppEnd", jSONObject2);
                this.mDbAdapter.commitAppEndData("");
                this.mSensorsDataInstance.flushSync();
            }
        } catch (Exception unused) {
        }
    }

    private String duration(long j, long j2) {
        long j3 = j2 - j;
        try {
            if (j3 < 0 || j3 > 86400000) {
                return String.valueOf(0);
            }
            float f = ((float) j3) / 1000.0f;
            return f < 0.0f ? String.valueOf(0) : String.format(Locale.CHINA, "%.3f", Float.valueOf(f));
        } catch (Exception unused) {
            return String.valueOf(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void generateAppEndData() {
        try {
            this.endDataProperty.put("event_timer", SystemClock.elapsedRealtime());
            this.mDbAdapter.commitAppEndData(this.endDataProperty.toString());
            this.mDbAdapter.commitAppEndTime(System.currentTimeMillis());
        } catch (Exception unused) {
        }
    }

    private boolean isSessionTimeOut() {
        long j = 946656000000L;
        if (System.currentTimeMillis() > 946656000000L) {
            j = System.currentTimeMillis();
        }
        return Math.abs(j - this.mDbAdapter.getAppEndTime()) > ((long) this.sessionTime);
    }

    private Message generateMessage(boolean z) {
        Message obtain = Message.obtain(this.handler);
        obtain.what = 0;
        Bundle bundle = new Bundle();
        bundle.putLong("app_start_time", DbAdapter.getInstance().getAppStartTime());
        bundle.putLong("app_end_time", DbAdapter.getInstance().getAppEndTime());
        bundle.putString("app_end_data", DbAdapter.getInstance().getAppEndData());
        bundle.putBoolean("app_reset_state", z);
        obtain.setData(bundle);
        return obtain;
    }

    private void initHandler() {
        try {
            HandlerThread handlerThread = new HandlerThread("app_end_timer");
            handlerThread.start();
            this.handler = new Handler(handlerThread.getLooper()) { // from class: com.slzhibo.library.analytics.SensorsDataActivityLifecycleCallbacks.2
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (SensorsDataActivityLifecycleCallbacks.this.messageReceiveTime == 0 || SystemClock.elapsedRealtime() - SensorsDataActivityLifecycleCallbacks.this.messageReceiveTime >= SensorsDataActivityLifecycleCallbacks.this.sessionTime) {
                        SensorsDataActivityLifecycleCallbacks.this.messageReceiveTime = SystemClock.elapsedRealtime();
                        if (message != null) {
                            Bundle data = message.getData();
                            long j = data.getLong("app_start_time");
                            long j2 = data.getLong("app_end_time");
                            String string = data.getString("app_end_data");
                            if (data.getBoolean("app_reset_state")) {
                                SensorsDataActivityLifecycleCallbacks.this.resetState();
                            } else {
                                j2 += 10000;
                            }
                            SensorsDataActivityLifecycleCallbacks.this.trackAppEnd(j, j2, string);
                        }
                    }
                }
            };
            this.mContext.getContentResolver().registerContentObserver(DbParams.getInstance().getSessionTimeUri(), false, new SensorsActivityStateObserver(this.handler));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetState() {
        try {
            this.mSensorsDataInstance.stopTrackScreenOrientation();
            this.mSensorsDataInstance.appEnterBackground();
            this.resumeFromBackground = true;
            this.mSensorsDataInstance.clearLastScreenUrl();
        } catch (Exception unused) {
        }
    }

    public void setCustomProperties(CustomProperties customProperties) {
        this.mCustomProperties = customProperties;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class SensorsActivityStateObserver extends ContentObserver {
        SensorsActivityStateObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            try {
                if (DbParams.getInstance().getSessionTimeUri().equals(uri)) {
                    SensorsDataActivityLifecycleCallbacks.this.sessionTime = SensorsDataActivityLifecycleCallbacks.this.mDbAdapter.getSessionIntervalTime();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAutoTrackAppEnd() {
        return !this.mSensorsDataInstance.isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_END);
    }
}
