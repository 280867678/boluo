package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import e.t.a.h.f.k.u.e.c.a.b;

/* loaded from: classes2.dex */
public class ClipPagerTitleView extends View implements b {

    /* renamed from: b  reason: collision with root package name */
    public String f5297b;

    /* renamed from: c  reason: collision with root package name */
    public int f5298c;

    /* renamed from: d  reason: collision with root package name */
    public int f5299d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5300e;

    /* renamed from: f  reason: collision with root package name */
    public float f5301f;

    /* renamed from: g  reason: collision with root package name */
    public Paint f5302g;

    /* renamed from: h  reason: collision with root package name */
    public Rect f5303h = new Rect();

    public ClipPagerTitleView(Context context) {
        super(context);
        a(context);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void a(int i2, int i3) {
    }

    public final void a(Context context) {
        int a2 = e.t.a.h.f.k.u.e.b.a(context, 16.0d);
        this.f5302g = new Paint(1);
        this.f5302g.setTextSize(a2);
        int a3 = e.t.a.h.f.k.u.e.b.a(context, 10.0d);
        setPadding(a3, 0, a3, 0);
    }

    public final int b(int i2) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f5303h.width() + getPaddingLeft() + getPaddingRight();
        }
        return Math.min(this.f5303h.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void b(int i2, int i3) {
    }

    public int getClipColor() {
        return this.f5299d;
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f5302g.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.f5303h.width() / 2);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.f5303h.width() / 2);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f5302g.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.f5297b;
    }

    public int getTextColor() {
        return this.f5298c;
    }

    public float getTextSize() {
        return this.f5302g.getTextSize();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint.FontMetrics fontMetrics = this.f5302g.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f5302g.setColor(this.f5298c);
        float width = (getWidth() - this.f5303h.width()) / 2;
        float f2 = height;
        canvas.drawText(this.f5297b, width, f2, this.f5302g);
        canvas.save();
        if (this.f5300e) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.f5301f, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.f5301f), 0.0f, getWidth(), getHeight());
        }
        this.f5302g.setColor(this.f5299d);
        canvas.drawText(this.f5297b, width, f2, this.f5302g);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        a();
        setMeasuredDimension(b(i2), a(i3));
    }

    public void setClipColor(int i2) {
        this.f5299d = i2;
        invalidate();
    }

    public void setText(String str) {
        this.f5297b = str;
        requestLayout();
    }

    public void setTextColor(int i2) {
        this.f5298c = i2;
        invalidate();
    }

    public void setTextSize(float f2) {
        this.f5302g.setTextSize(f2);
        requestLayout();
    }

    public final int a(int i2) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f5303h.height() + getPaddingTop() + getPaddingBottom();
        }
        return Math.min(this.f5303h.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void b(int i2, int i3, float f2, boolean z) {
        this.f5300e = !z;
        this.f5301f = 1.0f - f2;
        invalidate();
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void a(int i2, int i3, float f2, boolean z) {
        this.f5300e = z;
        this.f5301f = f2;
        invalidate();
    }

    public final void a() {
        Paint paint = this.f5302g;
        String str = this.f5297b;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f5303h);
    }
}
