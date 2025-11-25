package com.comod.baselib.util;

import android.graphics.Rect;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes.dex */
public class SpacesItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public int f956a;

    /* renamed from: b  reason: collision with root package name */
    public int f957b;

    /* renamed from: c  reason: collision with root package name */
    public int f958c;

    /* renamed from: d  reason: collision with root package name */
    public int f959d;

    public SpacesItemDecoration(int i2) {
        this(i2, i2);
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        if ((linearLayoutManager != null ? linearLayoutManager.getOrientation() : 1) == 1) {
            rect.left = this.f956a;
            rect.right = this.f957b;
            rect.bottom = this.f959d;
            if (recyclerView.getChildLayoutPosition(view) == 0) {
                rect.top = this.f958c;
            } else {
                rect.top = 0;
            }
        } else {
            rect.top = this.f958c;
            rect.right = this.f957b;
            rect.bottom = this.f959d;
            if (recyclerView.getChildLayoutPosition(view) == 0) {
                rect.left = this.f956a;
            } else {
                rect.left = 0;
            }
        }
    }

    public SpacesItemDecoration(int i2, int i3) {
        this(i2, i2, i3, i3);
    }

    public SpacesItemDecoration(int i2, int i3, int i4, int i5) {
        this.f956a = i2;
        this.f957b = i3;
        this.f958c = i4;
        this.f959d = i5;
    }
}
