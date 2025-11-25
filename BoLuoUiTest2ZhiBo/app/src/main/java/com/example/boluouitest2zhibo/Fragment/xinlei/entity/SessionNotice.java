package com.example.boluouitest2zhibo.Fragment.xinlei.entity;



import com.example.boluouitest2zhibo.Fragment.xinlei.utils.AdUtils;


/* loaded from: classes10.dex */
public class SessionNotice {
    public static final int EJECTION_MODE_EVERY_DAY = 2;
    public static final int EJECTION_MODE_EVERY_TIME = 1;
    public static final int EJECTION_MODE_REGISTER_SUCCESS = 4;
    public static final int EJECTION_MODE_TOURIST = 3;
    public static final int EJECTION_MODE_WATCH_COUNT_FINISH = 5;
    public static final int NOTICE_TYPE_PICTURE = 3;
    public static final int NOTICE_TYPE_POP = 2;
    public static final int NOTICE_TYPE_TOP = 1;
    public static final int TARGETWAY_GAME = 20;
    private String androidUrl;
    private AppletBean applet;
    private String buttonConfig;
    private int ejectionMode;
    private String file;

    /* renamed from: id */
    private int f1913id;
    private int index;
    private long lastTime;
    private String noticeName;
    private int noticeType;
    private String noticeUrl;
    private int paramsSwitch;
    private Integer showPosition;
    private int tabType;
    private String targetValue;
    private int targetWay;
    private long time;

    public long getLastTime() {
        return this.lastTime;
    }

    public void setLastTime(long j) {
        this.lastTime = j;
    }

    public int getEjectionMode() {
        return this.ejectionMode;
    }

    public void setEjectionMode(int i) {
        this.ejectionMode = i;
    }

    public String getFile() {
        return this.file;
    }

    public void setFile(String str) {
        this.file = str;
    }

    public int getId() {
        return this.f1913id;
    }

    public void setId(int i) {
        this.f1913id = i;
    }

    public String getNoticeName() {
        return this.noticeName;
    }

    public void setNoticeName(String str) {
        this.noticeName = str;
    }

    public int getNoticeType() {
        return this.noticeType;
    }

    public void setNoticeType(int i) {
        this.noticeType = i;
    }

    public String getNoticeUrl() {
        return this.noticeUrl;
    }

    public void setNoticeUrl(String str) {
        this.noticeUrl = str;
    }

    public int getTargetWay() {
        return this.targetWay;
    }

    public void setTargetWay(int i) {
        this.targetWay = i;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public String getAndroidUrl() {
        return this.androidUrl;
    }

    public void setAndroidUrl(String str) {
        this.androidUrl = str;
    }

    public int getParamsSwitch() {
        return this.paramsSwitch;
    }

    public void setParamsSwitch(int i) {
        this.paramsSwitch = i;
    }

    public String getTargetValue() {
        return this.targetValue;
    }

    public void setTargetValue(String str) {
        this.targetValue = str;
    }

    public AppletBean getApplet() {
        return this.applet;
    }

    public void setApplet(AppletBean appletBean) {
        this.applet = appletBean;
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public String getButtonConfig() {
        return this.buttonConfig;
    }

    public void setButtonConfig(String str) {
        this.buttonConfig = str;
    }

    public Integer getShowPosition() {
        return this.showPosition;
    }

    public void setShowPosition(Integer num) {
        this.showPosition = num;
    }

    public int getTabType() {
        return this.tabType;
    }

    public void setTabType(int i) {
        this.tabType = i;
    }

    public boolean isParamsSwitch() {
        return this.paramsSwitch == 1;
    }

    public PBootADs convertAD() {
        PBootADs pBootADs = new PBootADs();
        pBootADs.setId(this.f1913id);
        pBootADs.setApplet(this.applet);
        pBootADs.setTargetType(convertBootAdTargetType());
        pBootADs.setTargetValue(this.targetValue);
        pBootADs.setAndroidUrl(this.androidUrl);
        pBootADs.setParamsSwitch(this.paramsSwitch);
        return pBootADs;
    }

    private int convertBootAdTargetType() {
        return AdUtils.INSTANCE.convertBootAdTargetType(this.targetWay);
    }
}

