package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;
import java.util.List;

/* loaded from: classes.dex */
public class FeaturedVideoBean extends BaseListViewAdapter.c {
    public List<VideoBean> itemList;

    public List<VideoBean> getItemList() {
        return this.itemList;
    }

    public void setItemList(List<VideoBean> list) {
        this.itemList = list;
    }
}
