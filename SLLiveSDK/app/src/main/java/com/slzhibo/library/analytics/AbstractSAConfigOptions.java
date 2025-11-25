package com.slzhibo.library.analytics;

public abstract class AbstractSAConfigOptions {
    boolean enableMultiProcess = true;
    String mAnonymousId;
    int mAutoTrackEventType;
    boolean mEnableTrackAppCrash;
    int mFlushBulkSize;
    int mFlushInterval;
    long mMaxCacheSize = 33554432;
    int mNetworkTypePolicy = 30;
    boolean mTrackScreenOrientationEnabled;
}
