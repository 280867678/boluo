package com.comod.baselib.view.floatball.floatball;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.buyi.huxq17.serviceagency.exception.AgencyException;
import com.comod.baselib.view.floatball.floatball.FloatBallCfg;
import e.f.a.e.c.e.b;
import e.f.a.e.c.e.c;
import e.f.a.e.c.f.d;

/* loaded from: classes.dex */
public class FloatBall extends FrameLayout implements e.f.a.e.c.e.a {

    /* renamed from: b  reason: collision with root package name */
    public e.f.a.e.c.a f1018b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f1019c;

    /* renamed from: d  reason: collision with root package name */
    public WindowManager.LayoutParams f1020d;

    /* renamed from: e  reason: collision with root package name */
    public WindowManager f1021e;

    /* renamed from: h  reason: collision with root package name */
    public int f1024h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1025i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public c o;
    public int p;
    public e.f.a.e.c.f.c q;
    public FloatBallCfg s;
    public boolean w;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1022f = true;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1023g = false;
    public boolean r = false;
    public boolean t = true;
    public boolean u = false;
    public int v = -1;
    public b x = new a();

    /* loaded from: classes.dex */
    public class a extends b {
        public a() {
        }

        @Override // e.f.a.e.c.e.b
        public void a() {
            if (FloatBall.this.t && !FloatBall.this.r && FloatBall.this.f1023g) {
                FloatBall.this.r = true;
                FloatBall floatBall = FloatBall.this;
                floatBall.a(false, floatBall.r);
                FloatBall floatBall2 = FloatBall.this;
                floatBall2.v = floatBall2.f1020d.x;
            }
        }
    }

    public FloatBall(Context context, e.f.a.e.c.a aVar, FloatBallCfg floatBallCfg) {
        super(context);
        this.f1018b = aVar;
        this.s = floatBallCfg;
        try {
            e.d.a.a.a.b(e.f.a.e.c.c.class);
            this.w = true;
        } catch (AgencyException unused) {
            this.w = false;
        }
        a(context);
    }

    public final int a(int i2) {
        return (int) (((i2 * 1.0f) / 800.0f) * 250.0f);
    }

    public final void e(int i2, int i3) {
        int i4 = i3 - this.k;
        int i5 = i2 - this.l;
        int i6 = i3 - this.m;
        if (Math.abs(i2 - this.j) > this.f1024h || Math.abs(i4) > this.f1024h) {
            this.f1025i = false;
        }
        this.l = i2;
        this.m = i3;
        if (!this.f1025i) {
            c(i5, i6);
        }
    }

    public final void f() {
        this.q.a();
        this.p = (int) this.q.c();
        this.q.d();
        this.q.e();
        if (this.r) {
            g();
        } else if (this.f1025i) {
            b();
        } else {
            a(true, false);
        }
        this.p = 0;
    }

    public final void g() {
        int i2 = this.f1018b.f8742a;
        int width = getWidth();
        int i3 = this.f1020d.x < (i2 / 2) - (width / 2) ? 0 : i2 - width;
        this.r = false;
        a(true, i3);
    }

