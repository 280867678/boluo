package com.slzhibo.library.model;

import android.text.TextUtils;

import com.slzhibo.library.R$string;

import p067e.blankj.utilcode.util.TimeUtils;
import p067e.slzhibo.library.utils.SystemUtils;

/* loaded from: classes2.dex */
public class MedalEntity {
    public String desc;
    public long endTime;
    public String markId;
    public String markUrl;
    public int pos = -1;

    public long getEndTime() {
        return this.endTime * 1000;
    }

    public String getEndTimeStr() {
        String a = TimeUtils.m10222a(getEndTime(), 1);
        if (TextUtils.isEmpty(a)) {
            return SystemUtils.m1599a(R$string.fq_1_day);
        }
        if (a.contains("-")) {
            return null;
        }
        return a;
    }
}
