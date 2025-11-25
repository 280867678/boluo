package com.blmvl.blvl.event;

/* loaded from: classes.dex */
public class FollowEvent {
    public int mFrom;
    public int mIsAttention;
    public int mToUid;

    public FollowEvent(int i2, int i3) {
        this.mToUid = i2;
        this.mIsAttention = i3;
    }

    public int getFrom() {
        return this.mFrom;
    }

    public int getIsAttention() {
        return this.mIsAttention;
    }

    public int getToUid() {
        return this.mToUid;
    }

    public void setFrom(int i2) {
        this.mFrom = i2;
    }

    public void setIsAttention(int i2) {
        this.mIsAttention = i2;
    }

    public void setToUid(int i2) {
        this.mToUid = i2;
    }

    public FollowEvent(int i2, int i3, int i4) {
        this.mFrom = i2;
        this.mToUid = i3;
        this.mIsAttention = i4;
    }
}
