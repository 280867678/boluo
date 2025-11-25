package com.slzhibo.library.ui.view.widget.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import e.t.a.h.f.k.p.b;
import java.util.List;

/* loaded from: classes2.dex */
public class FlexboxItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f5130c = {16843284};

    /* renamed from: a  reason: collision with root package name */
    public Drawable f5131a;

    /* renamed from: b  reason: collision with root package name */
    public int f5132b;

    public FlexboxItemDecoration(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f5130c);
        this.f5131a = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        setOrientation(3);
    }

    public final void a(Rect rect, int i2, FlexboxLayoutManager flexboxLayoutManager, List<b> list) {
        if (list.size() != 0 && flexboxLayoutManager.e(i2) != 0) {
            if (flexboxLayoutManager.a()) {
                if (!a()) {
                    rect.top = 0;
                    rect.bottom = 0;
                    return;
                }
                rect.top = this.f5131a.getIntrinsicHeight();
                rect.bottom = 0;
            } else if (b()) {
                if (flexboxLayoutManager.e()) {
                    rect.right = this.f5131a.getIntrinsicWidth();
                    rect.left = 0;
                    return;
                }
                rect.left = this.f5131a.getIntrinsicWidth();
                rect.right = 0;
            }
        }
    }

    public final void b(Canvas canvas, RecyclerView recyclerView) {
        int i2;
        int i3;
        int i4;
        int i5;
        int bottom;
        int i6;
        if (b()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int top = recyclerView.getTop() - recyclerView.getPaddingTop();
            int bottom2 = recyclerView.getBottom() + recyclerView.getPaddingBottom();
            int childCount = recyclerView.getChildCount();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = recyclerView.getChildAt(i7);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexboxLayoutManager.e()) {
                    i3 = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    i2 = this.f5131a.getIntrinsicWidth() + i3;
                } else {
                    i2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    i3 = i2 - this.f5131a.getIntrinsicWidth();
                }
                if (flexboxLayoutManager.a()) {
                    i4 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    bottom = childAt.getBottom();
                    i6 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else if (flexDirection == 3) {
                    int min = Math.min(childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + this.f5131a.getIntrinsicHeight(), bottom2);
                    i4 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i5 = min;
                    this.f5131a.setBounds(i3, i4, i2, i5);
                    this.f5131a.draw(canvas);
                } else {
                    i4 = Math.max((childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f5131a.getIntrinsicHeight(), top);
                    bottom = childAt.getBottom();
                    i6 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                }
                i5 = bottom + i6;
                this.f5131a.setBounds(i3, i4, i2, i5);
                this.f5131a.draw(canvas);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition != 0) {
            if (a() || b()) {
                FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
                List<b> d2 = flexboxLayoutManager.d();
                a(rect, childAdapterPosition, flexboxLayoutManager, d2, flexboxLayoutManager.getFlexDirection());
                a(rect, childAdapterPosition, flexboxLayoutManager, d2);
                return;
            }
            rect.set(0, 0, 0, 0);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        a(canvas, recyclerView);
        b(canvas, recyclerView);
    }

    public void setDrawable(Drawable drawable) {
        if (drawable != null) {
            this.f5131a = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    public void setOrientation(int i2) {
        this.f5132b = i2;
    }

    public final void a(Rect rect, int i2, FlexboxLayoutManager flexboxLayoutManager, List<b> list, int i3) {
        if (!a(i2, list, flexboxLayoutManager)) {
            if (flexboxLayoutManager.a()) {
                if (!b()) {
                    rect.left = 0;
                    rect.right = 0;
                } else if (flexboxLayoutManager.e()) {
                    rect.right = this.f5131a.getIntrinsicWidth();
                    rect.left = 0;
                } else {
                    rect.left = this.f5131a.getIntrinsicWidth();
                    rect.right = 0;
                }
            } else if (!a()) {
                rect.top = 0;
                rect.bottom = 0;
            } else if (i3 == 3) {
                rect.bottom = this.f5131a.getIntrinsicHeight();
                rect.top = 0;
            } else {
                rect.top = this.f5131a.getIntrinsicHeight();
                rect.bottom = 0;
            }
        }
    }

    public final boolean b() {
        return (this.f5132b & 2) > 0;
    }

    public final void a(Canvas canvas, RecyclerView recyclerView) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (a()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            int left = recyclerView.getLeft() - recyclerView.getPaddingLeft();
            int right = recyclerView.getRight() + recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = recyclerView.getChildAt(i8);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexDirection == 3) {
                    i3 = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    i2 = this.f5131a.getIntrinsicHeight() + i3;
                } else {
                    i2 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i3 = i2 - this.f5131a.getIntrinsicHeight();
                }
                if (!flexboxLayoutManager.a()) {
                    i4 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    i7 = childAt.getRight();
                    i6 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                } else if (flexboxLayoutManager.e()) {
                    int min = Math.min(childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + this.f5131a.getIntrinsicWidth(), right);
                    i4 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    i5 = min;
                    this.f5131a.setBounds(i4, i3, i5, i2);
                    this.f5131a.draw(canvas);
                } else {
                    i4 = Math.max((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f5131a.getIntrinsicWidth(), left);
                    i7 = childAt.getRight();
                    i6 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                }
                i5 = i7 + i6;
                this.f5131a.setBounds(i4, i3, i5, i2);
                this.f5131a.draw(canvas);
            }
        }
    }

    public final boolean a() {
        return (this.f5132b & 1) > 0;
    }

    public final boolean a(int i2, List<b> list, FlexboxLayoutManager flexboxLayoutManager) {
        int e2 = flexboxLayoutManager.e(i2);
        if ((e2 == -1 || e2 >= flexboxLayoutManager.getFlexLinesInternal().size() || flexboxLayoutManager.getFlexLinesInternal().get(e2).o != i2) && i2 != 0) {
            return list.size() != 0 && list.get(list.size() - 1).p == i2 - 1;
        }
        return true;
    }
}
