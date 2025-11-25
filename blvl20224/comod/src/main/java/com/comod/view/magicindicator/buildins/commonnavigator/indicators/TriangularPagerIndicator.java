package com.comod.view.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import e.f.b.a.e.b;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.b.a;
import java.util.List;

/* loaded from: classes.dex */
public class TriangularPagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public List<a> f1148b;

    /* renamed from: c  reason: collision with root package name */
    public Paint f1149c;

    /* renamed from: d  reason: collision with root package name */
    public int f1150d;

    /* renamed from: e  reason: collision with root package name */
    public int f1151e;

    /* renamed from: f  reason: collision with root package name */
    public int f1152f;

    /* renamed from: g  reason: collision with root package name */
    public int f1153g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1154h;

    /* renamed from: i  reason: collision with root package name */
    public float f1155i;
    public Path j = new Path();
    public Interpolator k = new LinearInterpolator();
    public float l;

    public TriangularPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f1149c = new Paint(1);
        this.f1149c.setStyle(Paint.Style.FILL);
        this.f1150d = b.a(context, 3.0d);
        this.f1153g = b.a(context, 14.0d);
        this.f1152f = b.a(context, 8.0d);
    }

    public int getLineColor() {
        return this.f1151e;
    }

    public int getLineHeight() {
        return this.f1150d;
    }

    public Interpolator getStartInterpolator() {
        return this.k;
    }

    public int getTriangleHeight() {
        return this.f1152f;
    }

    public int getTriangleWidth() {
        return this.f1153g;
    }

    public float getYOffset() {
        return this.f1155i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f1149c.setColor(this.f1151e);
        if (this.f1154h) {
            canvas.drawRect(0.0f, (getHeight() - this.f1155i) - this.f1152f, getWidth(), ((getHeight() - this.f1155i) - this.f1152f) + this.f1150d, this.f1149c);
        } else {
            canvas.drawRect(0.0f, (getHeight() - this.f1150d) - this.f1155i, getWidth(), getHeight() - this.f1155i, this.f1149c);
        }
        this.j.reset();
        if (this.f1154h) {
            this.j.moveTo(this.l - (this.f1153g / 2), (getHeight() - this.f1155i) - this.f1152f);
            this.j.lineTo(this.l, getHeight() - this.f1155i);
            this.j.lineTo(this.l + (this.f1153g / 2), (getHeight() - this.f1155i) - this.f1152f);
        } else {
            this.j.moveTo(this.l - (this.f1153g / 2), getHeight() - this.f1155i);
            this.j.lineTo(this.l, (getHeight() - this.f1152f) - this.f1155i);
            this.j.lineTo(this.l + (this.f1153g / 2), getHeight() - this.f1155i);
        }
        this.j.close();
        canvas.drawPath(this.j, this.f1149c);
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f1148b;
        if (list != null && !list.isEmpty()) {
            a a2 = e.f.b.a.a.a(this.f1148b, i2);
            a a3 = e.f.b.a.a.a(this.f1148b, i2 + 1);
            int i4 = a2.f8777a;
            float f3 = i4 + ((a2.f8779c - i4) / 2);
            int i5 = a3.f8777a;
            this.l = f3 + (((i5 + ((a3.f8779c - i5) / 2)) - f3) * this.k.getInterpolation(f2));
            invalidate();
        }
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageSelected(int i2) {
    }

    public void setLineColor(int i2) {
        this.f1151e = i2;
    }

    public void setLineHeight(int i2) {
        this.f1150d = i2;
    }

    public void setReverse(boolean z) {
        this.f1154h = z;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.k = interpolator;
        if (this.k == null) {
            this.k = new LinearInterpolator();
        }
    }

    public void setTriangleHeight(int i2) {
        this.f1152f = i2;
    }

    public void setTriangleWidth(int i2) {
        this.f1153g = i2;
    }

    public void setYOffset(float f2) {
        this.f1155i = f2;
    }

    @Override // e.f.b.a.e.c.a.c
    public void a(List<a> list) {
        this.f1148b = list;
    }
}
