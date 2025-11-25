package com.slzhibo.library.utils.adapter.listener;

import android.support.v7.widget.RecyclerView;

/* loaded from: classes2.dex */
public interface OnItemDragListener {
    void onItemDragEnd(RecyclerView.ViewHolder viewHolder, int i2);

    void onItemDragMoving(RecyclerView.ViewHolder viewHolder, int i2, RecyclerView.ViewHolder viewHolder2, int i3);

    void onItemDragStart(RecyclerView.ViewHolder viewHolder, int i2);
}
