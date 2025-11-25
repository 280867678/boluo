package com.slzhibo.library.model;

import android.text.TextUtils;

public class IncomeMenuEntity {
    private String giftIncomePrice = "";
    private String guardIncomePrice = "";
    private final String liveTicketIncomePrice = "";
    private final String luckyGiftIncomePrice = "";
    private final String nobilityIncomePrice = "";
    private String propIncomePrice = "";
    private final String scoreGiftIncomePrice = "";
    private final String shelfProductIncomePrice = "";
    private String totalIncomePrice = "";

    public String getTotalIncomePrice() {
        if (TextUtils.isEmpty(this.totalIncomePrice)) {
            return "0";
        }
        return this.totalIncomePrice;
    }

    public void setTotalIncomePrice(String str) {
        this.totalIncomePrice = str;
    }

    public String getGiftIncomePrice() {
        if (TextUtils.isEmpty(this.giftIncomePrice)) {
            return "0";
        }
        return this.giftIncomePrice;
    }

    public void setGiftIncomePrice(String str) {
        this.giftIncomePrice = str;
    }

    public String getGuardIncomePrice() {
        if (TextUtils.isEmpty(this.guardIncomePrice)) {
            return "0";
        }
        return this.guardIncomePrice;
    }

    public void setGuardIncomePrice(String str) {
        this.guardIncomePrice = str;
    }

    public String getPropsIncome() {
        return TextUtils.isEmpty(this.propIncomePrice) ? "0" : this.propIncomePrice;
    }

    public void setPropsIncome(String str) {
        this.propIncomePrice = str;
    }

    public String getNobilityIncomePrice() {
        return this.nobilityIncomePrice;
    }

    public String getLuckyGiftIncomePrice() {
        return TextUtils.isEmpty(this.luckyGiftIncomePrice) ? "0" : this.luckyGiftIncomePrice;
    }

    public String getScoreGiftIncomePrice() {
        return TextUtils.isEmpty(this.scoreGiftIncomePrice) ? "0" : this.scoreGiftIncomePrice;
    }

    public String getPaidLiveIncomePrice() {
        return TextUtils.isEmpty(this.liveTicketIncomePrice) ? "0" : this.liveTicketIncomePrice;
    }

    public String getProductIncomePrice() {
        return TextUtils.isEmpty(this.shelfProductIncomePrice) ? "0" : this.shelfProductIncomePrice;
    }

    public String toString() {
        return "IncomeMenuEntity{totalIncome='" + this.totalIncomePrice + '\'' + ", giftIncome='" + this.giftIncomePrice + '\'' + ", guardIncome='" + this.guardIncomePrice + '\'' + '}';
    }
}
