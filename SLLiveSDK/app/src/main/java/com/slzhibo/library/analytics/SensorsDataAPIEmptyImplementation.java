package com.slzhibo.library.analytics;

import android.util.Log;
import com.slzhibo.library.analytics.SensorsDataAPI;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class SensorsDataAPIEmptyImplementation extends SensorsDataAPI {
    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void clearLastScreenUrl() {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void deleteAll() {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void enableLog(boolean z) {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void enableTrackScreenOrientation(boolean z) {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void flush() {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void flushSync() {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public int getFlushInterval() {
        return 0;
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public long getMaxCacheSize() {
        return 0;
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public int getSessionIntervalTime() {
        return 30000;
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void identify(String str) {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public boolean isActivityAutoTrackAppViewScreenIgnored(Class<?> cls) {
        return true;
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public boolean isAutoTrackEnabled() {
        return false;
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public boolean isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType autoTrackEventType) {
        return true;
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void resumeTrackScreenOrientation() {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void setFlushInterval(int i) {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void stopTrackScreenOrientation() {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void track(String str) {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void track(String str, JSONObject jSONObject) {
    }

    @Override // com.slzhibo.library.analytics.internal.IFragmentAPI, com.slzhibo.library.analytics.SensorsDataAPI
    public void trackFragmentAppViewScreen() {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    @Deprecated
    public void trackTimer(String str, TimeUnit timeUnit) {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void trackTimerBegin(String str, TimeUnit timeUnit) {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void trackTimerEnd(String str, JSONObject jSONObject) {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public void trackViewScreen(String str, JSONObject jSONObject) {
    }

    SensorsDataAPIEmptyImplementation() {
    }

    @Override // com.slzhibo.library.analytics.SensorsDataAPI
    public String trackTimerStart(String str) {
        Log.i("meme", "走到空实现。。。");
        return "";
    }
}
