package com.slzhibo.library.model;

import com.slzhibo.library.utils.NumberUtils;

import p067e.blankj.utilcode.util.TimeUtils;

/* loaded from: classes2.dex */
public class RelationLastLiveEntity {
    public String createTime;
    public String relationStartLiveId;
    public String relationStartLiveTag;
    public String relationStartLiveTopic;

    public String getCreateTime() {
        return TimeUtils.m10220a(NumberUtils.string2long(this.createTime) * 1000, "yyyy-MM-dd HH:mm");
    }
}
