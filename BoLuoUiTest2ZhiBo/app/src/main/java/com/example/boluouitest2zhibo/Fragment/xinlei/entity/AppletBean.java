package com.example.boluouitest2zhibo.Fragment.xinlei.entity;



import kotlin.text.Typography;

/* renamed from: com.seven.movie.commonservice.ad.bean.AppletBean */
/* loaded from: classes10.dex */
public class AppletBean {
    private String appId;
    private String appletAppId;
    private String appletAppKey;
    private String appletDomain;
    private String filePath;
    private String filterPackageId;
    private int filterType;

    /* renamed from: id */
    private int f1898id;
    private String imgPath;
    private int isAuth;
    private String title;

    public boolean isAuth() {
        return this.isAuth == 1;
    }

    public void setIsAuth(int i) {
        this.isAuth = i;
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public String getAppletAppId() {
        return this.appletAppId;
    }

    public void setAppletAppId(String str) {
        this.appletAppId = str;
    }

    public String getAppletAppKey() {
        return this.appletAppKey;
    }

    public void setAppletAppKey(String str) {
        this.appletAppKey = str;
    }

    public String getAppletDomain() {
        return this.appletDomain;
    }

    public void setAppletDomain(String str) {
        this.appletDomain = str;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public String getFilterPackageId() {
        return this.filterPackageId;
    }

    public void setFilterPackageId(String str) {
        this.filterPackageId = str;
    }

    public int getFilterType() {
        return this.filterType;
    }

    public void setFilterType(int i) {
        this.filterType = i;
    }

    public int getId() {
        return this.f1898id;
    }

    public void setId(int i) {
        this.f1898id = i;
    }

    public String getImgPath() {
        return this.imgPath;
    }

    public void setImgPath(String str) {
        this.imgPath = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "{\"appId\":\"" + this.appId + Typography.quote + ",\"appletAppId\":\"" + this.appletAppId + Typography.quote + ",\"appletAppKey\":\"" + this.appletAppKey + Typography.quote + ",\"appletDomain\":\"" + this.appletDomain + Typography.quote + ",\"filePath\":\"" + this.filePath + Typography.quote + ",\"filterPackageId\":\"" + this.filterPackageId + Typography.quote + ",\"filterType\":" + this.filterType + ",\"id\":" + this.f1898id + ",\"imgPath\":\"" + this.imgPath + Typography.quote + ",\"title\":\"" + this.title + Typography.quote + ",\"isAuth\":" + this.isAuth + '}';
    }
}

