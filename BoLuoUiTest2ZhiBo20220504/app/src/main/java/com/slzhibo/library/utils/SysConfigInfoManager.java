package com.slzhibo.library.utils;

//package com.slzhibo.library.utils;

import com.slzhibo.library.model.WatermarkConfigEntity;
import java.util.ArrayList;
import com.blankj.utilcode.util.SPUtils;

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

    /* renamed from: com.slzhibo.library.utils.SysConfigInfoManager$b */
    /* loaded from: classes2.dex */
    public static class C3120b {

        /* renamed from: a */
        public static final SysConfigInfoManager f9731a = new SysConfigInfoManager();
    }

    public static SysConfigInfoManager getInstance() {
        return C3120b.f9731a;
    }

    private String getLYSendGiftPromptKey(int i) {
        return this.IS_LY_SEND_GIFT_PROMPT + "_" + i;
    }

    public String getEnableTranslationLevel() {
        return SPUtils.getInstance("fq_config").getString("enableTranslationLevel", "5");
    }

    public String getEntryNoticeLevelThreshold() {
        return SPUtils.getInstance("fq_config").getString("entryNoticeLevelThreshold", "10");
    }

    public String getGiftTrumpetPlayPeriod() {
        return SPUtils.getInstance("fq_config").getString("giftTrumpetPlayPeriod", "10");
    }

    public String getGradeSet10CharacterLimit() {
        return SPUtils.getInstance("fq_config").getString("gradeSet10CharacterLimit", "10");
    }

    public ArrayList<String> getLiveRankConfig() {
        return this.liveRankConfig;
    }

    public String getLocalResUrl() {
        return SPUtils.getInstance("fq_config").getString(this.LOCAL_RESOURCE_URL_KEY, "");
    }

    public String getLocalResourceVersion() {
        return SPUtils.getInstance("fq_config").getString(this.LOCAL_RESOURCE_VERSION_KEY, (String) null);
    }

    public int getNobilityTypeThresholdForHasPreventBanned() {
        return SPUtils.getInstance("fq_config").getInt("nobilityTypeThresholdForHasPreventBanned", 7);
    }

    public String getOnlineCountSynInterval() {
        return SPUtils.getInstance("fq_config").getString("onlineCountSynInterval", "10");
    }

    public String getOnlineUserLevelFilter() {
        return SPUtils.getInstance("fq_config").getString("liveOnlineUserListLevelFilter", "1");
    }

    public String getOnlineUserListSize() {
        return SPUtils.getInstance("fq_config").getString("liveInitOnlineUserListSize", "10");
    }

    public long getSocketHeartBeatInterval() {
        return SPUtils.getInstance("fq_config").getLong("socketHeartBeatInterval", 30L);
    }

    public WatermarkConfigEntity getWatermarkConfig() {
        return this.watermarkConfig;
    }

    public boolean isCheckedProductProtocol() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_CHECKED_PRODUCT_PROTOCOL, false);
    }

    public boolean isEnableAchievement() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_ACHIEVEMENT, true);
    }

    public boolean isEnableAnchorHomepage() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableAnchorHomepage", false);
    }

    public boolean isEnableBackgroundPlay() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_BACKGROUND_PLAY, false);
    }

    public boolean isEnableBluetooth() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_BLUETOOTH, false);
    }

    public boolean isEnableCar() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableCar", true);
    }

    public boolean isEnableComponents() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_COMPONENTS, true);
    }

    public boolean isEnableExchangeProportion() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_EXCHANGE_PROPORTION, true);
    }

    public boolean isEnableFeeTag() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_FEE_TAG, false);
    }

    public boolean isEnableGiftWall() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_GIFT_WALL, true);
    }

    public boolean isEnableGuard() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableGuard", true);
    }

    public boolean isEnableLiveGuide() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableLiveGuide", true);
    }

    public boolean isEnableLiveHelperJump() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_LIVE_HELPER_JUMP, false);
    }

    public boolean isEnableLogEventReport() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_LOG_EVENT_REPORT, false);
    }

    public boolean isEnableNobility() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableNobility", true);
    }

    public boolean isEnableNobilityGuide() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableNobilityGuide", true);
    }

    public boolean isEnableOfflinePrivateMsg() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_OFFLINE_PRIVATE_MSG, true);
    }

    public boolean isEnablePaidLiveGuide() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnablePaidLiveGuide", true);
    }

    public boolean isEnablePrivateMsg() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_PRIVATE_MSG, true);
    }

    public boolean isEnableQMInteract() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_QM_INTERACT, true);
    }

    public boolean isEnableQMInteractRedDot() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_QM_INTERACT_RED_DOT, true);
    }

    public boolean isEnableRatingGuide() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableRatingGuide", true);
    }

    public boolean isEnableReport() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableReport", true);
    }

    public boolean isEnableScore() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_SCORE, true);
    }

    public boolean isEnableShakeGiftGuide() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_SHAKE_GIFT_GUIDE, false);
    }

    public boolean isEnableShowCurrentTop10() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_SHOW_CURRENT_TOP, false);
    }

    public boolean isEnableSticker() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableSticker", true);
    }

    public boolean isEnableTranslation() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_TRANSLATION, true);
    }

    public boolean isEnableTurntable() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableTurntable", false);
    }

    public boolean isEnableTurntableUpdateTip() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_TURNTABLE_UPDATE_TIP, true);
    }

    public boolean isEnableUserHomepage() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableUserHomepage", true);
    }

    public boolean isEnableVideoStreamEncode() {
        return SPUtils.getInstance("fq_config").getBoolean("isEnableVideoStreamEncode", false);
    }

    public boolean isEnableVisitorLive() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_VISITOR_LIVE, true);
    }

    public boolean isEnableVisitorPermission() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_VISITOR_PERMISSION, false);
    }

    public boolean isEnableWeekStar() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_WEEK_STAR, true);
    }

    public boolean isEnableYYLink() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_ENABLE_YY_LINK, true);
    }

    public boolean isLYSendGiftPrompt(int i) {
        return SPUtils.getInstance("fq_config").getBoolean(getLYSendGiftPromptKey(i), false);
    }

    public boolean isShowHjGuide() {
        return SPUtils.getInstance("fq_config").getBoolean(this.IS_SHOW_HJ_GUIDE, true);
    }

    public void setCheckedProductProtocol(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_CHECKED_PRODUCT_PROTOCOL, z);
    }

    public void setEnableAchievement(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_ACHIEVEMENT, z);
    }

    public void setEnableAnchorHomepage(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableAnchorHomepage", z);
    }

    public void setEnableBackgroundPlay(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_BACKGROUND_PLAY, z);
    }

    public void setEnableBluetooth(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_BLUETOOTH, z);
    }

    public void setEnableCar(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableCar", z);
    }

    public void setEnableComponents(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_COMPONENTS, z);
    }

    public void setEnableExchangeProportion(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_EXCHANGE_PROPORTION, z);
    }

    public void setEnableFeeTag(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_FEE_TAG, z);
    }

    public void setEnableGiftWall(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_GIFT_WALL, z);
    }

    public void setEnableGuard(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableGuard", z);
    }

    public void setEnableLiveGuide(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableLiveGuide", z);
    }

    public void setEnableLiveHelperJump(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_LIVE_HELPER_JUMP, z);
    }

    public void setEnableLogEventReport(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_LOG_EVENT_REPORT, z);
    }

    public void setEnableNobility(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableNobility", z);
    }

    public void setEnableNobilityGuide(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableNobilityGuide", z);
    }

    public void setEnableOfflinePrivateMsg(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_OFFLINE_PRIVATE_MSG, z);
    }

    public void setEnablePaidLiveGuide(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnablePaidLiveGuide", z);
    }

    public void setEnablePrivateMsg(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_PRIVATE_MSG, z);
    }

    public void setEnableQMInteract(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_QM_INTERACT, z);
    }

    public void setEnableQMInteractRedDot(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_QM_INTERACT_RED_DOT, z);
    }

    public void setEnableRatingGuide(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableRatingGuide", z);
    }

    public void setEnableReport(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableReport", z);
    }

    public void setEnableScore(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_SCORE, z);
    }

    public void setEnableShakeGiftGuide(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_SHAKE_GIFT_GUIDE, z);
    }

    public void setEnableShowCurrentTop10(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_SHOW_CURRENT_TOP, z);
    }

    public void setEnableSticker(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableSticker", z);
    }

    public void setEnableTranslation(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_TRANSLATION, z);
    }

    public void setEnableTranslationLevel(String str) {
        SPUtils.getInstance("fq_config").put("enableTranslationLevel", str);
    }

    public void setEnableTurntable(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableTurntable", z);
    }

    public void setEnableTurntableUpdateTip(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_TURNTABLE_UPDATE_TIP, z);
    }

    public void setEnableUserHomepage(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableUserHomepage", z);
    }

    public void setEnableVideoStreamEncode(boolean z) {
        SPUtils.getInstance("fq_config").put("isEnableVideoStreamEncode", z);
    }

    public void setEnableVisitorLive(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_VISITOR_LIVE, z);
    }

    public void setEnableVisitorPermission(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_VISITOR_PERMISSION, z);
    }

    public void setEnableWeekStar(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_WEEK_STAR, z);
    }

    public void setEnableYYLink(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_ENABLE_YY_LINK, z);
    }

    public void setEntryNoticeLevelThreshold(String str) {
        SPUtils.getInstance("fq_config").put("entryNoticeLevelThreshold", str);
    }

    public void setGiftTrumpetPlayPeriod(String str) {
        SPUtils.getInstance("fq_config").put("giftTrumpetPlayPeriod", str);
    }

    public void setGradeSet10CharacterLimit(String str) {
        SPUtils.getInstance("fq_config").put("gradeSet10CharacterLimit", str);
    }

    public void setLYSendGiftPrompt(int i, boolean z) {
        SPUtils.getInstance("fq_config").put(getLYSendGiftPromptKey(i), z);
    }

    public void setLiveRankConfig(ArrayList<String> arrayList) {
        this.liveRankConfig = arrayList;
    }

    public void setLocalResUrl(String str) {
        SPUtils.getInstance("fq_config").put(this.LOCAL_RESOURCE_URL_KEY, str);
    }

    public void setLocalResourceVersion(String str) {
        SPUtils.getInstance("fq_config").put(this.LOCAL_RESOURCE_VERSION_KEY, str);
    }

    public void setNobilityTypeThresholdForHasPreventBanned(int i) {
        SPUtils.getInstance("fq_config").put("nobilityTypeThresholdForHasPreventBanned", i);
    }

    public void setOnlineCountSynInterval(String str) {
        SPUtils.getInstance("fq_config").put("onlineCountSynInterval", str);
    }

    public void setOnlineUserLevelFilter(String str) {
        SPUtils.getInstance("fq_config").put("liveOnlineUserListLevelFilter", str);
    }

    public void setOnlineUserListSize(String str) {
        SPUtils.getInstance("fq_config").put("liveInitOnlineUserListSize", str);
    }

    public void setShowHjGuide(boolean z) {
        SPUtils.getInstance("fq_config").put(this.IS_SHOW_HJ_GUIDE, z);
    }

    public void setSocketHeartBeatInterval(long j) {
        SPUtils.getInstance("fq_config").put("socketHeartBeatInterval", j);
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

