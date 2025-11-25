package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.x0;
import e.c.a.e.y0;
import e.c.a.e.z0;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class MainVideoBodyItemAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        if (i2 == 1) {
            return new z0();
        }
        if (i2 == 3) {
            return new z0();
        }
        if (i2 == 4) {
            return new x0();
        }
        return new y0();
    }
}
