package com.slzhibo.library.model;

/* loaded from: classes2.dex */
public class BaseSocketEntity<T> {
    public T businessData;
    public String messageType;

    /* renamed from: r */
    public String f4628r;

    /* renamed from: s */
    public String f4629s;

    /* renamed from: t */
    public String f4630t;

    public T getBusinessData() {
        return this.businessData;
    }

    public String getMessageType() {
        String str = this.messageType;
        return str == null ? "" : str;
    }

    public String getRandomStr() {
        return this.f4628r;
    }

    public String getSign() {
        return this.f4629s;
    }

    public String getTimestampStr() {
        return this.f4630t;
    }

    public void setBusinessData(T t) {
        this.businessData = t;
    }

    public void setMessageType(String str) {
        this.messageType = str;
    }

    public void setRandomStr(String str) {
        this.f4628r = str;
    }

    public void setSign(String str) {
        this.f4629s = str;
    }

    public void setTimestampStr(String str) {
        this.f4630t = str;
    }
}
