package com.slzhibo.library.model;

/* loaded from: classes2.dex */
public class TaskBoxEntity {

    /* renamed from: id */
    public String f4649id;
    public String openTime;
    public int position;
    public String propImg;
    public String propName;
    public int propNumber;
    public int status;

    public String getId() {
        return this.f4649id;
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
        this.f4649id = str;
    }

    public void setOpenTime(String str) {
        this.openTime = str;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public void setPropImg(String str) {
        this.propImg = str;
    }

    public void setPropName(String str) {
        this.propName = str;
    }

    public void setPropNumber(int i) {
        this.propNumber = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String toString() {
        return "TaskBoxEntity{id='" + this.f4649id + ", propName='" + this.propName + "'}";
    }
}
