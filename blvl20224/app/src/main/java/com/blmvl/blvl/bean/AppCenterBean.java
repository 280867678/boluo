package com.blmvl.blvl.bean;

import com.comod.baselib.bean.AdBannerBean;
import java.util.List;

/* loaded from: classes.dex */
public class AppCenterBean {
    public List<AppCenterItemBean> apps;
    public List<AdBannerBean> banner;

    public List<AppCenterItemBean> getApps() {
        return this.apps;
    }

    public List<AdBannerBean> getBanner() {
        return this.banner;
    }

    public void setApps(List<AppCenterItemBean> list) {
        this.apps = list;
    }

    public void setBanner(List<AdBannerBean> list) {
        this.banner = list;
    }
}