    public int getSize() {
        return this.n;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.u = true;
        this.f1018b.a(configuration);
        a(false, false);
        d();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        e.f.a.e.c.a aVar = this.f1018b;
        WindowManager.LayoutParams layoutParams = this.f1020d;
        aVar.j = layoutParams.x;
        aVar.k = layoutParams.y;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        int i4 = this.f1020d.x;
        if (this.r && i4 != this.v && !this.o.a()) {
            this.r = false;
            d();
        }
        if (this.o.a()) {
            this.u = false;
        }
        if ((measuredHeight != 0 && this.f1022f) || this.u) {
            if (!this.f1022f || measuredHeight == 0) {
                a(false, this.r);
            } else {
                a(measuredWidth, measuredHeight);
            }
            this.f1022f = false;
            this.u = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
        if (r0 != 3) goto L_0x002a;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = r5.getAction()
            float r1 = r5.getRawX()
            int r1 = (int) r1
            float r2 = r5.getRawY()
            int r2 = (int) r2
            e.f.a.e.c.f.c r3 = r4.q
            r3.a(r5)
            if (r0 == 0) goto L_0x0027
            r3 = 1
            if (r0 == r3) goto L_0x0023
            r3 = 2
            if (r0 == r3) goto L_0x001f
            r1 = 3
            if (r0 == r1) goto L_0x0023
            goto L_0x002a
        L_0x001f:
            r4.e(r1, r2)
            goto L_0x002a
        L_0x0023:
            r4.f()
            goto L_0x002a
        L_0x0027:
            r4.d(r1, r2)
        L_0x002a:
            boolean r5 = super.onTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.view.floatball.floatball.FloatBall.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        if (i2 == 0) {
            onConfigurationChanged(null);
        }
    }

    public final void b(Context context) {
        this.f1020d = e.f.a.e.c.b.a(context);
    }

    public void c() {
        this.u = true;
        requestLayout();
    }

    public final void d(int i2, int i3) {
        this.j = i2;
        this.k = i3;
        this.l = this.j;
        this.m = this.k;
        this.f1025i = true;
        e();
    }

    public void b(WindowManager windowManager) {
        this.f1021e = null;
        if (this.f1023g) {
            e();
            if (getContext() instanceof Activity) {
                windowManager.removeViewImmediate(this);
            } else {
                windowManager.removeView(this);
            }
            this.f1023g = false;
            this.r = false;
        }
    }

    public final void c(int i2, int i3) {
        WindowManager.LayoutParams layoutParams = this.f1020d;
        layoutParams.x += i2;
        layoutParams.y += i3;
        WindowManager windowManager = this.f1021e;
        if (windowManager != null) {
            windowManager.updateViewLayout(this, layoutParams);
        }
    }

    public final void a(Context context) {
        this.f1019c = new ImageView(context);
        FloatBallCfg floatBallCfg = this.s;
        Drawable drawable = floatBallCfg.f1027a;
        this.n = floatBallCfg.f1028b;
        d.a(this.f1019c, drawable);
        ImageView imageView = this.f1019c;
        int i2 = this.n;
        addView(imageView, new ViewGroup.LayoutParams(i2, i2));
        b(context);
        this.f1024h = ViewConfiguration.get(context).getScaledTouchSlop();
        this.o = new c(this);
        this.q = new e.f.a.e.c.f.c(context);
    }

    public void d() {
        if (this.t && !this.r && this.f1023g) {
            this.x.a(this, 3000);
        }
    }

    public void b(int i2, int i3) {
        WindowManager.LayoutParams layoutParams = this.f1020d;
        layoutParams.x = i2;
        layoutParams.y = i3;
        WindowManager windowManager = this.f1021e;
        if (windowManager != null) {
            windowManager.updateViewLayout(this, layoutParams);
        }
    }

    public final void e() {
        this.x.a(this);
    }

    public void a(WindowManager windowManager) {
        this.f1021e = windowManager;
        if (!this.f1023g) {
            windowManager.addView(this, this.f1020d);
            this.f1023g = true;
        }
    }

    public final void b() {
        e.f.a.e.c.a aVar = this.f1018b;
        WindowManager.LayoutParams layoutParams = this.f1020d;
        aVar.j = layoutParams.x;
        aVar.k = layoutParams.y;
        aVar.h();
    }

    public final void a(int i2, int i3) {
        int i4;
        int i5;
        FloatBallCfg floatBallCfg = this.s;
        FloatBallCfg.Gravity gravity = floatBallCfg.f1029c;
        this.t = floatBallCfg.f1031e;
        int gravity2 = gravity.getGravity();
        e.f.a.e.c.a aVar = this.f1018b;
        int i6 = aVar.f8743b - i3;
        int e2 = aVar.e();
        int i7 = (gravity2 & 3) == 3 ? 0 : this.f1018b.f8742a - i2;
        if ((gravity2 & 48) == 48) {
            i4 = 0;
        } else {
            if ((gravity2 & 80) == 80) {
                i5 = this.f1018b.f8743b;
            } else {
                i5 = this.f1018b.f8743b / 2;
                i3 /= 2;
            }
            i4 = (i5 - i3) - e2;
        }
        int i8 = this.s.f1030d;
        if (i8 != 0) {
            i4 += i8;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        if (i4 > i6) {
            i4 = 0;
        }
        if (this.w) {
            int[] a2 = ((e.f.a.e.c.c) e.d.a.a.a.b(e.f.a.e.c.c.class)).a();
            if (a2.length == 2) {
                int i9 = a2[0];
                int i10 = a2[1];
                if (!(i9 == -1 || i10 == -1)) {
                    b(i9, i10);
                    return;
                }
            }
        }
        b(i7, i4);
    }

    public final void a(boolean z, int i2) {
        int e2 = this.f1018b.f8743b - this.f1018b.e();
        int height = getHeight();
        int i3 = this.f1020d.y;
        int i4 = 0;
        if (i3 < 0) {
            i4 = 0 - i3;
        } else {
            int i5 = e2 - height;
            if (i3 > i5) {
                i4 = i5 - i3;
            }
        }
        if (z) {
            int i6 = i2 - this.f1020d.x;
            this.o.a(i6, i4, a(Math.abs(i6)));
            return;
        }
        c(i2 - this.f1020d.x, i4);
        d();
    }

    public final void a(boolean z, boolean z2) {
        int i2 = this.f1018b.f8742a;
        int width = getWidth();
        int i3 = width / 2;
        int i4 = (i2 / 2) - i3;
        int b2 = this.q.b();
        boolean z3 = true;
        int i5 = 0;
        if (this.f1020d.x < i4) {
            if (!z2 && ((Math.abs(this.p) <= b2 || this.p >= 0) && this.f1020d.x >= 0)) {
                z3 = false;
            }
            this.r = z3;
            if (this.r) {
                i5 = -i3;
            }
        } else {
            if (!z2 && ((Math.abs(this.p) <= b2 || this.p <= 0) && this.f1020d.x <= i2 - width)) {
                z3 = false;
            }
            this.r = z3;
            i5 = this.r ? i2 - i3 : i2 - width;
        }
        if (this.r) {
            this.v = i5;
        }
        a(z, i5);
    }

    @Override // e.f.a.e.c.e.a
    public void a(int i2, int i3, int i4, int i5) {
        c(i4 - i2, i5 - i3);
    }

    @Override // e.f.a.e.c.e.a
    public void a() {
        d();
        if (this.w) {
            WindowManager.LayoutParams layoutParams = this.f1020d;
            ((e.f.a.e.c.c) e.d.a.a.a.b(e.f.a.e.c.c.class)).a(layoutParams.x, layoutParams.y);
        }
    }
}
