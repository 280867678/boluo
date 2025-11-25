package com.blmvl.blvl.adapter;

import android.view.View;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.b3;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class WorkManageAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public int f684a;

    /* renamed from: b  reason: collision with root package name */
    public a f685b;

    /* loaded from: classes.dex */
    public interface a {
        void a(View view, VideoBean videoBean, int i2);
    }

    public void a(int i2) {
        this.f684a = i2;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new b3(this.f684a, this.f685b);
    }

    public void setOnMoreClickListener(a aVar) {
        this.f685b = aVar;
    }
}
