package com.comod.view.magicindicator.ext.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.b.a;
import java.util.List;

/* loaded from: classes.dex */
public class CommonPagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public int f1180b;

    /* renamed from: c  reason: collision with root package name */
    public Drawable f1181c;

    /* renamed from: f  reason: collision with root package name */
    public float f1184f;

    /* renamed from: g  reason: collision with root package name */
    public float f1185g;

    /* renamed from: h  reason: collision with root package name */
    public float f1186h;

    /* renamed from: i  reason: collision with root package name */
    public float f1187i;
    public List<a> j;

    /* renamed from: d  reason: collision with root package name */
    public Interpolator f1182d = new LinearInterpolator();

    /* renamed from: e  reason: collision with root package name */
    public Interpolator f1183e = new LinearInterpolator();
    public Rect k = new Rect();

    public CommonPagerIndicator(Context context) {
        super(context);
    }

    @Override // e.f.b.a.e.c.a.c
    public void a(List<a> list) {
        this.j = list;
    }

    public float getDrawableHeight() {
        return this.f1184f;
    }

    public float getDrawableWidth() {
        return this.f1185g;
    }

    public Interpolator getEndInterpolator() {
        return this.f1183e;
    }

    public Drawable getIndicatorDrawable() {
        return this.f1181c;
    }

    public int getMode() {
        return this.f1180b;
    }

    public Interpolator getStartInterpolator() {
        return this.f1182d;
    }

    public float getXOffset() {
        return this.f1187i;
    }

    public float getYOffset() {
        return this.f1186h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = this.f1181c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list;
        float f3;
        float f4;
        float f5;
        float f6;
        if (this.f1181c != null && (list = this.j) != null && !list.isEmpty()) {
            a a2 = e.f.b.a.a.a(this.j, i2);
            a a3 = e.f.b.a.a.a(this.j, i2 + 1);
            int i4 = this.f1180b;
            if (i4 == 0) {
                float f7 = this.f1187i;
                f6 = a2.f8777a + f7;
                f5 = a3.f8777a + f7;
                f3 = a2.f8779c - f7;
                f4 = a3.f8779c - f7;
                Rect rect = this.k;
                rect.top = (int) this.f1186h;
                rect.bottom = (int) (getHeight() - this.f1186h);
            } else if (i4 == 1) {
                float f8 = this.f1187i;
                f6 = a2.f8781e + f8;
                f5 = a3.f8781e + f8;
                f3 = a2.f8783g - f8;
                f4 = a3.f8783g - f8;
                Rect rect2 = this.k;
                float f9 = this.f1186h;
                rect2.top = (int) (a2.f8782f - f9);
                rect2.bottom = (int) (a2.f8784h + f9);
            } else {
                f6 = a2.f8777a + ((a2.b() - this.f1185g) / 2.0f);
                f5 = a3.f8777a + ((a3.b() - this.f1185g) / 2.0f);
                f3 = ((a2.b() + this.f1185g) / 2.0f) + a2.f8777a;
                f4 = ((a3.b() + this.f1185g) / 2.0f) + a3.f8777a;
                this.k.top = (int) ((getHeight() - this.f1184f) - this.f1186h);
                this.k.bottom = (int) (getHeight() - this.f1186h);
            }
            this.k.left = (int) (f6 + ((f5 - f6) * this.f1182d.getInterpolation(f2)));
            this.k.right = (int) (f3 + ((f4 - f3) * this.f1183e.getInterpolation(f2)));
            this.f1181c.setBounds(this.k);
            invalidate();
        }
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageSelected(int i2) {
    }

    public void setDrawableHeight(float f2) {
        this.f1184f = f2;
    }

    public void setDrawableWidth(float f2) {
        this.f1185g = f2;
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f1183e = interpolator;
    }

    public void setIndicatorDrawable(Drawable drawable) {
        this.f1181c = drawable;
    }

    public void setMode(int i2) {
        if (i2 == 2 || i2 == 0 || i2 == 1) {
            this.f1180b = i2;
            return;
        }
        throw new IllegalArgumentException("mode " + i2 + " not supported.");
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f1182d = interpolator;
    }

    public void setXOffset(float f2) {
        this.f1187i = f2;
    }

    public void setYOffset(float f2) {
        this.f1186h = f2;
    }
}
