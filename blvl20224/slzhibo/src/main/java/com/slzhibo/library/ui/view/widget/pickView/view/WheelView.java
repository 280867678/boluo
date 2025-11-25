package com.slzhibo.library.ui.view.widget.pickView.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.slzhibo.library.R$styleable;
import e.b.a.b.d;
import e.t.a.h.f.k.x.a.c;
import e.t.a.h.f.k.x.e.b;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class WheelView extends View {
    public static final String[] V = {"00", "01", "02", "03", "04", "05", "06", "07", "08", "09"};
    public boolean A;
    public float B;
    public float C;
    public float D;
    public float E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public float N;
    public long O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public float T;
    public boolean U;

    /* renamed from: b  reason: collision with root package name */
    public DividerType f5434b;

    /* renamed from: c  reason: collision with root package name */
    public Context f5435c;

    /* renamed from: d  reason: collision with root package name */
    public Handler f5436d;

    /* renamed from: e  reason: collision with root package name */
    public GestureDetector f5437e;

    /* renamed from: f  reason: collision with root package name */
    public b f5438f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5439g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5440h;

    /* renamed from: i  reason: collision with root package name */
    public ScheduledExecutorService f5441i;
    public ScheduledFuture<?> j;
    public Paint k;
    public Paint l;
    public Paint m;
    public c n;
    public String o;
    public int p;
    public int q;
    public int r;
    public int s;
    public float t;
    public Typeface u;
    public int v;
    public int w;
    public int x;
    public int y;
    public float z;

    /* loaded from: classes2.dex */
    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    /* loaded from: classes2.dex */
    public enum DividerType {
        FILL,
        WRAP,
        CIRCLE
    }

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WheelView.this.f5438f.a(WheelView.this.getCurrentItem());
        }
    }

    public WheelView(Context context) {
        this(context, null);
    }

    public final void b() {
        this.k = new Paint();
        this.k.setColor(this.v);
        this.k.setAntiAlias(true);
        this.k.setTypeface(this.u);
        this.k.setTextSize(this.p);
        this.l = new Paint();
        this.l.setColor(this.w);
        this.l.setAntiAlias(true);
        this.l.setTextScaleX(1.1f);
        this.l.setTypeface(this.u);
        this.l.setTextSize(this.p);
        this.m = new Paint();
        this.m.setColor(this.x);
        this.m.setAntiAlias(true);
        setLayerType(1, null);
    }

    public final void c(String str) {
        Rect rect = new Rect();
        this.l.getTextBounds(str, 0, str.length(), rect);
        int i2 = this.p;
        for (int width = rect.width(); width > this.K; width = rect.width()) {
            i2--;
            this.l.setTextSize(i2);
            this.l.getTextBounds(str, 0, str.length(), rect);
        }
        this.k.setTextSize(i2);
    }

    public final void d() {
        float f2 = this.z;
        if (f2 < 1.0f) {
            this.z = 1.0f;
        } else if (f2 > 4.0f) {
            this.z = 4.0f;
        }
    }

    public final void e() {
        Rect rect = new Rect();
        for (int i2 = 0; i2 < this.n.a(); i2++) {
            String a2 = a(this.n.getItem(i2));
            this.l.getTextBounds(a2, 0, a2.length(), rect);
            int width = rect.width();
            if (width > this.q) {
                this.q = width;
            }
        }
        this.l.getTextBounds("星期", 0, 2, rect);
        this.r = rect.height() + 2;
        this.t = this.z * this.r;
    }

    public final void f() {
        if (this.f5438f != null) {
            postDelayed(new a(), 200L);
        }
    }

    public final void g() {
        if (this.n != null) {
            e();
            int i2 = (int) (this.t * (this.I - 1));
            double d2 = i2 * 2;
            Double.isNaN(d2);
            this.J = (int) (d2 / 3.141592653589793d);
            double d3 = i2;
            Double.isNaN(d3);
            this.L = (int) (d3 / 3.141592653589793d);
            this.K = MeasureSpec.getSize(this.P);
            int i3 = this.J;
            float f2 = this.t;
            this.B = (i3 - f2) / 2.0f;
            this.C = (i3 + f2) / 2.0f;
            this.D = (this.C - ((f2 - this.r) / 2.0f)) - this.T;
            if (this.F == -1) {
                if (this.A) {
                    this.F = (this.n.a() + 1) / 2;
                } else {
                    this.F = 0;
                }
            }
            this.H = this.F;
        }
    }

    public final c getAdapter() {
        return this.n;
    }

    public final int getCurrentItem() {
        int i2;
        c cVar = this.n;
        if (cVar == null) {
            return 0;
        }
        if (!this.A || ((i2 = this.G) >= 0 && i2 < cVar.a())) {
            return Math.max(0, Math.min(this.G, this.n.a() - 1));
        }
        return Math.max(0, Math.min(Math.abs(Math.abs(this.G) - this.n.a()), this.n.a() - 1));
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.f5436d;
    }

    public int getInitPosition() {
        return this.F;
    }

    public float getItemHeight() {
        return this.t;
    }

    public int getItemsCount() {
        c cVar = this.n;
        if (cVar != null) {
            return cVar.a();
        }
        return 0;
    }

    public float getTotalScrollY() {
        return this.E;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        String str;
        if (this.n != null) {
            this.F = Math.min(Math.max(0, this.F), this.n.a() - 1);
            try {
                this.H = this.F + (((int) (this.E / this.t)) % this.n.a());
            } catch (ArithmeticException unused) {
                Log.e("WheelView", "出错了！adapter.getItemsCount() == 0，联动数据不匹配");
            }
            if (!this.A) {
                if (this.H < 0) {
                    this.H = 0;
                }
                if (this.H > this.n.a() - 1) {
                    this.H = this.n.a() - 1;
                }
            } else {
                if (this.H < 0) {
                    this.H = this.n.a() + this.H;
                }
                if (this.H > this.n.a() - 1) {
                    this.H -= this.n.a();
                }
            }
            float f2 = this.E % this.t;
            DividerType dividerType = this.f5434b;
            if (dividerType == DividerType.WRAP) {
                float f3 = (TextUtils.isEmpty(this.o) ? (this.K - this.q) / 2 : (this.K - this.q) / 4) - 12;
                float f4 = f3 <= 0.0f ? 10.0f : f3;
                float f5 = this.K - f4;
                float f6 = this.B;
                canvas.drawLine(f4, f6, f5, f6, this.m);
                float f7 = this.C;
                canvas.drawLine(f4, f7, f5, f7, this.m);
            } else if (dividerType == DividerType.CIRCLE) {
                this.m.setStyle(Paint.Style.STROKE);
                this.m.setStrokeWidth(this.y);
                float f8 = (TextUtils.isEmpty(this.o) ? (this.K - this.q) / 2.0f : (this.K - this.q) / 4.0f) - 12.0f;
                if (f8 <= 0.0f) {
                    f8 = 10.0f;
                }
                canvas.drawCircle(this.K / 2.0f, this.J / 2.0f, Math.max((this.K - f8) - f8, this.t) / 1.8f, this.m);
            } else {
                float f9 = this.B;
                canvas.drawLine(0.0f, f9, this.K, f9, this.m);
                float f10 = this.C;
                canvas.drawLine(0.0f, f10, this.K, f10, this.m);
            }
            if (!TextUtils.isEmpty(this.o) && this.f5440h) {
                canvas.drawText(this.o, (this.K - a(this.l, this.o)) - this.T, this.D, this.l);
            }
            int i2 = 0;
            while (true) {
                int i3 = this.I;
                if (i2 < i3) {
                    int i4 = this.H - ((i3 / 2) - i2);
                    Object obj = "";
                    if (this.A) {
                        obj = this.n.getItem(b(i4));
                    } else if (i4 >= 0 && i4 <= this.n.a() - 1) {
                        obj = this.n.getItem(i4);
                    }
                    canvas.save();
                    double d2 = ((this.t * i2) - f2) / this.L;
                    Double.isNaN(d2);
                    float f11 = (float) (90.0d - ((d2 / 3.141592653589793d) * 180.0d));
                    if (f11 > 90.0f || f11 < -90.0f) {
                        f2 = f2;
                        canvas.restore();
                    } else {
                        if (this.f5440h || TextUtils.isEmpty(this.o) || TextUtils.isEmpty(a(obj))) {
                            str = a(obj);
                        } else {
                            str = a(obj) + this.o;
                        }
                        float pow = (float) Math.pow(Math.abs(f11) / 90.0f, 2.2d);
                        c(str);
                        a(str);
                        b(str);
                        double d3 = this.L;
                        double cos = Math.cos(d2);
                        f2 = f2;
                        double d4 = this.L;
                        Double.isNaN(d4);
                        Double.isNaN(d3);
                        double d5 = d3 - (cos * d4);
                        double sin = Math.sin(d2);
                        double d6 = this.r;
                        Double.isNaN(d6);
                        float f12 = (float) (d5 - ((sin * d6) / 2.0d));
                        canvas.translate(0.0f, f12);
                        float f13 = this.B;
                        if (f12 > f13 || this.r + f12 < f13) {
                            float f14 = this.C;
                            if (f12 > f14 || this.r + f12 < f14) {
                                if (f12 >= this.B) {
                                    int i5 = this.r;
                                    if (i5 + f12 <= this.C) {
                                        canvas.drawText(str, this.R, i5 - this.T, this.l);
                                        this.G = this.H - ((this.I / 2) - i2);
                                    }
                                }
                                canvas.save();
                                canvas.clipRect(0, 0, this.K, (int) this.t);
                                canvas.scale(1.0f, ((float) Math.sin(d2)) * 0.8f);
                                a(pow, f11);
                                canvas.drawText(str, this.S + (this.s * pow), this.r, this.k);
                                canvas.restore();
                                canvas.restore();
                                this.l.setTextSize(this.p);
                            } else {
                                canvas.save();
                                canvas.clipRect(0.0f, 0.0f, this.K, this.C - f12);
                                canvas.scale(1.0f, ((float) Math.sin(d2)) * 1.0f);
                                canvas.drawText(str, this.R, this.r - this.T, this.l);
                                canvas.restore();
                                canvas.save();
                                canvas.clipRect(0.0f, this.C - f12, this.K, (int) this.t);
                                canvas.scale(1.0f, ((float) Math.sin(d2)) * 0.8f);
                                a(pow, f11);
                                canvas.drawText(str, this.S, this.r, this.k);
                                canvas.restore();
                            }
                        } else {
                            canvas.save();
                            canvas.clipRect(0.0f, 0.0f, this.K, this.B - f12);
                            canvas.scale(1.0f, ((float) Math.sin(d2)) * 0.8f);
                            a(pow, f11);
                            canvas.drawText(str, this.S, this.r, this.k);
                            canvas.restore();
                            canvas.save();
                            canvas.clipRect(0.0f, this.B - f12, this.K, (int) this.t);
                            canvas.scale(1.0f, ((float) Math.sin(d2)) * 1.0f);
                            canvas.drawText(str, this.R, this.r - this.T, this.l);
                            canvas.restore();
                        }
                        canvas.restore();
                        this.l.setTextSize(this.p);
                    }
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        this.P = i2;
        g();
        setMeasuredDimension(this.K, this.J);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        double d2;
        boolean onTouchEvent = this.f5437e.onTouchEvent(motionEvent);
        float f2 = (-this.F) * this.t;
        float a2 = ((this.n.a() - 1) - this.F) * this.t;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.O = System.currentTimeMillis();
            a();
            this.N = motionEvent.getRawY();
        } else if (action == 2) {
            float rawY = this.N - motionEvent.getRawY();
            this.N = motionEvent.getRawY();
            this.E += rawY;
            if (!this.A && ((this.E - (this.t * 0.25f) < f2 && rawY < 0.0f) || (this.E + (this.t * 0.25f) > a2 && rawY > 0.0f))) {
                this.E -= rawY;
                z = true;
            }
        } else if (!onTouchEvent) {
            float y = motionEvent.getY();
            int i2 = this.L;
            double acos = Math.acos((i2 - y) / i2);
            double d3 = this.L;
            Double.isNaN(d3);
            double d4 = acos * d3;
            float f3 = this.t;
            double d5 = f3 / 2.0f;
            Double.isNaN(d5);
            double d6 = d4 + d5;
            Double.isNaN(f3);
            this.M = (int) (((((int) (d6 / d2)) - (this.I / 2)) * f3) - (((this.E % f3) + f3) % f3));
            if (System.currentTimeMillis() - this.O > 120) {
                a(ACTION.DAGGLE);
            } else {
                a(ACTION.CLICK);
            }
        }
        if (!z && motionEvent.getAction() != 0) {
            invalidate();
        }
        return true;
    }

    public final void setAdapter(c cVar) {
        this.n = cVar;
        g();
        invalidate();
    }

    public void setAlphaGradient(boolean z) {
        this.U = z;
    }

    public final void setCurrentItem(int i2) {
        this.G = i2;
        this.F = i2;
        this.E = 0.0f;
        invalidate();
    }

    public final void setCyclic(boolean z) {
        this.A = z;
    }

    public void setDividerColor(int i2) {
        this.x = i2;
        this.m.setColor(i2);
    }

    public void setDividerType(DividerType dividerType) {
        this.f5434b = dividerType;
    }

    public void setDividerWidth(int i2) {
        this.y = i2;
        this.m.setStrokeWidth(i2);
    }

    public void setGravity(int i2) {
        this.Q = i2;
    }

    public void setIsOptions(boolean z) {
        this.f5439g = z;
    }

    public void setItemsVisibleCount(int i2) {
        if (i2 % 2 == 0) {
            i2++;
        }
        this.I = i2 + 2;
    }

    public void setLabel(String str) {
        this.o = str;
    }

    public void setLineSpacingMultiplier(float f2) {
        if (f2 != 0.0f) {
            this.z = f2;
            d();
        }
    }

    public final void setOnItemSelectedListener(b bVar) {
        this.f5438f = bVar;
    }

    public void setTextColorCenter(int i2) {
        this.w = i2;
        this.l.setColor(this.w);
    }

    public void setTextColorOut(int i2) {
        this.v = i2;
        this.k.setColor(this.v);
    }

    public final void setTextSize(float f2) {
        if (f2 > 0.0f) {
            this.p = (int) (this.f5435c.getResources().getDisplayMetrics().density * f2);
            this.k.setTextSize(this.p);
            this.l.setTextSize(this.p);
        }
    }

    public void setTextXOffset(int i2) {
        this.s = i2;
        if (i2 != 0) {
            this.l.setTextScaleX(1.0f);
        }
    }

    public void setTotalScrollY(float f2) {
        this.E = f2;
    }

    public final void setTypeface(Typeface typeface) {
        this.u = typeface;
        this.k.setTypeface(this.u);
        this.l.setTypeface(this.u);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5439g = false;
        this.f5440h = true;
        this.f5441i = Executors.newSingleThreadScheduledExecutor();
        this.u = Typeface.MONOSPACE;
        this.z = 1.6f;
        this.I = 11;
        this.M = 0;
        this.N = 0.0f;
        this.O = 0L;
        this.Q = 17;
        this.R = 0;
        this.S = 0;
        this.U = false;
        this.p = d.b(20.0f);
        float f2 = getResources().getDisplayMetrics().density;
        if (f2 < 1.0f) {
            this.T = 2.4f;
        } else if (1.0f <= f2 && f2 < 2.0f) {
            this.T = 4.0f;
        } else if (2.0f <= f2 && f2 < 3.0f) {
            this.T = 6.0f;
        } else if (f2 >= 3.0f) {
            this.T = f2 * 2.5f;
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.fq_pickerview, 0, 0);
            this.Q = obtainStyledAttributes.getInt(R$styleable.fq_pickerview_fq_wheelview_gravity, 17);
            this.v = obtainStyledAttributes.getColor(R$styleable.fq_pickerview_fq_wheelview_textColorOut, -5723992);
            this.w = obtainStyledAttributes.getColor(R$styleable.fq_pickerview_fq_wheelview_textColorCenter, -14013910);
            this.x = obtainStyledAttributes.getColor(R$styleable.fq_pickerview_fq_wheelview_dividerColor, -2763307);
            this.y = obtainStyledAttributes.getDimensionPixelSize(R$styleable.fq_pickerview_fq_wheelview_dividerWidth, 2);
            this.p = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.fq_pickerview_fq_wheelview_textSize, this.p);
            this.z = obtainStyledAttributes.getFloat(R$styleable.fq_pickerview_fq_wheelview_lineSpacingMultiplier, this.z);
            obtainStyledAttributes.recycle();
        }
        d();
        a(context);
    }

    public final void a(Context context) {
        this.f5435c = context;
        this.f5436d = new e.t.a.h.f.k.x.f.b(this);
        this.f5437e = new GestureDetector(context, new e.t.a.h.f.k.x.e.a(this));
        this.f5437e.setIsLongpressEnabled(false);
        this.A = true;
        this.E = 0.0f;
        this.F = -1;
        b();
    }

    public void a(ACTION action) {
        a();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f2 = this.E;
            float f3 = this.t;
            this.M = (int) (((f2 % f3) + f3) % f3);
            int i2 = this.M;
            if (i2 > f3 / 2.0f) {
                this.M = (int) (f3 - i2);
            } else {
                this.M = -i2;
            }
        }
        this.j = this.f5441i.scheduleWithFixedDelay(new e.t.a.h.f.k.x.f.c(this, this.M), 0L, 10L, TimeUnit.MILLISECONDS);
    }

    public boolean c() {
        return this.A;
    }

    public final int b(int i2) {
        if (i2 < 0) {
            return b(i2 + this.n.a());
        }
        return i2 > this.n.a() + (-1) ? b(i2 - this.n.a()) : i2;
    }

    public final void a(float f2) {
        a();
        this.j = this.f5441i.scheduleWithFixedDelay(new e.t.a.h.f.k.x.f.a(this, f2), 0L, 5L, TimeUnit.MILLISECONDS);
    }

    public void a() {
        ScheduledFuture<?> scheduledFuture = this.j;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.j.cancel(true);
            this.j = null;
        }
    }

    public final void b(String str) {
        String str2;
        Rect rect = new Rect();
        this.k.getTextBounds(str, 0, str.length(), rect);
        int i2 = this.Q;
        if (i2 == 3) {
            this.S = 0;
        } else if (i2 == 5) {
            this.S = (this.K - rect.width()) - ((int) this.T);
        } else if (i2 == 17) {
            if (this.f5439g || (str2 = this.o) == null || str2.equals("") || !this.f5440h) {
                double width = this.K - rect.width();
                Double.isNaN(width);
                this.S = (int) (width * 0.5d);
                return;
            }
            double width2 = this.K - rect.width();
            Double.isNaN(width2);
            this.S = (int) (width2 * 0.25d);
        }
    }

    public final void a(float f2, float f3) {
        int i2 = this.s;
        int i3 = -1;
        int i4 = i2 > 0 ? 1 : i2 < 0 ? -1 : 0;
        Paint paint = this.k;
        if (f3 <= 0.0f) {
            i3 = 1;
        }
        paint.setTextSkewX(i4 * i3 * 0.5f * f2);
        this.k.setAlpha(this.U ? (int) (((90.0f - Math.abs(f3)) / 90.0f) * 255.0f) : 255);
    }

    public final String a(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof e.t.a.h.f.k.x.d.b) {
            return ((e.t.a.h.f.k.x.d.b) obj).a();
        }
        if (obj instanceof Integer) {
            return a(((Integer) obj).intValue());
        }
        return obj.toString();
    }

    public final String a(int i2) {
        return (i2 < 0 || i2 >= 10) ? String.valueOf(i2) : V[i2];
    }

    public final void a(String str) {
        String str2;
        Rect rect = new Rect();
        this.l.getTextBounds(str, 0, str.length(), rect);
        int i2 = this.Q;
        if (i2 == 3) {
            this.R = 0;
        } else if (i2 == 5) {
            this.R = (this.K - rect.width()) - ((int) this.T);
        } else if (i2 == 17) {
            if (this.f5439g || (str2 = this.o) == null || str2.equals("") || !this.f5440h) {
                double width = this.K - rect.width();
                Double.isNaN(width);
                this.R = (int) (width * 0.5d);
                return;
            }
            double width2 = this.K - rect.width();
            Double.isNaN(width2);
            this.R = (int) (width2 * 0.25d);
        }
    }

    public void a(boolean z) {
        this.f5440h = z;
    }

    public int a(Paint paint, String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        int length = str.length();
        float[] fArr = new float[length];
        paint.getTextWidths(str, fArr);
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i2 += (int) Math.ceil(fArr[i3]);
        }
        return i2;
    }
}
