package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.b.a;
import java.util.List;

/* loaded from: classes2.dex */
public class DrawablePagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public int f4908b;

    /* renamed from: c  reason: collision with root package name */
    public Drawable f4909c;

    /* renamed from: f  reason: collision with root package name */
    public float f4912f;

    /* renamed from: g  reason: collision with root package name */
    public float f4913g;

    /* renamed from: h  reason: collision with root package name */
    public float f4914h;

    /* renamed from: i  reason: collision with root package name */
    public float f4915i;
    public List<a> j;

    /* renamed from: d  reason: collision with root package name */
    public Interpolator f4910d = new LinearInterpolator();

    /* renamed from: e  reason: collision with root package name */
    public Interpolator f4911e = new LinearInterpolator();
    public Rect k = new Rect();

    public DrawablePagerIndicator(Context context) {
        super(context);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void a(List<a> list) {
        this.j = list;
    }

    public float getDrawableHeight() {
        return this.f4912f;
    }

    public float getDrawableWidth() {
        return this.f4913g;
    }

    public Interpolator getEndInterpolator() {
        return this.f4911e;
    }

    public Drawable getIndicatorDrawable() {
        return this.f4909c;
    }

    public int getMode() {
        return this.f4908b;
    }

    public Interpolator getStartInterpolator() {
        return this.f4910d;
    }

    public float getXOffset() {
        return this.f4915i;
    }

    public float getYOffset() {
        return this.f4914h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = this.f4909c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list;
        float f3;
        float f4;
        float f5;
        float f6;
        if (this.f4909c != null && (list = this.j) != null && !list.isEmpty()) {
            a a2 = e.t.a.h.f.k.u.a.a(this.j, i2);
            a a3 = e.t.a.h.f.k.u.a.a(this.j, i2 + 1);
            int i4 = this.f4908b;
            if (i4 == 0) {
                float f7 = this.f4915i;
                f6 = a2.f13616a + f7;
                f5 = a3.f13616a + f7;
                f3 = a2.f13618c - f7;
                f4 = a3.f13618c - f7;
                Rect rect = this.k;
                rect.top = (int) this.f4914h;
                rect.bottom = (int) (getHeight() - this.f4914h);
            } else if (i4 == 1) {
                float f8 = this.f4915i;
                f6 = a2.f13620e + f8;
                f5 = a3.f13620e + f8;
                f3 = a2.f13622g - f8;
                f4 = a3.f13622g - f8;
                Rect rect2 = this.k;
                float f9 = this.f4914h;
                rect2.top = (int) (a2.f13621f - f9);
                rect2.bottom = (int) (a2.f13623h + f9);
            } else {
                f6 = a2.f13616a + ((a2.b() - this.f4913g) / 2.0f);
                f5 = a3.f13616a + ((a3.b() - this.f4913g) / 2.0f);
                f3 = ((a2.b() + this.f4913g) / 2.0f) + a2.f13616a;
                f4 = ((a3.b() + this.f4913g) / 2.0f) + a3.f13616a;
                this.k.top = (int) ((getHeight() - this.f4912f) - this.f4914h);
                this.k.bottom = (int) (getHeight() - this.f4914h);
            }
            this.k.left = (int) (f6 + ((f5 - f6) * this.f4910d.getInterpolation(f2)));
            this.k.right = (int) (f3 + ((f4 - f3) * this.f4911e.getInterpolation(f2)));
            this.f4909c.setBounds(this.k);
            invalidate();
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageSelected(int i2) {
    }

    public void setDrawableHeight(float f2) {
        this.f4912f = f2;
    }

    public void setDrawableWidth(float f2) {
        this.f4913g = f2;
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f4911e = interpolator;
    }

    public void setIndicatorDrawable(Drawable drawable) {
        this.f4909c = drawable;
    }

    public void setMode(int i2) {
        if (i2 == 2 || i2 == 0 || i2 == 1) {
            this.f4908b = i2;
            return;
        }
        throw new IllegalArgumentException("mode " + i2 + " not supported.");
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f4910d = interpolator;
    }

    public void setXOffset(float f2) {
        this.f4915i = f2;
    }

    public void setYOffset(float f2) {
        this.f4914h = f2;
    }
}
