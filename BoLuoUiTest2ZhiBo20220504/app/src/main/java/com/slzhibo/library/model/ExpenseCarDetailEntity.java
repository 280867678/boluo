package com.slzhibo.library.model;

import android.content.Context;
import android.text.Spanned;
import android.text.TextUtils;

import com.slzhibo.library.R$string;

/* loaded from: classes2.dex */
public class ExpenseCarDetailEntity extends IncomeEntity {
    public String imgUrl;
    public String createTime = "";
    public String carId = "";
    public String carName = "";
    public String duringDate = "";

    public String getCarId() {
        return this.carId;
    }

    public String getCarName() {
        return this.carName;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public String getCount(boolean z) {
        return this.price;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getDuringDate() {
        return this.duringDate;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public Spanned getFirstLine(Context context, boolean z) {
        return getHtmlSpanned(context, R$string.fq_expend_pay, this.carName, this.duringDate);
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public int getIconImg() {
        return 0;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public String getImgUrl() {
        return TextUtils.isEmpty(this.imgUrl) ? "" : this.imgUrl;
    }

    @Override // com.slzhibo.library.model.IncomeEntity
    public String getRecordTime() {
        return this.createTime;
    }

    public void setCarId(String str) {
        this.carId = str;
    }

    public void setCarName(String str) {
        this.carName = str;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setDuringDate(String str) {
        this.duringDate = str;
    }

    public String toString() {
        return "ExpenseCarDetailEntity{createTime='" + this.createTime + "', carId='" + this.carId + "', gold='" + this.price + "', carName='" + this.carName + "', duringDate='" + this.duringDate + "'}";
    }
}
