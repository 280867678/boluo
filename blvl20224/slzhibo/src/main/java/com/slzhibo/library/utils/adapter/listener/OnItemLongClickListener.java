package com.slzhibo.library.utils.adapter.listener;

import android.view.View;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;

/* loaded from: classes2.dex */
public abstract class OnItemLongClickListener extends SimpleClickListener {
    @Override // com.slzhibo.library.utils.adapter.listener.SimpleClickListener
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
    }

    @Override // com.slzhibo.library.utils.adapter.listener.SimpleClickListener
    public void onItemChildLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
    }

    @Override // com.slzhibo.library.utils.adapter.listener.SimpleClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
    }

    @Override // com.slzhibo.library.utils.adapter.listener.SimpleClickListener
    public void onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        onSimpleItemLongClick(baseQuickAdapter, view, i2);
    }

    public abstract void onSimpleItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i2);
}
