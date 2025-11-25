package com.slzhibo.library.model;

import android.text.TextUtils;

import java.util.List;

/* loaded from: classes2.dex */
public class LotteryRecordEntity {
    public String createTime;
    public String drawTimes;
    public String isLuck;
    public List<LotteryPrizeEntity> propList;
    public int turntableType;

    public List<LotteryPrizeEntity> getPropList() {
        return this.propList;
    }

    public boolean isGeneralRoulette() {
        return this.turntableType == 1;
    }

    public boolean isLuckFlag() {
        return TextUtils.equals(this.isLuck, "1");
    }
}
