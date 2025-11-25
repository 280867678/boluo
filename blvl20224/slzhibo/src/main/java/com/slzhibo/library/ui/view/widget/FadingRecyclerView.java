package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class FadingRecyclerView extends RecyclerView {

    /* renamed from: b  reason: collision with root package name */
    public Paint f4916b;

    /* renamed from: c  reason: collision with root package name */
    public int f4917c;

    /* renamed from: d  reason: collision with root package name */
    public int f4918d;

    /* renamed from: e  reason: collision with root package name */
    public int f4919e = 50;

    public FadingRecyclerView(Context context) {
        super(context);
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        this.f4916b = new Paint();
        this.f4916b.setAntiAlias(true);
        this.f4916b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(0.0f, 0.0f, this.f4918d, this.f4917c, null, 31);
        super.draw(canvas);
        canvas.drawRect(0.0f, 0.0f, this.f4918d, this.f4917c, this.f4916b);
        canvas.restore();
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f4917c = i3;
        this.f4918d = i2;
        int i6 = this.f4917c;
        this.f4916b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i6 / 2.0f, new int[]{0, -16777216, -16777216}, new float[]{0.0f, this.f4919e / (i6 / 2.0f), 1.0f}, Shader.TileMode.MIRROR));
    }

    public void setSpanPixel(int i2) {
        this.f4919e = i2;
    }

    public FadingRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public FadingRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context, attributeSet);
    }
}
