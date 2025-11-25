package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.q;
import e.c.a.e.r;
import e.c.a.e.s;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class AppCenterAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        if (i2 == 1) {
            return new s();
        }
        if (i2 == 2) {
            return new r();
        }
        return new q();
    }
}
