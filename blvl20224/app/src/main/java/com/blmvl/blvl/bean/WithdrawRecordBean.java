package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public class WithdrawRecordBean extends BaseListViewAdapter.c {
    public int amount;
    public int created_at;
    public String created_at_str;
    public int id;
    public String name;
    public int status;
    public String status_str;
    public String trueto_amount;
    public int withdraw_from;

    public int getAmount() {
        return this.amount;
    }

    public int getCreated_at() {
        return this.created_at;
    }

    public String getCreated_at_str() {
        return this.created_at_str;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getStatus() {
        return this.status;
    }

    public String getStatus_str() {
        return this.status_str;
    }

    public String getTrueto_amount() {
        return this.trueto_amount;
    }

    public int getWithdraw_from() {
        return this.withdraw_from;
    }

    public void setAmount(int i2) {
        this.amount = i2;
    }

    public void setCreated_at(int i2) {
        this.created_at = i2;
    }

    public void setCreated_at_str(String str) {
        this.created_at_str = str;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setStatus(int i2) {
        this.status = i2;
    }

    public void setStatus_str(String str) {
        this.status_str = str;
    }

    public void setTrueto_amount(String str) {
        this.trueto_amount = str;
    }

    public void setWithdraw_from(int i2) {
        this.withdraw_from = i2;
    }
}
