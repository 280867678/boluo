package com.comod.view.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import e.f.b.a.e.b;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.b.a;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class BezierPagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public List<a> f1118b;

    /* renamed from: c  reason: collision with root package name */
    public float f1119c;

    /* renamed from: d  reason: collision with root package name */
    public float f1120d;

    /* renamed from: e  reason: collision with root package name */
    public float f1121e;

    /* renamed from: f  reason: collision with root package name */
    public float f1122f;

    /* renamed from: g  reason: collision with root package name */
    public float f1123g;

    /* renamed from: h  reason: collision with root package name */
    public float f1124h;

    /* renamed from: i  reason: collision with root package name */
    public float f1125i;
    public Paint j;
    public List<Integer> l;
    public Path k = new Path();
    public Interpolator m = new AccelerateInterpolator();
    public Interpolator n = new DecelerateInterpolator();

    public BezierPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.j = new Paint(1);
        this.j.setStyle(Paint.Style.FILL);
        this.f1124h = b.a(context, 3.5d);
        this.f1125i = b.a(context, 2.0d);
        this.f1123g = b.a(context, 1.5d);
    }

    public float getMaxCircleRadius() {
        return this.f1124h;
    }

    public float getMinCircleRadius() {
        return this.f1125i;
    }

    public float getYOffset() {
        return this.f1123g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f1120d, (getHeight() - this.f1123g) - this.f1124h, this.f1119c, this.j);
        canvas.drawCircle(this.f1122f, (getHeight() - this.f1123g) - this.f1124h, this.f1121e, this.j);
        a(canvas);
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f1118b;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.l;
            if (list2 != null && list2.size() > 0) {
                this.j.setColor(e.f.b.a.e.a.a(f2, this.l.get(Math.abs(i2) % this.l.size()).intValue(), this.l.get(Math.abs(i2 + 1) % this.l.size()).intValue()));
            }
            a a2 = e.f.b.a.a.a(this.f1118b, i2);
            a a3 = e.f.b.a.a.a(this.f1118b, i2 + 1);
            int i4 = a2.f8777a;
            float f3 = i4 + ((a2.f8779c - i4) / 2);
            int i5 = a3.f8777a;
            float f4 = (i5 + ((a3.f8779c - i5) / 2)) - f3;
            this.f1120d = (this.m.getInterpolation(f2) * f4) + f3;
            this.f1122f = f3 + (f4 * this.n.getInterpolation(f2));
            float f5 = this.f1124h;
            this.f1119c = f5 + ((this.f1125i - f5) * this.n.getInterpolation(f2));
            float f6 = this.f1125i;
            this.f1121e = f6 + ((this.f1124h - f6) * this.m.getInterpolation(f2));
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
        this.n = interpolator;
        if (this.n == null) {
            this.n = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f2) {
        this.f1124h = f2;
    }

    public void setMinCircleRadius(float f2) {
        this.f1125i = f2;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.m = interpolator;
        if (this.m == null) {
            this.m = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f2) {
        this.f1123g = f2;
    }

    public final void a(Canvas canvas) {
        this.k.reset();
        float height = (getHeight() - this.f1123g) - this.f1124h;
        this.k.moveTo(this.f1122f, height);
        this.k.lineTo(this.f1122f, height - this.f1121e);
        Path path = this.k;
        float f2 = this.f1122f;
        float f3 = this.f1120d;
        path.quadTo(f2 + ((f3 - f2) / 2.0f), height, f3, height - this.f1119c);
        this.k.lineTo(this.f1120d, this.f1119c + height);
        Path path2 = this.k;
        float f4 = this.f1122f;
        path2.quadTo(((this.f1120d - f4) / 2.0f) + f4, height, f4, this.f1121e + height);
        this.k.close();
        canvas.drawPath(this.k, this.j);
    }

    @Override // e.f.b.a.e.c.a.c
    public void a(List<a> list) {
        this.f1118b = list;
    }
}
