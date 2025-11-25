package com.slzhibo.library.model;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public class IncomeMenuEntity {
    public String totalIncomePrice = "";
    public String giftIncomePrice = "";
    public String guardIncomePrice = "";
    public String propIncomePrice = "";
    public String nobilityIncomePrice = "";
    public String luckyGiftIncomePrice = "";
    public String scoreGiftIncomePrice = "";
    public String liveTicketIncomePrice = "";
    public String shelfProductIncomePrice = "";

    public String getGiftIncomePrice() {
        return TextUtils.isEmpty(this.giftIncomePrice) ? "0" : this.giftIncomePrice;
    }

    public String getGuardIncomePrice() {
        return TextUtils.isEmpty(this.guardIncomePrice) ? "0" : this.guardIncomePrice;
    }

    public String getLuckyGiftIncomePrice() {
        return TextUtils.isEmpty(this.luckyGiftIncomePrice) ? "0" : this.luckyGiftIncomePrice;
    }

    public String getNobilityIncomePrice() {
        return this.nobilityIncomePrice;
    }

    public String getPaidLiveIncomePrice() {
        return TextUtils.isEmpty(this.liveTicketIncomePrice) ? "0" : this.liveTicketIncomePrice;
    }

    public String getProductIncomePrice() {
        return TextUtils.isEmpty(this.shelfProductIncomePrice) ? "0" : this.shelfProductIncomePrice;
    }

    public String getPropsIncome() {
        return TextUtils.isEmpty(this.propIncomePrice) ? "0" : this.propIncomePrice;
    }

    public String getScoreGiftIncomePrice() {
        return TextUtils.isEmpty(this.scoreGiftIncomePrice) ? "0" : this.scoreGiftIncomePrice;
    }

    public String getTotalIncomePrice() {
        return TextUtils.isEmpty(this.totalIncomePrice) ? "0" : this.totalIncomePrice;
    }

    public void setGiftIncomePrice(String str) {
        this.giftIncomePrice = str;
    }

    public void setGuardIncomePrice(String str) {
        this.guardIncomePrice = str;
    }

    public void setPropsIncome(String str) {
        this.propIncomePrice = str;
    }

    public void setTotalIncomePrice(String str) {
        this.totalIncomePrice = str;
    }

    public String toString() {
        return "IncomeMenuEntity{totalIncome='" + this.totalIncomePrice + "', giftIncome='" + this.giftIncomePrice + "', guardIncome='" + this.guardIncomePrice + "'}";
    }
}
