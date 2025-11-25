package com.example.boluouitest2zhibo.bean;

import java.util.List;

/* loaded from: classes.dex */
public class CoinProductList {
    public List<CoinPayBean> agent;
    public List<CoinPayBean> online;

    public List<CoinPayBean> getAgent() {
        return this.agent;
    }

    public List<CoinPayBean> getOnline() {
        return this.online;
    }

    public void setAgent(List<CoinPayBean> list) {
        this.agent = list;
    }

    public void setOnline(List<CoinPayBean> list) {
        this.online = list;
    }
}
