package com.slzhibo.library.ui.view.widget.guideview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/* loaded from: classes2.dex */
public class MaskView extends ViewGroup {

    /* renamed from: b  reason: collision with root package name */
    public final RectF f5197b;

    /* renamed from: c  reason: collision with root package name */
    public Bitmap f5198c;

    /* renamed from: d  reason: collision with root package name */
    public final RectF f5199d;

    /* renamed from: e  reason: collision with root package name */
    public final RectF f5200e;

    /* renamed from: f  reason: collision with root package name */
    public final Paint f5201f;

    /* renamed from: g  reason: collision with root package name */
    public int f5202g;

    /* renamed from: h  reason: collision with root package name */
    public int f5203h;

    /* renamed from: i  reason: collision with root package name */
    public int f5204i;
    public int j;
    public int k;
    public boolean l;
    public int m;
    public int n;
    public Paint o;
    public Paint p;
    public Bitmap q;
    public Canvas r;
    public boolean s;
    public int t;
    public int u;
    public boolean v;
    public PorterDuffXfermode w;

    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f5205a = 4;

        /* renamed from: b  reason: collision with root package name */
        public int f5206b = 32;

        /* renamed from: c  reason: collision with root package name */
        public int f5207c = 0;

        /* renamed from: d  reason: collision with root package name */
        public int f5208d = 0;

