package com.slzhibo.library.model;

import android.text.TextUtils;

import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;

import java.util.List;

import p067e.blankj.utilcode.util.FileUtils;
import p067e.slzhibo.library.utils.C6014k;

/* loaded from: classes2.dex */
public class GiftItemEntity extends GiftDownloadItemEntity {
    public int activeTime;
    public String anchorId;
    public int animalType;
    public String animalUrl;
    public String appId;
    public int bigAnimType = ConstantUtils.BIG_ANIM_GIFT_TYPE;
    public String clientIp;
    public String expGrade;
    public int guardType;
    public String liveCount;
    public String liveId;
    public List<String> marks;
    public int nobilityType;
    public String openId;
    public String role;
    public int sendIndex;
    public String sendUserName;
    public String sex;
    public String userId;
    public String userRole;
    public String weekStar;

    @Override // com.slzhibo.library.model.GiftDownloadItemEntity
    public String getLocalDirName() {
        return FileUtils.m10346c(this.animalUrl);
    }

    public boolean isBigProp() {
        return this.animalType == 2;
    }

    public boolean isGiftBigAnimType() {
        return this.bigAnimType == 2304;
    }

    public boolean isPropBigAnimType() {
        return this.bigAnimType == 2305;
    }

    public boolean isSendSingleGift() {
        return TextUtils.equals(this.giftNum, "1");
    }

    public boolean isUpdateGiftAnimRes() {
        return isGiftBigAnimType() && !isBigAnim() && isSendSingleGift() && !C6014k.m1337i(AppUtils.getLocalGiftFilePath(this.giftDirPath));
    }

    @Override // com.slzhibo.library.model.GiftDownloadItemEntity
    public String toString() {
        return "GiftItemEntity{giftDirPath = " + this.giftDirPath + "', markId='" + this.markId + "', name='" + this.name + "', animalUrl='" + this.animalUrl + "'}";
    }
}
