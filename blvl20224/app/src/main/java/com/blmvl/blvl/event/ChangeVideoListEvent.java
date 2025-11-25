package com.blmvl.blvl.event;

import com.blmvl.blvl.bean.VideoBean;
import java.util.List;

/* loaded from: classes.dex */
public class ChangeVideoListEvent {
    public int from;
    public List<VideoBean> videoBeanList;

    public ChangeVideoListEvent(int i2, List<VideoBean> list) {
        this.videoBeanList = list;
        this.from = i2;
    }

    public int getFrom() {
        return this.from;
    }

    public List<VideoBean> getVideoBeanList() {
        return this.videoBeanList;
    }

    public void setFrom(int i2) {
        this.from = i2;
    }

    public void setVideoBeanList(List<VideoBean> list) {
        this.videoBeanList = list;
    }
}
