package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;
import java.util.List;

/* loaded from: classes.dex */
public class TagInfoBean extends BaseListViewAdapter.c {
    public List<String> data;
    public String name;

    public List<String> getData() {
        return this.data;
    }

    public String getName() {
        return this.name;
    }

    public void setData(List<String> list) {
        this.data = list;
    }

    public void setName(String str) {
        this.name = str;
    }
}
