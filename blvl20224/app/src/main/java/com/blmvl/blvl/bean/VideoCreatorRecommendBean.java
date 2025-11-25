package com.blmvl.blvl.bean;

import java.util.List;

/* loaded from: classes.dex */
public class VideoCreatorRecommendBean {
    public UserBean author;
    public List<VideoBean> mv_list;

    public UserBean getAuthor() {
        return this.author;
    }

    public List<VideoBean> getMv_list() {
        return this.mv_list;
    }

    public void setAuthor(UserBean userBean) {
        this.author = userBean;
    }

    public void setMv_list(List<VideoBean> list) {
        this.mv_list = list;
    }
}
