package com.comod.view.magicindicator.ext.navigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import e.f.b.a.b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ScaleCircleNavigator extends View implements e.f.b.a.d.a, b.a {

    /* renamed from: b  reason: collision with root package name */
    public int f1196b;

    /* renamed from: c  reason: collision with root package name */
    public int f1197c;

    /* renamed from: f  reason: collision with root package name */
    public int f1200f;

    /* renamed from: g  reason: collision with root package name */
    public int f1201g;
    public boolean k;
    public a l;
    public float m;
    public float n;
    public int o;

    /* renamed from: d  reason: collision with root package name */
    public int f1198d = -3355444;

    /* renamed from: e  reason: collision with root package name */
    public int f1199e = -7829368;

    /* renamed from: h  reason: collision with root package name */
    public Paint f1202h = new Paint(1);

    /* renamed from: i  reason: collision with root package name */
    public List<PointF> f1203i = new ArrayList();
    public SparseArray<Float> j = new SparseArray<>();
    public boolean p = true;
    public b q = new b();
    public Interpolator r = new LinearInterpolator();

    /* loaded from: classes.dex */
    public interface a {
        void a(int i2);
    }

    public ScaleCircleNavigator(Context context) {
        super(context);
        a(context);
    }

    @Override // e.f.b.a.d.a
    public void a() {
    }

    public final void a(Context context) {
        this.o = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f1196b = e.f.b.a.e.b.a(context, 3.0d);
        this.f1197c = e.f.b.a.e.b.a(context, 5.0d);
        this.f1200f = e.f.b.a.e.b.a(context, 8.0d);
        this.q.setNavigatorScrollListener(this);
        this.q.a(true);
    }

    public final int b(int i2) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.f1201g;
            if (i3 <= 0) {
                return getPaddingLeft() + getPaddingRight();
            }
            return getPaddingRight() + ((i3 - 1) * this.f1196b * 2) + (this.f1197c * 2) + ((i3 - 1) * this.f1200f) + getPaddingLeft();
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
        this.f1203i.clear();
        if (this.f1201g > 0) {
            int round = Math.round(getHeight() / 2.0f);
            int i2 = (this.f1196b * 2) + this.f1200f;
            int paddingLeft = this.f1197c + getPaddingLeft();
            for (int i3 = 0; i3 < this.f1201g; i3++) {
                this.f1203i.add(new PointF(paddingLeft, round));
                paddingLeft += i2;
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int size = this.f1203i.size();
        for (int i2 = 0; i2 < size; i2++) {
            float floatValue = this.j.get(i2, Float.valueOf(this.f1196b)).floatValue();
            Paint paint = this.f1202h;
            int i3 = this.f1196b;
            paint.setColor(e.f.b.a.e.a.a((floatValue - i3) / (this.f1197c - i3), this.f1198d, this.f1199e));
            canvas.drawCircle(this.f1203i.get(i2).x, getHeight() / 2.0f, floatValue, this.f1202h);
        }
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
        this.q.c(i2);
    }

    @Override // e.f.b.a.d.a
    public void onPageScrolled(int i2, float f2, int i3) {
        this.q.a(i2, f2, i3);
    }

    @Override // e.f.b.a.d.a
    public void onPageSelected(int i2) {
        this.q.d(i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.l != null && Math.abs(x - this.m) <= this.o && Math.abs(y - this.n) <= this.o) {
                int i2 = 0;
                float f2 = Float.MAX_VALUE;
                for (int i3 = 0; i3 < this.f1203i.size(); i3++) {
                    float abs = Math.abs(this.f1203i.get(i3).x - x);
                    if (abs < f2) {
                        i2 = i3;
                        f2 = abs;
                    }
                }
                this.l.a(i2);
            }
        } else if (this.k) {
            this.m = x;
            this.n = y;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCircleClickListener(a aVar) {
        if (!this.k) {
            this.k = true;
        }
        this.l = aVar;
    }

    public void setCircleCount(int i2) {
        this.f1201g = i2;
        this.q.e(this.f1201g);
    }

    public void setCircleSpacing(int i2) {
        this.f1200f = i2;
        c();
        invalidate();
    }

    public void setFollowTouch(boolean z) {
        this.p = z;
    }

    public void setMaxRadius(int i2) {
        this.f1197c = i2;
        c();
        invalidate();
    }

    public void setMinRadius(int i2) {
        this.f1196b = i2;
        c();
        invalidate();
    }

    public void setNormalCircleColor(int i2) {
        this.f1198d = i2;
        invalidate();
    }

    public void setSelectedCircleColor(int i2) {
        this.f1199e = i2;
        invalidate();
    }

    public void setSkimOver(boolean z) {
        this.q.a(z);
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.r = interpolator;
        if (this.r == null) {
            this.r = new LinearInterpolator();
        }
    }

    public void setTouchable(boolean z) {
        this.k = z;
    }

    @Override // e.f.b.a.b.a
    public void b(int i2, int i3, float f2, boolean z) {
        if (this.p) {
            int i4 = this.f1197c;
            this.j.put(i2, Float.valueOf(i4 + ((this.f1196b - i4) * this.r.getInterpolation(f2))));
            invalidate();
        }
    }

    public final int a(int i2) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f1197c * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    @Override // e.f.b.a.b.a
    public void a(int i2, int i3, float f2, boolean z) {
        if (this.p) {
            int i4 = this.f1196b;
            this.j.put(i2, Float.valueOf(i4 + ((this.f1197c - i4) * this.r.getInterpolation(f2))));
            invalidate();
        }
    }

    @Override // e.f.b.a.b.a
    public void b(int i2, int i3) {
        if (!this.p) {
            this.j.put(i2, Float.valueOf(this.f1197c));
            invalidate();
        }
    }

    @Override // e.f.b.a.b.a
    public void a(int i2, int i3) {
        if (!this.p) {
            this.j.put(i2, Float.valueOf(this.f1196b));
            invalidate();
        }
    }
}
