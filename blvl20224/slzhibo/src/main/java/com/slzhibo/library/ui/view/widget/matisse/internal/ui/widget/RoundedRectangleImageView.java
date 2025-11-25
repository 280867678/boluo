package com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class RoundedRectangleImageView extends AppCompatImageView {

    /* renamed from: b  reason: collision with root package name */
    public float f5421b;

    /* renamed from: c  reason: collision with root package name */
    public Path f5422c;

    /* renamed from: d  reason: collision with root package name */
    public RectF f5423d;

    public RoundedRectangleImageView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f5421b = context.getResources().getDisplayMetrics().density * 2.0f;
        this.f5422c = new Path();
        this.f5423d = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.clipPath(this.f5422c);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.f5423d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.f5422c;
        RectF rectF = this.f5423d;
        float f2 = this.f5421b;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
    }

    public RoundedRectangleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public RoundedRectangleImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }
}
