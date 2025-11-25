package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import e.t.a.h.f.k.u.e.b;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.b.a;
import java.util.List;

/* loaded from: classes2.dex */
public class TriangularPagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public List<a> f5281b;

    /* renamed from: c  reason: collision with root package name */
    public Paint f5282c;

    /* renamed from: d  reason: collision with root package name */
    public int f5283d;

    /* renamed from: e  reason: collision with root package name */
    public int f5284e;

    /* renamed from: f  reason: collision with root package name */
    public int f5285f;

    /* renamed from: g  reason: collision with root package name */
    public int f5286g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5287h;

    /* renamed from: i  reason: collision with root package name */
    public float f5288i;
    public Path j = new Path();
    public Interpolator k = new LinearInterpolator();
    public float l;

    public TriangularPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f5282c = new Paint(1);
        this.f5282c.setStyle(Paint.Style.FILL);
        this.f5283d = b.a(context, 3.0d);
        this.f5286g = b.a(context, 14.0d);
        this.f5285f = b.a(context, 8.0d);
    }

    public int getLineColor() {
        return this.f5284e;
    }

    public int getLineHeight() {
        return this.f5283d;
    }

    public Interpolator getStartInterpolator() {
        return this.k;
    }

    public int getTriangleHeight() {
        return this.f5285f;
    }

    public int getTriangleWidth() {
        return this.f5286g;
    }

    public float getYOffset() {
        return this.f5288i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f5282c.setColor(this.f5284e);
        if (this.f5287h) {
            canvas.drawRect(0.0f, (getHeight() - this.f5288i) - this.f5285f, getWidth(), ((getHeight() - this.f5288i) - this.f5285f) + this.f5283d, this.f5282c);
        } else {
            canvas.drawRect(0.0f, (getHeight() - this.f5283d) - this.f5288i, getWidth(), getHeight() - this.f5288i, this.f5282c);
        }
        this.j.reset();
        if (this.f5287h) {
            this.j.moveTo(this.l - (this.f5286g / 2), (getHeight() - this.f5288i) - this.f5285f);
            this.j.lineTo(this.l, getHeight() - this.f5288i);
            this.j.lineTo(this.l + (this.f5286g / 2), (getHeight() - this.f5288i) - this.f5285f);
        } else {
            this.j.moveTo(this.l - (this.f5286g / 2), getHeight() - this.f5288i);
            this.j.lineTo(this.l, (getHeight() - this.f5285f) - this.f5288i);
            this.j.lineTo(this.l + (this.f5286g / 2), getHeight() - this.f5288i);
        }
        this.j.close();
        canvas.drawPath(this.j, this.f5282c);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f5281b;
        if (list != null && !list.isEmpty()) {
            a a2 = e.t.a.h.f.k.u.a.a(this.f5281b, i2);
            a a3 = e.t.a.h.f.k.u.a.a(this.f5281b, i2 + 1);
            int i4 = a2.f13616a;
            float f3 = i4 + ((a2.f13618c - i4) / 2);
            int i5 = a3.f13616a;
            this.l = f3 + (((i5 + ((a3.f13618c - i5) / 2)) - f3) * this.k.getInterpolation(f2));
            invalidate();
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageSelected(int i2) {
    }

    public void setLineColor(int i2) {
        this.f5284e = i2;
    }

    public void setLineHeight(int i2) {
        this.f5283d = i2;
    }

    public void setReverse(boolean z) {
        this.f5287h = z;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.k = interpolator;
        if (this.k == null) {
            this.k = new LinearInterpolator();
        }
    }

    public void setTriangleHeight(int i2) {
        this.f5285f = i2;
    }

    public void setTriangleWidth(int i2) {
        this.f5286g = i2;
    }

    public void setYOffset(float f2) {
        this.f5288i = f2;
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void a(List<a> list) {
        this.f5281b = list;
    }
}
