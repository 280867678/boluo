package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.k2;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class VideoCreatorRankAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new k2(this, i2);
    }
}
