package com.blmvl.blvl.event;

import com.blmvl.blvl.bean.VideoBean;

/* loaded from: classes.dex */
public class ChangeVideoEvent {
    public VideoBean item;
    public int vid;

    public ChangeVideoEvent(int i2, VideoBean videoBean) {
        this.vid = i2;
        this.item = videoBean;
    }

    public VideoBean getItem() {
        return this.item;
    }

    public int getVid() {
        return this.vid;
    }

    public void setItem(VideoBean videoBean) {
        this.item = videoBean;
    }

    public void setVid(int i2) {
        this.vid = i2;
    }
}
