package com.slzhibo.library.ui.view.widget.magicindicator.buildins.circlenavigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import e.t.a.h.f.k.u.e.b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CircleNavigator extends View implements e.t.a.h.f.k.u.d.a {

    /* renamed from: b  reason: collision with root package name */
    public int f5242b;

    /* renamed from: c  reason: collision with root package name */
    public int f5243c;

    /* renamed from: d  reason: collision with root package name */
    public int f5244d;

    /* renamed from: e  reason: collision with root package name */
    public int f5245e;

    /* renamed from: f  reason: collision with root package name */
    public int f5246f;

    /* renamed from: g  reason: collision with root package name */
    public int f5247g;
    public float k;
    public boolean l;
    public a m;
    public float n;
    public float o;
    public int p;

    /* renamed from: h  reason: collision with root package name */
    public Interpolator f5248h = new LinearInterpolator();

    /* renamed from: i  reason: collision with root package name */
    public Paint f5249i = new Paint(1);
    public List<PointF> j = new ArrayList();
    public boolean q = true;

    /* loaded from: classes2.dex */
    public interface a {
        void a(int i2);
    }

    public CircleNavigator(Context context) {
        super(context);
        a(context);
    }

    @Override // e.t.a.h.f.k.u.d.a
    public void a() {
    }

    public final void a(Context context) {
        this.p = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f5242b = b.a(context, 3.0d);
        this.f5245e = b.a(context, 8.0d);
        this.f5244d = b.a(context, 1.0d);
    }

    public final int b(int i2) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.f5247g;
            return (this.f5244d * 2) + (this.f5242b * i3 * 2) + ((i3 - 1) * this.f5245e) + getPaddingLeft() + getPaddingRight();
        } else if (mode != 1073741824) {
            return 0;
        } else {
            return size;
        }
    }

    @Override // e.t.a.h.f.k.u.d.a
    public void b() {
    }

    public final void c() {
        this.j.clear();
        if (this.f5247g > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i2 = this.f5242b;
            int i3 = (i2 * 2) + this.f5245e;
            int paddingLeft = i2 + ((int) ((this.f5244d / 2.0f) + 0.5f)) + getPaddingLeft();
            for (int i4 = 0; i4 < this.f5247g; i4++) {
                this.j.add(new PointF(paddingLeft, height));
                paddingLeft += i3;
            }
            this.k = this.j.get(this.f5246f).x;
        }
    }

    public a getCircleClickListener() {
        return this.m;
    }

    public int getCircleColor() {
        return this.f5243c;
    }

    public int getCircleCount() {
        return this.f5247g;
    }

    public int getCircleSpacing() {
        return this.f5245e;
    }

    public int getRadius() {
        return this.f5242b;
    }

    public Interpolator getStartInterpolator() {
        return this.f5248h;
    }

    public int getStrokeWidth() {
        return this.f5244d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f5249i.setColor(this.f5243c);
        a(canvas);
        b(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        c();
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        setMeasuredDimension(b(i2), a(i3));
    }

    @Override // e.t.a.h.f.k.u.d.a
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.t.a.h.f.k.u.d.a
    public void onPageScrolled(int i2, float f2, int i3) {
        if (this.q && !this.j.isEmpty()) {
            int min = Math.min(this.j.size() - 1, i2);
            int min2 = Math.min(this.j.size() - 1, i2 + 1);
            float f3 = this.j.get(min).x;
            this.k = f3 + ((this.j.get(min2).x - f3) * this.f5248h.getInterpolation(f2));
            invalidate();
        }
    }

    @Override // e.t.a.h.f.k.u.d.a
    public void onPageSelected(int i2) {
        this.f5246f = i2;
        if (!this.q) {
            this.k = this.j.get(this.f5246f).x;
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.m != null && Math.abs(x - this.n) <= this.p && Math.abs(y - this.o) <= this.p) {
                int i2 = 0;
                float f2 = Float.MAX_VALUE;
                for (int i3 = 0; i3 < this.j.size(); i3++) {
                    float abs = Math.abs(this.j.get(i3).x - x);
                    if (abs < f2) {
                        i2 = i3;
                        f2 = abs;
                    }
                }
                this.m.a(i2);
            }
        } else if (this.l) {
            this.n = x;
            this.o = y;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCircleClickListener(a aVar) {
        if (!this.l) {
            this.l = true;
        }
        this.m = aVar;
    }

    public void setCircleColor(int i2) {
        this.f5243c = i2;
        invalidate();
    }

    public void setCircleCount(int i2) {
        this.f5247g = i2;
    }

    public void setCircleSpacing(int i2) {
        this.f5245e = i2;
        c();
        invalidate();
    }

    public void setFollowTouch(boolean z) {
        this.q = z;
    }

    public void setRadius(int i2) {
        this.f5242b = i2;
        c();
        invalidate();
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f5248h = interpolator;
        if (this.f5248h == null) {
            this.f5248h = new LinearInterpolator();
        }
    }

    public void setStrokeWidth(int i2) {
        this.f5244d = i2;
        invalidate();
    }

    public void setTouchable(boolean z) {
        this.l = z;
    }

    public final void b(Canvas canvas) {
        this.f5249i.setStyle(Paint.Style.FILL);
        if (this.j.size() > 0) {
            canvas.drawCircle(this.k, (int) ((getHeight() / 2.0f) + 0.5f), this.f5242b, this.f5249i);
        }
    }

    public final int a(int i2) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f5242b * 2) + (this.f5244d * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    public final void a(Canvas canvas) {
        this.f5249i.setStyle(Paint.Style.STROKE);
        this.f5249i.setStrokeWidth(this.f5244d);
        int size = this.j.size();
        for (int i2 = 0; i2 < size; i2++) {
            PointF pointF = this.j.get(i2);
            canvas.drawCircle(pointF.x, pointF.y, this.f5242b, this.f5249i);
        }
    }
}
