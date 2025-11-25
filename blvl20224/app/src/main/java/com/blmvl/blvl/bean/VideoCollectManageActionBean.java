package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public class VideoCollectManageActionBean extends BaseListViewAdapter.c {
    public String desc;
    public int iconType;
    public String title;

    public String getDesc() {
        return this.desc;
    }

    public int getIconType() {
        return this.iconType;
    }

    public String getTitle() {
        return this.title;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setIconType(int i2) {
        this.iconType = i2;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
