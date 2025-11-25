package com.slzhibo.library.ui.view.divider.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.annotation.ColorInt;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import e.t.a.h.f.c.a.a;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public abstract class Y_DividerItemDecoration extends RecyclerView.ItemDecoration {
    public Context context;
    public Paint mPaint = new Paint(1);

    public Y_DividerItemDecoration(Context context) {
        this.context = context;
        this.mPaint.setStyle(Paint.Style.FILL);
    }

    private void drawChildBottomHorizontal(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i2, int i3, int i4, int i5) {
        if (i4 <= 0) {
            i4 = -i3;
        }
        int i6 = i5 <= 0 ? i3 : -i5;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int left = (view.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + i4;
        int right = view.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i6;
        int bottom = view.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        this.mPaint.setColor(i2);
        canvas.drawRect(left, bottom, right, i3 + bottom, this.mPaint);
    }

    private void drawChildLeftVertical(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i2, int i3, int i4, int i5) {
        if (i4 <= 0) {
            i4 = -i3;
        }
        int i6 = i5 <= 0 ? i3 : -i5;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int top = (view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + i4;
        int bottom = view.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i6;
        int left = view.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        this.mPaint.setColor(i2);
        canvas.drawRect(left - i3, top, left, bottom, this.mPaint);
    }

    private void drawChildRightVertical(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i2, int i3, int i4, int i5) {
        if (i4 <= 0) {
            i4 = -i3;
        }
        int i6 = i5 <= 0 ? i3 : -i5;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int top = (view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + i4;
        int bottom = view.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i6;
        int right = view.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        this.mPaint.setColor(i2);
        canvas.drawRect(right, top, i3 + right, bottom, this.mPaint);
    }

    private void drawChildTopHorizontal(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i2, int i3, int i4, int i5) {
        if (i4 <= 0) {
            i4 = -i3;
        }
        int i6 = i5 <= 0 ? i3 : -i5;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int left = (view.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + i4;
        int right = view.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i6;
        int top = view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        this.mPaint.setColor(i2);
        canvas.drawRect(left, top - i3, right, top, this.mPaint);
    }

    @Nullable
    public abstract b getDivider(int i2);

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        b divider = getDivider(((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition());
        if (divider == null) {
            divider = new c().a();
        }
        int i2 = 0;
        int a2 = divider.b().e() ? a.a(this.context, divider.b().d()) : 0;
        int a3 = divider.d().e() ? a.a(this.context, divider.d().d()) : 0;
        int a4 = divider.c().e() ? a.a(this.context, divider.c().d()) : 0;
        if (divider.a().e()) {
            i2 = a.a(this.context, divider.a().d());
        }
        rect.set(a2, a3, a4, i2);
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            b divider = getDivider(((RecyclerView.LayoutParams) childAt.getLayoutParams()).getViewLayoutPosition());
            if (divider == null) {
                super.onDraw(canvas, recyclerView, state);
                return;
            }
            if (divider.b().e()) {
                drawChildLeftVertical(childAt, canvas, recyclerView, divider.b().a(), a.a(this.context, divider.b().d()), a.a(this.context, divider.b().c()), a.a(this.context, divider.b().b()));
            }
            if (divider.d().e()) {
                drawChildTopHorizontal(childAt, canvas, recyclerView, divider.f13002b.a(), a.a(this.context, divider.d().d()), a.a(this.context, divider.d().c()), a.a(this.context, divider.d().b()));
            }
            if (divider.c().e()) {
                drawChildRightVertical(childAt, canvas, recyclerView, divider.c().a(), a.a(this.context, divider.c().d()), a.a(this.context, divider.c().c()), a.a(this.context, divider.c().b()));
            }
            if (divider.a().e()) {
                drawChildBottomHorizontal(childAt, canvas, recyclerView, divider.a().a(), a.a(this.context, divider.a().d()), a.a(this.context, divider.a().c()), a.a(this.context, divider.a().b()));
            }
        }
    }
}
