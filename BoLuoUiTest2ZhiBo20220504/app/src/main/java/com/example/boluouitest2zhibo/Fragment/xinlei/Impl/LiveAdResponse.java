package com.example.boluouitest2zhibo.Fragment.xinlei.Impl;


import com.slzhibo.library.model.BannerEntity;

/* loaded from: classes13.dex */
public class LiveAdResponse {
    public static final int TYPE_AD_NORMAL = 1;
    public static final int TYPE_AD_little_GAME = 2;
    private int allow_close;
    private String componentId;
    private String content;
    private int forwardScope;

    /* renamed from: id */
    private int f2363id;
    private String img;
    private int method;
    private String name;
    private String platform;
    private int position;
    private String title;
    private int type;
    private String url;

    public int getAllow_close() {
        return this.allow_close;
    }

    public void setAllow_close(int i) {
        this.allow_close = i;
    }

    public int getForwardScope() {
        return this.forwardScope;
    }

    public void setForwardScope(int i) {
        this.forwardScope = i;
    }

    public int getId() {
        return this.f2363id;
    }

    public void setId(int i) {
        this.f2363id = i;
    }

    public String getImg() {
        return this.img;
    }

    public void setImg(String str) {
        this.img = str;
    }

    public int getMethod() {
        return this.method;
    }

    public void setMethod(int i) {
        this.method = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getPlatform() {
        return this.platform;
    }

    public void setPlatform(String str) {
        this.platform = str;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getComponentId() {
        return this.componentId;
    }

    public void setComponentId(String str) {
        this.componentId = str;
    }

    public BannerEntity convertBanner() {
        BannerEntity bannerEntity = new BannerEntity();
        bannerEntity.id = String.valueOf(this.f2363id);
        bannerEntity.name = this.name;
        bannerEntity.img = this.img;
        bannerEntity.url = this.url;
        bannerEntity.method = String.valueOf(this.method);
        bannerEntity.type = String.valueOf(this.type);
        bannerEntity.componentId = String.valueOf(this.componentId);
        bannerEntity.content = this.content;
        bannerEntity.allow_close = String.valueOf(this.allow_close);
        String str = this.platform;
        String str2 = "ANDROID";
        if (!str.contains(str2)) {
            str2 = "ios";
        }
        bannerEntity.terminal = str2;
        bannerEntity.forwardScope = String.valueOf(this.forwardScope);
        return bannerEntity;
    }
}

