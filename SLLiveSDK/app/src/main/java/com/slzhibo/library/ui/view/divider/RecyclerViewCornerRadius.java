package com.slzhibo.library.ui.view.divider;

import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
//import android.support.v7.widget.RecyclerView;
import android.view.ViewTreeObserver;

import androidx.recyclerview.widget.RecyclerView;

public class RecyclerViewCornerRadius extends RecyclerView.ItemDecoration {
    private int bottomLeftRadius = 0;
    private int bottomRightRadius = 0;
    private Path path;
    private RectF rectF;
    private int topLeftRadius = 0;
    private int topRightRadius = 0;

    public void setRecyclerViewRoundRect(final RecyclerView recyclerView) {
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            /* class com.slzhibo.library.ui.view.divider.RecyclerViewCornerRadius.AnonymousClass1 */

            public void onGlobalLayout() {
                RecyclerViewCornerRadius.this.rectF = new RectF(0.0f, 0.0f, (float) recyclerView.getMeasuredWidth(), (float) recyclerView.getMeasuredHeight());
                RecyclerViewCornerRadius.this.path = new Path();
                RecyclerViewCornerRadius.this.path.reset();
                RecyclerViewCornerRadius.this.path.addRoundRect(RecyclerViewCornerRadius.this.rectF, new float[]{(float) RecyclerViewCornerRadius.this.topLeftRadius, (float) RecyclerViewCornerRadius.this.topLeftRadius, (float) RecyclerViewCornerRadius.this.topRightRadius, (float) RecyclerViewCornerRadius.this.topRightRadius, (float) RecyclerViewCornerRadius.this.bottomLeftRadius, (float) RecyclerViewCornerRadius.this.bottomLeftRadius, 0.0f, 0.0f}, Path.Direction.CCW);
                recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    public void setRecyclerViewAllRoundRect(final RecyclerView recyclerView) {
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            /* class com.slzhibo.library.ui.view.divider.RecyclerViewCornerRadius.AnonymousClass2 */

            public void onGlobalLayout() {
                RecyclerViewCornerRadius.this.rectF = new RectF(0.0f, 0.0f, (float) recyclerView.getMeasuredWidth(), (float) recyclerView.getMeasuredHeight());
                RecyclerViewCornerRadius.this.path = new Path();
                RecyclerViewCornerRadius.this.path.reset();
                RecyclerViewCornerRadius.this.path.addRoundRect(RecyclerViewCornerRadius.this.rectF, new float[]{(float) RecyclerViewCornerRadius.this.topLeftRadius, (float) RecyclerViewCornerRadius.this.topLeftRadius, (float) RecyclerViewCornerRadius.this.topRightRadius, (float) RecyclerViewCornerRadius.this.topRightRadius, (float) RecyclerViewCornerRadius.this.bottomLeftRadius, (float) RecyclerViewCornerRadius.this.bottomLeftRadius, (float) RecyclerViewCornerRadius.this.bottomRightRadius, (float) RecyclerViewCornerRadius.this.bottomRightRadius}, Path.Direction.CCW);
                recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    public void setCornerRadius(int i) {
        this.topLeftRadius = i;
        this.topRightRadius = i;
        this.bottomLeftRadius = i;
        this.bottomRightRadius = i;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        canvas.clipRect(this.rectF);
        if (Build.VERSION.SDK_INT >= 28) {
            canvas.clipPath(this.path);
        } else {
            canvas.clipPath(this.path, Region.Op.REPLACE);
        }
    }
}
