package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;
import java.util.List;

/* loaded from: classes.dex */
public class PromoteMethodItem extends BaseListViewAdapter.c {
    public String desc;
    public List<Integer> icons;
    public String title;

    public String getDesc() {
        return this.desc;
    }

    public List<Integer> getIcons() {
        return this.icons;
    }

    public String getTitle() {
        return this.title;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setIcons(List<Integer> list) {
        this.icons = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
