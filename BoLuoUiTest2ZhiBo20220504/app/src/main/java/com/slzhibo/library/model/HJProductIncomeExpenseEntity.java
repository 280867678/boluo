package com.slzhibo.library.model;

import android.content.Context;
import android.text.Spanned;

import com.slzhibo.library.utils.ConstantUtils;

import p067e.slzhibo.library.utils.C5991i;

/* loaded from: classes2.dex */
public class HJProductIncomeExpenseEntity extends IncomeEntity {
    public String avatar = "";
    public String userName = "";
    public String productName = "";
    public String createTime = "";
    public String shopIncomePrice = "0";
    public String tag = "";

    @Override // com.slzhibo.library.model.IncomeEntity
    public String formatRecordTime(Context context, boolean z) {
        String str;
        StringBuilder sb = new StringBuilder();
        if (z) {
            str = this.tag;
        } else {
            str = this.userName;
        }
        sb.append(str);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(C5991i.m1491a(getRecordTime(), "MM-dd HH:mm"));
        return sb.toString();
    }

    public String getAnchorIncomePrice() {
        return this.anchorIncomePrice;
    }

    public String getAvatar() {
        return this.avatar;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public String getCount(boolean z) {
        return z ? this.price : this.shopIncomePrice;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public Spanned getFirstLine(Context context, boolean z) {
        return getHtmlSpanned(this.productName);
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public int getIconImg() {
        return 0;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public String getImgUrl() {
        return this.avatar;
    }

    public String getPrice() {
        return this.price;
    }

    public String getProductName() {
        return this.productName;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public String getRecordTime() {
        return this.createTime;
    }

    public String getShopIncomePrice() {
        return this.shopIncomePrice;
    }

    public String getTag() {
        return this.tag;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public void setProductName(String str) {
        this.productName = str;
    }

    public void setShopIncomePrice(String str) {
        this.shopIncomePrice = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }
}
