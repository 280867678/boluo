package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.m2;
import e.c.a.e.n2;
import e.c.a.e.o2;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class VideoDailyMoreAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        if (i2 == 1) {
            return new n2();
        }
        if (i2 == 3) {
            return new m2();
        }
        return new o2();
    }
}
