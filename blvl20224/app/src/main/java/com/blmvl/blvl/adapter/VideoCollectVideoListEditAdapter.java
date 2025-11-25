package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.f2;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class VideoCollectVideoListEditAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public int f681a;

    public VideoCollectVideoListEditAdapter(int i2) {
        this.f681a = i2;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new f2(this.f681a);
    }
}
