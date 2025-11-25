package com.slzhibo.library.model;

/* loaded from: classes2.dex */
public class TaskBoxEntity {
    public String id;
    public String openTime;
    public int position;
    public String propImg;
    public String propName;
    public int propNumber;
    public int status;

    public String getId() {
        return this.id;
    }

    public String getOpenTime() {
        return this.openTime;
    }

    public int getPosition() {
        return this.position;
    }

    public String getPropImg() {
        return this.propImg;
    }

    public String getPropName() {
        return this.propName;
    }

    public int getPropNumber() {
        return this.propNumber;
    }

    public int getStatus() {
        return this.status;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setOpenTime(String str) {
        this.openTime = str;
    }

    public void setPosition(int i2) {
        this.position = i2;
    }

    public void setPropImg(String str) {
        this.propImg = str;
    }

    public void setPropName(String str) {
        this.propName = str;
    }

    public void setPropNumber(int i2) {
        this.propNumber = i2;
    }

    public void setStatus(int i2) {
        this.status = i2;
    }

    public String toString() {
        return "TaskBoxEntity{id='" + this.id + ", propName='" + this.propName + "'}";
    }
}
