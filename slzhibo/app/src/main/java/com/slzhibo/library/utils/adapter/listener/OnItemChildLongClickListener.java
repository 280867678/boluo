package com.slzhibo.library.utils.adapter.listener;

import android.view.View;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;

/* loaded from: classes12.dex */
public abstract class OnItemChildLongClickListener extends SimpleClickListener {
    @Override // com.slzhibo.library.utils.adapter.listener.SimpleClickListener
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    @Override // com.slzhibo.library.utils.adapter.listener.SimpleClickListener
    public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    @Override // com.slzhibo.library.utils.adapter.listener.SimpleClickListener
    public void onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public abstract void onSimpleItemChildLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i);

    @Override // com.slzhibo.library.utils.adapter.listener.SimpleClickListener
    public void onItemChildLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        onSimpleItemChildLongClick(baseQuickAdapter, view, i);
    }
}
