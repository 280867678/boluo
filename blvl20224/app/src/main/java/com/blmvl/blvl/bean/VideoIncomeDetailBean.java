package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public class VideoIncomeDetailBean extends BaseListViewAdapter.c {
    public String action;
    public String add_time_str;
    public int id;
    public int totalcoin;
    public int touid;
    public String type;
    public int uid;
    public UserBean with_user;

    public String getAction() {
        return this.action;
    }

    public String getAdd_time_str() {
        return this.add_time_str;
    }

    public int getId() {
        return this.id;
    }

    public int getTotalcoin() {
        return this.totalcoin;
    }

    public int getTouid() {
        return this.touid;
    }

    public String getType() {
        return this.type;
    }

    public int getUid() {
        return this.uid;
    }

    public UserBean getWith_user() {
        return this.with_user;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setAdd_time_str(String str) {
        this.add_time_str = str;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setTotalcoin(int i2) {
        this.totalcoin = i2;
    }

    public void setTouid(int i2) {
        this.touid = i2;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUid(int i2) {
        this.uid = i2;
    }

    public void setWith_user(UserBean userBean) {
        this.with_user = userBean;
    }
}
