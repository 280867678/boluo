package com.blmvl.blvl.adapter;

import com.blmvl.blvl.bean.WithdrawAccountBean;
import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.x2;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class WithdrawAccountAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public int f682a;

    /* renamed from: b  reason: collision with root package name */
    public a f683b;

    /* loaded from: classes.dex */
    public interface a {
        void a(WithdrawAccountBean withdrawAccountBean, int i2);
    }

    public WithdrawAccountAdapter(int i2, a aVar) {
        this.f682a = i2;
        this.f683b = aVar;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new x2(this.f682a, this.f683b);
    }
}
