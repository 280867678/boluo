package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public class VideoDailyMoreInfoBean extends BaseListViewAdapter.c {
    public String day;
    public int id;
    public int number;
    public int status;
    public String title;
    public String vids;

    public String getDay() {
        return this.day;
    }

    public int getId() {
        return this.id;
    }

    public int getNumber() {
        return this.number;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVids() {
        return this.vids;
    }

    public void setDay(String str) {
        this.day = str;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setNumber(int i2) {
        this.number = i2;
    }

    public void setStatus(int i2) {
        this.status = i2;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVids(String str) {
        this.vids = str;
    }
}
