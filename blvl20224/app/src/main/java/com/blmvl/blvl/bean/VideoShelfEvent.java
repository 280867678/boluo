package com.blmvl.blvl.bean;

/* loaded from: classes.dex */
public class VideoShelfEvent {
    public int mId;
    public int mType;

    public VideoShelfEvent(int i2, int i3) {
        this.mType = i2;
        this.mId = i3;
    }

    public int getId() {
        return this.mId;
    }

    public int getType() {
        return this.mType;
    }

    public void setId(int i2) {
        this.mId = i2;
    }

    public void setType(int i2) {
        this.mType = i2;
    }
}
