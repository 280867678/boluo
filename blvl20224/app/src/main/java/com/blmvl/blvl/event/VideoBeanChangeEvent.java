package com.blmvl.blvl.event;

import com.blmvl.blvl.bean.VideoBean;

/* loaded from: classes.dex */
public class VideoBeanChangeEvent {
    public VideoBean videoBean;

    public VideoBeanChangeEvent(VideoBean videoBean) {
        this.videoBean = videoBean;
    }

    public VideoBean getVideoBean() {
        return this.videoBean;
    }

    public void setVideoBean(VideoBean videoBean) {
        this.videoBean = videoBean;
    }
}
