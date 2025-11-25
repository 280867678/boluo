package com.slzhibo.library.model;

import com.slzhibo.library.utils.AppUtils;

import p067e.blankj.utilcode.util.TimeUtils;

/* loaded from: classes2.dex */
public class MyClanEntity {
    public String anchorName;
    public long lastLiveStartTime = 0;
    public String liveId;
    public int liveStatus;
    public String liveStatusName;
    public long maxPopularity;

    public String formatLiveTime() {
        long j = this.lastLiveStartTime;
        return j == 0 ? "" : TimeUtils.m10220a(j * 1000, "yyyy-MM-dd HH:mm");
    }

    public String getMaxPopularity() {
        return AppUtils.formatLivePopularityCount(this.maxPopularity);
    }
}
