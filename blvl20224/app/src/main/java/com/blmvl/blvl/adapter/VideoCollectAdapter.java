package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.e2;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class VideoCollectAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public int f680a;

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new e2(this, this.f680a);
    }
}
