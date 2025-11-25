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
import java.util.List;

/* loaded from: classes.dex */
public class WrapPagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public int f1156b;

    /* renamed from: c  reason: collision with root package name */
    public int f1157c;

    /* renamed from: d  reason: collision with root package name */
    public int f1158d;

    /* renamed from: e  reason: collision with root package name */
    public float f1159e;

    /* renamed from: h  reason: collision with root package name */
    public List<a> f1162h;

    /* renamed from: i  reason: collision with root package name */
    public Paint f1163i;
    public boolean k;

    /* renamed from: f  reason: collision with root package name */
    public Interpolator f1160f = new LinearInterpolator();

    /* renamed from: g  reason: collision with root package name */
    public Interpolator f1161g = new LinearInterpolator();
    public RectF j = new RectF();

    public WrapPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f1163i = new Paint(1);
        this.f1163i.setStyle(Paint.Style.FILL);
        this.f1156b = b.a(context, 6.0d);
        this.f1157c = b.a(context, 10.0d);
    }

    public Interpolator getEndInterpolator() {
        return this.f1161g;
    }

    public int getFillColor() {
        return this.f1158d;
    }

    public int getHorizontalPadding() {
        return this.f1157c;
    }

    public Paint getPaint() {
        return this.f1163i;
    }

    public float getRoundRadius() {
        return this.f1159e;
    }

    public Interpolator getStartInterpolator() {
        return this.f1160f;
    }

    public int getVerticalPadding() {
        return this.f1156b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f1163i.setColor(this.f1158d);
        RectF rectF = this.j;
        float f2 = this.f1159e;
        canvas.drawRoundRect(rectF, f2, f2, this.f1163i);
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f1162h;
        if (list != null && !list.isEmpty()) {
            a a2 = e.f.b.a.a.a(this.f1162h, i2);
            a a3 = e.f.b.a.a.a(this.f1162h, i2 + 1);
            RectF rectF = this.j;
            int i4 = a2.f8781e;
            rectF.left = (i4 - this.f1157c) + ((a3.f8781e - i4) * this.f1161g.getInterpolation(f2));
            RectF rectF2 = this.j;
            rectF2.top = a2.f8782f - this.f1156b;
            int i5 = a2.f8783g;
            rectF2.right = this.f1157c + i5 + ((a3.f8783g - i5) * this.f1160f.getInterpolation(f2));
            RectF rectF3 = this.j;
            rectF3.bottom = a2.f8784h + this.f1156b;
            if (!this.k) {
                this.f1159e = rectF3.height() / 2.0f;
            }
            invalidate();
        }
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageSelected(int i2) {
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f1161g = interpolator;
        if (this.f1161g == null) {
            this.f1161g = new LinearInterpolator();
        }
    }

    public void setFillColor(int i2) {
        this.f1158d = i2;
    }

    public void setHorizontalPadding(int i2) {
        this.f1157c = i2;
    }

    public void setRoundRadius(float f2) {
        this.f1159e = f2;
        this.k = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f1160f = interpolator;
        if (this.f1160f == null) {
            this.f1160f = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i2) {
        this.f1156b = i2;
    }

    @Override // e.f.b.a.e.c.a.c
    public void a(List<a> list) {
        this.f1162h = list;
    }
}
