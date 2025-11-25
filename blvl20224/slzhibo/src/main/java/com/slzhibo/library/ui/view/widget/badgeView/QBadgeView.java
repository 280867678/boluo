package com.slzhibo.library.ui.view.widget.badgeView;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import e.t.a.h.f.k.k.a;
import e.t.a.h.f.k.k.b;
import e.t.a.h.f.k.k.c;
import e.t.a.i.e0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class QBadgeView extends View implements e.t.a.h.f.k.k.a {
    public Paint.FontMetrics A;
    public PointF B;
    public PointF C;
    public PointF D;
    public PointF E;
    public List<PointF> F;
    public View G;
    public int H;
    public int I;
    public TextPaint J;
    public Paint K;
    public Paint L;
    public b M;
    public a.AbstractC0138a N;
    public ViewGroup O;
    public boolean P;

    /* renamed from: b  reason: collision with root package name */
    public int f5030b;

    /* renamed from: c  reason: collision with root package name */
    public int f5031c;

    /* renamed from: d  reason: collision with root package name */
    public int f5032d;

    /* renamed from: e  reason: collision with root package name */
    public Drawable f5033e;

    /* renamed from: f  reason: collision with root package name */
    public Bitmap f5034f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5035g;

    /* renamed from: h  reason: collision with root package name */
    public float f5036h;

    /* renamed from: i  reason: collision with root package name */
    public float f5037i;
    public float j;
    public int k;
    public String l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public float r;
    public float s;
    public float t;
    public float u;
    public int v;
    public boolean w;
    public RectF x;
    public RectF y;
    public Path z;

    /* loaded from: classes2.dex */
    public class a extends ViewGroup {
        public a(QBadgeView qBadgeView, Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
            if (!(getParent() instanceof RelativeLayout)) {
                super.dispatchRestoreInstanceState(sparseArray);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
            for (int i6 = 0; i6 < getChildCount(); i6++) {
                View childAt = getChildAt(i6);
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
            }
        }

        @Override // android.view.View
        public void onMeasure(int i2, int i3) {
            View view = null;
            View view2 = null;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (!(childAt instanceof QBadgeView)) {
                    view = childAt;
                } else {
                    view2 = childAt;
                }
            }
            if (view == null) {
                super.onMeasure(i2, i3);
                return;
            }
            view.measure(i2, i3);
            if (view2 != null) {
                view2.measure(MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), AntiCollisionHashMap.MAXIMUM_CAPACITY), MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), AntiCollisionHashMap.MAXIMUM_CAPACITY));
            }
            setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    public QBadgeView(Context context) {
        this(context, null);
    }

    private float getBadgeCircleRadius() {
        float f2;
        float f3;
        if (this.l.isEmpty()) {
            return this.j;
        }
        if (this.l.length() != 1) {
            return this.y.height() / 2.0f;
        }
        if (this.x.height() > this.x.width()) {
            f3 = this.x.height() / 2.0f;
            f2 = this.j;
        } else {
            f3 = this.x.width() / 2.0f;
            f2 = this.j;
        }
        return f3 + (f2 * 0.5f);
    }

    public e.t.a.h.f.k.k.a a(View view) {
        if (view != null) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            ViewParent parent = view.getParent();
            if (parent == null || !(parent instanceof ViewGroup)) {
                throw new IllegalStateException("targetView must have a parent");
            }
            this.G = view;
            if (parent instanceof a) {
                ((a) parent).addView(this);
            } else {
                ViewGroup viewGroup = (ViewGroup) parent;
                int indexOfChild = viewGroup.indexOfChild(view);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                viewGroup.removeView(view);
                a aVar = new a(this, getContext());
                if (viewGroup instanceof RelativeLayout) {
                    aVar.setId(view.getId());
                }
                viewGroup.addView(aVar, indexOfChild, layoutParams);
                aVar.addView(view);
                aVar.addView(this);
            }
            return this;
        }
        throw new IllegalStateException("targetView can not be null");
    }

    public final void b(View view) {
        if (view.getParent() != null && (view.getParent() instanceof View)) {
            b((View) view.getParent());
        } else if (view instanceof ViewGroup) {
            this.O = (ViewGroup) view;
        }
    }

    public final void c(View view) {
        this.O = (ViewGroup) view.getRootView();
        if (this.O == null) {
            b(view);
        }
    }

    public e.t.a.h.f.k.k.a d(int i2) {
        this.k = i2;
        int i3 = this.k;
        if (i3 < 0) {
            this.l = "有";
        } else if (i3 > 99) {
            this.l = this.o ? String.valueOf(i3) : "99+";
        } else if (i3 > 0 && i3 <= 99) {
            this.l = String.valueOf(i3);
        } else if (this.k == 0) {
            this.l = null;
        }
        h();
        invalidate();
        return this;
    }

    public final void e() {
        setLayerType(1, null);
        this.x = new RectF();
        this.y = new RectF();
        this.z = new Path();
        this.B = new PointF();
        this.C = new PointF();
        this.D = new PointF();
        this.E = new PointF();
        this.F = new ArrayList();
        this.J = new TextPaint();
        this.J.setAntiAlias(true);
        this.J.setSubpixelText(true);
        this.J.setFakeBoldText(true);
        this.J.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.K = new Paint();
        this.K.setAntiAlias(true);
        this.K.setStyle(Paint.Style.FILL);
        this.L = new Paint();
        this.L.setAntiAlias(true);
        this.L.setStyle(Paint.Style.STROKE);
        this.f5030b = -1552832;
        this.f5032d = -1;
        this.f5037i = e0.a(11.0f);
        this.j = e0.a(5.0f);
        this.k = 0;
        this.q = 8388661;
        this.r = e0.a(1.0f);
        this.s = e0.a(1.0f);
        this.u = e0.a(90.0f);
        this.p = true;
        this.f5035g = false;
        if (Build.VERSION.SDK_INT >= 21) {
            setTranslationZ(1000.0f);
        }
    }

    public final void f() {
        c(this.p);
        this.K.setColor(this.f5030b);
        this.L.setColor(this.f5031c);
        this.L.setStrokeWidth(this.f5036h);
        this.J.setColor(this.f5032d);
        this.J.setTextAlign(Paint.Align.CENTER);
    }

    public final void g() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        PointF pointF = this.D;
        PointF pointF2 = this.B;
        pointF.x = pointF2.x + iArr[0];
        pointF.y = pointF2.y + iArr[1];
    }

    public Drawable getBadgeBackground() {
        return this.f5033e;
    }

    public int getBadgeBackgroundColor() {
        return this.f5030b;
    }

    public int getBadgeGravity() {
        return this.q;
    }

    public int getBadgeNumber() {
        return this.k;
    }

    public String getBadgeText() {
        return this.l;
    }

    public int getBadgeTextColor() {
        return this.f5032d;
    }

    public PointF getDragCenter() {
        if (!this.m || !this.n) {
            return null;
        }
        return this.C;
    }

    public View getTargetView() {
        return this.G;
    }

    public final void h() {
        RectF rectF = this.x;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        if (TextUtils.isEmpty(this.l)) {
            RectF rectF2 = this.x;
            rectF2.right = 0.0f;
            rectF2.bottom = 0.0f;
        } else {
            this.J.setTextSize(this.f5037i);
            this.x.right = this.J.measureText(this.l);
            this.A = this.J.getFontMetrics();
            RectF rectF3 = this.x;
            Paint.FontMetrics fontMetrics = this.A;
            rectF3.bottom = fontMetrics.descent - fontMetrics.ascent;
        }
        b();
    }

    public final void i() {
        if (this.w) {
            a(this.C);
            e(5);
            return;
        }
        j();
        e(4);
    }

    public void j() {
        PointF pointF = this.C;
        pointF.x = -1000.0f;
        pointF.y = -1000.0f;
        this.v = 4;
        b(false);
        getParent().requestDisallowInterceptTouchEvent(false);
        invalidate();
    }

    public e.t.a.h.f.k.k.a k() {
        this.k = -1;
        this.l = "有";
        h();
        invalidate();
        return this;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.O == null) {
            c(this.G);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        b bVar = this.M;
        if (bVar != null && bVar.isRunning()) {
            this.M.a(canvas);
        } else if (this.l != null) {
            f();
            float badgeCircleRadius = getBadgeCircleRadius();
            float a2 = this.t * (1.0f - (c.a(this.D, this.C) / this.u));
            if (!this.m || !this.n) {
                c();
                a(canvas, this.B, badgeCircleRadius);
                return;
            }
            this.v = c.b(this.C, this.D);
            c(this.p);
            boolean z = a2 < e0.a(1.5f);
            this.w = z;
            if (z) {
                e(3);
                a(canvas, this.C, badgeCircleRadius);
                return;
            }
            e(2);
            a(canvas, a2, badgeCircleRadius);
            a(canvas, this.C, badgeCircleRadius);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.H = i2;
        this.I = i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0014, code lost:
        if (r0 != 6) goto L_0x00a3;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0045
            if (r0 == r2) goto L_0x0031
            r3 = 2
            if (r0 == r3) goto L_0x0018
            r3 = 3
            if (r0 == r3) goto L_0x0031
            r3 = 5
            if (r0 == r3) goto L_0x0045
            r3 = 6
            if (r0 == r3) goto L_0x0031
            goto L_0x00a3
        L_0x0018:
            boolean r0 = r6.n
            if (r0 == 0) goto L_0x00a3
            android.graphics.PointF r0 = r6.C
            float r3 = r7.getRawX()
            r0.x = r3
            android.graphics.PointF r0 = r6.C
            float r3 = r7.getRawY()
            r0.y = r3
            r6.invalidate()
            goto L_0x00a3
        L_0x0031:
            int r0 = r7.getActionIndex()
            int r0 = r7.getPointerId(r0)
            if (r0 != 0) goto L_0x00a3
            boolean r0 = r6.n
            if (r0 == 0) goto L_0x00a3
            r6.n = r1
            r6.i()
            goto L_0x00a3
        L_0x0045:
            float r0 = r7.getX()
            float r3 = r7.getY()
            boolean r4 = r6.m
            if (r4 == 0) goto L_0x00a3
            int r4 = r7.getActionIndex()
            int r4 = r7.getPointerId(r4)
            if (r4 != 0) goto L_0x00a3
            android.graphics.RectF r4 = r6.y
            float r5 = r4.left
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x00a3
            float r5 = r4.right
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L_0x00a3
            float r0 = r4.top
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x00a3
            float r0 = r4.bottom
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x00a3
            java.lang.String r0 = r6.l
            if (r0 == 0) goto L_0x00a3
            r6.g()
            r6.n = r2
            r6.e(r2)
            r0 = 1088421888(0x40e00000, float:7.0)
            float r0 = e.t.a.i.e0.a(r0)
            r6.t = r0
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            r6.b(r2)
            android.graphics.PointF r0 = r6.C
            float r3 = r7.getRawX()
            r0.x = r3
            android.graphics.PointF r0 = r6.C
            float r3 = r7.getRawY()
            r0.y = r3
        L_0x00a3:
            boolean r0 = r6.n
            if (r0 != 0) goto L_0x00ad
            boolean r7 = super.onTouchEvent(r7)
            if (r7 == 0) goto L_0x00ae
        L_0x00ad:
            r1 = 1
        L_0x00ae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.badgeView.QBadgeView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public QBadgeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QBadgeView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        e();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(boolean r9) {
        /*
            r8 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = e.t.a.i.e0.a(r0)
            int r1 = (int) r1
            r2 = 1069547520(0x3fc00000, float:1.5)
            float r3 = e.t.a.i.e0.a(r2)
            int r3 = (int) r3
            int r4 = r8.v
            r5 = 1
            r6 = -1077936128(0xffffffffbfc00000, float:-1.5)
            if (r4 == r5) goto L_0x003f
            r5 = 2
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r4 == r5) goto L_0x0035
            r5 = 3
            if (r4 == r5) goto L_0x002b
            r5 = 4
            if (r4 == r5) goto L_0x0021
            goto L_0x0049
        L_0x0021:
            float r0 = e.t.a.i.e0.a(r0)
            int r1 = (int) r0
            float r0 = e.t.a.i.e0.a(r2)
            goto L_0x0048
        L_0x002b:
            float r0 = e.t.a.i.e0.a(r7)
            int r1 = (int) r0
            float r0 = e.t.a.i.e0.a(r2)
            goto L_0x0048
        L_0x0035:
            float r0 = e.t.a.i.e0.a(r7)
            int r1 = (int) r0
            float r0 = e.t.a.i.e0.a(r6)
            goto L_0x0048
        L_0x003f:
            float r0 = e.t.a.i.e0.a(r0)
            int r1 = (int) r0
            float r0 = e.t.a.i.e0.a(r6)
        L_0x0048:
            int r3 = (int) r0
        L_0x0049:
            android.graphics.Paint r0 = r8.K
            if (r9 == 0) goto L_0x0054
            r9 = 1073741824(0x40000000, float:2.0)
            float r9 = e.t.a.i.e0.a(r9)
            goto L_0x0055
        L_0x0054:
            r9 = 0
        L_0x0055:
            float r1 = (float) r1
            float r2 = (float) r3
            r3 = 855638016(0x33000000, float:2.9802322E-8)
            r0.setShadowLayer(r9, r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.badgeView.QBadgeView.c(boolean):void");
    }

    public void b(boolean z) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (z) {
            this.O.addView(this, new FrameLayout.LayoutParams(-1, -1));
        } else {
            a(this.G);
        }
    }

    public final void b() {
        if (this.l != null && this.f5035g) {
            Bitmap bitmap = this.f5034f;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f5034f.recycle();
            }
            float badgeCircleRadius = getBadgeCircleRadius();
            if (this.l.isEmpty() || this.l.length() == 1) {
                int i2 = ((int) badgeCircleRadius) * 2;
                this.f5034f = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_4444);
                Canvas canvas = new Canvas(this.f5034f);
                canvas.drawCircle(canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f, canvas.getWidth() / 2.0f, this.K);
                return;
            }
            this.f5034f = Bitmap.createBitmap((int) (this.x.width() + (this.j * 2.0f)), (int) (this.x.height() + this.j), Bitmap.Config.ARGB_4444);
            Canvas canvas2 = new Canvas(this.f5034f);
            if (Build.VERSION.SDK_INT >= 21) {
                canvas2.drawRoundRect(0.0f, 0.0f, canvas2.getWidth(), canvas2.getHeight(), canvas2.getHeight() / 2.0f, canvas2.getHeight() / 2.0f, this.K);
            } else {
                canvas2.drawRoundRect(new RectF(0.0f, 0.0f, canvas2.getWidth(), canvas2.getHeight()), canvas2.getHeight() / 2.0f, canvas2.getHeight() / 2.0f, this.K);
            }
        }
    }

    public e.t.a.h.f.k.k.a d() {
        this.k = 0;
        this.l = null;
        h();
        invalidate();
        return this;
    }

    public final void c() {
        float height = this.x.height() > this.x.width() ? this.x.height() : this.x.width();
        switch (this.q) {
            case 17:
                PointF pointF = this.B;
                pointF.x = this.H / 2.0f;
                pointF.y = this.I / 2.0f;
                break;
            case 49:
                PointF pointF2 = this.B;
                pointF2.x = this.H / 2.0f;
                pointF2.y = this.s + this.j + (this.x.height() / 2.0f);
                break;
            case 81:
                PointF pointF3 = this.B;
                pointF3.x = this.H / 2.0f;
                pointF3.y = this.I - ((this.s + this.j) + (this.x.height() / 2.0f));
                break;
            case 8388627:
                PointF pointF4 = this.B;
                pointF4.x = this.r + this.j + (height / 2.0f);
                pointF4.y = this.I / 2.0f;
                break;
            case 8388629:
                PointF pointF5 = this.B;
                pointF5.x = this.H - ((this.r + this.j) + (height / 2.0f));
                pointF5.y = this.I / 2.0f;
                break;
            case 8388659:
                PointF pointF6 = this.B;
                float f2 = this.r;
                float f3 = this.j;
                pointF6.x = f2 + f3 + (height / 2.0f);
                pointF6.y = this.s + f3 + (this.x.height() / 2.0f);
                break;
            case 8388661:
                if (!this.P) {
                    PointF pointF7 = this.B;
                    float f4 = this.r;
                    float f5 = this.j;
                    pointF7.x = this.H - ((f4 + f5) + (height / 2.0f));
                    pointF7.y = this.s + f5 + (this.x.height() / 2.0f);
                    break;
                } else {
                    PointF pointF8 = this.B;
                    pointF8.x = this.H - (height / 2.0f);
                    pointF8.y = this.x.height() / 2.0f;
                    break;
                }
            case 8388691:
                PointF pointF9 = this.B;
                float f6 = this.r;
                float f7 = this.j;
                pointF9.x = f6 + f7 + (height / 2.0f);
                pointF9.y = this.I - ((this.s + f7) + (this.x.height() / 2.0f));
                break;
            case 8388693:
                PointF pointF10 = this.B;
                float f8 = this.r;
                float f9 = this.j;
                pointF10.x = this.H - ((f8 + f9) + (height / 2.0f));
                pointF10.y = this.I - ((this.s + f9) + (this.x.height() / 2.0f));
                break;
        }
        g();
    }

    public Bitmap a() {
        Bitmap createBitmap = Bitmap.createBitmap((int) (this.y.width() + e0.a(2.0f)), (int) (this.y.height() + e0.a(2.0f)), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        a(canvas, new PointF(canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f), getBadgeCircleRadius());
        return createBitmap;
    }

    public final void a(Canvas canvas, float f2, float f3) {
        float f4;
        float f5;
        float f6;
        PointF pointF = this.C;
        float f7 = pointF.y;
        PointF pointF2 = this.D;
        float f8 = f7 - pointF2.y;
        float f9 = pointF.x - pointF2.x;
        this.F.clear();
        if (f9 != 0.0f) {
            double d2 = f8 / f9;
            Double.isNaN(d2);
            double d3 = (-1.0d) / d2;
            c.a(this.C, f3, Double.valueOf(d3), this.F);
            c.a(this.D, f2, Double.valueOf(d3), this.F);
        } else {
            c.a(this.C, f3, Double.valueOf(0.0d), this.F);
            c.a(this.D, f2, Double.valueOf(0.0d), this.F);
        }
        this.z.reset();
        Path path = this.z;
        PointF pointF3 = this.D;
        float f10 = pointF3.x;
        float f11 = pointF3.y;
        int i2 = this.v;
        path.addCircle(f10, f11, f2, (i2 == 1 || i2 == 2) ? Path.Direction.CCW : Path.Direction.CW);
        PointF pointF4 = this.E;
        PointF pointF5 = this.D;
        float f12 = pointF5.x;
        PointF pointF6 = this.C;
        pointF4.x = (f12 + pointF6.x) / 2.0f;
        pointF4.y = (pointF5.y + pointF6.y) / 2.0f;
        this.z.moveTo(this.F.get(2).x, this.F.get(2).y);
        Path path2 = this.z;
        PointF pointF7 = this.E;
        path2.quadTo(pointF7.x, pointF7.y, this.F.get(0).x, this.F.get(0).y);
        this.z.lineTo(this.F.get(1).x, this.F.get(1).y);
        Path path3 = this.z;
        PointF pointF8 = this.E;
        path3.quadTo(pointF8.x, pointF8.y, this.F.get(3).x, this.F.get(3).y);
        this.z.lineTo(this.F.get(2).x, this.F.get(2).y);
        this.z.close();
        canvas.drawPath(this.z, this.K);
        if (this.f5031c != 0 && this.f5036h > 0.0f) {
            this.z.reset();
            this.z.moveTo(this.F.get(2).x, this.F.get(2).y);
            Path path4 = this.z;
            PointF pointF9 = this.E;
            path4.quadTo(pointF9.x, pointF9.y, this.F.get(0).x, this.F.get(0).y);
            this.z.moveTo(this.F.get(1).x, this.F.get(1).y);
            Path path5 = this.z;
            PointF pointF10 = this.E;
            path5.quadTo(pointF10.x, pointF10.y, this.F.get(3).x, this.F.get(3).y);
            int i3 = this.v;
            if (i3 == 1 || i3 == 2) {
                float f13 = this.F.get(2).x;
                PointF pointF11 = this.D;
                f4 = f13 - pointF11.x;
                f6 = pointF11.y;
                f5 = this.F.get(2).y;
            } else {
                float f14 = this.F.get(3).x;
                PointF pointF12 = this.D;
                f4 = f14 - pointF12.x;
                f6 = pointF12.y;
                f5 = this.F.get(3).y;
            }
            double atan = Math.atan((f6 - f5) / f4);
            int i4 = this.v;
            float a2 = 360.0f - ((float) c.a(c.a(atan, i4 + (-1) == 0 ? 4 : i4 - 1)));
            if (Build.VERSION.SDK_INT >= 21) {
                Path path6 = this.z;
                PointF pointF13 = this.D;
                float f15 = pointF13.x;
                float f16 = pointF13.y;
                path6.addArc(f15 - f2, f16 - f2, f15 + f2, f16 + f2, a2, 180.0f);
            } else {
                Path path7 = this.z;
                PointF pointF14 = this.D;
                float f17 = pointF14.x;
                float f18 = pointF14.y;
                path7.addArc(new RectF(f17 - f2, f18 - f2, f17 + f2, f18 + f2), a2, 180.0f);
            }
            canvas.drawPath(this.z, this.L);
        }
    }

    @Override // e.t.a.h.f.k.k.a
    public e.t.a.h.f.k.k.a b(float f2, boolean z) {
        if (z) {
            f2 = e0.a(f2);
        }
        this.f5037i = f2;
        h();
        invalidate();
        return this;
    }

    @Override // e.t.a.h.f.k.k.a
    public e.t.a.h.f.k.k.a b(int i2) {
        if (i2 == 8388659 || i2 == 8388661 || i2 == 8388691 || i2 == 8388693 || i2 == 17 || i2 == 49 || i2 == 81 || i2 == 8388627 || i2 == 8388629) {
            this.q = i2;
            invalidate();
            return this;
        }
        throw new IllegalStateException("only support Gravity.START | Gravity.TOP , Gravity.END | Gravity.TOP , Gravity.START | Gravity.BOTTOM , Gravity.END | Gravity.BOTTOM , Gravity.CENTER , Gravity.CENTER | Gravity.TOP , Gravity.CENTER | Gravity.BOTTOM ,Gravity.CENTER | Gravity.START , Gravity.CENTER | Gravity.END");
    }

    public final void e(int i2) {
        a.AbstractC0138a aVar = this.N;
        if (aVar != null) {
            aVar.a(i2, this, this.G);
        }
    }

    @Override // e.t.a.h.f.k.k.a
    public e.t.a.h.f.k.k.a c(int i2) {
        this.f5030b = i2;
        if (this.f5030b == 0) {
            this.J.setXfermode(null);
        } else {
            this.J.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        invalidate();
        return this;
    }

    public final void a(Canvas canvas, PointF pointF, float f2) {
        if (pointF.x != -1000.0f || pointF.y != -1000.0f) {
            if (this.P) {
                f2 /= 2.0f;
            }
            if (this.l.isEmpty() || this.l.length() == 1) {
                RectF rectF = this.y;
                float f3 = pointF.x;
                float f4 = (int) f2;
                rectF.left = f3 - f4;
                float f5 = pointF.y;
                rectF.top = f5 - f4;
                rectF.right = f3 + f4;
                rectF.bottom = f4 + f5;
                if (this.f5033e != null) {
                    a(canvas);
                } else {
                    canvas.drawCircle(f3, f5, f2, this.K);
                    if (this.f5031c != 0 && this.f5036h > 0.0f) {
                        canvas.drawCircle(pointF.x, pointF.y, f2, this.L);
                    }
                }
            } else {
                this.y.left = pointF.x - ((this.x.width() / 2.0f) + this.j);
                this.y.top = pointF.y - ((this.x.height() / 2.0f) + (this.j * 0.5f));
                this.y.right = pointF.x + (this.x.width() / 2.0f) + this.j;
                this.y.bottom = pointF.y + (this.x.height() / 2.0f) + (this.j * 0.5f);
                float height = this.y.height() / 2.0f;
                if (this.f5033e != null) {
                    a(canvas);
                } else {
                    canvas.drawRoundRect(this.y, height, height, this.K);
                    if (this.f5031c != 0 && this.f5036h > 0.0f) {
                        canvas.drawRoundRect(this.y, height, height, this.L);
                    }
                }
            }
            if (!this.l.isEmpty() && this.k > 0) {
                String str = this.l;
                float f6 = pointF.x;
                RectF rectF2 = this.y;
                float f7 = rectF2.bottom + rectF2.top;
                Paint.FontMetrics fontMetrics = this.A;
                canvas.drawText(str, f6, ((f7 - fontMetrics.bottom) - fontMetrics.top) / 2.0f, this.J);
            }
        }
    }

    public final void a(Canvas canvas) {
        this.K.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        RectF rectF = this.y;
        int i2 = (int) rectF.left;
        int i3 = (int) rectF.top;
        int i4 = (int) rectF.right;
        int i5 = (int) rectF.bottom;
        if (this.f5035g) {
            i4 = i2 + this.f5034f.getWidth();
            i5 = this.f5034f.getHeight() + i3;
            canvas.saveLayer(i2, i3, i4, i5, null, 31);
        }
        this.f5033e.setBounds(i2, i3, i4, i5);
        this.f5033e.draw(canvas);
        if (this.f5035g) {
            this.K.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(this.f5034f, i2, i3, this.K);
            canvas.restore();
            this.K.setXfermode(null);
            if (this.l.isEmpty() || this.l.length() == 1) {
                canvas.drawCircle(this.y.centerX(), this.y.centerY(), this.y.width() / 2.0f, this.L);
                return;
            }
            RectF rectF2 = this.y;
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, this.y.height() / 2.0f, this.L);
            return;
        }
        canvas.drawRect(this.y, this.L);
    }

    public void a(PointF pointF) {
        if (this.l != null) {
            b bVar = this.M;
            if (bVar == null || !bVar.isRunning()) {
                b(true);
                this.M = new b(a(), pointF, this);
                this.M.start();
                d(0);
            }
        }
    }

    @Override // e.t.a.h.f.k.k.a
    public e.t.a.h.f.k.k.a a(int i2, float f2, boolean z) {
        this.f5031c = i2;
        if (z) {
            f2 = e0.a(f2);
        }
        this.f5036h = f2;
        invalidate();
        return this;
    }

    @Override // e.t.a.h.f.k.k.a
    public e.t.a.h.f.k.k.a a(int i2) {
        this.f5032d = i2;
        invalidate();
        return this;
    }

    @Override // e.t.a.h.f.k.k.a
    public e.t.a.h.f.k.k.a a(float f2, boolean z) {
        if (z) {
            f2 = e0.a(f2);
        }
        this.j = f2;
        b();
        invalidate();
        return this;
    }

    @Override // e.t.a.h.f.k.k.a
    public e.t.a.h.f.k.k.a a(boolean z) {
        this.P = z;
        return this;
    }
}
