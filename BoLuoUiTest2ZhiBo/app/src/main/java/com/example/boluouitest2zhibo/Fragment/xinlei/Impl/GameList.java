package com.example.boluouitest2zhibo.Fragment.xinlei.Impl;



import com.blankj.utilcode.util.StringUtils;

import com.slzhibo.library.model.ComponentsEntity;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class GameList {
    private HashMap<String, Object> additions;
    private String gameId;
    private String gameName;
    private String iconUrl;

    /* renamed from: id */
    private int f2362id;
    private int isRecommend;
    private int platformId;

    public HashMap<String, Object> getAdditions() {
        return this.additions;
    }

    public String getGameId() {
        return this.gameId;
    }

    public void setGameId(String str) {
        this.gameId = str;
    }

    public String getGameName() {
        return this.gameName;
    }

    public void setGameName(String str) {
        this.gameName = str;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public int getId() {
        return this.f2362id;
    }

    public void setId(int i) {
        this.f2362id = i;
    }

    public int getPlatformId() {
        return this.platformId;
    }

    public void setPlatformId(int i) {
        this.platformId = i;
    }

    public int getIsRecommend() {
        return this.isRecommend;
    }

    public void setIsRecommend(int i) {
        this.isRecommend = i;
    }

    public ComponentsEntity convertComponent() {
        ComponentsEntity componentsEntity = new ComponentsEntity();
        componentsEntity.gameId = this.gameId;
        componentsEntity.name = this.gameName;
        componentsEntity.imgUrl = this.iconUrl;
        componentsEntity.id = String.valueOf(this.f2362id);
        componentsEntity.isRecommend = String.valueOf(this.isRecommend);
        componentsEntity.targetUrl = getString2Addition("targetUrl");
        componentsEntity.width = getInt2Addition("width");
        componentsEntity.height = getInt2Addition("height");
        componentsEntity.callType = getInt2Addition("callType");
        return componentsEntity;
    }

    public String getString2Addition(String str) {
        return (this.additions != null && !StringUtils.isEmpty(str) && this.additions.containsKey(str)) ? (String) this.additions.get(str) : "";
    }

    public int getInt2Addition(String str) {
        if (this.additions != null && !StringUtils.isEmpty(str) && this.additions.containsKey(str)) {
            return ((Double) this.additions.get(str)).intValue();
        }
        return 0;
    }
}

