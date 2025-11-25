package com.comod.baselib.view.floatball.menu;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import e.f.a.e.c.e.a;
import e.f.a.e.c.e.c;
import e.f.a.e.c.f.b;

/* loaded from: classes.dex */
public class MenuLayout extends ViewGroup implements a {
    public static int m;

    /* renamed from: b  reason: collision with root package name */
    public int f1051b;

    /* renamed from: c  reason: collision with root package name */
    public int f1052c;

    /* renamed from: d  reason: collision with root package name */
    public float f1053d;

    /* renamed from: e  reason: collision with root package name */
    public float f1054e;

    /* renamed from: f  reason: collision with root package name */
    public int f1055f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1056g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1057h;

    /* renamed from: i  reason: collision with root package name */
    public int f1058i;
    public int j;
    public int k;
    public c l;

    public MenuLayout(Context context) {
        this(context, null);
    }

    private int getLayoutSize() {
        this.f1055f = a(Math.abs(this.f1054e - this.f1053d), getChildCount(), this.f1051b, this.f1052c, m);
        return (this.f1055f * 2) + this.f1051b + this.f1052c + 20;
    }

    private int getRadiusAndPadding() {
        return this.f1055f + (this.f1052c * 2);
    }

    public void a(int i2) {
        int layoutSize = getLayoutSize();
        switch (i2) {
            case 1:
                int i3 = layoutSize / 2;
                this.j = i3 - getRadiusAndPadding();
                this.k = i3 - getRadiusAndPadding();
                return;
            case 2:
                int i4 = layoutSize / 2;
                this.j = i4;
                this.k = i4 - getRadiusAndPadding();
                return;
            case 3:
                int i5 = layoutSize / 2;
                this.j = getRadiusAndPadding() + i5;
                this.k = i5 - getRadiusAndPadding();
                return;
            case 4:
                int i6 = layoutSize / 2;
                this.j = i6 - getRadiusAndPadding();
                this.k = i6;
                return;
            case 5:
                int i7 = layoutSize / 2;
                this.j = i7;
                this.k = i7;
                return;
            case 6:
                int i8 = layoutSize / 2;
                this.j = getRadiusAndPadding() + i8;
                this.k = i8;
                return;
            case 7:
                int i9 = layoutSize / 2;
                this.j = i9 - getRadiusAndPadding();
                this.k = i9 + getRadiusAndPadding();
                return;
            case 8:
                int i10 = layoutSize / 2;
                this.j = i10;
                this.k = i10 + getRadiusAndPadding();
                return;
            case 9:
                int i11 = layoutSize / 2;
                this.j = getRadiusAndPadding() + i11;
                this.k = i11 + getRadiusAndPadding();
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
        if (r2 == 90.0f) goto L_0x001f;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f A[LOOP:0: B:15:0x002d->B:16:0x002f, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(int r10) {
        /*
            r9 = this;
            int r0 = r9.getChildCount()
            float r1 = r9.f1053d
            float r2 = r9.f1054e
            float r2 = r2 - r1
            float r2 = java.lang.Math.abs(r2)
            r3 = 1
            if (r0 != r3) goto L_0x0016
        L_0x0010:
            int r3 = r0 + 1
            float r3 = (float) r3
            float r2 = r2 / r3
            float r1 = r1 + r2
            goto L_0x002c
        L_0x0016:
            r3 = 2
            if (r0 != r3) goto L_0x0024
            r3 = 1119092736(0x42b40000, float:90.0)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x0010
        L_0x001f:
            int r3 = r0 + (-1)
            float r3 = (float) r3
        L_0x0022:
            float r2 = r2 / r3
            goto L_0x002c
        L_0x0024:
            r3 = 1135869952(0x43b40000, float:360.0)
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 != 0) goto L_0x001f
            float r3 = (float) r0
            goto L_0x0022
        L_0x002c:
            r3 = 0
        L_0x002d:
            if (r3 >= r0) goto L_0x0050
            int r4 = r9.getChildDrawingOrder(r0, r3)
            int r5 = r9.j
            int r6 = r9.k
            int r7 = r9.f1051b
            android.graphics.Rect r5 = a(r5, r6, r10, r1, r7)
            float r1 = r1 + r2
            android.view.View r4 = r9.getChildAt(r4)
            int r6 = r5.left
            int r7 = r5.top
            int r8 = r5.right
            int r5 = r5.bottom
            r4.layout(r6, r7, r8, r5)
            int r3 = r3 + 1
            goto L_0x002d
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.view.floatball.menu.MenuLayout.b(int):void");
    }

    public final boolean c() {
        int i2 = (int) (this.f1053d / 90.0f);
        return i2 == 0 || i2 == 3;
    }

    public boolean d() {
        return this.f1057h;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        return !c() ? (i2 - i3) - 1 : i3;
    }

    public int getChildSize() {
        return this.f1051b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (!this.f1057h) {
            a(this.f1058i);
            b(0);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int layoutSize = getLayoutSize();
        setMeasuredDimension(layoutSize, layoutSize);
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            getChildAt(i4).measure(MeasureSpec.makeMeasureSpec(this.f1051b, AntiCollisionHashMap.MAXIMUM_CAPACITY), MeasureSpec.makeMeasureSpec(this.f1051b, AntiCollisionHashMap.MAXIMUM_CAPACITY));
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f1057h) {
            super.requestLayout();
        }
    }

    public void setArc(float f2, float f3, int i2) {
        this.f1058i = i2;
        if (this.f1053d != f2 || this.f1054e != f3) {
            this.f1053d = f2;
            this.f1054e = f3;
            a(i2);
            requestLayout();
        }
    }

    public void setChildSize(int i2) {
        this.f1051b = i2;
    }

    public void setExpand(boolean z) {
        this.f1056g = z;
    }

    public MenuLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1052c = 5;
        this.f1056g = false;
        this.f1057h = false;
        this.f1058i = 1;
        this.j = 0;
        this.k = 0;
        m = b.a(context, 65.0f);
        this.l = new c(this);
        setChildrenDrawingOrderEnabled(true);
    }

    public boolean b() {
        return this.f1056g;
    }

    public void setArc(float f2, float f3) {
        setArc(f2, f3, this.f1058i);
    }

    public static int a(float f2, int i2, int i3, int i4, int i5) {
        if (i2 < 2) {
            return i5;
        }
        if (f2 != 360.0f) {
            i2--;
        }
        double d2 = (i3 + i4) / 2;
        double sin = Math.sin(Math.toRadians((f2 / i2) / 2.0f));
        Double.isNaN(d2);
        return Math.max((int) (d2 / sin), i5);
    }

    public static Rect a(int i2, int i3, int i4, float f2, int i5) {
        double d2 = i2;
        double d3 = i4;
        double d4 = f2;
        double cos = Math.cos(Math.toRadians(d4));
        Double.isNaN(d3);
        Double.isNaN(d2);
        double d5 = d2 + (cos * d3);
        double d6 = i3;
        double sin = Math.sin(Math.toRadians(d4));
        Double.isNaN(d3);
        Double.isNaN(d6);
        double d7 = d6 + (d3 * sin);
        double d8 = i5 / 2;
        Double.isNaN(d8);
        Double.isNaN(d8);
        Double.isNaN(d8);
        Double.isNaN(d8);
        return new Rect((int) (d5 - d8), (int) (d7 - d8), (int) (d5 + d8), (int) (d7 + d8));
    }

    public void a(int i2, int i3) {
        this.f1058i = i2;
        this.f1056g = !this.f1056g;
        this.f1057h = true;
        this.f1055f = a(Math.abs(this.f1054e - this.f1053d), getChildCount(), this.f1051b, this.f1052c, m);
        this.l.a(this.f1056g ? 0 : this.f1055f, 0, this.f1056g ? this.f1055f : -this.f1055f, 0, i3);
    }

    @Override // e.f.a.e.c.e.a
    public void a(int i2, int i3, int i4, int i5) {
        b(i4);
    }

    @Override // e.f.a.e.c.e.a
    public void a() {
        this.f1057h = false;
        if (!this.f1056g) {
            ((FloatMenu) getParent()).b();
        }
    }
}
