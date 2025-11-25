package com.slzhibo.library.ui.view.widget.tagview;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes2.dex */
public class TagView extends View {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public float E;
    public float F;
    public float G;
    public float H;
    public float J;
    public int K;
    public int L;
    public Path M;
    public Typeface N;
    public ValueAnimator O;
    public Bitmap P;
    public boolean Q;
    public float R;
    public float S;
    public int T;
    public float U;

    /* renamed from: b  reason: collision with root package name */
    public float f5687b;

    /* renamed from: c  reason: collision with root package name */
    public float f5688c;

    /* renamed from: d  reason: collision with root package name */
    public float f5689d;

    /* renamed from: e  reason: collision with root package name */
    public int f5690e;

    /* renamed from: f  reason: collision with root package name */
    public int f5691f;

    /* renamed from: g  reason: collision with root package name */
    public int f5692g;

    /* renamed from: h  reason: collision with root package name */
    public int f5693h;

    /* renamed from: i  reason: collision with root package name */
    public int f5694i;
    public int j;
    public boolean k;
    public boolean l;
    public int m;
    public c n;
    public float s;
    public Paint u;
    public Paint v;
    public RectF w;
    public String x;
    public String y;
    public boolean z;
    public int o = 5;
    public int p = 4;
    public int q = 500;
    public int r = 3;
    public boolean t = false;
    public int I = 1000;
    public boolean V = false;
    public Runnable W = new a();

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!TagView.this.A && !TagView.this.z && ((TagContainerLayout) TagView.this.getParent()).getTagViewState() == 0) {
                TagView.this.B = true;
                TagView.this.n.c(((Integer) TagView.this.getTag()).intValue(), TagView.this.getText());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ float f5696b;

        public b(float f2) {
            this.f5696b = f2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            TagView tagView = TagView.this;
            if (floatValue >= this.f5696b) {
                floatValue = 0.0f;
            }
            tagView.J = floatValue;
            TagView.this.postInvalidate();
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void a(int i2);

        void a(int i2, String str);

        void b(int i2, String str);

        void c(int i2, String str);
    }

    public TagView(Context context, String str) {
        super(context);
        a(context, str);
    }

    @TargetApi(11)
    public final void d() {
        if (Build.VERSION.SDK_INT >= 11 && this.G > 0.0f && this.H > 0.0f) {
            this.v.setColor(this.K);
            this.v.setAlpha(this.L);
            float max = Math.max(Math.max(Math.max(this.G, this.H), Math.abs(getMeasuredWidth() - this.G)), Math.abs(getMeasuredHeight() - this.H));
            this.O = ValueAnimator.ofFloat(0.0f, max).setDuration(this.I);
            this.O.addUpdateListener(new b(max));
            this.O.start();
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.k) {
            int y = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            int action = motionEvent.getAction();
            if (action == 0) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.D = y;
                this.C = x;
            } else if (action == 2 && !this.l && (Math.abs(this.D - y) > this.p || Math.abs(this.C - x) > this.p)) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                this.A = true;
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public float getCrossAreaPadding() {
        return this.S;
    }

    public float getCrossAreaWidth() {
        return this.R;
    }

    public int getCrossColor() {
        return this.T;
    }

    public float getCrossLineWidth() {
        return this.U;
    }

    public boolean getIsViewClickable() {
        return this.k;
    }

    public boolean getIsViewSelected() {
        return this.l;
    }

    public int getTagBackgroundColor() {
        return this.f5693h;
    }

    public int getTagSelectedBackgroundColor() {
        return this.f5694i;
    }

    public String getText() {
        return this.y;
    }

    @Override // android.view.View
    public int getTextDirection() {
        return this.r;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.u.setStyle(Paint.Style.FILL);
        this.u.setColor(getIsViewSelected() ? this.f5694i : this.f5693h);
        RectF rectF = this.w;
        float f2 = this.f5688c;
        canvas.drawRoundRect(rectF, f2, f2, this.u);
        this.u.setStyle(Paint.Style.STROKE);
        this.u.setStrokeWidth(this.f5687b);
        this.u.setColor(this.f5692g);
        RectF rectF2 = this.w;
        float f3 = this.f5688c;
        canvas.drawRoundRect(rectF2, f3, f3, this.u);
        c(canvas);
        this.u.setStyle(Paint.Style.FILL);
        this.u.setColor(this.j);
        int i2 = 0;
        if (this.r != 4) {
            String str = this.x;
            float width = ((a() ? getWidth() - getHeight() : getWidth()) / 2) - (this.F / 2.0f);
            if (b()) {
                i2 = getHeight() / 2;
            }
            canvas.drawText(str, width + i2, ((getHeight() / 2) + (this.E / 2.0f)) - this.s, this.u);
        } else if (this.t) {
            float width2 = ((a() ? getWidth() + getHeight() : getWidth()) / 2) + (this.F / 2.0f);
            char[] charArray = this.x.toCharArray();
            int length = charArray.length;
            while (i2 < length) {
                String valueOf = String.valueOf(charArray[i2]);
                width2 -= this.u.measureText(valueOf);
                canvas.drawText(valueOf, width2, ((getHeight() / 2) + (this.E / 2.0f)) - this.s, this.u);
                i2++;
            }
        } else {
            canvas.drawText(this.x, ((a() ? getWidth() + this.F : getWidth()) / 2.0f) - (this.F / 2.0f), ((getHeight() / 2) + (this.E / 2.0f)) - this.s, this.u);
        }
        a(canvas);
        b(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int i4 = (this.f5691f * 2) + ((int) this.E);
        int i5 = 0;
        int i6 = (this.f5690e * 2) + ((int) this.F) + (a() ? i4 : 0);
        if (b()) {
            i5 = i4;
        }
        int i7 = i6 + i5;
        this.R = Math.min(Math.max(this.R, i4), i7);
        setMeasuredDimension(i7, i4);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        RectF rectF = this.w;
        float f2 = this.f5687b;
        rectF.set(f2, f2, i2 - f2, i3 - f2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        c cVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.J = 0.0f;
            this.G = motionEvent.getX();
            this.H = motionEvent.getY();
            d();
        }
        if (a() && a(motionEvent) && (cVar = this.n) != null) {
            if (action == 1) {
                cVar.a(((Integer) getTag()).intValue());
            }
            return true;
        } else if (!this.k || this.n == null) {
            return super.onTouchEvent(motionEvent);
        } else {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0) {
                this.D = y;
                this.C = x;
                this.A = false;
                this.z = false;
                this.B = false;
                postDelayed(this.W, this.q);
            } else if (action == 1) {
                this.z = true;
                if (!this.B && !this.A) {
                    this.n.b(((Integer) getTag()).intValue(), getText());
                }
            } else if (action == 2 && !this.A && (Math.abs(this.C - x) > this.o || Math.abs(this.D - y) > this.o)) {
                this.A = true;
                if (this.l) {
                    this.n.a(((Integer) getTag()).intValue(), getText());
                }
            }
            return true;
        }
    }

    public void setBdDistance(float f2) {
        this.s = f2;
    }

    public void setBorderRadius(float f2) {
        this.f5688c = f2;
    }

    public void setBorderWidth(float f2) {
        this.f5687b = f2;
    }

    public void setCrossAreaPadding(float f2) {
        this.S = f2;
    }

    public void setCrossAreaWidth(float f2) {
        this.R = f2;
    }

    public void setCrossColor(int i2) {
        this.T = i2;
    }

    public void setCrossLineWidth(float f2) {
        this.U = f2;
    }

    public void setEnableCross(boolean z) {
        this.Q = z;
    }

    public void setHorizontalPadding(int i2) {
        this.f5690e = i2;
    }

    public void setImage(Bitmap bitmap) {
        this.P = bitmap;
        invalidate();
    }

    public void setIsViewClickable(boolean z) {
        this.k = z;
    }

    public void setIsViewSelectable(boolean z) {
    }

    public void setOnTagClickListener(c cVar) {
        this.n = cVar;
    }

    public void setRippleAlpha(int i2) {
        this.L = i2;
    }

    public void setRippleColor(int i2) {
        this.K = i2;
    }

    public void setRippleDuration(int i2) {
        this.I = i2;
    }

    public void setTagBackgroundColor(int i2) {
        this.f5693h = i2;
    }

    public void setTagBorderColor(int i2) {
        this.f5692g = i2;
    }

    public void setTagMaxLength(int i2) {
        this.m = i2;
        c();
    }

    public void setTagSelectedBackgroundColor(int i2) {
        this.f5694i = i2;
    }

    public void setTagSupportLettersRTL(boolean z) {
        this.t = z;
    }

    public void setTagTextColor(int i2) {
        this.j = i2;
    }

    @Override // android.view.View
    public void setTextDirection(int i2) {
        this.r = i2;
    }

    public void setTextSize(float f2) {
        this.f5689d = f2;
        c();
    }

    public void setTypeface(Typeface typeface) {
        this.N = typeface;
        c();
    }

    public void setVerticalPadding(int i2) {
        this.f5691f = i2;
    }

    public final void b(Canvas canvas) {
        if (b()) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.P, Math.round(getHeight() - this.f5687b), Math.round(getHeight() - this.f5687b), false);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(createScaledBitmap, tileMode, tileMode));
            float f2 = this.f5687b;
            RectF rectF = new RectF(f2, f2, getHeight() - this.f5687b, getHeight() - this.f5687b);
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
        }
    }

    public final void c() {
        if (!TextUtils.isEmpty(this.y)) {
            this.x = this.y.length() <= this.m ? this.y : this.y.substring(0, this.m - 3) + "...";
        } else {
            this.x = "";
        }
        this.u.setTypeface(this.N);
        this.u.setTextSize(this.f5689d);
        Paint.FontMetrics fontMetrics = this.u.getFontMetrics();
        this.E = fontMetrics.descent - fontMetrics.ascent;
        if (this.r == 4) {
            this.F = 0.0f;
            for (char c2 : this.x.toCharArray()) {
                this.F += this.u.measureText(String.valueOf(c2));
            }
            return;
        }
        this.F = this.u.measureText(this.x);
    }

    public final void a(Context context, String str) {
        this.u = new Paint(1);
        this.v = new Paint(1);
        this.v.setStyle(Paint.Style.FILL);
        this.w = new RectF();
        this.M = new Path();
        if (str == null) {
            str = "";
        }
        this.y = str;
        this.o = (int) e.t.a.h.f.k.c0.a.a(context, this.o);
        this.p = (int) e.t.a.h.f.k.c0.a.a(context, this.p);
    }

    public boolean b() {
        return (this.P == null || this.r == 4) ? false : true;
    }

    public TagView(Context context, String str, int i2) {
        super(context);
        a(context, str);
        this.P = BitmapFactory.decodeResource(getResources(), i2);
    }

    public final boolean a(MotionEvent motionEvent) {
        return this.r == 4 ? motionEvent.getX() <= this.R : motionEvent.getX() >= ((float) getWidth()) - this.R;
    }

    public final void a(Canvas canvas) {
        if (a()) {
            this.S = this.S > ((float) (getHeight() / 2)) ? getHeight() / 2 : this.S;
            int width = (int) (this.r == 4 ? this.S : (getWidth() - getHeight()) + this.S);
            int i2 = this.r;
            int i3 = (int) this.S;
            int width2 = (int) (this.r == 4 ? this.S : (getWidth() - getHeight()) + this.S);
            int i4 = this.r;
            int height = (int) (getHeight() - this.S);
            int height2 = (int) ((this.r == 4 ? getHeight() : getWidth()) - this.S);
            int i5 = this.r;
            int i6 = (int) this.S;
            int height3 = this.r == 4 ? getHeight() : getWidth();
            int i7 = this.r;
            this.u.setStyle(Paint.Style.STROKE);
            this.u.setColor(this.T);
            this.u.setStrokeWidth(this.U);
            canvas.drawLine(width, i3, (int) (height3 - this.S), (int) (getHeight() - this.S), this.u);
            canvas.drawLine(width2, height, height2, i6, this.u);
        }
    }

    @TargetApi(11)
    public final void c(Canvas canvas) {
        int i2;
        if (this.k && (i2 = Build.VERSION.SDK_INT) >= 11 && canvas != null && !this.V) {
            if (i2 < 18) {
                setLayerType(1, null);
            }
            try {
                canvas.save();
                this.M.reset();
                canvas.clipPath(this.M);
                this.M.addRoundRect(this.w, this.f5688c, this.f5688c, Path.Direction.CCW);
                if (Build.VERSION.SDK_INT >= 26) {
                    canvas.clipPath(this.M);
                } else {
                    canvas.clipPath(this.M, Region.Op.REPLACE);
                }
                canvas.drawCircle(this.G, this.H, this.J, this.v);
                canvas.restore();
            } catch (UnsupportedOperationException unused) {
                this.V = true;
            }
        }
    }

    public boolean a() {
        return this.Q;
    }
}
