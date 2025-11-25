package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.a1;
import e.c.a.e.b1;
import e.c.a.e.c1;
import e.c.a.e.o0;
import e.c.a.e.v0;
import e.c.a.e.w0;
import e.c.a.e.w2;
import e.c.a.e.x0;
import e.c.a.e.y0;
import e.c.a.e.z0;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class MainVideoAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        if (i2 == 2) {
            return new c1();
        }
        if (i2 == 1) {
            return new w0();
        }
        if (i2 == 4) {
            return new w2();
        }
        if (i2 == 5) {
            return new a1();
        }
        if (i2 == 6 || i2 == 10 || i2 == 11) {
            return new v0();
        }
        if (i2 == 7) {
            return new z0();
        }
        if (i2 == 8) {
            return new y0();
        }
        if (i2 == 9) {
            return new x0();
        }
        if (i2 == 12) {
            return new o0();
        }
        return new b1();
    }
}
