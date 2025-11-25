package com.example.boluouitest2zhibo.Fragment.xinlei.Impl;



import com.google.gson.annotations.SerializedName;

/* loaded from: classes10.dex */
public class BaseReq<T> {
    private String asyncId;
    @SerializedName("data")
    public T data;
    private Integer merchantId;

    public T getData() {
        return this.data;
    }

    public void setData(T t) {
        this.data = t;
    }

    public Integer getMerchantId() {
        return this.merchantId;
    }

    public void setMerchantId(Integer num) {
        this.merchantId = num;
    }

    public String getAsyncId() {
        return this.asyncId;
    }

    public void setAsyncId(String str) {
        this.asyncId = str;
    }
}

