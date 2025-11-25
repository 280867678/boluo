package com.blmvl.blvl.bean;

import java.util.List;

/* loaded from: classes.dex */
public class RechargeRecordDataBean {
    public int lastIndex;
    public List<RechargeRecordBean> list;
    public int total;

    public int getLastIndex() {
        return this.lastIndex;
    }

    public List<RechargeRecordBean> getList() {
        return this.list;
    }

    public int getTotal() {
        return this.total;
    }

    public void setLastIndex(int i2) {
        this.lastIndex = i2;
    }

    public void setList(List<RechargeRecordBean> list) {
        this.list = list;
    }

    public void setTotal(int i2) {
        this.total = i2;
    }
}
