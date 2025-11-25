package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import e.t.a.h.f.k.u.e.b;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.b.a;
import java.util.List;

/* loaded from: classes2.dex */
public class WrapPagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public int f5289b;

    /* renamed from: c  reason: collision with root package name */
    public int f5290c;

    /* renamed from: d  reason: collision with root package name */
    public int f5291d;

    /* renamed from: e  reason: collision with root package name */
    public float f5292e;

    /* renamed from: h  reason: collision with root package name */
    public List<a> f5295h;

    /* renamed from: i  reason: collision with root package name */
    public Paint f5296i;
    public boolean k;

    /* renamed from: f  reason: collision with root package name */
    public Interpolator f5293f = new LinearInterpolator();

    /* renamed from: g  reason: collision with root package name */
    public Interpolator f5294g = new LinearInterpolator();
    public RectF j = new RectF();

    public WrapPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f5296i = new Paint(1);
        this.f5296i.setStyle(Paint.Style.FILL);
        this.f5289b = b.a(context, 6.0d);
        this.f5290c = b.a(context, 10.0d);
    }

    public Interpolator getEndInterpolator() {
        return this.f5294g;
    }

    public int getFillColor() {
        return this.f5291d;
    }

    public int getHorizontalPadding() {
        return this.f5290c;
    }

    public Paint getPaint() {
        return this.f5296i;
    }

    public float getRoundRadius() {
        return this.f5292e;
    }

    public Interpolator getStartInterpolator() {
        return this.f5293f;
    }

    public int getVerticalPadding() {
        return this.f5289b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f5296i.setColor(this.f5291d);
        RectF rectF = this.j;
        float f2 = this.f5292e;
        canvas.drawRoundRect(rectF, f2, f2, this.f5296i);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f5295h;
        if (list != null && !list.isEmpty()) {
            a a2 = e.t.a.h.f.k.u.a.a(this.f5295h, i2);
            a a3 = e.t.a.h.f.k.u.a.a(this.f5295h, i2 + 1);
            RectF rectF = this.j;
            int i4 = a2.f13620e;
            rectF.left = (i4 - this.f5290c) + ((a3.f13620e - i4) * this.f5294g.getInterpolation(f2));
            RectF rectF2 = this.j;
            rectF2.top = a2.f13621f - this.f5289b;
            int i5 = a2.f13622g;
            rectF2.right = this.f5290c + i5 + ((a3.f13622g - i5) * this.f5293f.getInterpolation(f2));
            RectF rectF3 = this.j;
            rectF3.bottom = a2.f13623h + this.f5289b;
            if (!this.k) {
                this.f5292e = rectF3.height() / 2.0f;
            }
            invalidate();
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageSelected(int i2) {
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f5294g = interpolator;
        if (this.f5294g == null) {
            this.f5294g = new LinearInterpolator();
        }
    }

    public void setFillColor(int i2) {
        this.f5291d = i2;
    }

    public void setHorizontalPadding(int i2) {
        this.f5290c = i2;
    }

    public void setRoundRadius(float f2) {
        this.f5292e = f2;
        this.k = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f5293f = interpolator;
        if (this.f5293f == null) {
            this.f5293f = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i2) {
        this.f5289b = i2;
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void a(List<a> list) {
        this.f5295h = list;
    }
}
