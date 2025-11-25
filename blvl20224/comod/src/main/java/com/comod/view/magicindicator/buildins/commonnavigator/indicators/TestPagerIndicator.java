package com.comod.view.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.b.a;
import java.util.List;

/* loaded from: classes.dex */
public class TestPagerIndicator extends View implements c {

    /* renamed from: b  reason: collision with root package name */
    public Paint f1142b;

    /* renamed from: c  reason: collision with root package name */
    public int f1143c;

    /* renamed from: d  reason: collision with root package name */
    public int f1144d;

    /* renamed from: e  reason: collision with root package name */
    public RectF f1145e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    public RectF f1146f = new RectF();

    /* renamed from: g  reason: collision with root package name */
    public List<a> f1147g;

    public TestPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f1142b = new Paint(1);
        this.f1142b.setStyle(Paint.Style.STROKE);
        this.f1143c = -65536;
        this.f1144d = -16711936;
    }

    public int getInnerRectColor() {
        return this.f1144d;
    }

    public int getOutRectColor() {
        return this.f1143c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f1142b.setColor(this.f1143c);
        canvas.drawRect(this.f1145e, this.f1142b);
        this.f1142b.setColor(this.f1144d);
        canvas.drawRect(this.f1146f, this.f1142b);
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f1147g;
        if (list != null && !list.isEmpty()) {
            a a2 = e.f.b.a.a.a(this.f1147g, i2);
            a a3 = e.f.b.a.a.a(this.f1147g, i2 + 1);
            RectF rectF = this.f1145e;
            int i4 = a2.f8777a;
            rectF.left = i4 + ((a3.f8777a - i4) * f2);
            int i5 = a2.f8778b;
            rectF.top = i5 + ((a3.f8778b - i5) * f2);
            int i6 = a2.f8779c;
            rectF.right = i6 + ((a3.f8779c - i6) * f2);
            int i7 = a2.f8780d;
            rectF.bottom = i7 + ((a3.f8780d - i7) * f2);
            RectF rectF2 = this.f1146f;
            int i8 = a2.f8781e;
            rectF2.left = i8 + ((a3.f8781e - i8) * f2);
            int i9 = a2.f8782f;
            rectF2.top = i9 + ((a3.f8782f - i9) * f2);
            int i10 = a2.f8783g;
            rectF2.right = i10 + ((a3.f8783g - i10) * f2);
            int i11 = a2.f8784h;
            rectF2.bottom = i11 + ((a3.f8784h - i11) * f2);
            invalidate();
        }
    }

    @Override // e.f.b.a.e.c.a.c
    public void onPageSelected(int i2) {
    }

    public void setInnerRectColor(int i2) {
        this.f1144d = i2;
    }

    public void setOutRectColor(int i2) {
        this.f1143c = i2;
    }

    @Override // e.f.b.a.e.c.a.c
    public void a(List<a> list) {
        this.f1147g = list;
    }
}
