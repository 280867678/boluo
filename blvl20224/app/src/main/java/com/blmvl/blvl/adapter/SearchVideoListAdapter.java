package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.t1;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class SearchVideoListAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public String f676a;

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new t1(this.f676a);
    }
}
