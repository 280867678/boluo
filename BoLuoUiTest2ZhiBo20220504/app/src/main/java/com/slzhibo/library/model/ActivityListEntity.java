package com.slzhibo.library.model;

import android.text.TextUtils;

import java.io.Serializable;

import p067e.blankj.utilcode.util.RegexUtils;

/* loaded from: classes2.dex */
public class ActivityListEntity implements Serializable {
    public long endTime;
    public String frequency;

    /* renamed from: id */
    public String f4621id;
    public String name;
    public String remark;
    public String repetition;
    public String scope;
    public long startTime;
    public String triggerArea;
    public String urlLink;

    public boolean isCorrectLink() {
        return !TextUtils.isEmpty(this.urlLink) && RegexUtils.m10254a(this.urlLink);
    }

    public boolean isHomeActivityAd() {
        return !TextUtils.isEmpty(this.triggerArea) && this.triggerArea.contains("1");
    }

    public boolean isLiveActivityAd() {
        return !TextUtils.isEmpty(this.triggerArea) && this.triggerArea.contains("2");
    }
}
