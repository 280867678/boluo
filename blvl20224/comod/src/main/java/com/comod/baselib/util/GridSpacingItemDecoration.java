package com.comod.baselib.util;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public int f950a;

    /* renamed from: b  reason: collision with root package name */
    public int f951b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f952c;

    /* renamed from: d  reason: collision with root package name */
    public int f953d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f954e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f955f;

    public GridSpacingItemDecoration(int i2, int i3, boolean z, boolean z2, boolean z3) {
        this(0, i2, i3, z, z2, z3);
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        try {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int itemCount = ((RecyclerView.Adapter) Objects.requireNonNull(recyclerView.getAdapter())).getItemCount();
            if (childAdapterPosition - this.f953d >= 0) {
                int i2 = childAdapterPosition - this.f953d;
                int i3 = i2 % this.f950a;
                if (this.f952c) {
                    rect.left = this.f951b - ((this.f951b * i3) / this.f950a);
                    rect.right = ((i3 + 1) * this.f951b) / this.f950a;
                    if (i2 >= this.f950a) {
                        rect.top = this.f951b;
                    } else if (this.f954e) {
                        rect.top = this.f951b;
                    } else {
                        rect.top = 0;
                    }
                    if (this.f955f) {
                        if (itemCount - i2 <= (itemCount % this.f950a == 0 ? this.f950a : itemCount % this.f950a)) {
                            rect.bottom = this.f951b;
                        } else {
                            rect.bottom = 0;
                        }
                    } else {
                        rect.bottom = 0;
                    }
                } else {
                    rect.left = (this.f951b * i3) / this.f950a;
                    rect.right = this.f951b - (((i3 + 1) * this.f951b) / this.f950a);
                    if (i2 >= this.f950a && this.f954e) {
                        rect.top = this.f951b;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public GridSpacingItemDecoration(int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        this.f954e = true;
        this.f955f = true;
        this.f950a = i3;
        this.f951b = i4;
        this.f952c = z;
        this.f953d = i2;
        this.f954e = z2;
        this.f955f = z3;
    }
}
