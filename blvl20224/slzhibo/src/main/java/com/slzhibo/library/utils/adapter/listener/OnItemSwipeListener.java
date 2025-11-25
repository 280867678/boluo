package com.slzhibo.library.utils.adapter.listener;

import android.graphics.Canvas;
import android.support.v7.widget.RecyclerView;

/* loaded from: classes2.dex */
public interface OnItemSwipeListener {
    void clearView(RecyclerView.ViewHolder viewHolder, int i2);

    void onItemSwipeMoving(Canvas canvas, RecyclerView.ViewHolder viewHolder, float f2, float f3, boolean z);

    void onItemSwipeStart(RecyclerView.ViewHolder viewHolder, int i2);

    void onItemSwiped(RecyclerView.ViewHolder viewHolder, int i2);
}
