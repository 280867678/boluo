package com.slzhibo.library.model;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public class ExpenseMenuEntity {
    public String totalExpensePrice = "";
    public String giftExpensePrice = "";
    public String carExpensePrice = "";
    public String guardExpensePrice = "";
    public String propExpensePrice = "";
    public String nobilityExpensePrice = "";
    public String luckyGiftExpensePrice = "";
    public String scoreGiftExpensePrice = "";
    public String liveTicketExpensePrice = "";
    public String shelfProductExpensePrice = "";

    public String getCarExpensePrice() {
        return TextUtils.isEmpty(this.carExpensePrice) ? "0" : this.carExpensePrice;
    }

    public String getGiftExpensePrice() {
        return TextUtils.isEmpty(this.giftExpensePrice) ? "0" : this.giftExpensePrice;
    }

    public String getGuardExpensePrice() {
        return TextUtils.isEmpty(this.guardExpensePrice) ? "0" : this.guardExpensePrice;
    }

    public String getLuckyGiftExpensePrice() {
        return TextUtils.isEmpty(this.luckyGiftExpensePrice) ? "0" : this.luckyGiftExpensePrice;
    }

    public String getNobilityExpensePrice() {
        return TextUtils.isEmpty(this.nobilityExpensePrice) ? "0" : this.nobilityExpensePrice;
    }

    public String getPaidLiveExpensePrice() {
        return TextUtils.isEmpty(this.liveTicketExpensePrice) ? "0" : this.liveTicketExpensePrice;
    }

    public String getProductExpensePrice() {
        return TextUtils.isEmpty(this.shelfProductExpensePrice) ? "0" : this.shelfProductExpensePrice;
    }

    public String getPropsExpense() {
        return TextUtils.isEmpty(this.propExpensePrice) ? "0" : this.propExpensePrice;
    }

    public String getScoreGiftExpensePrice() {
        return TextUtils.isEmpty(this.scoreGiftExpensePrice) ? "0" : this.scoreGiftExpensePrice;
    }

    public String getTotalExpensePrice() {
        return TextUtils.isEmpty(this.totalExpensePrice) ? "0" : this.totalExpensePrice;
    }

    public void setCarExpensePrice(String str) {
        this.carExpensePrice = str;
    }

    public void setGiftExpensePrice(String str) {
        this.giftExpensePrice = str;
    }

    public void setGuardExpensePrice(String str) {
        this.guardExpensePrice = str;
    }

    public void setLuckyGiftExpensePrice(String str) {
        this.luckyGiftExpensePrice = str;
    }

    public void setPropsExpense(String str) {
        this.propExpensePrice = str;
    }

    public void setTotalExpensePrice(String str) {
        this.totalExpensePrice = str;
    }

    public String toString() {
        return "ExpenseMenuEntity{totalExpense='" + this.totalExpensePrice + "', giftExpense='" + this.giftExpensePrice + "', carExpense='" + this.carExpensePrice + "', guardExpense='" + this.guardExpensePrice + "'}";
    }
}
