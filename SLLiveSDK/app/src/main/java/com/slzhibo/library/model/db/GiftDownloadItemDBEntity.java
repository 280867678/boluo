package com.slzhibo.library.model.db;

import android.text.TextUtils;

public class GiftDownloadItemDBEntity extends BaseDBEntity {
    public int active_time;
    public String anchorName;
    public String animalUrl;
    public String avatar;
    public String boomModeNum;
    public String boxId;
    public String boxName;
    public String boxType;
    public String broadcastRange;
    public String caption;
    public int downloadStatus = 0;
    public int duration;
    public int effect_type;
    public String giftBatchJson;
    public String giftCostType;
    public String giftDirPath = "";
    public String imgurl = "";
    public String isBroadcast;
    public String isShakeGift;
    public String isStarGift;
    public String markId;
    public String name = "";
    public int num = 1;
    public String price = "";
    public String typeid = "";
    public String userName;

    public boolean isLuckyGift() {
        return TextUtils.equals(this.boxType, "3");
    }

    public boolean isScoreGift() {
        return TextUtils.equals(this.giftCostType, "2");
    }

    public String toString() {
        return "GiftDownloadItemDBEntity{markId='" + this.markId + '\'' + ", giftDirPath='" + this.giftDirPath + '\'' + ", name='" + this.name + '\'' + '}';
    }
}