        public LayoutParams(int i2, int i3) {
            super(i2, i3);
        }
    }

    public MaskView(Context context) {
        this(context, null, 0);
    }

    public final void a(View view, RectF rectF, int i2) {
        if (i2 == 16) {
            rectF.left = this.f5197b.left;
            rectF.right = rectF.left + view.getMeasuredWidth();
        } else if (i2 == 32) {
            rectF.left = (this.f5197b.width() - view.getMeasuredWidth()) / 2.0f;
            rectF.right = (this.f5197b.width() + view.getMeasuredWidth()) / 2.0f;
            rectF.offset(this.f5197b.left, 0.0f);
        } else if (i2 == 48) {
            rectF.right = this.f5197b.right;
            rectF.left = rectF.right - view.getMeasuredWidth();
        }
    }

    public final void b(View view, RectF rectF, int i2) {
        if (i2 == 16) {
            rectF.top = this.f5197b.top;
            rectF.bottom = rectF.top + view.getMeasuredHeight();
        } else if (i2 == 32) {
            rectF.top = (this.f5197b.width() - view.getMeasuredHeight()) / 2.0f;
            rectF.bottom = (this.f5197b.width() + view.getMeasuredHeight()) / 2.0f;
            rectF.offset(0.0f, this.f5197b.top);
        } else if (i2 == 48) {
            RectF rectF2 = this.f5197b;
            rectF.bottom = rectF2.bottom;
            rectF.top = rectF2.bottom - view.getMeasuredHeight();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        long drawingTime = getDrawingTime();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            try {
                drawChild(canvas, getChildAt(i2), drawingTime);
            } catch (NullPointerException unused) {
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            clearFocus();
            this.r.setBitmap(null);
            this.q = null;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i2 = this.u;
        if (i2 != 0) {
            this.f5197b.offset(0.0f, i2);
            this.t += this.u;
            this.u = 0;
        }
        this.q.eraseColor(0);
        this.r.drawColor(this.f5201f.getColor());
        if (!this.l) {
            int i3 = this.n;
            if (i3 == 0) {
                Canvas canvas2 = this.r;
                RectF rectF = this.f5197b;
                int i4 = this.m;
                canvas2.drawRoundRect(rectF, i4, i4, this.o);
            } else if (i3 == 1) {
                this.r.drawCircle(this.f5197b.centerX(), this.f5197b.centerY(), this.f5197b.width() / 2.0f, this.o);
            } else if (i3 != 2) {
                Canvas canvas3 = this.r;
                RectF rectF2 = this.f5197b;
                int i5 = this.m;
                canvas3.drawRoundRect(rectF2, i5, i5, this.o);
            } else {
                this.f5197b.inset(-30.0f, -30.0f);
                this.p.setXfermode(this.w);
                this.r.drawOval(this.f5197b, this.p);
                this.p.setXfermode(null);
                this.f5197b.inset(-1.0f, -1.0f);
                this.r.drawBitmap(this.f5198c, (Rect) null, this.f5197b, this.p);
            }
        }
        Bitmap bitmap = this.q;
        RectF rectF3 = this.f5199d;
        canvas.drawBitmap(bitmap, rectF3.left, rectF3.top, (Paint) null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        LayoutParams layoutParams;
        int childCount = getChildCount();
        float f2 = getResources().getDisplayMetrics().density;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (!(childAt == null || (layoutParams = (LayoutParams) childAt.getLayoutParams()) == null)) {
                int i7 = layoutParams.f5205a;
                if (i7 == 1) {
                    RectF rectF = this.f5200e;
                    rectF.right = this.f5197b.left;
                    rectF.left = rectF.right - childAt.getMeasuredWidth();
                    b(childAt, this.f5200e, layoutParams.f5206b);
                } else if (i7 == 2) {
                    RectF rectF2 = this.f5200e;
                    rectF2.bottom = this.f5197b.top;
                    rectF2.top = rectF2.bottom - childAt.getMeasuredHeight();
                    a(childAt, this.f5200e, layoutParams.f5206b);
                } else if (i7 == 3) {
                    RectF rectF3 = this.f5200e;
                    rectF3.left = this.f5197b.right;
                    rectF3.right = rectF3.left + childAt.getMeasuredWidth();
                    b(childAt, this.f5200e, layoutParams.f5206b);
                } else if (i7 == 4) {
                    RectF rectF4 = this.f5200e;
                    rectF4.top = this.f5197b.bottom;
                    rectF4.bottom = rectF4.top + childAt.getMeasuredHeight();
                    a(childAt, this.f5200e, layoutParams.f5206b);
                } else if (i7 == 5) {
                    this.f5200e.left = (((int) this.f5197b.width()) - childAt.getMeasuredWidth()) >> 1;
                    this.f5200e.top = (((int) this.f5197b.height()) - childAt.getMeasuredHeight()) >> 1;
                    this.f5200e.right = (((int) this.f5197b.width()) + childAt.getMeasuredWidth()) >> 1;
                    this.f5200e.bottom = (((int) this.f5197b.height()) + childAt.getMeasuredHeight()) >> 1;
                    RectF rectF5 = this.f5200e;
                    RectF rectF6 = this.f5197b;
                    rectF5.offset(rectF6.left, rectF6.top);
                }
                this.f5200e.offset((int) ((layoutParams.f5207c * f2) + 0.5f), (int) ((layoutParams.f5208d * f2) + 0.5f));
                RectF rectF7 = this.f5200e;
                childAt.layout((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int size = MeasureSpec.getSize(i2);
        int size2 = MeasureSpec.getSize(i3);
        if (this.v) {
            this.t = size2;
            this.v = false;
        }
        int i4 = this.t;
        if (i4 > size2) {
            this.u = size2 - i4;
        } else if (i4 < size2) {
            this.u = size2 - i4;
        } else {
            this.u = 0;
        }
        setMeasuredDimension(size, size2);
        this.f5199d.set(0.0f, 0.0f, size, size2);
        a();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null) {
                measureChild(childAt, i2, i3);
            }
        }
    }

    public void setBitmap(Bitmap bitmap) {
        this.f5198c = bitmap;
    }

    public void setFullingAlpha(int i2) {
        this.f5201f.setAlpha(i2);
    }

    public void setFullingColor(int i2) {
        this.f5201f.setColor(i2);
    }

    public void setHighTargetCorner(int i2) {
        this.m = i2;
    }

    public void setHighTargetGraphStyle(int i2) {
        this.n = i2;
    }

    public void setOverlayTarget(boolean z) {
        this.l = z;
    }

    public void setPadding(int i2) {
        this.f5202g = i2;
    }

    public void setPaddingBottom(int i2) {
        this.k = i2;
    }

    public void setPaddingLeft(int i2) {
        this.f5203h = i2;
    }

    public void setPaddingRight(int i2) {
        this.j = i2;
    }

    public void setPaddingTop(int i2) {
        this.f5204i = i2;
    }

    public void setTargetRect(Rect rect) {
        this.f5197b.set(rect);
    }

    public MaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public MaskView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5197b = new RectF();
        this.f5199d = new RectF();
        this.f5200e = new RectF();
        this.f5202g = 0;
        this.f5203h = 0;
        this.f5204i = 0;
        this.j = 0;
        this.k = 0;
        this.l = false;
        this.m = 0;
        this.n = 0;
        this.u = 0;
        this.v = true;
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        int i3 = displayMetrics.widthPixels;
        int i4 = displayMetrics.heightPixels;
        this.f5199d.set(0.0f, 0.0f, i3, i4);
        this.q = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
        this.r = new Canvas(this.q);
        this.f5201f = new Paint();
        this.o = new Paint();
        this.o.setColor(-1);
        this.o.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.o.setFlags(1);
        this.w = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.p = new Paint();
    }

    public final void a() {
        b();
    }

    public final void b() {
        if (!this.s) {
            int i2 = this.f5202g;
            if (i2 != 0 && this.f5203h == 0) {
                this.f5197b.left -= i2;
            }
            int i3 = this.f5202g;
            if (i3 != 0 && this.f5204i == 0) {
                this.f5197b.top -= i3;
            }
            int i4 = this.f5202g;
            if (i4 != 0 && this.j == 0) {
                this.f5197b.right += i4;
            }
            int i5 = this.f5202g;
            if (i5 != 0 && this.k == 0) {
                this.f5197b.bottom += i5;
            }
            int i6 = this.f5203h;
            if (i6 != 0) {
                this.f5197b.left -= i6;
            }
            int i7 = this.f5204i;
            if (i7 != 0) {
                this.f5197b.top -= i7;
            }
            int i8 = this.j;
            if (i8 != 0) {
                this.f5197b.right += i8;
            }
            int i9 = this.k;
            if (i9 != 0) {
                this.f5197b.bottom += i9;
            }
            this.s = true;
        }
    }
}
