package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.d0;
import e.c.a.e.e0;
import e.c.a.e.f0;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class FeedbackListAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        if (i2 == 1) {
            return new d0();
        }
        if (i2 == 3) {
            return new e0();
        }
        return new f0();
    }
}
