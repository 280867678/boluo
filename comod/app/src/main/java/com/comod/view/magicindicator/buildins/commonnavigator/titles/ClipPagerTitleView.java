package com.comod.view.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import e.f.b.a.e.c.a.b;

/* loaded from: classes.dex */
public class ClipPagerTitleView extends View implements b {

    /* renamed from: b  reason: collision with root package name */
    public String f1164b;

    /* renamed from: c  reason: collision with root package name */
    public int f1165c;

    /* renamed from: d  reason: collision with root package name */
    public int f1166d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1167e;

    /* renamed from: f  reason: collision with root package name */
    public float f1168f;

    /* renamed from: g  reason: collision with root package name */
    public Paint f1169g;

    /* renamed from: h  reason: collision with root package name */
    public Rect f1170h = new Rect();

    public ClipPagerTitleView(Context context) {
        super(context);
        a(context);
    }

    @Override // e.f.b.a.e.c.a.d
    public void a(int i2, int i3) {
    }

    public final void a(Context context) {
        int a2 = e.f.b.a.e.b.a(context, 16.0d);
        this.f1169g = new Paint(1);
        this.f1169g.setTextSize(a2);
        int a3 = e.f.b.a.e.b.a(context, 10.0d);
        setPadding(a3, 0, a3, 0);
    }

    public final int b(int i2) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f1170h.width() + getPaddingLeft() + getPaddingRight();
        }
        return Math.min(this.f1170h.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    @Override // e.f.b.a.e.c.a.d
    public void b(int i2, int i3) {
    }

    public int getClipColor() {
        return this.f1166d;
    }

    @Override // e.f.b.a.e.c.a.b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f1169g.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // e.f.b.a.e.c.a.b
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.f1170h.width() / 2);
    }

    @Override // e.f.b.a.e.c.a.b
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.f1170h.width() / 2);
    }

    @Override // e.f.b.a.e.c.a.b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f1169g.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.f1164b;
    }

    public int getTextColor() {
        return this.f1165c;
    }

    public float getTextSize() {
        return this.f1169g.getTextSize();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint.FontMetrics fontMetrics = this.f1169g.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f1169g.setColor(this.f1165c);
        float width = (getWidth() - this.f1170h.width()) / 2;
        float f2 = height;
        canvas.drawText(this.f1164b, width, f2, this.f1169g);
        canvas.save();
        if (this.f1167e) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.f1168f, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.f1168f), 0.0f, getWidth(), getHeight());
        }
        this.f1169g.setColor(this.f1166d);
        canvas.drawText(this.f1164b, width, f2, this.f1169g);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        a();
        setMeasuredDimension(b(i2), a(i3));
    }

    public void setClipColor(int i2) {
        this.f1166d = i2;
        invalidate();
    }

    public void setText(String str) {
        this.f1164b = str;
        requestLayout();
    }

    public void setTextColor(int i2) {
        this.f1165c = i2;
        invalidate();
    }

    public void setTextSize(float f2) {
        this.f1169g.setTextSize(f2);
        requestLayout();
    }

    public final int a(int i2) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f1170h.height() + getPaddingTop() + getPaddingBottom();
        }
        return Math.min(this.f1170h.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    @Override // e.f.b.a.e.c.a.d
    public void b(int i2, int i3, float f2, boolean z) {
        this.f1167e = !z;
        this.f1168f = 1.0f - f2;
        invalidate();
    }

    @Override // e.f.b.a.e.c.a.d
    public void a(int i2, int i3, float f2, boolean z) {
        this.f1167e = z;
        this.f1168f = f2;
        invalidate();
    }

    public final void a() {
        Paint paint = this.f1169g;
        String str = this.f1164b;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f1170h);
    }
}
