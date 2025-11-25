package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.a0;
import e.c.a.e.b0;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class CreateVideoCollectAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        if (i2 == 1) {
            return new a0();
        }
        return new b0();
    }
}
