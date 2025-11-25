package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public class PromoteIncomeListBean extends BaseListViewAdapter.c {
    public String amount;
    public String create_str;
    public String nickname;

    public String getAmount() {
        return this.amount;
    }

    public String getCreate_str() {
        return this.create_str;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setCreate_str(String str) {
        this.create_str = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }
}
