package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.b.a;
import java.util.List;

/* loaded from: classes2.dex */
public class TestPagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public Paint f5275b;

    /* renamed from: c  reason: collision with root package name */
    public int f5276c;

    /* renamed from: d  reason: collision with root package name */
    public int f5277d;

    /* renamed from: e  reason: collision with root package name */
    public RectF f5278e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    public RectF f5279f = new RectF();

    /* renamed from: g  reason: collision with root package name */
    public List<a> f5280g;

    public TestPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f5275b = new Paint(1);
        this.f5275b.setStyle(Paint.Style.STROKE);
        this.f5276c = -65536;
        this.f5277d = -16711936;
    }

    public int getInnerRectColor() {
        return this.f5277d;
    }

    public int getOutRectColor() {
        return this.f5276c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f5275b.setColor(this.f5276c);
        canvas.drawRect(this.f5278e, this.f5275b);
        this.f5275b.setColor(this.f5277d);
        canvas.drawRect(this.f5279f, this.f5275b);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f5280g;
        if (list != null && !list.isEmpty()) {
            a a2 = e.t.a.h.f.k.u.a.a(this.f5280g, i2);
            a a3 = e.t.a.h.f.k.u.a.a(this.f5280g, i2 + 1);
            RectF rectF = this.f5278e;
            int i4 = a2.f13616a;
            rectF.left = i4 + ((a3.f13616a - i4) * f2);
            int i5 = a2.f13617b;
            rectF.top = i5 + ((a3.f13617b - i5) * f2);
            int i6 = a2.f13618c;
            rectF.right = i6 + ((a3.f13618c - i6) * f2);
            int i7 = a2.f13619d;
            rectF.bottom = i7 + ((a3.f13619d - i7) * f2);
            RectF rectF2 = this.f5279f;
            int i8 = a2.f13620e;
            rectF2.left = i8 + ((a3.f13620e - i8) * f2);
            int i9 = a2.f13621f;
            rectF2.top = i9 + ((a3.f13621f - i9) * f2);
            int i10 = a2.f13622g;
            rectF2.right = i10 + ((a3.f13622g - i10) * f2);
            int i11 = a2.f13623h;
            rectF2.bottom = i11 + ((a3.f13623h - i11) * f2);
            invalidate();
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void onPageSelected(int i2) {
    }

    public void setInnerRectColor(int i2) {
        this.f5277d = i2;
    }

    public void setOutRectColor(int i2) {
        this.f5276c = i2;
    }

    @Override // e.t.a.h.f.k.u.e.c.a.c
    public void a(List<a> list) {
        this.f5280g = list;
    }
}
