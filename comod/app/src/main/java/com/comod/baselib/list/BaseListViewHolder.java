package com.comod.baselib.list;

import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.list.BaseListViewAdapter.c;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class BaseListViewHolder<T extends c> extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public d<T> f949a;

    public BaseListViewHolder(@NonNull View view, d<T> dVar) {
        super(view);
        try {
            this.f949a = dVar;
            this.f949a.a(view);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public d<T> a() {
        return this.f949a;
    }
}
