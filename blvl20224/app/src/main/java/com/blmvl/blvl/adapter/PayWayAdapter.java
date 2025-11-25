package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.i1;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class PayWayAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public int f673a;

    public PayWayAdapter(int i2) {
        this.f673a = i2;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new i1(this.f673a);
    }
}
