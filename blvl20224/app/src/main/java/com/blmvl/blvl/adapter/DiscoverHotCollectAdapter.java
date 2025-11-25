package com.blmvl.blvl.adapter;

import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.c0;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class DiscoverHotCollectAdapter extends BaseListViewAdapter<VideoCollectInfoBean> {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d<VideoCollectInfoBean> createVHDelegate(int i2) {
        return new c0();
    }
}
