package com.slzhibo.library.model;

/* loaded from: classes2.dex */
public class CarHistoryRecordEntity {
    public String carName;
    public String postTime;
    public String userName;

    public CarHistoryRecordEntity() {
    }

    public String getCarName() {
        return this.carName;
    }

    public String getPostTime() {
        return this.postTime;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setCarName(String str) {
        this.carName = str;
    }

    public void setPostTime(String str) {
        this.postTime = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String toString() {
        return "CarHistoryRecordEntity{userName='" + this.userName + "', carName='" + this.carName + "', postTime='" + this.postTime + "'}";
    }

    public CarHistoryRecordEntity(String str, String str2, String str3) {
        this.userName = str;
        this.carName = str2;
        this.postTime = str3;
    }
}
