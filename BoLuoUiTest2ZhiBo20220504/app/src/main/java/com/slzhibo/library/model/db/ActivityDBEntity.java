package com.slzhibo.library.model.db;

import android.text.TextUtils;

import p067e.blankj.utilcode.util.TimeUtils;

/* renamed from: com.slzhibo.library.model.db.ActivityDBEntity */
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
        if (!TextUtils.equals("2", this.frequency) || !TimeUtils.m10216b(this.createTime)) {
            return !isTodayNoRemind();
        }
        return false;
    }

    public boolean isTodayNoRemind() {
        return TextUtils.equals("1", this.todayRemindStatus) && TimeUtils.m10216b(this.createTime);
    }
}
