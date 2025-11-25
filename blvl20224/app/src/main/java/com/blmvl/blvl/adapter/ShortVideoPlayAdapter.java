package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.v1;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class ShortVideoPlayAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public int f677a;

    public ShortVideoPlayAdapter(int i2) {
        this.f677a = i2;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new v1(this.f677a);
    }
}
