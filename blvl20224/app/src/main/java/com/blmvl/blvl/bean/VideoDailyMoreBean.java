package com.blmvl.blvl.bean;

import java.util.List;

/* loaded from: classes.dex */
public class VideoDailyMoreBean {
    public VideoDailyMoreInfoBean info;
    public List<VideoBean> list;

    public VideoDailyMoreInfoBean getInfo() {
        return this.info;
    }

    public List<VideoBean> getList() {
        return this.list;
    }

    public void setInfo(VideoDailyMoreInfoBean videoDailyMoreInfoBean) {
        this.info = videoDailyMoreInfoBean;
    }

    public void setList(List<VideoBean> list) {
        this.list = list;
    }
}
