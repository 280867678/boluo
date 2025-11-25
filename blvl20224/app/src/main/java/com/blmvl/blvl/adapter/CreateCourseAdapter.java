package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.x;
import e.c.a.e.y;
import e.c.a.e.z;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class CreateCourseAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        if (i2 == 2) {
            return new y();
        }
        if (i2 == 3) {
            return new x();
        }
        return new z();
    }
}
