package com.comod.view.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import e.f.b.a.e.b;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.b.a;
import java.util.List;

/* loaded from: classes.dex */
public class DotPagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public List<a> f1126b;

    /* renamed from: c  reason: collision with root package name */
    public float f1127c;

    /* renamed from: d  reason: collision with root package name */
    public float f1128d;

    /* renamed from: e  reason: collision with root package name */
    public float f1129e;

    /* renamed from: f  reason: collision with root package name */
    public float f1130f;

    /* renamed from: g  reason: collision with root package name */
    public float f1131g;

    /* renamed from: h  reason: collision with root package name */
    public float f1132h;

    /* renamed from: i  reason: collision with root package name */
    public float f1133i;
    public float j;
    public float k;
    public float l;
    public Paint m;
    public Interpolator n = new AccelerateInterpolator();
    public Interpolator o = new DecelerateInterpolator();
    public boolean p;
    public int q;

    public DotPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.m = new Paint(1);
        this.m.setStyle(Paint.Style.FILL);
        this.k = b.a(context, 6.0d);
        this.l = b.a(context, 3.0d);
    }

    public int getColor() {
        return this.q;
    }

    public float getMaxCircleRadius() {
        return this.k;
    }

    public float getMinCircleRadius() {
        return this.l;
    }

    public float getXOffset() {
        return this.j;
    }

    public float getYOffset() {
        return this.f1133i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.m.setColor(this.q);
        canvas.drawCircle(this.f1128d - this.j, this.f1131g + this.f1133i, this.f1127c, this.m);
        canvas.drawCircle(this.f1130f - this.j, this.f1132h + this.f1133i, this.f1129e, this.m);
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f1126b;
        if (list != null && !list.isEmpty()) {
            a a2 = e.f.b.a.a.a(this.f1126b, i2);
            a a3 = e.f.b.a.a.a(this.f1126b, i2 + 1);
            float f3 = a2.f8783g;
            float f4 = a3.f8783g - f3;
            this.f1128d = (this.n.getInterpolation(f2) * f4) + f3;
            this.f1130f = f3 + (f4 * this.o.getInterpolation(f2));
            if (!this.p) {
                this.p = true;
                int i4 = a2.f8782f;
                this.f1131g = i4;
                this.f1132h = i4;
            }
            float f5 = this.k;
            this.f1127c = f5 + ((this.l - f5) * this.o.getInterpolation(f2));
            float f6 = this.l;
            this.f1129e = f6 + ((this.k - f6) * this.n.getInterpolation(f2));
            invalidate();
        }
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageSelected(int i2) {
    }

    public void setColor(int i2) {
        this.q = i2;
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.o = interpolator;
        if (this.o == null) {
            this.o = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f2) {
        this.k = f2;
    }

    public void setMinCircleRadius(float f2) {
        this.l = f2;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.n = interpolator;
        if (this.n == null) {
            this.n = new AccelerateInterpolator();
        }
    }

    public void setXOffset(float f2) {
        this.j = f2;
    }

    public void setYOffset(float f2) {
        this.f1133i = f2;
    }

    @Override // e.f.b.a.e.c.a.c
    public void a(List<a> list) {
        this.f1126b = list;
    }
}
