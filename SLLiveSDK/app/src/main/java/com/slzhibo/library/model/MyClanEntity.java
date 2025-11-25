package com.slzhibo.library.model;

import com.blankj.utilcode.util.TimeUtils;
import com.slzhibo.library.utils.AppUtils;

public class MyClanEntity {
    public String anchorName;
    public long lastLiveStartTime = 0;
    public String liveId;
    public int liveStatus;
    public String liveStatusName;
    public long maxPopularity;

    public String formatLiveTime() {
        long j = this.lastLiveStartTime;
        if (j == 0) {
            return "";
        }
        return TimeUtils.millis2String(j * 1000, "yyyy-MM-dd HH:mm");
    }

    public String getMaxPopularity() {
        return AppUtils.formatLivePopularityCount(this.maxPopularity);
    }
}
