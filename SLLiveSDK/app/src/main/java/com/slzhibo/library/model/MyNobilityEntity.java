package com.slzhibo.library.model;

import android.text.TextUtils;

public class MyNobilityEntity {
    public String endTime = "";
    public String isEnterHide;
    public String isRankHide;
    public String nickname;
    public String nobilityType;
    public String recommendNumber = "0";

    public boolean isEnterHideBoolean() {
        return TextUtils.equals(String.valueOf(1), this.isEnterHide);
    }

    public boolean isRankHideBoolean() {
        return TextUtils.equals(String.valueOf(1), this.isRankHide);
    }
}
