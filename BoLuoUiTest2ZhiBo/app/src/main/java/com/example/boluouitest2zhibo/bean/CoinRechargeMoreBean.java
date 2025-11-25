package com.example.boluouitest2zhibo.bean;

import java.util.List;

/* loaded from: classes.dex */
public class CoinRechargeMoreBean {
    public List<AdBannerBean> ads;
    public String desc;
    public CoinProductList list;
    public UserBean user;

    public List<AdBannerBean> getAds() {
        return this.ads;
    }

    public String getDesc() {
        return this.desc;
    }

    public CoinProductList getList() {
        return this.list;
    }

    public UserBean getUser() {
        return this.user;
    }

    public void setAds(List<AdBannerBean> list) {
        this.ads = list;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setList(CoinProductList coinProductList) {
        this.list = coinProductList;
    }

    public void setUser(UserBean userBean) {
        this.user = userBean;
    }
}
