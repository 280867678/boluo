package com.comod.view.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import e.f.b.a.e.b;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.b.a;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class LinePagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public int f1134b;

    /* renamed from: e  reason: collision with root package name */
    public float f1137e;

    /* renamed from: f  reason: collision with root package name */
    public float f1138f;

    /* renamed from: g  reason: collision with root package name */
    public float f1139g;

    /* renamed from: h  reason: collision with root package name */
    public float f1140h;

    /* renamed from: i  reason: collision with root package name */
    public float f1141i;
    public Paint j;
    public List<a> k;
    public List<Integer> l;

    /* renamed from: c  reason: collision with root package name */
    public Interpolator f1135c = new LinearInterpolator();

    /* renamed from: d  reason: collision with root package name */
    public Interpolator f1136d = new LinearInterpolator();
    public RectF m = new RectF();

    public LinePagerIndicator(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.j = new Paint(1);
        this.j.setStyle(Paint.Style.FILL);
        this.f1138f = b.a(context, 3.0d);
        this.f1140h = b.a(context, 10.0d);
    }

    public List<Integer> getColors() {
        return this.l;
    }

    public Interpolator getEndInterpolator() {
        return this.f1136d;
    }

    public float getLineHeight() {
        return this.f1138f;
    }

    public float getLineWidth() {
        return this.f1140h;
    }

    public int getMode() {
        return this.f1134b;
    }

    public Paint getPaint() {
        return this.j;
    }

    public float getRoundRadius() {
        return this.f1141i;
    }

    public Interpolator getStartInterpolator() {
        return this.f1135c;
    }

    public float getXOffset() {
        return this.f1139g;
    }

    public float getYOffset() {
        return this.f1137e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.m;
        float f2 = this.f1141i;
        canvas.drawRoundRect(rectF, f2, f2, this.j);
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i4;
        List<a> list = this.k;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.l;
            if (list2 != null && list2.size() > 0) {
                this.j.setColor(e.f.b.a.e.a.a(f2, this.l.get(Math.abs(i2) % this.l.size()).intValue(), this.l.get(Math.abs(i2 + 1) % this.l.size()).intValue()));
            }
            a a2 = e.f.b.a.a.a(this.k, i2);
            a a3 = e.f.b.a.a.a(this.k, i2 + 1);
            int i5 = this.f1134b;
            if (i5 == 0) {
                f7 = this.f1139g;
                f6 = a2.f8777a + f7;
                f5 = a3.f8777a + f7;
                f3 = a2.f8779c - f7;
                i4 = a3.f8779c;
            } else if (i5 == 1) {
                f7 = this.f1139g;
                f6 = a2.f8781e + f7;
                f5 = a3.f8781e + f7;
                f3 = a2.f8783g - f7;
                i4 = a3.f8783g;
            } else {
                f6 = a2.f8777a + ((a2.b() - this.f1140h) / 2.0f);
                f5 = a3.f8777a + ((a3.b() - this.f1140h) / 2.0f);
                f3 = ((a2.b() + this.f1140h) / 2.0f) + a2.f8777a;
                f4 = ((a3.b() + this.f1140h) / 2.0f) + a3.f8777a;
                this.m.left = f6 + ((f5 - f6) * this.f1135c.getInterpolation(f2));
                this.m.right = f3 + ((f4 - f3) * this.f1136d.getInterpolation(f2));
                this.m.top = (getHeight() - this.f1138f) - this.f1137e;
                this.m.bottom = getHeight() - this.f1137e;
                invalidate();
            }
            f4 = i4 - f7;
            this.m.left = f6 + ((f5 - f6) * this.f1135c.getInterpolation(f2));
            this.m.right = f3 + ((f4 - f3) * this.f1136d.getInterpolation(f2));
            this.m.top = (getHeight() - this.f1138f) - this.f1137e;
            this.m.bottom = getHeight() - this.f1137e;
            invalidate();
        }
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageSelected(int i2) {
    }

    public void setColors(Integer... numArr) {
        this.l = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f1136d = interpolator;
        if (this.f1136d == null) {
            this.f1136d = new LinearInterpolator();
        }
    }

    public void setLineHeight(float f2) {
        this.f1138f = f2;
    }

    public void setLineWidth(float f2) {
        this.f1140h = f2;
    }

    public void setMode(int i2) {
        if (i2 == 2 || i2 == 0 || i2 == 1) {
            this.f1134b = i2;
            return;
        }
        throw new IllegalArgumentException("mode " + i2 + " not supported.");
    }

    public void setRoundRadius(float f2) {
        this.f1141i = f2;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f1135c = interpolator;
        if (this.f1135c == null) {
            this.f1135c = new LinearInterpolator();
        }
    }

    public void setXOffset(float f2) {
        this.f1139g = f2;
    }

    public void setYOffset(float f2) {
        this.f1137e = f2;
    }

    @Override // e.f.b.a.e.c.a.c
    public void a(List<a> list) {
        this.k = list;
    }
}
