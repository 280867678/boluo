package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public class MainVideoBodyTagItemBean extends BaseListViewAdapter.c {
    public int created_at;
    public int id;
    public String img_url;
    public String img_url_full;
    public String name;
    public int sort_num;
    public int updated_at;

    public int getCreated_at() {
        return this.created_at;
    }

    public int getId() {
        return this.id;
    }

    public String getImg_url() {
        return this.img_url;
    }

    public String getImg_url_full() {
        return this.img_url_full;
    }

    public String getName() {
        return this.name;
    }

    public int getSort_num() {
        return this.sort_num;
    }

    public int getUpdated_at() {
        return this.updated_at;
    }

    public void setCreated_at(int i2) {
        this.created_at = i2;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setImg_url(String str) {
        this.img_url = str;
    }

    public void setImg_url_full(String str) {
        this.img_url_full = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSort_num(int i2) {
        this.sort_num = i2;
    }

    public void setUpdated_at(int i2) {
        this.updated_at = i2;
    }
}
