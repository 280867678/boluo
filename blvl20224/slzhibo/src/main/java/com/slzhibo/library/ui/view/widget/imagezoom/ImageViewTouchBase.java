package com.slzhibo.library.ui.view.widget.imagezoom;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public abstract class ImageViewTouchBase extends ImageView implements e.t.a.h.f.k.s.b.a {
    public static boolean C = false;
    public e A;
    public f B;

    /* renamed from: b  reason: collision with root package name */
    public Matrix f5219b;

    /* renamed from: c  reason: collision with root package name */
    public Matrix f5220c;

    /* renamed from: d  reason: collision with root package name */
    public Matrix f5221d;

    /* renamed from: e  reason: collision with root package name */
    public Runnable f5222e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5223f;

    /* renamed from: g  reason: collision with root package name */
    public float f5224g;

    /* renamed from: h  reason: collision with root package name */
    public float f5225h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5226i;
    public boolean j;
    public final Matrix k;
    public final float[] l;
    public DisplayType m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public PointF s;
    public RectF t;
    public RectF u;
    public RectF v;
    public PointF w;
    public RectF x;
    public RectF y;
    public Animator z;

    /* loaded from: classes2.dex */
    public enum DisplayType {
        NONE,
        FIT_TO_SCREEN,
        FIT_IF_BIGGER,
        FIT_HEIGHT,
        FIT_WIDTH
    }

    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Drawable f5227b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Matrix f5228c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ float f5229d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ float f5230e;

        public a(Drawable drawable, Matrix matrix, float f2, float f3) {
            this.f5227b = drawable;
            this.f5228c = matrix;
            this.f5229d = f2;
            this.f5230e = f3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageViewTouchBase.this.setImageDrawable(this.f5227b, this.f5228c, this.f5229d, this.f5230e);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b  reason: collision with root package name */
        public float f5232b = 0.0f;

        /* renamed from: c  reason: collision with root package name */
        public float f5233c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ ValueAnimator f5234d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ ValueAnimator f5235e;

        public b(ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
            this.f5234d = valueAnimator;
            this.f5235e = valueAnimator2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) this.f5234d.getAnimatedValue()).floatValue();
            float floatValue2 = ((Float) this.f5235e.getAnimatedValue()).floatValue();
            ImageViewTouchBase.this.a(floatValue - this.f5232b, floatValue2 - this.f5233c);
            this.f5232b = floatValue;
            this.f5233c = floatValue2;
            ImageViewTouchBase.this.postInvalidateOnAnimation();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
            RectF a2 = imageViewTouchBase.a(imageViewTouchBase.f5220c, true, true);
            if (a2.left != 0.0f || a2.top != 0.0f) {
                ImageViewTouchBase.this.b(a2.left, a2.top);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* loaded from: classes2.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ float f5238b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ float f5239c;

        public d(float f2, float f3) {
            this.f5238b = f2;
            this.f5239c = f3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ImageViewTouchBase.this.b(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f5238b, this.f5239c);
            ImageViewTouchBase.this.postInvalidateOnAnimation();
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a(Drawable drawable);
    }

    /* loaded from: classes2.dex */
    public interface f {
        void a(boolean z, int i2, int i3, int i4, int i5);
    }

    public ImageViewTouchBase(Context context) {
        this(context, null);
    }

    public void a(float f2) {
    }

    public void a(Context context, AttributeSet attributeSet, int i2) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.q = viewConfiguration.getScaledMinimumFlingVelocity();
        this.r = viewConfiguration.getScaledMaximumFlingVelocity();
        this.p = getResources().getInteger(17694720);
        setScaleType(ScaleType.MATRIX);
    }

    public void a(RectF rectF, PointF pointF) {
        if (rectF == null) {
        }
    }

    public void b(Drawable drawable) {
        if (C) {
            Log.i("ImageViewTouchBase", "onDrawableChanged");
            Log.v("ImageViewTouchBase", "scale: " + getScale() + ", minScale: " + getMinScale());
        }
        a(drawable);
    }

    public void c() {
    }

    public void c(Drawable drawable) {
        if (drawable != null) {
            this.t.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        } else {
            this.t.setEmpty();
        }
    }

    public void d() {
        if (C) {
            Log.i("ImageViewTouchBase", "resetMatrix");
        }
        this.f5220c = new Matrix();
        float a2 = a(getDisplayType());
        setImageMatrix(getImageViewMatrix());
        if (C) {
            Log.d("ImageViewTouchBase", "default scale: " + a2 + ", scale: " + getScale());
        }
        if (a2 != getScale()) {
            b(a2);
        }
        postInvalidate();
    }

    public float e(Matrix matrix) {
        return a(matrix, 4);
    }

    public void f(Matrix matrix) {
        float a2 = a(matrix, 0);
        float a3 = a(matrix, 4);
        float a4 = a(matrix, 2);
        float a5 = a(matrix, 5);
        Log.d("ImageViewTouchBase", "matrix: { x: " + a4 + ", y: " + a5 + ", scalex: " + a2 + ", scaley: " + a3 + " }");
    }

    public float getBaseScale() {
        return c(this.f5219b);
    }

    public boolean getBitmapChanged() {
        return this.o;
    }

    public RectF getBitmapRect() {
        return a(this.f5220c);
    }

    public PointF getCenter() {
        return this.s;
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.f5220c);
    }

    public DisplayType getDisplayType() {
        return this.m;
    }

    public Matrix getImageViewMatrix() {
        return b(this.f5220c);
    }

    public float getMaxScale() {
        if (this.f5224g == -1.0f) {
            this.f5224g = a();
        }
        return this.f5224g;
    }

    public float getMinScale() {
        if (C) {
            Log.i("ImageViewTouchBase", "getMinScale, mMinZoom: " + this.f5225h);
        }
        if (this.f5225h == -1.0f) {
            this.f5225h = b();
        }
        if (C) {
            Log.v("ImageViewTouchBase", "mMinZoom: " + this.f5225h);
        }
        return this.f5225h;
    }

    @Override // android.view.View
    @SuppressLint({"Override"})
    public float getRotation() {
        return 0.0f;
    }

    public float getScale() {
        return c(this.f5220c);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (C) {
            Log.i("ImageViewTouchBase", "onConfigurationChanged. scale: " + getScale() + ", minScale: " + getMinScale() + ", mUserScaled: " + this.f5223f);
        }
        if (this.f5223f) {
            this.f5223f = Math.abs(getScale() - getMinScale()) > 0.1f;
        }
        if (C) {
            Log.v("ImageViewTouchBase", "mUserScaled: " + this.f5223f);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getScaleType() == ScaleType.FIT_XY) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        float f2;
        boolean z2;
        float f3;
        boolean z3;
        float f4;
        if (C) {
            Log.e("ImageViewTouchBase", "onLayout: " + z + ", bitmapChanged: " + this.o + ", scaleChanged: " + this.n);
        }
        float f5 = 0.0f;
        if (z) {
            this.y.set(this.x);
            a(i2, i3, i4, i5);
            f5 = this.x.width() - this.y.width();
            f2 = this.x.height() - this.y.height();
        } else {
            f2 = 0.0f;
        }
        super.onLayout(z, i2, i3, i4, i5);
        Runnable runnable = this.f5222e;
        if (runnable != null) {
            this.f5222e = null;
            runnable.run();
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            if (this.o) {
                b(drawable);
            }
            if (z || this.o || this.n) {
                b(i2, i3, i4, i5);
            }
            if (this.o) {
                z2 = false;
                this.o = false;
            } else {
                z2 = false;
            }
            if (this.n) {
                this.n = z2;
            }
        } else if (z || this.n || this.o) {
            if (this.o) {
                this.f5223f = false;
                this.f5219b.reset();
                if (!this.j) {
                    this.f5225h = -1.0f;
                }
                if (!this.f5226i) {
                    this.f5224g = -1.0f;
                }
            }
            float a2 = a(getDisplayType());
            float c2 = c(this.f5219b);
            float scale = getScale();
            float min = Math.min(1.0f, 1.0f / c2);
            a(drawable, this.f5219b, this.x);
            float c3 = c(this.f5219b);
            if (C) {
                Log.d("ImageViewTouchBase", "old matrix scale: " + c2);
                Log.d("ImageViewTouchBase", "new matrix scale: " + c3);
                Log.d("ImageViewTouchBase", "old min scale: " + min);
                Log.d("ImageViewTouchBase", "old scale: " + scale);
            }
            if (this.o || this.n) {
                if (C) {
                    Log.d("ImageViewTouchBase", "display type: " + getDisplayType());
                    Log.d("ImageViewTouchBase", "newMatrix: " + this.f5221d);
                }
                Matrix matrix = this.f5221d;
                if (matrix != null) {
                    this.f5220c.set(matrix);
                    this.f5221d = null;
                    f3 = getScale();
                } else {
                    this.f5220c.reset();
                    f3 = a(getDisplayType());
                }
                setImageMatrix(getImageViewMatrix());
                if (f3 != getScale()) {
                    if (C) {
                        Log.v("ImageViewTouchBase", "scale != getScale: " + f3 + " != " + getScale());
                    }
                    b(f3);
                }
            } else if (z) {
                if (!this.j) {
                    f4 = -1.0f;
                    this.f5225h = -1.0f;
                } else {
                    f4 = -1.0f;
                }
                if (!this.f5226i) {
                    this.f5224g = f4;
                }
                setImageMatrix(getImageViewMatrix());
                a(-f5, -f2);
                if (!this.f5223f) {
                    float a3 = a(getDisplayType());
                    if (C) {
                        Log.v("ImageViewTouchBase", "!userScaled. scale=" + a3);
                    }
                    b(a3);
                    f3 = a3;
                } else {
                    f3 = Math.abs(scale - min) > 0.1f ? (c2 / c3) * scale : 1.0f;
                    if (C) {
                        Log.v("ImageViewTouchBase", "userScaled. scale=" + f3);
                    }
                    b(f3);
                }
                if (C) {
                    Log.d("ImageViewTouchBase", "old min scale: " + a2);
                    Log.d("ImageViewTouchBase", "old scale: " + scale);
                    Log.d("ImageViewTouchBase", "new scale: " + f3);
                }
            } else {
                f3 = 1.0f;
            }
            if (f3 > getMaxScale() || f3 < getMinScale()) {
                b(f3);
            }
            a(true, true);
            if (this.o) {
                b(drawable);
            }
            if (z || this.o || this.n) {
                b(i2, i3, i4, i5);
            }
            if (this.n) {
                z3 = false;
                this.n = false;
            } else {
                z3 = false;
            }
            if (this.o) {
                this.o = z3;
            }
            if (C) {
                Log.d("ImageViewTouchBase", "scale: " + getScale() + ", minScale: " + getMinScale() + ", maxScale: " + getMaxScale());
            }
        }
    }

    public void setDisplayType(DisplayType displayType) {
        if (displayType != this.m) {
            if (C) {
                Log.i("ImageViewTouchBase", "setDisplayType: " + displayType);
            }
            this.f5223f = false;
            this.m = displayType;
            this.n = true;
            requestLayout();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageBitmap(bitmap, null, -1.0f, -1.0f);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        setImageDrawable(drawable, null, -1.0f, -1.0f);
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        Matrix imageMatrix = getImageMatrix();
        boolean z = (matrix == null && !imageMatrix.isIdentity()) || (matrix != null && !imageMatrix.equals(matrix));
        super.setImageMatrix(matrix);
        if (z) {
            c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        setImageDrawable(getContext().getResources().getDrawable(i2));
    }

    public void setMaxScale(float f2) {
        if (C) {
            Log.d("ImageViewTouchBase", "setMaxZoom: " + f2);
        }
        this.f5224g = f2;
    }

    public void setMinScale(float f2) {
        if (C) {
            Log.d("ImageViewTouchBase", "setMinZoom: " + f2);
        }
        this.f5225h = f2;
    }

    public void setOnDrawableChangedListener(e eVar) {
        this.A = eVar;
    }

    public void setOnLayoutChangeListener(f fVar) {
        this.B = fVar;
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void e() {
        Animator animator = this.z;
        if (animator != null) {
            animator.cancel();
            this.z = null;
        }
    }

    public void setImageBitmap(Bitmap bitmap, Matrix matrix, float f2, float f3) {
        if (bitmap != null) {
            setImageDrawable(new e.t.a.h.f.k.s.a.a(bitmap), matrix, f2, f3);
        } else {
            setImageDrawable(null, matrix, f2, f3);
        }
    }

    public void setImageDrawable(Drawable drawable, Matrix matrix, float f2, float f3) {
        if (getWidth() <= 0) {
            this.f5222e = new a(drawable, matrix, f2, f3);
        } else {
            a(drawable, matrix, f2, f3);
        }
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5219b = new Matrix();
        this.f5220c = new Matrix();
        this.f5222e = null;
        this.f5223f = false;
        this.f5224g = -1.0f;
        this.f5225h = -1.0f;
        this.k = new Matrix();
        this.l = new float[9];
        this.m = DisplayType.FIT_IF_BIGGER;
        this.s = new PointF();
        this.t = new RectF();
        this.u = new RectF();
        this.v = new RectF();
        this.w = new PointF();
        this.x = new RectF();
        this.y = new RectF();
        a(context, attributeSet, i2);
    }

    public float c(Matrix matrix) {
        return a(matrix, 0);
    }

    public void b(int i2, int i3, int i4, int i5) {
        if (C) {
            Log.i("ImageViewTouchBase", "onLayoutChanged");
        }
        a(i2, i3, i4, i5);
    }

    public void a(float f2, float f3, float f4, float f5) {
        this.x.set(f2, f3, f4, f5);
        this.s.x = this.x.centerX();
        this.s.y = this.x.centerY();
    }

    public float b() {
        if (C) {
            Log.i("ImageViewTouchBase", "computeMinZoom");
        }
        if (getDrawable() == null) {
            return 1.0f;
        }
        float min = Math.min(1.0f, 1.0f / c(this.f5219b));
        if (C) {
            Log.i("ImageViewTouchBase", "computeMinZoom: " + min);
        }
        return min;
    }

    public float a(DisplayType displayType) {
        if (displayType == DisplayType.FIT_TO_SCREEN) {
            return 1.0f;
        }
        if (displayType == DisplayType.FIT_IF_BIGGER) {
            return Math.min(1.0f, 1.0f / c(this.f5219b));
        }
        if (displayType == DisplayType.FIT_HEIGHT) {
            return getHeight() / (e(this.f5219b) * this.t.height());
        }
        if (displayType == DisplayType.FIT_WIDTH) {
            return getWidth() / (d(this.f5219b) * this.t.width());
        }
        return 1.0f / c(this.f5219b);
    }

    public float d(Matrix matrix) {
        return a(matrix, 0);
    }

    public Matrix b(Matrix matrix) {
        this.k.set(this.f5219b);
        this.k.postConcat(matrix);
        return this.k;
    }

    public void a(Drawable drawable, Matrix matrix, float f2, float f3) {
        this.f5219b.reset();
        super.setImageDrawable(drawable);
        if (f2 == -1.0f || f3 == -1.0f) {
            this.f5225h = -1.0f;
            this.f5224g = -1.0f;
            this.j = false;
            this.f5226i = false;
        } else {
            float min = Math.min(f2, f3);
            float max = Math.max(min, f3);
            this.f5225h = min;
            this.f5224g = max;
            this.j = true;
            this.f5226i = true;
            if (getDisplayType() == DisplayType.FIT_TO_SCREEN || getDisplayType() == DisplayType.FIT_IF_BIGGER) {
                if (this.f5225h >= 1.0f) {
                    this.j = false;
                    this.f5225h = -1.0f;
                }
                if (this.f5224g <= 1.0f) {
                    this.f5226i = true;
                    this.f5224g = -1.0f;
                }
            }
        }
        if (matrix != null) {
            this.f5221d = new Matrix(matrix);
        }
        if (C) {
            Log.v("ImageViewTouchBase", "mMinZoom: " + this.f5225h + ", mMaxZoom: " + this.f5224g);
        }
        this.o = true;
        c(drawable);
        requestLayout();
    }

    public void b(float f2) {
        if (C) {
            Log.i("ImageViewTouchBase", "zoomTo: " + f2);
        }
        if (f2 > getMaxScale()) {
            f2 = getMaxScale();
        }
        if (f2 < getMinScale()) {
            f2 = getMinScale();
        }
        if (C) {
            Log.d("ImageViewTouchBase", "sanitized scale: " + f2);
        }
        PointF center = getCenter();
        b(f2, center.x, center.y);
    }

    public void b(float f2, float f3, float f4) {
        if (f2 > getMaxScale()) {
            f2 = getMaxScale();
        }
        a(f2 / getScale(), f3, f4);
        a(getScale());
        a(true, true);
    }

    public void b(float f2, float f3) {
        a(f2, f3);
    }

    public void a(int i2, int i3, int i4, int i5) {
        f fVar = this.B;
        if (fVar != null) {
            fVar.a(true, i2, i3, i4, i5);
        }
    }

    public void a(Drawable drawable) {
        e eVar = this.A;
        if (eVar != null) {
            eVar.a(drawable);
        }
    }

    public float a() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        float max = Math.max(this.t.width() / this.x.width(), this.t.height() / this.x.height()) * 4.0f;
        if (C) {
            Log.i("ImageViewTouchBase", "computeMaxZoom: " + max);
        }
        return max;
    }

    public void a(Drawable drawable, Matrix matrix, RectF rectF) {
        float width = this.t.width();
        float height = this.t.height();
        matrix.reset();
        float min = Math.min(rectF.width() / width, rectF.height() / height);
        matrix.postScale(min, min);
        matrix.postTranslate(rectF.left, rectF.top);
        matrix.postTranslate((rectF.width() - (width * min)) / 2.0f, (rectF.height() - (height * min)) / 2.0f);
        f(matrix);
    }

    public float a(Matrix matrix, int i2) {
        matrix.getValues(this.l);
        return this.l[i2];
    }

    public RectF a(Matrix matrix) {
        b(matrix).mapRect(this.u, this.t);
        return this.u;
    }

    public void a(boolean z, boolean z2) {
        if (getDrawable() != null) {
            RectF a2 = a(this.f5220c, z, z2);
            if (a2.left != 0.0f || a2.top != 0.0f) {
                a(a2.left, a2.top);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
        if (r7 < r8) goto L_0x0071;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public RectF a(Matrix r7, boolean r8, boolean r9) {
        /*
            r6 = this;
            android.graphics.drawable.Drawable r0 = r6.getDrawable()
            r1 = 0
            if (r0 != 0) goto L_0x000d
            android.graphics.RectF r7 = new android.graphics.RectF
            r7.<init>(r1, r1, r1, r1)
            return r7
        L_0x000d:
            android.graphics.RectF r0 = r6.v
            r0.set(r1, r1, r1, r1)
            android.graphics.RectF r7 = r6.a(r7)
            float r0 = r7.height()
            float r2 = r7.width()
            r3 = 1073741824(0x40000000, float:2.0)
            if (r9 == 0) goto L_0x0055
            android.graphics.RectF r9 = r6.x
            float r9 = r9.height()
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 >= 0) goto L_0x003d
            android.graphics.RectF r9 = r6.x
            float r9 = r9.height()
            float r9 = r9 - r0
            float r9 = r9 / r3
            float r0 = r7.top
            android.graphics.RectF r4 = r6.x
            float r4 = r4.top
            float r0 = r0 - r4
            float r9 = r9 - r0
            goto L_0x0056
        L_0x003d:
            float r9 = r7.top
            android.graphics.RectF r0 = r6.x
            float r4 = r0.top
            int r5 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r5 <= 0) goto L_0x004a
            float r9 = r9 - r4
            float r9 = -r9
            goto L_0x0056
        L_0x004a:
            float r9 = r7.bottom
            float r0 = r0.bottom
            int r4 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r4 >= 0) goto L_0x0055
            float r9 = r0 - r9
            goto L_0x0056
        L_0x0055:
            r9 = 0
        L_0x0056:
            if (r8 == 0) goto L_0x008a
            android.graphics.RectF r8 = r6.x
            float r8 = r8.width()
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x0074
            android.graphics.RectF r8 = r6.x
            float r8 = r8.width()
            float r8 = r8 - r2
            float r8 = r8 / r3
            float r7 = r7.left
            android.graphics.RectF r0 = r6.x
            float r0 = r0.left
            float r7 = r7 - r0
        L_0x0071:
            float r7 = r8 - r7
            goto L_0x008b
        L_0x0074:
            float r8 = r7.left
            android.graphics.RectF r0 = r6.x
            float r2 = r0.left
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x0081
            float r8 = r8 - r2
            float r7 = -r8
            goto L_0x008b
        L_0x0081:
            float r7 = r7.right
            float r8 = r0.right
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 >= 0) goto L_0x008a
            goto L_0x0071
        L_0x008a:
            r7 = 0
        L_0x008b:
            android.graphics.RectF r8 = r6.v
            r8.set(r7, r9, r1, r1)
            android.graphics.RectF r7 = r6.v
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase.a(android.graphics.Matrix, boolean, boolean):android.graphics.RectF");
    }

    public void a(float f2, float f3) {
        if (f2 != 0.0f || f3 != 0.0f) {
            this.f5220c.postTranslate(f2, f3);
            setImageMatrix(getImageViewMatrix());
        }
    }

    public void a(float f2, float f3, float f4) {
        this.f5220c.postScale(f2, f2, f3, f4);
        setImageMatrix(getImageViewMatrix());
    }

    public void a(float f2, long j) {
        PointF center = getCenter();
        a(f2, center.x, center.y, j);
    }

    public void a(double d2, double d3) {
        RectF bitmapRect = getBitmapRect();
        this.w.set((float) d2, (float) d3);
        a(bitmapRect, this.w);
        PointF pointF = this.w;
        if (pointF.x != 0.0f || pointF.y != 0.0f) {
            PointF pointF2 = this.w;
            a(pointF2.x, pointF2.y);
            a(true, true);
        }
    }

    public void a(float f2, float f3, long j) {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, f2).setDuration(j);
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, f3).setDuration(j);
        e();
        this.z = new AnimatorSet();
        ((AnimatorSet) this.z).playTogether(duration, duration2);
        this.z.setDuration(j);
        this.z.setInterpolator(new DecelerateInterpolator());
        this.z.start();
        duration2.addUpdateListener(new b(duration, duration2));
        this.z.addListener(new c());
    }

    public void a(float f2, float f3, float f4, long j) {
        if (f2 > getMaxScale()) {
            f2 = getMaxScale();
        }
        float scale = getScale();
        Matrix matrix = new Matrix(this.f5220c);
        matrix.postScale(f2, f2, f3, f4);
        RectF a2 = a(matrix, true, true);
        float f5 = f4 + (a2.top * f2);
        e();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(scale, f2);
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(new DecelerateInterpolator(1.0f));
        ofFloat.addUpdateListener(new d(f3 + (a2.left * f2), f5));
        ofFloat.start();
    }
}
