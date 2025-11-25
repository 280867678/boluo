package com.example.boluouitest2zhibo.Fragment.xinlei.entity;



import com.google.gson.annotations.Expose;
import java.util.List;

/* renamed from: com.seven.movie.commonservice.ad.bean.PBootADs */
/* loaded from: classes10.dex */
public class PBootADs {
    public static final int AD_TARGET_COLUMN = 3;
    public static final int AD_TARGET_COMMUNITY_DETAIL = 22;
    public static final int AD_TARGET_COMMUNITY_TAG = 21;
    public static final int AD_TARGET_GAME = 20;
    public static final int AD_TARGET_GAME_ACTIVITY = 25;
    public static final int AD_TARGET_IN_BROWER = 2;
    public static final int AD_TARGET_LITTLE_GAME = 100;
    public static final int AD_TARGET_MODLE = 6;
    public static final int AD_TARGET_MOVIE = 4;
    public static final int AD_TARGET_OUTER_BROWER = 1;
    public static final int AD_TARGET_SMALL_WEB = 5;
    public static final int AD_THIRD_GAME = 10;
    public static final int AD_TYPE_AV = 2;
    public static final int AD_TYPE_FIND = 21;
    public static final int AD_TYPE_GAME_PROMOTION = 15;
    public static final int AD_TYPE_MY_PAGE = 11;
    public static final int AD_TYPE_SPLASH = 1;
    public static final int AD_TYPE_SVIDEO = 3;
    public static final int AD_TYPE_SVIDEO_CLICK = 31;
    public static final int AD_TYPE_VIDEO_AV_FLOW = 9;
    public static final int AD_TYPE_VIDEO_BANNER = 7;
    public static final int AD_TYPE_VIDEO_DETAIL = 4;
    public static final int AD_TYPE_VIDEO_HOME_FLOW = 10;
    public static final int AD_TYPE_VIDEO_INCLUDE = 6;
    public static final int AD_TYPE_VIDEO_PLAY = 5;
    public static final int AD_TYPE_VIDEO_TOP = 8;
    public static final String AD_USER_TYPE_PROMOTION = "2";
    public static final String AD_USER_TYPE_REGISTER = "1";
    public static final String AD_USER_TYPE_TOURIST = "0";
    public static final String AD_USER_TYPE_VIP = "3";
    public static final int ENTER_SOURCE_TYPE_NORMAL = 1;
    public static final int ENTER_SOURCE_TYPE_VIDEO = 2;
    public static final int SOURCE_TYPE_BRAND = 1;
    public static final int SOURCE_TYPE_OPERATION = 2;
    private String androidUrl;
    private AppletBean applet;
    private String content;
    private String icon;

    /* renamed from: id */
    private int f1899id;
    private String jumpButtonName;
    private List<String> linkUrlList;
    private boolean noRecord;
    private int orderNum;
    private long shelfTime;
    private String showRule;
    private int sourceType;
    private int targetType;
    private String targetValue;
    private String thumbnailUrl;
    private String title;
    private int type;
    private String upName;
    private String upPhoto;
    private String videoAddress;
    private String videoCover;
    private boolean isFromVideo = false;
    private int paramsSwitch = 1;
    @Expose
    private int enterSourceType = 1;

    public String getJumpButtonName() {
        return this.jumpButtonName;
    }

    public void setJumpButtonName(String str) {
        this.jumpButtonName = str;
    }

    public String getUpName() {
        return this.upName;
    }

    public void setUpName(String str) {
        this.upName = str;
    }

    public String getUpPhoto() {
        return this.upPhoto;
    }

    public void setUpPhoto(String str) {
        this.upPhoto = str;
    }

    public String getVideoAddress() {
        return this.videoAddress;
    }

    public void setVideoAddress(String str) {
        this.videoAddress = str;
    }

    public String getVideoCover() {
        return this.videoCover;
    }

    public void setVideoCover(String str) {
        this.videoCover = str;
    }

    public AppletBean getApplet() {
        return this.applet;
    }

    public void setApplet(AppletBean appletBean) {
        this.applet = appletBean;
    }

    public boolean isFromVideo() {
        return this.isFromVideo;
    }

    public void setFromVideo(boolean z) {
        this.isFromVideo = z;
    }

    public int getId() {
        return this.f1899id;
    }

    public void setId(int i) {
        this.f1899id = i;
    }

    public String getShowRule() {
        return this.showRule;
    }

    public void setShowRule(String str) {
        this.showRule = str;
    }

    public List<String> getLinkUrlList() {
        return this.linkUrlList;
    }

    public void setLinkUrlList(List<String> list) {
        this.linkUrlList = list;
    }

    public int getTargetType() {
        return this.targetType;
    }

    public void setTargetType(int i) {
        this.targetType = i;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getTargetValue() {
        return this.targetValue;
    }

    public void setTargetValue(String str) {
        this.targetValue = str;
    }

    public boolean isNoRecord() {
        return this.noRecord;
    }

    public void setNoRecord(boolean z) {
        this.noRecord = z;
    }

    public int getOrderNum() {
        return this.orderNum;
    }

    public void setOrderNum(int i) {
        this.orderNum = i;
    }

    public long getShelfTime() {
        return this.shelfTime;
    }

    public void setShelfTime(long j) {
        this.shelfTime = j;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public void setSourceType(int i) {
        this.sourceType = i;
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

    public boolean isSwitchParam() {
        return this.paramsSwitch == 1;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getEnterSourceType() {
        return this.enterSourceType;
    }

    public void setEnterSourceType(int i) {
        this.enterSourceType = i;
    }

    public void currentPageIsVideo() {
        this.enterSourceType = 2;
    }

    public String toString() {
        return "PBootADs{id=" + this.f1899id + ", noRecord=" + this.noRecord + ", linkUrlList=" + this.linkUrlList + ", targetType=" + this.targetType + ", thumbnailUrl='" + this.thumbnailUrl + "', title='" + this.title + "', type=" + this.type + ", targetValue='" + this.targetValue + "', isFromVideo=" + this.isFromVideo + ", orderNum=" + this.orderNum + ", shelfTime=" + this.shelfTime + ", showRule='" + this.showRule + "', sourceType=" + this.sourceType + ", androidUrl='" + this.androidUrl + "', paramsSwitch=" + this.paramsSwitch + ", icon='" + this.icon + "', content='" + this.content + "', applet=" + this.applet + ", upName='" + this.upName + "', upPhoto='" + this.upPhoto + "', videoAddress='" + this.videoAddress + "', videoCover='" + this.videoCover + "', jumpButtonName='" + this.jumpButtonName + "', enterSourceType='" + this.enterSourceType + "'}";
    }
}

