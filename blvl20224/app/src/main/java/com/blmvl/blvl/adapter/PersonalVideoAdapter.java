package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.k1;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class PersonalVideoAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public int f674a;

    public PersonalVideoAdapter(int i2) {
        this.f674a = i2;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new k1(this.f674a);
    }
}
