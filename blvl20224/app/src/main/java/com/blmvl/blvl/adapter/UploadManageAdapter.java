package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.y1;
import e.c.a.j.b;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class UploadManageAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public b f678a;

    public UploadManageAdapter(b bVar) {
        this.f678a = bVar;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new y1(this.f678a, this);
    }
}
