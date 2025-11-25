package com.comod.baselib.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import com.comod.baselib.R$array;
import com.comod.baselib.R$dimen;
import com.comod.baselib.R$styleable;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class WaveSideBar extends View {
    public float A;
    public float B;

    /* renamed from: b  reason: collision with root package name */
    public b f988b;

    /* renamed from: c  reason: collision with root package name */
    public List<String> f989c;

    /* renamed from: d  reason: collision with root package name */
    public int f990d;

    /* renamed from: e  reason: collision with root package name */
    public int f991e;

    /* renamed from: f  reason: collision with root package name */
    public int f992f;

    /* renamed from: g  reason: collision with root package name */
    public Paint f993g;

    /* renamed from: h  reason: collision with root package name */
    public Paint f994h;

    /* renamed from: i  reason: collision with root package name */
    public Paint f995i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public Path s;
    public Path t;
    public int u;
    public int v;
    public int w;
    public ValueAnimator x;
    public float y;
    public float z;

    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            WaveSideBar.this.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (WaveSideBar.this.y == 1.0f && WaveSideBar.this.f991e != WaveSideBar.this.f992f && WaveSideBar.this.f992f >= 0 && WaveSideBar.this.f992f < WaveSideBar.this.f989c.size()) {
                WaveSideBar waveSideBar = WaveSideBar.this;
                waveSideBar.f990d = waveSideBar.f992f;
                if (WaveSideBar.this.f988b != null) {
                    WaveSideBar.this.f988b.a((String) WaveSideBar.this.f989c.get(WaveSideBar.this.f992f));
                }
            }
            WaveSideBar.this.invalidate();
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(String str);
    }

    public WaveSideBar(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
        if (r12 != 3) goto L_0x007f;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r12) {
        /*
            r11 = this;
            float r0 = r12.getY()
            float r1 = r12.getX()
            int r2 = r11.f990d
            r11.f991e = r2
            int r2 = r11.p
            float r2 = (float) r2
            float r2 = r0 / r2
            java.util.List<java.lang.String> r3 = r11.f989c
            int r3 = r3.size()
            float r3 = (float) r3
            float r2 = r2 * r3
            int r2 = (int) r2
            r11.f992f = r2
            int r12 = r12.getAction()
            r2 = 1
            if (r12 == 0) goto L_0x005f
            if (r12 == r2) goto L_0x0057
            r1 = 2
            if (r12 == r1) goto L_0x002d
            r0 = 3
            if (r12 == r0) goto L_0x0057
            goto L_0x007f
        L_0x002d:
            int r12 = (int) r0
            r11.u = r12
            int r12 = r11.f991e
            int r0 = r11.f992f
            if (r12 == r0) goto L_0x0053
            if (r0 < 0) goto L_0x0053
            java.util.List<java.lang.String> r12 = r11.f989c
            int r12 = r12.size()
            if (r0 >= r12) goto L_0x0053
            int r12 = r11.f992f
            r11.f990d = r12
            com.comod.baselib.view.WaveSideBar$b r0 = r11.f988b
            if (r0 == 0) goto L_0x0053
            java.util.List<java.lang.String> r1 = r11.f989c
            java.lang.Object r12 = r1.get(r12)
            java.lang.String r12 = (java.lang.String) r12
            r0.a(r12)
        L_0x0053:
            r11.invalidate()
            goto L_0x007f
        L_0x0057:
            r12 = 0
            r11.a(r12)
            r12 = -1
            r11.f990d = r12
            goto L_0x007f
        L_0x005f:
            double r3 = (double) r1
            int r12 = r11.o
            double r5 = (double) r12
            r7 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            int r12 = r11.v
            double r9 = (double) r12
            java.lang.Double.isNaN(r9)
            double r9 = r9 * r7
            java.lang.Double.isNaN(r5)
            double r5 = r5 - r9
            int r12 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r12 >= 0) goto L_0x0077
            r12 = 0
            return r12
        L_0x0077:
            int r12 = (int) r0
            r11.u = r12
            r12 = 1065353216(0x3f800000, float:1.0)
            r11.a(r12)
        L_0x007f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.comod.baselib.view.WaveSideBar.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public List<String> getLetters() {
        return this.f989c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        c(canvas);
        d(canvas);
        b(canvas);
        a(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.p = MeasureSpec.getSize(i3);
        this.o = getMeasuredWidth();
        this.q = (this.p - this.r) / this.f989c.size();
        this.z = this.o - (this.j * 1.6f);
    }

    public void setLetters(List<String> list) {
        this.f989c = list;
        invalidate();
    }

    public void setOnTouchLetterChangeListener(b bVar) {
        this.f988b = bVar;
    }

    public WaveSideBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void b(Canvas canvas) {
        int i2 = this.o;
        int i3 = this.w;
        this.B = (i2 + i3) - (((this.v * 2.0f) + (i3 * 2.0f)) * this.y);
        this.t.reset();
        this.t.addCircle(this.B, this.u, this.w, Path.Direction.CW);
        if (Build.VERSION.SDK_INT >= 19) {
            this.t.op(this.s, Path.Op.DIFFERENCE);
        }
        this.t.close();
        canvas.drawPath(this.t, this.f995i);
    }

    public final void c(Canvas canvas) {
        RectF rectF = new RectF();
        float f2 = this.z;
        int i2 = this.j;
        rectF.left = f2 - i2;
        rectF.right = f2 + i2;
        rectF.top = i2 / 2;
        rectF.bottom = this.p - (i2 / 2);
        this.f993g.reset();
        this.f993g.setStyle(Paint.Style.FILL);
        this.f993g.setColor(Color.parseColor("#F9F9F9"));
        this.f993g.setAntiAlias(true);
        int i3 = this.j;
        canvas.drawRoundRect(rectF, i3, i3, this.f993g);
        this.f993g.reset();
        this.f993g.setStyle(Paint.Style.STROKE);
        this.f993g.setColor(this.l);
        this.f993g.setAntiAlias(true);
        int i4 = this.j;
        canvas.drawRoundRect(rectF, i4, i4, this.f993g);
        for (int i5 = 0; i5 < this.f989c.size(); i5++) {
            this.f993g.reset();
            this.f993g.setColor(this.l);
            this.f993g.setAntiAlias(true);
            this.f993g.setTextSize(this.j);
            this.f993g.setTextAlign(Paint.Align.CENTER);
            Paint.FontMetrics fontMetrics = this.f993g.getFontMetrics();
            float abs = (this.q * i5) + (Math.abs((-fontMetrics.bottom) - fontMetrics.top) / 2.0f) + this.r;
            if (i5 == this.f990d) {
                this.A = abs;
            } else {
                canvas.drawText(this.f989c.get(i5), this.z, abs, this.f993g);
            }
        }
    }

    public final void d(Canvas canvas) {
        double d2;
        double d3;
        double d4;
        this.s.reset();
        this.s.moveTo(this.o, this.u - (this.v * 3));
        int i2 = this.u;
        int i3 = this.v;
        int i4 = i2 - (i3 * 2);
        double d5 = this.o;
        double d6 = i3;
        double cos = Math.cos(0.7853981633974483d);
        Double.isNaN(d6);
        double d7 = d6 * cos;
        double d8 = this.y;
        Double.isNaN(d8);
        Double.isNaN(d5);
        int i5 = (int) (d5 - (d7 * d8));
        double d9 = this.v;
        double sin = Math.sin(0.7853981633974483d);
        Double.isNaN(d9);
        Double.isNaN(i4);
        float f2 = i5;
        this.s.quadTo(this.o, i4, f2, (int) (d2 + (d9 * sin)));
        double d10 = this.o;
        double d11 = this.v * 1.8f;
        double sin2 = Math.sin(1.5707963267948966d);
        Double.isNaN(d11);
        double d12 = d11 * sin2;
        double d13 = this.y;
        Double.isNaN(d13);
        Double.isNaN(d10);
        int i6 = (int) (d10 - (d12 * d13));
        int i7 = this.u;
        int i8 = this.v;
        int i9 = (i8 * 2) + i7;
        double cos2 = Math.cos(0.7853981633974483d);
        Double.isNaN(i8);
        Double.isNaN(i9);
        this.s.quadTo(i6, i7, f2, (int) (d3 - (d4 * cos2)));
        Path path = this.s;
        int i10 = this.o;
        path.quadTo(i10, i9, i10, i9 + this.v);
        this.s.close();
        canvas.drawPath(this.s, this.f995i);
    }

    public WaveSideBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f990d = -1;
        this.f993g = new Paint();
        this.f994h = new Paint();
        this.f995i = new Paint();
        this.s = new Path();
        this.t = new Path();
        a(context, attributeSet);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        this.f989c = Arrays.asList(context.getResources().getStringArray(R$array.WaveSideBarLetters));
        this.l = Color.parseColor("#969696");
        this.m = Color.parseColor("#bef9b81b");
        this.n = ContextCompat.getColor(context, 17170443);
        this.j = context.getResources().getDimensionPixelSize(R$dimen.sideBarTextSize);
        this.k = context.getResources().getDimensionPixelSize(R$dimen.sideBarHintTextSize);
        this.r = context.getResources().getDimensionPixelSize(R$dimen.sideBarPadding);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.WaveSideBar);
            this.l = obtainStyledAttributes.getColor(R$styleable.WaveSideBar_barTextColor, this.l);
            this.n = obtainStyledAttributes.getColor(R$styleable.WaveSideBar_barChooseTextColor, this.n);
            this.j = obtainStyledAttributes.getDimensionPixelSize(R$styleable.WaveSideBar_barTextSize, this.j);
            this.k = obtainStyledAttributes.getDimensionPixelSize(R$styleable.WaveSideBar_barHintTextSize, this.k);
            this.m = obtainStyledAttributes.getColor(R$styleable.WaveSideBar_barBackgroundColor, this.m);
            this.v = obtainStyledAttributes.getDimensionPixelSize(R$styleable.WaveSideBar_barRadius, context.getResources().getDimensionPixelSize(R$dimen.sideBarRadius));
            this.w = obtainStyledAttributes.getDimensionPixelSize(R$styleable.WaveSideBar_barCircleRadius, context.getResources().getDimensionPixelSize(R$dimen.sideBarCircleRadius));
            obtainStyledAttributes.recycle();
        }
        this.f995i = new Paint();
        this.f995i.setAntiAlias(true);
        this.f995i.setStyle(Paint.Style.FILL);
        this.f995i.setColor(this.m);
        this.f994h.setAntiAlias(true);
        this.f994h.setColor(this.n);
        this.f994h.setStyle(Paint.Style.FILL);
        this.f994h.setTextSize(this.k);
        this.f994h.setTextAlign(Paint.Align.CENTER);
    }

    public final void a(Canvas canvas) {
        if (this.f990d != -1) {
            this.f993g.reset();
            this.f993g.setColor(this.n);
            this.f993g.setTextSize(this.j);
            this.f993g.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(this.f989c.get(this.f990d), this.z, this.A, this.f993g);
            if (this.y >= 0.9f) {
                Paint.FontMetrics fontMetrics = this.f994h.getFontMetrics();
                canvas.drawText(this.f989c.get(this.f990d), this.B, this.u + (Math.abs((-fontMetrics.bottom) - fontMetrics.top) / 2.0f), this.f994h);
            }
        }
    }

    public final void a(float f2) {
        if (this.x == null) {
            this.x = new ValueAnimator();
        }
        this.x.cancel();
        this.x.setFloatValues(f2);
        this.x.addUpdateListener(new a());
        this.x.start();
    }
}
