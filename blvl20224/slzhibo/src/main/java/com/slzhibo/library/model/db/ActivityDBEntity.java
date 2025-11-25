package com.slzhibo.library.model.db;

import android.text.TextUtils;
import e.b.a.b.r;

/* loaded from: classes2.dex */
public class ActivityDBEntity extends BaseDBEntity {
    public String activityId;
    public String activityName;
    public String appId;
    public long createTime;
    public long endTime;
    public String frequency;
    public long startTime;
    public String todayRemindStatus;
    public String userId;

    public boolean isShowActivityDialog() {
        if (!TextUtils.equals("2", this.frequency) || !r.b(this.createTime)) {
            return !isTodayNoRemind();
        }
        return false;
    }

    public boolean isTodayNoRemind() {
        return TextUtils.equals("1", this.todayRemindStatus) && r.b(this.createTime);
    }
}
