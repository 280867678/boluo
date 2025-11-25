package com.blmvl.blvl.bean;

import java.util.List;

/* loaded from: classes.dex */
public class VideoMakerHomePageBean {
    public int auth_level;
    public String auth_rate;
    public int auth_status;
    public String avatar_url;
    public String next_rate;
    public String nickname;
    public List<VideoMakerRateRuleBean> rate_rule;
    public String warn_tips;
    public String warn_tips_detail;

    public int getAuth_level() {
        return this.auth_level;
    }

    public String getAuth_rate() {
        return this.auth_rate;
    }

    public int getAuth_status() {
        return this.auth_status;
    }

    public String getAvatar_url() {
        return this.avatar_url;
    }

    public String getNext_rate() {
        return this.next_rate;
    }

    public String getNickname() {
        return this.nickname;
    }

    public List<VideoMakerRateRuleBean> getRate_rule() {
        return this.rate_rule;
    }

    public String getWarn_tips() {
        return this.warn_tips;
    }

    public String getWarn_tips_detail() {
        return this.warn_tips_detail;
    }

    public void setAuth_level(int i2) {
        this.auth_level = i2;
    }

    public void setAuth_rate(String str) {
        this.auth_rate = str;
    }

    public void setAuth_status(int i2) {
        this.auth_status = i2;
    }

    public void setAvatar_url(String str) {
        this.avatar_url = str;
    }

    public void setNext_rate(String str) {
        this.next_rate = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setRate_rule(List<VideoMakerRateRuleBean> list) {
        this.rate_rule = list;
    }

    public void setWarn_tips(String str) {
        this.warn_tips = str;
    }

    public void setWarn_tips_detail(String str) {
        this.warn_tips_detail = str;
    }
}
