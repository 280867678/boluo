package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public class MainVideoBodySetItemBean extends BaseListViewAdapter.c {
    public int id;
    public String image;
    public String image_full;
    public int mv_number;
    public int sort_num;
    public int status;
    public String title;
    public String y_cover;
    public String y_cover_url;

    public int getId() {
        return this.id;
    }

    public String getImage() {
        return this.image;
    }

    public String getImage_full() {
        return this.image_full;
    }

    public int getMv_number() {
        return this.mv_number;
    }

    public int getSort_num() {
        return this.sort_num;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public String getY_cover() {
        return this.y_cover;
    }

    public String getY_cover_url() {
        return this.y_cover_url;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setImage_full(String str) {
        this.image_full = str;
    }

    public void setMv_number(int i2) {
        this.mv_number = i2;
    }

    public void setSort_num(int i2) {
        this.sort_num = i2;
    }

    public void setStatus(int i2) {
        this.status = i2;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setY_cover(String str) {
        this.y_cover = str;
    }

    public void setY_cover_url(String str) {
        this.y_cover_url = str;
    }
}
