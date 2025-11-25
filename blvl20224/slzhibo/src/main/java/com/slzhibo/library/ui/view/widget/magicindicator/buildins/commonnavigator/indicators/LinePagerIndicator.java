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
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class LinePagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public int f5267b;

    /* renamed from: e  reason: collision with root package name */
    public float f5270e;

    /* renamed from: f  reason: collision with root package name */
    public float f5271f;

    /* renamed from: g  reason: collision with root package name */
    public float f5272g;

    /* renamed from: h  reason: collision with root package name */
    public float f5273h;

    /* renamed from: i  reason: collision with root package name */
    public float f5274i;
    public Paint j;
    public List<a> k;
    public List<Integer> l;

    /* renamed from: c  reason: collision with root package name */
    public Interpolator f5268c = new LinearInterpolator();

    /* renamed from: d  reason: collision with root package name */
    public Interpolator f5269d = new LinearInterpolator();
    public RectF m = new RectF();

    public LinePagerIndicator(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.j = new Paint(1);
        this.j.setStyle(Paint.Style.FILL);
        this.f5271f = b.a(context, 3.0d);
        this.f5273h = b.a(context, 10.0d);
    }

    public List<Integer> getColors() {
        return this.l;
    }

    public Interpolator getEndInterpolator() {
        return this.f5269d;
    }

    public float getLineHeight() {
        return this.f5271f;
    }

    public float getLineWidth() {
        return this.f5273h;
    }

    public int getMode() {
        return this.f5267b;
    }

    public Paint getPaint() {
        return this.j;
    }

    public float getRoundRadius() {
        return this.f5274i;
    }

    public Interpolator getStartInterpolator() {
        return this.f5268c;
    }

    public float getXOffset() {
        return this.f5272g;
    }

    public float getYOffset() {
        return this.f5270e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.m;
        float f2 = this.f5274i;
        canvas.drawRoundRect(rectF, f2, f2, this.j);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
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
                this.j.setColor(e.t.a.h.f.k.u.e.a.a(f2, this.l.get(Math.abs(i2) % this.l.size()).intValue(), this.l.get(Math.abs(i2 + 1) % this.l.size()).intValue()));
            }
            a a2 = e.t.a.h.f.k.u.a.a(this.k, i2);
            a a3 = e.t.a.h.f.k.u.a.a(this.k, i2 + 1);
            int i5 = this.f5267b;
            if (i5 == 0) {
                f7 = this.f5272g;
                f6 = a2.f13616a + f7;
                f5 = a3.f13616a + f7;
                f3 = a2.f13618c - f7;
                i4 = a3.f13618c;
            } else if (i5 == 1) {
                f7 = this.f5272g;
                f6 = a2.f13620e + f7;
                f5 = a3.f13620e + f7;
                f3 = a2.f13622g - f7;
                i4 = a3.f13622g;
            } else {
                f6 = a2.f13616a + ((a2.b() - this.f5273h) / 2.0f);
                f5 = a3.f13616a + ((a3.b() - this.f5273h) / 2.0f);
                f3 = ((a2.b() + this.f5273h) / 2.0f) + a2.f13616a;
                f4 = ((a3.b() + this.f5273h) / 2.0f) + a3.f13616a;
                this.m.left = f6 + ((f5 - f6) * this.f5268c.getInterpolation(f2));
                this.m.right = f3 + ((f4 - f3) * this.f5269d.getInterpolation(f2));
                this.m.top = (getHeight() - this.f5271f) - this.f5270e;
                this.m.bottom = getHeight() - this.f5270e;
                invalidate();
            }
            f4 = i4 - f7;
            this.m.left = f6 + ((f5 - f6) * this.f5268c.getInterpolation(f2));
            this.m.right = f3 + ((f4 - f3) * this.f5269d.getInterpolation(f2));
            this.m.top = (getHeight() - this.f5271f) - this.f5270e;
            this.m.bottom = getHeight() - this.f5270e;
            invalidate();
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageSelected(int i2) {
    }

    public void setColors(Integer... numArr) {
        this.l = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f5269d = interpolator;
        if (this.f5269d == null) {
            this.f5269d = new LinearInterpolator();
        }
    }

    public void setLineHeight(float f2) {
        this.f5271f = f2;
    }

    public void setLineWidth(float f2) {
        this.f5273h = f2;
    }

    public void setMode(int i2) {
        if (i2 == 2 || i2 == 0 || i2 == 1) {
            this.f5267b = i2;
            return;
        }
        throw new IllegalArgumentException("mode " + i2 + " not supported.");
    }

    public void setRoundRadius(float f2) {
        this.f5274i = f2;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f5268c = interpolator;
        if (this.f5268c == null) {
            this.f5268c = new LinearInterpolator();
        }
    }

    public void setXOffset(float f2) {
        this.f5272g = f2;
    }

    public void setYOffset(float f2) {
        this.f5270e = f2;
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void a(List<a> list) {
        this.k = list;
    }
}
