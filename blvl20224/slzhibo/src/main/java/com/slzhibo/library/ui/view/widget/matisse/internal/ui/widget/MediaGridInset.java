package com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes2.dex */
public class MediaGridInset extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public int f5418a;

    /* renamed from: b  reason: collision with root package name */
    public int f5419b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5420c;

    public MediaGridInset(int i2, int i3, boolean z) {
        this.f5418a = i2;
        this.f5419b = i3;
        this.f5420c = z;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i2 = this.f5418a;
        int i3 = childAdapterPosition % i2;
        if (this.f5420c) {
            int i4 = this.f5419b;
            rect.left = i4 - ((i3 * i4) / i2);
            rect.right = ((i3 + 1) * i4) / i2;
            if (childAdapterPosition < i2) {
                rect.top = i4;
            }
            rect.bottom = this.f5419b;
            return;
        }
        int i5 = this.f5419b;
        rect.left = (i3 * i5) / i2;
        rect.right = i5 - (((i3 + 1) * i5) / i2);
        if (childAdapterPosition >= i2) {
            rect.top = i5;
        }
    }
}
