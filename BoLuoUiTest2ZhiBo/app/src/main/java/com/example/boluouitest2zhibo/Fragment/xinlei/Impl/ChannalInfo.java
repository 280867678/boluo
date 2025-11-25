package com.example.boluouitest2zhibo.Fragment.xinlei.Impl;


import com.blankj.utilcode.util.EncodeUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;

/* loaded from: classes13.dex */
public class ChannalInfo {
    private String channel;
    private String token;

    public String getGameName() {
        return this.channel + "&app_name=" + EncodeUtils.urlEncode(EncodeUtils.urlEncode(SessionManager.getDefault().getSessionBrand().getName()));
    }

    public String getChannel() {
        return this.channel;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }
}

