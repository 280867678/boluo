package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import e.t.a.h.f.k.u.e.b;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.b.a;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class BezierPagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public List<a> f5259b;

    /* renamed from: c  reason: collision with root package name */
    public float f5260c;

    /* renamed from: d  reason: collision with root package name */
    public float f5261d;

    /* renamed from: e  reason: collision with root package name */
    public float f5262e;

    /* renamed from: f  reason: collision with root package name */
    public float f5263f;

    /* renamed from: g  reason: collision with root package name */
    public float f5264g;

    /* renamed from: h  reason: collision with root package name */
    public float f5265h;

    /* renamed from: i  reason: collision with root package name */
    public float f5266i;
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
        this.f5265h = b.a(context, 3.5d);
        this.f5266i = b.a(context, 2.0d);
        this.f5264g = b.a(context, 1.5d);
    }

    public float getMaxCircleRadius() {
        return this.f5265h;
    }

    public float getMinCircleRadius() {
        return this.f5266i;
    }

    public float getYOffset() {
        return this.f5264g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f5261d, (getHeight() - this.f5264g) - this.f5265h, this.f5260c, this.j);
        canvas.drawCircle(this.f5263f, (getHeight() - this.f5264g) - this.f5265h, this.f5262e, this.j);
        a(canvas);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f5259b;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.l;
            if (list2 != null && list2.size() > 0) {
                this.j.setColor(e.t.a.h.f.k.u.e.a.a(f2, this.l.get(Math.abs(i2) % this.l.size()).intValue(), this.l.get(Math.abs(i2 + 1) % this.l.size()).intValue()));
            }
            a a2 = e.t.a.h.f.k.u.a.a(this.f5259b, i2);
            a a3 = e.t.a.h.f.k.u.a.a(this.f5259b, i2 + 1);
            int i4 = a2.f13616a;
            float f3 = i4 + ((a2.f13618c - i4) / 2);
            int i5 = a3.f13616a;
            float f4 = (i5 + ((a3.f13618c - i5) / 2)) - f3;
            this.f5261d = (this.m.getInterpolation(f2) * f4) + f3;
            this.f5263f = f3 + (f4 * this.n.getInterpolation(f2));
            float f5 = this.f5265h;
            this.f5260c = f5 + ((this.f5266i - f5) * this.n.getInterpolation(f2));
            float f6 = this.f5266i;
            this.f5262e = f6 + ((this.f5265h - f6) * this.m.getInterpolation(f2));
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
        this.n = interpolator;
        if (this.n == null) {
            this.n = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f2) {
        this.f5265h = f2;
    }

    public void setMinCircleRadius(float f2) {
        this.f5266i = f2;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.m = interpolator;
        if (this.m == null) {
            this.m = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f2) {
        this.f5264g = f2;
    }

    public final void a(Canvas canvas) {
        this.k.reset();
        float height = (getHeight() - this.f5264g) - this.f5265h;
        this.k.moveTo(this.f5263f, height);
        this.k.lineTo(this.f5263f, height - this.f5262e);
        Path path = this.k;
        float f2 = this.f5263f;
        float f3 = this.f5261d;
        path.quadTo(f2 + ((f3 - f2) / 2.0f), height, f3, height - this.f5260c);
        this.k.lineTo(this.f5261d, this.f5260c + height);
        Path path2 = this.k;
        float f4 = this.f5263f;
        path2.quadTo(((this.f5261d - f4) / 2.0f) + f4, height, f4, this.f5262e + height);
        this.k.close();
        canvas.drawPath(this.k, this.j);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void a(List<a> list) {
        this.f5259b = list;
    }
}
