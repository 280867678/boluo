package com.blmvl.blvl.view.suspension;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: classes.dex */
public class SuspensionDecoration extends RecyclerView.ItemDecoration {
    public static int COLOR_TITLE_BG = Color.parseColor("#11000000");
    public static int COLOR_TITLE_FONT = Color.parseColor("#666666");
    public static int mTitleFontSize;
    public List<? extends ISuspensionInterface> mDatas;
    public LayoutInflater mInflater;
    public int mTitleHeight;
    public int mHeaderViewCount = 0;
    public Paint mPaint = new Paint();
    public Rect mBounds = new Rect();

    public SuspensionDecoration(Context context, List<? extends ISuspensionInterface> list) {
        this.mDatas = list;
        this.mTitleHeight = (int) TypedValue.applyDimension(1, 25.0f, context.getResources().getDisplayMetrics());
        mTitleFontSize = (int) TypedValue.applyDimension(2, 12.0f, context.getResources().getDisplayMetrics());
        this.mPaint.setTextSize(mTitleFontSize);
        this.mPaint.setAntiAlias(true);
        this.mInflater = LayoutInflater.from(context);
    }

    private void drawTitleArea(Canvas canvas, int i2, int i3, View view, RecyclerView.LayoutParams layoutParams, int i4) {
        this.mPaint.setColor(COLOR_TITLE_BG);
        canvas.drawRect(i2, (view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.mTitleHeight, i3, view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, this.mPaint);
        this.mPaint.setColor(COLOR_TITLE_FONT);
        this.mPaint.getTextBounds(((ISuspensionInterface) this.mDatas.get(i4)).getSuspensionTag(), 0, ((ISuspensionInterface) this.mDatas.get(i4)).getSuspensionTag().length(), this.mBounds);
        canvas.drawText(((ISuspensionInterface) this.mDatas.get(i4)).getSuspensionTag(), view.getPaddingLeft() + 30, (view.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((this.mTitleHeight / 2) - (this.mBounds.height() / 2)), this.mPaint);
    }

    public int getHeaderViewCount() {
        return this.mHeaderViewCount;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition() - getHeaderViewCount();
        List<? extends ISuspensionInterface> list = this.mDatas;
        if (list != null && !list.isEmpty() && viewLayoutPosition <= this.mDatas.size() - 1 && viewLayoutPosition > -1) {
            ISuspensionInterface iSuspensionInterface = (ISuspensionInterface) this.mDatas.get(viewLayoutPosition);
            if (!iSuspensionInterface.isShowSuspension()) {
                return;
            }
            if (viewLayoutPosition == 0) {
                rect.set(0, this.mTitleHeight, 0, 0);
            } else if (iSuspensionInterface.getSuspensionTag() != null && !iSuspensionInterface.getSuspensionTag().equals(((ISuspensionInterface) this.mDatas.get(viewLayoutPosition - 1)).getSuspensionTag())) {
                rect.set(0, this.mTitleHeight, 0, 0);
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
            List<? extends ISuspensionInterface> list = this.mDatas;
            if (list != null && !list.isEmpty() && viewLayoutPosition <= this.mDatas.size() - 1 && viewLayoutPosition >= 0 && ((ISuspensionInterface) this.mDatas.get(viewLayoutPosition)).isShowSuspension() && viewLayoutPosition > -1) {
                if (viewLayoutPosition == 0) {
                    drawTitleArea(canvas, paddingLeft, width, childAt, layoutParams, viewLayoutPosition);
                } else if (((ISuspensionInterface) this.mDatas.get(viewLayoutPosition)).getSuspensionTag() != null && !((ISuspensionInterface) this.mDatas.get(viewLayoutPosition)).getSuspensionTag().equals(((ISuspensionInterface) this.mDatas.get(viewLayoutPosition - 1)).getSuspensionTag())) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.blmvl.blvl.view.suspension.SuspensionDecoration.onDrawOver(android.graphics.Canvas, android.support.v7.widget.RecyclerView, android.support.v7.widget.RecyclerView$State):void");
    }

    public SuspensionDecoration setColorTitleBg(int i2) {
        COLOR_TITLE_BG = i2;
        return this;
    }

    public SuspensionDecoration setColorTitleFont(int i2) {
        COLOR_TITLE_FONT = i2;
        return this;
    }

    public SuspensionDecoration setHeaderViewCount(int i2) {
        this.mHeaderViewCount = i2;
        return this;
    }

    public SuspensionDecoration setTitleFontSize(int i2) {
        this.mPaint.setTextSize(i2);
        return this;
    }

    public SuspensionDecoration setmDatas(List<? extends ISuspensionInterface> list) {
        this.mDatas = list;
        return this;
    }

    public SuspensionDecoration setmTitleHeight(int i2) {
        this.mTitleHeight = i2;
        return this;
    }
}
