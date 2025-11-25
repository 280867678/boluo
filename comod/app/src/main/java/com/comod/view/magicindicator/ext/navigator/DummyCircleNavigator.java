package com.comod.view.magicindicator.ext.navigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.View;
import e.f.b.a.d.a;
import e.f.b.a.e.b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DummyCircleNavigator extends View implements a {

    /* renamed from: b  reason: collision with root package name */
    public int f1188b;

    /* renamed from: c  reason: collision with root package name */
    public int f1189c;

    /* renamed from: d  reason: collision with root package name */
    public int f1190d;

    /* renamed from: e  reason: collision with root package name */
    public int f1191e;

    /* renamed from: f  reason: collision with root package name */
    public int f1192f;

    /* renamed from: g  reason: collision with root package name */
    public int f1193g;

    /* renamed from: h  reason: collision with root package name */
    public List<PointF> f1194h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public Paint f1195i = new Paint(1);

    public DummyCircleNavigator(Context context) {
        super(context);
        this.f1188b = b.a(context, 3.0d);
        this.f1191e = b.a(context, 8.0d);
        this.f1190d = b.a(context, 1.0d);
    }

    @Override // e.f.b.a.d.a
    public void a() {
    }

    public final void a(Canvas canvas) {
        this.f1195i.setStyle(Paint.Style.STROKE);
        this.f1195i.setStrokeWidth(this.f1190d);
        this.f1195i.setColor(this.f1189c);
        int size = this.f1194h.size();
        for (int i2 = 0; i2 < size; i2++) {
            PointF pointF = this.f1194h.get(i2);
            canvas.drawCircle(pointF.x, pointF.y, this.f1188b, this.f1195i);
        }
    }

    @Override // e.f.b.a.d.a
    public void b() {
    }

    public final void b(Canvas canvas) {
        this.f1195i.setStyle(Paint.Style.FILL);
        if (this.f1194h.size() > 0) {
            canvas.drawCircle(this.f1194h.get(this.f1193g).x, getHeight() / 2, this.f1188b, this.f1195i);
        }
    }

    public final void c() {
        this.f1194h.clear();
        if (this.f1192f > 0) {
            int height = getHeight() / 2;
            int i2 = this.f1192f;
            int i3 = this.f1188b;
            int i4 = this.f1191e;
            int i5 = (i2 * i3 * 2) + ((i2 - 1) * i4);
            int i6 = (i3 * 2) + i4;
            int width = ((getWidth() - i5) / 2) + this.f1188b;
            for (int i7 = 0; i7 < this.f1192f; i7++) {
                this.f1194h.add(new PointF(width, height));
                width += i6;
            }
        }
    }

    public int getCircleColor() {
        return this.f1189c;
    }

    public int getCircleCount() {
        return this.f1192f;
    }

    public int getCircleSpacing() {
        return this.f1191e;
    }

    public int getCurrentIndex() {
        return this.f1193g;
    }

    public int getRadius() {
        return this.f1188b;
    }

    public int getStrokeWidth() {
        return this.f1190d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        a(canvas);
        b(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        c();
    }

    @Override // e.f.b.a.d.a
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.f.b.a.d.a
    public void onPageScrolled(int i2, float f2, int i3) {
    }

    @Override // e.f.b.a.d.a
    public void onPageSelected(int i2) {
        this.f1193g = i2;
        invalidate();
    }

    public void setCircleColor(int i2) {
        this.f1189c = i2;
        invalidate();
    }

    public void setCircleCount(int i2) {
        this.f1192f = i2;
    }

    public void setCircleSpacing(int i2) {
        this.f1191e = i2;
        c();
        invalidate();
    }

    public void setRadius(int i2) {
        this.f1188b = i2;
        c();
        invalidate();
    }

    public void setStrokeWidth(int i2) {
        this.f1190d = i2;
        invalidate();
    }
}
