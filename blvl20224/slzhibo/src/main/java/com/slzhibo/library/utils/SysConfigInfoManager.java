package com.slzhibo.library.utils;

import com.slzhibo.library.model.WatermarkConfigEntity;
import e.b.a.b.m;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class SysConfigInfoManager {
    public final String ENABLE_TRANSLATION_LEVEL;
    public final String ENTRY_NOTICE_LEVEL_THRESHOLD;
    public final String GIFT_TRUMPET_PLAY_PERIOD;
    public final String GRADE_CHARACTER_LIMIT;
    public String IS_CHECKED_PRODUCT_PROTOCOL;
    public String IS_ENABLE_ACHIEVEMENT;
    public final String IS_ENABLE_ANCHOR_HOMEPAGE;
    public String IS_ENABLE_BACKGROUND_PLAY;
    public String IS_ENABLE_BLUETOOTH;
    public final String IS_ENABLE_CAR;
    public String IS_ENABLE_COMPONENTS;
    public String IS_ENABLE_EXCHANGE_PROPORTION;
    public String IS_ENABLE_FEE_TAG;
    public String IS_ENABLE_GIFT_WALL;
    public final String IS_ENABLE_GUARD;
    public final String IS_ENABLE_LIVE_GUIDE;
    public String IS_ENABLE_LIVE_HELPER_JUMP;
    public String IS_ENABLE_LOG_EVENT_REPORT;
    public final String IS_ENABLE_NOBILITY;
    public final String IS_ENABLE_NOBILITY_GUIDE;
    public String IS_ENABLE_OFFLINE_PRIVATE_MSG;
    public final String IS_ENABLE_PAID_LIVE_GUIDE;
    public String IS_ENABLE_PRIVATE_MSG;
    public String IS_ENABLE_QM_INTERACT;
    public String IS_ENABLE_QM_INTERACT_RED_DOT;
    public final String IS_ENABLE_RATING_GUIDE;
    public final String IS_ENABLE_REPORT;
    public String IS_ENABLE_SCORE;
    public String IS_ENABLE_SHAKE_GIFT_GUIDE;
    public String IS_ENABLE_SHOW_CURRENT_TOP;
    public final String IS_ENABLE_STICKER;
    public String IS_ENABLE_TRANSLATION;
    public final String IS_ENABLE_TURNTABLE;
    public String IS_ENABLE_TURNTABLE_UPDATE_TIP;
    public final String IS_ENABLE_USER_HOMEPAGE;
    public final String IS_ENABLE_VIDEO_STREAM_ENCODE;
    public String IS_ENABLE_VISITOR_LIVE;
    public String IS_ENABLE_VISITOR_PERMISSION;
    public String IS_ENABLE_WEEK_STAR;
    public String IS_ENABLE_YY_LINK;
    public String IS_LY_SEND_GIFT_PROMPT;
    public String IS_SHOW_HJ_GUIDE;
    public String LOCAL_RESOURCE_URL_KEY;
    public String LOCAL_RESOURCE_VERSION_KEY;
    public final String ONLINE_COUNT_INTERVAL;
    public final String ONLINE_USER_LEVEL_FILTER;
    public final String ONLINE_USER_LIST_SIZE;
    public final String SOCKET_HEART_BEAT_INTERVAL;
    public final String SPNAME;
    public final String USER_GRADE_MAX;
    public ArrayList<String> liveRankConfig;
    public final String nobilityTypeThresholdForHasPreventBanned;
    public WatermarkConfigEntity watermarkConfig;

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final SysConfigInfoManager f5848a = new SysConfigInfoManager();
    }

    public static SysConfigInfoManager getInstance() {
        return b.f5848a;
    }

    private String getLYSendGiftPromptKey(int i2) {
        return this.IS_LY_SEND_GIFT_PROMPT + "_" + i2;
    }

    public String getEnableTranslationLevel() {
        return m.d("fq_config").a("enableTranslationLevel", "5");
    }

    public String getEntryNoticeLevelThreshold() {
        return m.d("fq_config").a("entryNoticeLevelThreshold", "10");
    }

    public String getGiftTrumpetPlayPeriod() {
        return m.d("fq_config").a("giftTrumpetPlayPeriod", "10");
    }

    public String getGradeSet10CharacterLimit() {
        return m.d("fq_config").a("gradeSet10CharacterLimit", "10");
    }

    public ArrayList<String> getLiveRankConfig() {
        return this.liveRankConfig;
    }

    public String getLocalResUrl() {
        return m.d("fq_config").a(this.LOCAL_RESOURCE_URL_KEY, "");
    }

    public String getLocalResourceVersion() {
        return m.d("fq_config").a(this.LOCAL_RESOURCE_VERSION_KEY, (String) null);
    }

    public int getNobilityTypeThresholdForHasPreventBanned() {
        return m.d("fq_config").a("nobilityTypeThresholdForHasPreventBanned", 7);
    }

    public String getOnlineCountSynInterval() {
        return m.d("fq_config").a("onlineCountSynInterval", "10");
    }

    public String getOnlineUserLevelFilter() {
        return m.d("fq_config").a("liveOnlineUserListLevelFilter", "1");
    }

    public String getOnlineUserListSize() {
        return m.d("fq_config").a("liveInitOnlineUserListSize", "10");
    }

    public long getSocketHeartBeatInterval() {
        return m.d("fq_config").a("socketHeartBeatInterval", 30L);
    }

    public WatermarkConfigEntity getWatermarkConfig() {
        return this.watermarkConfig;
    }

    public boolean isCheckedProductProtocol() {
        return m.d("fq_config").a(this.IS_CHECKED_PRODUCT_PROTOCOL, false);
    }

    public boolean isEnableAchievement() {
        return m.d("fq_config").a(this.IS_ENABLE_ACHIEVEMENT, true);
    }

    public boolean isEnableAnchorHomepage() {
        return m.d("fq_config").a("isEnableAnchorHomepage", false);
    }

    public boolean isEnableBackgroundPlay() {
        return m.d("fq_config").a(this.IS_ENABLE_BACKGROUND_PLAY, false);
    }

    public boolean isEnableBluetooth() {
        return m.d("fq_config").a(this.IS_ENABLE_BLUETOOTH, false);
    }

    public boolean isEnableCar() {
        return m.d("fq_config").a("isEnableCar", true);
    }

    public boolean isEnableComponents() {
        return m.d("fq_config").a(this.IS_ENABLE_COMPONENTS, true);
    }

    public boolean isEnableExchangeProportion() {
        return m.d("fq_config").a(this.IS_ENABLE_EXCHANGE_PROPORTION, true);
    }

    public boolean isEnableFeeTag() {
        return m.d("fq_config").a(this.IS_ENABLE_FEE_TAG, false);
    }

    public boolean isEnableGiftWall() {
        return m.d("fq_config").a(this.IS_ENABLE_GIFT_WALL, true);
    }

    public boolean isEnableGuard() {
        return m.d("fq_config").a("isEnableGuard", true);
    }

    public boolean isEnableLiveGuide() {
        return m.d("fq_config").a("isEnableLiveGuide", true);
    }

    public boolean isEnableLiveHelperJump() {
        return m.d("fq_config").a(this.IS_ENABLE_LIVE_HELPER_JUMP, false);
    }

    public boolean isEnableLogEventReport() {
        return m.d("fq_config").a(this.IS_ENABLE_LOG_EVENT_REPORT, false);
    }

    public boolean isEnableNobility() {
        return m.d("fq_config").a("isEnableNobility", true);
    }

    public boolean isEnableNobilityGuide() {
        return m.d("fq_config").a("isEnableNobilityGuide", true);
    }

    public boolean isEnableOfflinePrivateMsg() {
        return m.d("fq_config").a(this.IS_ENABLE_OFFLINE_PRIVATE_MSG, true);
    }

    public boolean isEnablePaidLiveGuide() {
        return m.d("fq_config").a("isEnablePaidLiveGuide", true);
    }

    public boolean isEnablePrivateMsg() {
        return m.d("fq_config").a(this.IS_ENABLE_PRIVATE_MSG, true);
    }

    public boolean isEnableQMInteract() {
        return m.d("fq_config").a(this.IS_ENABLE_QM_INTERACT, true);
    }

    public boolean isEnableQMInteractRedDot() {
        return m.d("fq_config").a(this.IS_ENABLE_QM_INTERACT_RED_DOT, true);
    }

    public boolean isEnableRatingGuide() {
        return m.d("fq_config").a("isEnableRatingGuide", true);
    }

    public boolean isEnableReport() {
        return m.d("fq_config").a("isEnableReport", true);
    }

    public boolean isEnableScore() {
        return m.d("fq_config").a(this.IS_ENABLE_SCORE, true);
    }

    public boolean isEnableShakeGiftGuide() {
        return m.d("fq_config").a(this.IS_ENABLE_SHAKE_GIFT_GUIDE, false);
    }

    public boolean isEnableShowCurrentTop10() {
        return m.d("fq_config").a(this.IS_ENABLE_SHOW_CURRENT_TOP, false);
    }

    public boolean isEnableSticker() {
        return m.d("fq_config").a("isEnableSticker", true);
    }

    public boolean isEnableTranslation() {
        return m.d("fq_config").a(this.IS_ENABLE_TRANSLATION, true);
    }

    public boolean isEnableTurntable() {
        return m.d("fq_config").a("isEnableTurntable", false);
    }

    public boolean isEnableTurntableUpdateTip() {
        return m.d("fq_config").a(this.IS_ENABLE_TURNTABLE_UPDATE_TIP, true);
    }

    public boolean isEnableUserHomepage() {
        return m.d("fq_config").a("isEnableUserHomepage", true);
    }

    public boolean isEnableVideoStreamEncode() {
        return m.d("fq_config").a("isEnableVideoStreamEncode", false);
    }

    public boolean isEnableVisitorLive() {
        return m.d("fq_config").a(this.IS_ENABLE_VISITOR_LIVE, true);
    }

    public boolean isEnableVisitorPermission() {
        return m.d("fq_config").a(this.IS_ENABLE_VISITOR_PERMISSION, false);
    }

    public boolean isEnableWeekStar() {
        return m.d("fq_config").a(this.IS_ENABLE_WEEK_STAR, true);
    }

    public boolean isEnableYYLink() {
        return m.d("fq_config").a(this.IS_ENABLE_YY_LINK, true);
    }

    public boolean isLYSendGiftPrompt(int i2) {
        return m.d("fq_config").a(getLYSendGiftPromptKey(i2), false);
    }

    public boolean isShowHjGuide() {
        return m.d("fq_config").a(this.IS_SHOW_HJ_GUIDE, true);
    }

    public void setCheckedProductProtocol(boolean z) {
        m.d("fq_config").b(this.IS_CHECKED_PRODUCT_PROTOCOL, z);
    }

    public void setEnableAchievement(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_ACHIEVEMENT, z);
    }

    public void setEnableAnchorHomepage(boolean z) {
        m.d("fq_config").b("isEnableAnchorHomepage", z);
    }

    public void setEnableBackgroundPlay(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_BACKGROUND_PLAY, z);
    }

    public void setEnableBluetooth(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_BLUETOOTH, z);
    }

    public void setEnableCar(boolean z) {
        m.d("fq_config").b("isEnableCar", z);
    }

    public void setEnableComponents(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_COMPONENTS, z);
    }

    public void setEnableExchangeProportion(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_EXCHANGE_PROPORTION, z);
    }

    public void setEnableFeeTag(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_FEE_TAG, z);
    }

    public void setEnableGiftWall(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_GIFT_WALL, z);
    }

    public void setEnableGuard(boolean z) {
        m.d("fq_config").b("isEnableGuard", z);
    }

    public void setEnableLiveGuide(boolean z) {
        m.d("fq_config").b("isEnableLiveGuide", z);
    }

    public void setEnableLiveHelperJump(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_LIVE_HELPER_JUMP, z);
    }

    public void setEnableLogEventReport(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_LOG_EVENT_REPORT, z);
    }

    public void setEnableNobility(boolean z) {
        m.d("fq_config").b("isEnableNobility", z);
    }

    public void setEnableNobilityGuide(boolean z) {
        m.d("fq_config").b("isEnableNobilityGuide", z);
    }

    public void setEnableOfflinePrivateMsg(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_OFFLINE_PRIVATE_MSG, z);
    }

    public void setEnablePaidLiveGuide(boolean z) {
        m.d("fq_config").b("isEnablePaidLiveGuide", z);
    }

    public void setEnablePrivateMsg(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_PRIVATE_MSG, z);
    }

    public void setEnableQMInteract(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_QM_INTERACT, z);
    }

    public void setEnableQMInteractRedDot(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_QM_INTERACT_RED_DOT, z);
    }

    public void setEnableRatingGuide(boolean z) {
        m.d("fq_config").b("isEnableRatingGuide", z);
    }

    public void setEnableReport(boolean z) {
        m.d("fq_config").b("isEnableReport", z);
    }

    public void setEnableScore(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_SCORE, z);
    }

    public void setEnableShakeGiftGuide(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_SHAKE_GIFT_GUIDE, z);
    }

    public void setEnableShowCurrentTop10(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_SHOW_CURRENT_TOP, z);
    }

    public void setEnableSticker(boolean z) {
        m.d("fq_config").b("isEnableSticker", z);
    }

    public void setEnableTranslation(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_TRANSLATION, z);
    }

    public void setEnableTranslationLevel(String str) {
        m.d("fq_config").b("enableTranslationLevel", str);
    }

    public void setEnableTurntable(boolean z) {
        m.d("fq_config").b("isEnableTurntable", z);
    }

    public void setEnableTurntableUpdateTip(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_TURNTABLE_UPDATE_TIP, z);
    }

    public void setEnableUserHomepage(boolean z) {
        m.d("fq_config").b("isEnableUserHomepage", z);
    }

    public void setEnableVideoStreamEncode(boolean z) {
        m.d("fq_config").b("isEnableVideoStreamEncode", z);
    }

    public void setEnableVisitorLive(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_VISITOR_LIVE, z);
    }

    public void setEnableVisitorPermission(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_VISITOR_PERMISSION, z);
    }

    public void setEnableWeekStar(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_WEEK_STAR, z);
    }

    public void setEnableYYLink(boolean z) {
        m.d("fq_config").b(this.IS_ENABLE_YY_LINK, z);
    }

    public void setEntryNoticeLevelThreshold(String str) {
        m.d("fq_config").b("entryNoticeLevelThreshold", str);
    }

    public void setGiftTrumpetPlayPeriod(String str) {
        m.d("fq_config").b("giftTrumpetPlayPeriod", str);
    }

    public void setGradeSet10CharacterLimit(String str) {
        m.d("fq_config").b("gradeSet10CharacterLimit", str);
    }

    public void setLYSendGiftPrompt(int i2, boolean z) {
        m.d("fq_config").b(getLYSendGiftPromptKey(i2), z);
    }

    public void setLiveRankConfig(ArrayList<String> arrayList) {
        this.liveRankConfig = arrayList;
    }

    public void setLocalResUrl(String str) {
        m.d("fq_config").b(this.LOCAL_RESOURCE_URL_KEY, str);
    }

    public void setLocalResourceVersion(String str) {
        m.d("fq_config").b(this.LOCAL_RESOURCE_VERSION_KEY, str);
    }

    public void setNobilityTypeThresholdForHasPreventBanned(int i2) {
        m.d("fq_config").b("nobilityTypeThresholdForHasPreventBanned", i2);
    }

    public void setOnlineCountSynInterval(String str) {
        m.d("fq_config").b("onlineCountSynInterval", str);
    }

    public void setOnlineUserLevelFilter(String str) {
        m.d("fq_config").b("liveOnlineUserListLevelFilter", str);
    }

    public void setOnlineUserListSize(String str) {
        m.d("fq_config").b("liveInitOnlineUserListSize", str);
    }

    public void setShowHjGuide(boolean z) {
        m.d("fq_config").b(this.IS_SHOW_HJ_GUIDE, z);
    }

    public void setSocketHeartBeatInterval(long j) {
        m.d("fq_config").b("socketHeartBeatInterval", j);
    }

    public void setWatermarkConfig(WatermarkConfigEntity watermarkConfigEntity) {
        this.watermarkConfig = watermarkConfigEntity;
    }

    public SysConfigInfoManager() {
        this.SPNAME = "fq_config";
        this.USER_GRADE_MAX = "userGradeMax";
        this.IS_ENABLE_REPORT = "isEnableReport";
        this.IS_ENABLE_STICKER = "isEnableSticker";
        this.IS_ENABLE_LIVE_GUIDE = "isEnableLiveGuide";
        this.IS_ENABLE_PAID_LIVE_GUIDE = "isEnablePaidLiveGuide";
        this.IS_ENABLE_RATING_GUIDE = "isEnableRatingGuide";
        this.IS_ENABLE_NOBILITY_GUIDE = "isEnableNobilityGuide";
        this.IS_ENABLE_NOBILITY = "isEnableNobility";
        this.IS_ENABLE_VIDEO_STREAM_ENCODE = "isEnableVideoStreamEncode";
        this.IS_ENABLE_TURNTABLE = "isEnableTurntable";
        this.IS_ENABLE_CAR = "isEnableCar";
        this.IS_ENABLE_GUARD = "isEnableGuard";
        this.ENABLE_TRANSLATION_LEVEL = "enableTranslationLevel";
        this.ENTRY_NOTICE_LEVEL_THRESHOLD = "entryNoticeLevelThreshold";
        this.GRADE_CHARACTER_LIMIT = "gradeSet10CharacterLimit";
        this.GIFT_TRUMPET_PLAY_PERIOD = "giftTrumpetPlayPeriod";
        this.ONLINE_COUNT_INTERVAL = "onlineCountSynInterval";
        this.nobilityTypeThresholdForHasPreventBanned = "nobilityTypeThresholdForHasPreventBanned";
        this.SOCKET_HEART_BEAT_INTERVAL = "socketHeartBeatInterval";
        this.ONLINE_USER_LEVEL_FILTER = "liveOnlineUserListLevelFilter";
        this.ONLINE_USER_LIST_SIZE = "liveInitOnlineUserListSize";
        this.IS_ENABLE_ANCHOR_HOMEPAGE = "isEnableAnchorHomepage";
        this.IS_ENABLE_USER_HOMEPAGE = "isEnableUserHomepage";
        this.IS_ENABLE_VISITOR_LIVE = "enableVisitorLive";
        this.IS_ENABLE_SCORE = "enableScore";
        this.IS_ENABLE_TURNTABLE_UPDATE_TIP = "enableTurntableUpdateTip";
        this.IS_ENABLE_WEEK_STAR = "enableWeekStar";
        this.IS_ENABLE_GIFT_WALL = "enableGiftWall";
        this.IS_ENABLE_ACHIEVEMENT = "enableAchievement";
        this.IS_ENABLE_COMPONENTS = "enableComponents";
        this.IS_ENABLE_TRANSLATION = "enableTranslation";
        this.IS_ENABLE_PRIVATE_MSG = "enablePrivateMsg";
        this.IS_ENABLE_VISITOR_PERMISSION = "enableVisitorPermission";
        this.IS_ENABLE_EXCHANGE_PROPORTION = "enableExchangeProportion";
        this.IS_ENABLE_LOG_EVENT_REPORT = "enableLogEventReport";
        this.IS_ENABLE_FEE_TAG = "enableFeeTag";
        this.IS_ENABLE_LIVE_HELPER_JUMP = "enableLiveHelperJump";
        this.IS_ENABLE_SHOW_CURRENT_TOP = "enableShowCurrentTop10";
        this.LOCAL_RESOURCE_VERSION_KEY = "LOCAL_RESOURCE_VERSION_KEY";
        this.LOCAL_RESOURCE_URL_KEY = "LOCAL_RESOURCE_URL_KEY";
        this.IS_ENABLE_OFFLINE_PRIVATE_MSG = "IS_ENABLE_OFFLINE_PRIVATE_MSG";
        this.IS_ENABLE_QM_INTERACT = "IS_ENABLE_QM_INTERACT";
        this.IS_ENABLE_YY_LINK = "IS_ENABLE_YY_LINK";
        this.IS_ENABLE_QM_INTERACT_RED_DOT = "isQMInteractRedDot";
        this.IS_ENABLE_BACKGROUND_PLAY = "isEnableBackgroundPlay";
        this.IS_CHECKED_PRODUCT_PROTOCOL = "isCheckProductProtocol";
        this.IS_SHOW_HJ_GUIDE = "isShowHjGuide";
        this.IS_ENABLE_BLUETOOTH = "isEnableBluetooth";
        this.IS_LY_SEND_GIFT_PROMPT = "isLYSendGiftPrompt";
        this.IS_ENABLE_SHAKE_GIFT_GUIDE = "isEnableShakeGiftGuide";
    }
}
