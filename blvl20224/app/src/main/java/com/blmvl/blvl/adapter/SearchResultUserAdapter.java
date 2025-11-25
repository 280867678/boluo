package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.s1;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class SearchResultUserAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public String f675a;

    public void a(String str) {
        this.f675a = str;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new s1(this.f675a);
    }
}
