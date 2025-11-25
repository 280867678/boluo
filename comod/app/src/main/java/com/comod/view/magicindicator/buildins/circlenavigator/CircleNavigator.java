package com.comod.view.magicindicator.buildins.circlenavigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import e.f.b.a.e.b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class CircleNavigator extends View implements e.f.b.a.d.a {

    /* renamed from: b  reason: collision with root package name */
    public int f1101b;

    /* renamed from: c  reason: collision with root package name */
    public int f1102c;

    /* renamed from: d  reason: collision with root package name */
    public int f1103d;

    /* renamed from: e  reason: collision with root package name */
    public int f1104e;

    /* renamed from: f  reason: collision with root package name */
    public int f1105f;

    /* renamed from: g  reason: collision with root package name */
    public int f1106g;
    public float k;
    public boolean l;
    public a m;
    public float n;
    public float o;
    public int p;

    /* renamed from: h  reason: collision with root package name */
    public Interpolator f1107h = new LinearInterpolator();

    /* renamed from: i  reason: collision with root package name */
    public Paint f1108i = new Paint(1);
    public List<PointF> j = new ArrayList();
    public boolean q = true;

    /* loaded from: classes.dex */
    public interface a {
        void a(int i2);
    }

    public CircleNavigator(Context context) {
        super(context);
        a(context);
    }

    @Override // e.f.b.a.d.a
    public void a() {
    }

    public final void a(Context context) {
        this.p = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f1101b = b.a(context, 3.0d);
        this.f1104e = b.a(context, 8.0d);
        this.f1103d = b.a(context, 1.0d);
    }

    public final int b(int i2) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.f1106g;
            return (this.f1103d * 2) + (this.f1101b * i3 * 2) + ((i3 - 1) * this.f1104e) + getPaddingLeft() + getPaddingRight();
        } else if (mode != 1073741824) {
            return 0;
        } else {
            return size;
        }
    }

    @Override // e.f.b.a.d.a
    public void b() {
    }

    public final void c() {
        this.j.clear();
        if (this.f1106g > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i2 = this.f1101b;
            int i3 = (i2 * 2) + this.f1104e;
            int paddingLeft = i2 + ((int) ((this.f1103d / 2.0f) + 0.5f)) + getPaddingLeft();
            for (int i4 = 0; i4 < this.f1106g; i4++) {
                this.j.add(new PointF(paddingLeft, height));
                paddingLeft += i3;
            }
            this.k = this.j.get(this.f1105f).x;
        }
    }

    public a getCircleClickListener() {
        return this.m;
    }

    public int getCircleColor() {
        return this.f1102c;
    }

    public int getCircleCount() {
        return this.f1106g;
    }

    public int getCircleSpacing() {
        return this.f1104e;
    }

    public int getRadius() {
        return this.f1101b;
    }

    public Interpolator getStartInterpolator() {
        return this.f1107h;
    }

    public int getStrokeWidth() {
        return this.f1103d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f1108i.setColor(this.f1102c);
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

    @Override // e.f.b.a.d.a
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // e.f.b.a.d.a
    public void onPageScrolled(int i2, float f2, int i3) {
        if (this.q && !this.j.isEmpty()) {
            int min = Math.min(this.j.size() - 1, i2);
            int min2 = Math.min(this.j.size() - 1, i2 + 1);
            float f3 = this.j.get(min).x;
            this.k = f3 + ((this.j.get(min2).x - f3) * this.f1107h.getInterpolation(f2));
            invalidate();
        }
    }

    @Override // e.f.b.a.d.a
    public void onPageSelected(int i2) {
        this.f1105f = i2;
        if (!this.q) {
            this.k = this.j.get(this.f1105f).x;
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
        this.f1102c = i2;
        invalidate();
    }

    public void setCircleCount(int i2) {
        this.f1106g = i2;
    }

    public void setCircleSpacing(int i2) {
        this.f1104e = i2;
        c();
        invalidate();
    }

    public void setFollowTouch(boolean z) {
        this.q = z;
    }

    public void setRadius(int i2) {
        this.f1101b = i2;
        c();
        invalidate();
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f1107h = interpolator;
        if (this.f1107h == null) {
            this.f1107h = new LinearInterpolator();
        }
    }

    public void setStrokeWidth(int i2) {
        this.f1103d = i2;
        invalidate();
    }

    public void setTouchable(boolean z) {
        this.l = z;
    }

    public final void b(Canvas canvas) {
        this.f1108i.setStyle(Paint.Style.FILL);
        if (this.j.size() > 0) {
            canvas.drawCircle(this.k, (int) ((getHeight() / 2.0f) + 0.5f), this.f1101b, this.f1108i);
        }
    }

    public final int a(int i2) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f1101b * 2) + (this.f1103d * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    public final void a(Canvas canvas) {
        this.f1108i.setStyle(Paint.Style.STROKE);
        this.f1108i.setStrokeWidth(this.f1103d);
        int size = this.j.size();
        for (int i2 = 0; i2 < size; i2++) {
            PointF pointF = this.j.get(i2);
            canvas.drawCircle(pointF.x, pointF.y, this.f1101b, this.f1108i);
        }
    }
}
