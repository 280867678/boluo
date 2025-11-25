package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.n1;
import e.c.a.e.o1;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class RechargeCoinAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        if (i2 == 2) {
            return new n1();
        }
        return new o1();
    }
}
