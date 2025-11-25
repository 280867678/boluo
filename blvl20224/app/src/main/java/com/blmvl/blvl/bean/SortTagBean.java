package com.blmvl.blvl.bean;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class SortTagBean {
    public int tab_id;
    public String tab_name;
    public ArrayList<String> tags_ary;

    public int getTab_id() {
        return this.tab_id;
    }

    public String getTab_name() {
        return this.tab_name;
    }

    public ArrayList<String> getTags_ary() {
        return this.tags_ary;
    }

    public void setTab_id(int i2) {
        this.tab_id = i2;
    }

    public void setTab_name(String str) {
        this.tab_name = str;
    }

    public void setTags_ary(ArrayList<String> arrayList) {
        this.tags_ary = arrayList;
    }
}
