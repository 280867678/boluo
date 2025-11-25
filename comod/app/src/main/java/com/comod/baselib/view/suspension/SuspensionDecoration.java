package com.comod.baselib.view.suspension;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import e.f.a.e.f.a;
import java.util.List;

/* loaded from: classes.dex */
public class SuspensionDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: f  reason: collision with root package name */
    public static int f1080f = Color.parseColor("#11000000");

    /* renamed from: g  reason: collision with root package name */
    public static int f1081g = Color.parseColor("#666666");

    /* renamed from: a  reason: collision with root package name */
    public List<? extends a> f1082a;

    /* renamed from: b  reason: collision with root package name */
    public Paint f1083b;

    /* renamed from: c  reason: collision with root package name */
    public Rect f1084c;

    /* renamed from: d  reason: collision with root package name */
    public int f1085d;

    /* renamed from: e  reason: collision with root package name */
    public int f1086e;

    public final void drawTitleArea(Canvas canvas, int i2, int i3, View view, RecyclerView.LayoutParams layoutParams, int i4) {
        this.f1083b.setColor(f1080f);
        canvas.drawRect(i2, (view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f1085d, i3, view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, this.f1083b);
        this.f1083b.setColor(f1081g);
        this.f1083b.getTextBounds(((a) this.f1082a.get(i4)).getSuspensionTag(), 0, ((a) this.f1082a.get(i4)).getSuspensionTag().length(), this.f1084c);
        canvas.drawText(((a) this.f1082a.get(i4)).getSuspensionTag(), view.getPaddingLeft() + 30, (view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((this.f1085d / 2) - (this.f1084c.height() / 2)), this.f1083b);
    }

    public int getHeaderViewCount() {
        return this.f1086e;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition() - getHeaderViewCount();
        List<? extends a> list = this.f1082a;
        if (list != null && !list.isEmpty() && viewLayoutPosition <= this.f1082a.size() - 1 && viewLayoutPosition > -1) {
            a aVar = (a) this.f1082a.get(viewLayoutPosition);
            if (!aVar.isShowSuspension()) {
                return;
            }
            if (viewLayoutPosition == 0) {
                rect.set(0, this.f1085d, 0, 0);
            } else if (aVar.getSuspensionTag() != null && !aVar.getSuspensionTag().equals(((a) this.f1082a.get(viewLayoutPosition - 1)).getSuspensionTag())) {
                rect.set(0, this.f1085d, 0, 0);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int viewLayoutPosition = layoutParams.getViewLayoutPosition() - getHeaderViewCount();
            List<? extends a> list = this.f1082a;
            if (list != null && !list.isEmpty() && viewLayoutPosition <= this.f1082a.size() - 1 && viewLayoutPosition >= 0 && ((a) this.f1082a.get(viewLayoutPosition)).isShowSuspension() && viewLayoutPosition > -1) {
                if (viewLayoutPosition == 0) {
                    drawTitleArea(canvas, paddingLeft, width, childAt, layoutParams, viewLayoutPosition);
                } else if (((a) this.f1082a.get(viewLayoutPosition)).getSuspensionTag() != null && !((a) this.f1082a.get(viewLayoutPosition)).getSuspensionTag().equals(((a) this.f1082a.get(viewLayoutPosition - 1)).getSuspensionTag())) {
                    drawTitleArea(canvas, paddingLeft, width, childAt, layoutParams, viewLayoutPosition);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDrawOver(Canvas r12, android.support.v7.widget.RecyclerView r13, android.support.v7.widget.RecyclerView.State r14) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.view.suspension.SuspensionDecoration.onDrawOver(android.graphics.Canvas, android.support.v7.widget.RecyclerView, android.support.v7.widget.RecyclerView$State):void");
    }
}
