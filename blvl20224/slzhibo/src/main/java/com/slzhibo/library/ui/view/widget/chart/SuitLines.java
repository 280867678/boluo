package com.slzhibo.library.ui.view.widget.chart;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.model.LYModelDataEntity;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class SuitLines extends View {
    public float A;
    public float B;
    public float C;
    public int D;
    public float E;
    public VelocityTracker F;
    public Scroller G;
    public EdgeEffect H;
    public EdgeEffect I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public boolean O;
    public boolean P;
    public int[] Q;
    public float R;
    public int S;
    public int T;
    public boolean U;
    public List<e.t.a.h.f.k.m.a> V;
    public boolean W;

    /* renamed from: b  reason: collision with root package name */
    public Handler f5071b;

    /* renamed from: c  reason: collision with root package name */
    public RectF f5072c;

    /* renamed from: d  reason: collision with root package name */
    public Paint f5073d;

    /* renamed from: e  reason: collision with root package name */
    public Paint f5074e;

    /* renamed from: f  reason: collision with root package name */
    public Paint f5075f;

    /* renamed from: g  reason: collision with root package name */
    public int f5076g;

    /* renamed from: h  reason: collision with root package name */
    public int f5077h;

    /* renamed from: i  reason: collision with root package name */
    public float f5078i;
    public List<Paint> j;
    public List<Path> k;
    public Path l;
    public Path m;
    public Paint n;
    public Map<Integer, List<e.t.a.h.f.k.m.a>> o;
    public List<ValueAnimator> p;
    public ValueAnimator q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public Bitmap v;
    public Bitmap w;
    public float[] x;
    public float y;
    public float z;

    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.f.k.m.a f5079b;

        public a(e.t.a.h.f.k.m.a aVar) {
            this.f5079b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            SuitLines.this.V.add(this.f5079b);
            SuitLines.this.b();
            SuitLines.this.d();
            SuitLines.this.P = true;
            SuitLines.this.invalidate();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Map f5081b;

        public b(Map map) {
            this.f5081b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            SuitLines suitLines = SuitLines.this;
            suitLines.a((Map<Integer, List<e.t.a.h.f.k.m.a>>) this.f5081b, (List<Paint>) Arrays.asList(suitLines.a()), false);
        }
    }

    public SuitLines(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.G.computeScrollOffset()) {
            b(this.G.getCurrX() - this.z);
            this.z = this.G.getCurrX();
            if (this.L) {
                if (!this.J && l()) {
                    this.J = true;
                    this.H.onAbsorb((int) this.G.getCurrVelocity());
                } else if (!this.K && m()) {
                    this.K = true;
                    this.I.onAbsorb((int) this.G.getCurrVelocity());
                }
            }
            postInvalidate();
            return;
        }
        this.J = false;
        this.K = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (!this.o.isEmpty() && this.L) {
            if (!this.H.isFinished()) {
                canvas.save();
                canvas.rotate(-90.0f);
                RectF rectF = this.f5072c;
                canvas.translate(-rectF.bottom, rectF.left);
                this.H.setSize((int) this.f5072c.height(), (int) this.f5072c.height());
                if (this.H.draw(canvas)) {
                    postInvalidate();
                }
                canvas.restore();
            }
            if (!this.I.isFinished()) {
                canvas.save();
                canvas.rotate(90.0f);
                RectF rectF2 = this.f5072c;
                canvas.translate(rectF2.top, -rectF2.right);
                this.I.setSize((int) this.f5072c.height(), (int) this.f5072c.height());
                if (this.I.draw(canvas)) {
                    postInvalidate();
                }
                canvas.restore();
            }
        }
    }

    public final void e() {
        this.f5071b.removeCallbacksAndMessages(null);
        this.G.abortAnimation();
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.q.removeAllUpdateListeners();
            this.q.cancel();
            this.f5075f.setAlpha(100);
            this.q = null;
        }
        if (!this.p.isEmpty()) {
            for (int i2 = 0; i2 < this.p.size(); i2++) {
                this.p.get(i2).removeAllUpdateListeners();
                if (this.p.get(i2).isRunning()) {
                    this.p.get(i2).cancel();
                }
            }
            this.p.clear();
        }
        if (!this.o.isEmpty()) {
            for (List<e.t.a.h.f.k.m.a> list : this.o.values()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    list.get(i3).a();
                }
            }
        }
        for (int i4 = 0; i4 < this.k.size(); i4++) {
            this.k.get(i4).reset();
        }
        invalidate();
    }

    public void f() {
        this.W = false;
        this.l.reset();
        this.V.clear();
        this.A = 0.0f;
        this.C = 0.0f;
        invalidate();
    }

    public final int[] g() {
        int i2;
        int i3;
        float f2 = this.A;
        if (f2 == 0.0f) {
            i2 = Math.min(this.o.get(0).size() - 1, this.s - 1);
            i3 = 0;
        } else if (Math.abs(f2) == this.C) {
            int size = this.o.get(0).size() - 1;
            i3 = (size - this.s) + 1;
            i2 = size;
        } else {
            i3 = (int) (Math.abs(this.A) / this.y);
            i2 = this.s + i3;
        }
        return new int[]{i3, i2};
    }

    public LYModelDataEntity.Data getCustomLYModelDataEntity() {
        int i2;
        LYModelDataEntity.Data data = new LYModelDataEntity.Data();
        StringBuffer stringBuffer = new StringBuffer();
        List<e.t.a.h.f.k.m.a> list = this.V;
        if (list == null || list.size() <= 0) {
            i2 = 0;
        } else {
            List<e.t.a.h.f.k.m.a> list2 = this.V;
            i2 = new BigDecimal(Math.abs(list2.get(list2.size() - 1).e().x)).divide(new BigDecimal(this.f5072c.width() * 3.0f), 2, 4).multiply(new BigDecimal(30)).intValue();
            if (i2 == 0) {
                i2 = 1;
            }
            int i3 = i2 * 2;
            int size = this.V.size() % i3 == 0 ? this.V.size() / i3 : (this.V.size() / i3) + 1;
            for (int i4 = 0; i4 < this.V.size(); i4 += size) {
                stringBuffer.append(this.V.get(i4).b());
                stringBuffer.append(",");
            }
        }
        if (TextUtils.isEmpty(stringBuffer)) {
            return data;
        }
        data.waveBand = stringBuffer.substring(0, stringBuffer.length() - 1);
        data.duration = String.valueOf(i2);
        return data;
    }

    public int getCustomTime() {
        List<e.t.a.h.f.k.m.a> list = this.V;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        List<e.t.a.h.f.k.m.a> list2 = this.V;
        int intValue = new BigDecimal(Math.abs(list2.get(list2.size() - 1).e().x)).divide(new BigDecimal(this.f5072c.width() * 3.0f), 2, 4).multiply(new BigDecimal(30)).intValue();
        if (intValue == 0) {
            return 1;
        }
        return intValue;
    }

    public final int[] h() {
        int i2;
        int i3;
        float f2 = this.A;
        if (f2 == 0.0f) {
            i2 = this.V.size() - 1;
            i3 = 0;
        } else if (Math.abs(f2) == this.C) {
            int size = this.V.size() - 1;
            i3 = (int) (size - (this.f5072c.width() / this.y));
            i2 = size;
        } else {
            i3 = (int) (Math.abs(this.A) / this.y);
            i2 = (int) (i3 + (this.f5072c.width() / this.y));
        }
        return new int[]{i3, i2};
    }

    public boolean i() {
        List<e.t.a.h.f.k.m.a> list = this.V;
        return list != null && list.size() > 0;
    }

    public final void j() {
        VelocityTracker velocityTracker = this.F;
        if (velocityTracker == null) {
            this.F = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    public final void k() {
        Bitmap bitmap = this.v;
        if (bitmap != null) {
            bitmap.recycle();
            this.v = null;
        }
        Bitmap bitmap2 = this.w;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.w = null;
        }
    }

    public final boolean l() {
        return this.A == 0.0f && this.E > 0.0f;
    }

    public final boolean m() {
        return Math.abs(this.A) == Math.abs(this.C) && this.E < 0.0f;
    }

    public boolean n() {
        return this.f5073d.getStyle() == Paint.Style.FILL;
    }

    public final void o() {
        VelocityTracker velocityTracker = this.F;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.F = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.U) {
            if (!this.V.isEmpty()) {
                canvas.save();
                RectF rectF = this.f5072c;
                canvas.clipRect(rectF.left, rectF.top, rectF.right, rectF.bottom);
                canvas.translate(this.A, 0.0f);
                this.Q = h();
                int[] iArr = this.Q;
                b(canvas, iArr[0], iArr[1]);
                this.B = this.A;
                this.P = false;
                canvas.restore();
            }
        } else if (!this.o.isEmpty()) {
            canvas.save();
            RectF rectF2 = this.f5072c;
            canvas.clipRect(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
            canvas.translate(this.A, 0.0f);
            if (!this.k.isEmpty() && !this.P && !this.r) {
                float f2 = this.B;
                float f3 = this.A;
                if (f2 == f3 || a(f3)) {
                    a(canvas);
                    int i2 = (this.B > this.A ? 1 : (this.B == this.A ? 0 : -1));
                    this.B = this.A;
                    this.P = false;
                    canvas.restore();
                }
            }
            this.Q = g();
            int[] iArr2 = this.Q;
            a(canvas, iArr2[0], iArr2[1]);
            int i22 = (this.B > this.A ? 1 : (this.B == this.A ? 0 : -1));
            this.B = this.A;
            this.P = false;
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        b();
        if (!this.o.isEmpty()) {
            c();
        }
        if (!this.V.isEmpty()) {
            d();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.U) {
            if (this.V.isEmpty() || this.r) {
                o();
                return false;
            }
        } else if (this.o.isEmpty() || this.r) {
            o();
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    this.E = motionEvent.getX() - this.z;
                    b(this.E);
                    this.z = motionEvent.getX();
                    this.F.addMovement(motionEvent);
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        this.z = motionEvent.getX(0);
                    } else if (actionMasked == 6) {
                        int pointerId = motionEvent.getPointerId(0);
                        for (int i2 = 0; i2 < motionEvent.getPointerCount(); i2++) {
                            if (motionEvent.getPointerId(i2) <= pointerId) {
                                pointerId = motionEvent.getPointerId(i2);
                            }
                        }
                        if (motionEvent.getPointerId(motionEvent.getActionIndex()) == pointerId) {
                            pointerId = motionEvent.getPointerId(motionEvent.getActionIndex() + 1);
                        }
                        this.z = motionEvent.getX(motionEvent.findPointerIndex(pointerId));
                    }
                }
                return super.onTouchEvent(motionEvent);
            }
            this.F.addMovement(motionEvent);
            this.F.computeCurrentVelocity(1000, this.D);
            int xVelocity = (int) this.F.getXVelocity();
            this.F.clear();
            if (l() || m()) {
                this.H.onRelease();
                this.I.onRelease();
            } else {
                this.G.fling((int) motionEvent.getX(), (int) motionEvent.getY(), xVelocity / 2, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
                invalidate();
            }
            this.z = motionEvent.getX();
            return super.onTouchEvent(motionEvent);
        }
        this.z = motionEvent.getX();
        motionEvent.getY();
        this.G.abortAnimation();
        j();
        this.F.addMovement(motionEvent);
        super.onTouchEvent(motionEvent);
        return true;
    }

    public final void p() {
        k();
        this.A = 0.0f;
        this.y = 0.0f;
        this.Q = null;
        this.o.clear();
    }

    public void setDynamicMode(boolean z) {
        this.U = z;
        if (z) {
            e();
            p();
            this.y = (((this.f5072c.width() * 3.0f) + this.f5072c.left) / 30.0f) / 30.0f;
            List<e.t.a.h.f.k.m.a> list = this.V;
            if (list != null && list.size() > 0) {
                List<e.t.a.h.f.k.m.a> list2 = this.V;
                this.C = (Math.abs(list2.get(list2.size() - 1).e().x) - this.f5072c.width()) - this.f5072c.left;
                return;
            }
            return;
        }
        Map<Integer, List<e.t.a.h.f.k.m.a>> map = this.o;
        if (map != null && map.get(0) != null) {
            this.C = (Math.abs(this.o.get(0).get(this.o.get(0).size() - 1).e().x) - this.f5072c.width()) - this.f5072c.left;
        }
    }

    public void setEdgeEffectColor(int i2) {
        this.L = true;
        this.M = i2;
        e.t.a.h.f.k.m.b.a(this.H, this.M);
        e.t.a.h.f.k.m.b.a(this.I, this.M);
        postInvalidate();
    }

    public void setLineStyle(int i2) {
        this.T = i2;
        this.f5073d.setPathEffect(this.T == 1 ? new DashPathEffect(new float[]{e.t.a.h.f.k.m.b.a(3.0f), e.t.a.h.f.k.m.b.a(6.0f)}, 0.0f) : null);
        if (!this.o.isEmpty()) {
            for (int i3 = 0; i3 < this.j.size(); i3++) {
                this.P = true;
                this.j.get(i3).setPathEffect(this.f5073d.getPathEffect());
            }
            postInvalidate();
        }
    }

    public void setMinAndMaxOfY(float f2, float f3) {
        float[] fArr = this.x;
        fArr[0] = f2;
        fArr[1] = f3;
    }

    public SuitLines(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void b(float f2) {
        float f3 = 0.0f;
        if (this.C > 0.0f) {
            this.A += f2;
            float f4 = this.A;
            if (f4 <= 0.0f) {
                float abs = Math.abs(f4);
                float f5 = this.C;
                f3 = abs > f5 ? -f5 : this.A;
            }
            this.A = f3;
            invalidate();
        }
    }

    public final void c() {
        float[] fArr = this.x;
        float abs = Math.abs(fArr[1] - fArr[0]);
        this.y = this.f5072c.width() / (this.s - 1);
        float strokeWidth = this.j.get(0).getStrokeWidth() / 2.0f;
        for (int i2 = 0; i2 < this.o.get(0).size(); i2++) {
            for (int i3 = 0; i3 < this.o.size(); i3++) {
                float floatValue = new BigDecimal("1").subtract(new BigDecimal(Float.toString(this.o.get(Integer.valueOf(i3)).get(i2).d())).subtract(new BigDecimal(Float.toString(this.x[0]))).divide(new BigDecimal(Float.toString(abs)), 2, 1)).floatValue();
                e.t.a.h.f.k.m.a aVar = this.o.get(Integer.valueOf(i3)).get(i2);
                RectF rectF = this.f5072c;
                aVar.a(new PointF(rectF.left + (this.y * i2), rectF.top + (rectF.height() * floatValue) + (floatValue == 0.0f ? strokeWidth : floatValue == 1.0f ? -strokeWidth : 0.0f)));
                if (i2 == this.o.get(0).size() - 1) {
                    this.C = (Math.abs(this.o.get(Integer.valueOf(i3)).get(i2).e().x) - this.f5072c.width()) - this.f5072c.left;
                }
            }
        }
        RectF rectF2 = this.f5072c;
        float f2 = rectF2.top;
        float height = rectF2.height();
        float[] fArr2 = this.x;
        this.R = f2 + ((height * fArr2[1]) / (fArr2[1] - fArr2[0]));
    }

    public final void d() {
        float[] fArr = this.x;
        float abs = Math.abs(fArr[1] - fArr[0]);
        this.y = (((this.f5072c.width() * 3.0f) + this.f5072c.left) / 30.0f) / 30.0f;
        Log.i("meme", "calcUnitXYDynamic...realBetween = " + this.y);
        float strokeWidth = this.f5073d.getStrokeWidth() / 2.0f;
        for (int i2 = 0; i2 < this.V.size(); i2++) {
            float floatValue = new BigDecimal("1").subtract(new BigDecimal(Float.toString(this.V.get(i2).d())).subtract(new BigDecimal(Float.toString(this.x[0]))).divide(new BigDecimal(Float.toString(abs)), 2, 1)).floatValue();
            e.t.a.h.f.k.m.a aVar = this.V.get(i2);
            RectF rectF = this.f5072c;
            aVar.a(new PointF(rectF.left + (this.y * i2), rectF.top + (rectF.height() * floatValue) + (floatValue == 0.0f ? strokeWidth : floatValue == 1.0f ? -strokeWidth : 0.0f)));
            if (i2 == this.V.size() - 1) {
                this.C = (Math.abs(this.V.get(i2).e().x) - this.f5072c.width()) - this.f5072c.left;
                if (Math.abs(this.V.get(i2).e().x) >= (this.f5072c.width() * 3.0f) + this.f5072c.left) {
                    this.W = true;
                }
                if (this.C > 0.0f) {
                    b(-this.y);
                }
            }
        }
        RectF rectF2 = this.f5072c;
        float f2 = rectF2.top;
        float height = rectF2.height();
        float[] fArr2 = this.x;
        this.R = f2 + ((height * fArr2[1]) / (fArr2[1] - fArr2[0]));
    }

    public SuitLines(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5071b = new Handler(Looper.getMainLooper());
        new LinearInterpolator();
        new OvershootInterpolator(3.0f);
        this.f5073d = new Paint(1);
        this.f5074e = new Paint(1);
        this.f5075f = new Paint(1);
        this.f5076g = -65536;
        this.f5077h = -7829368;
        this.f5078i = 8.0f;
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new Path();
        this.m = new Path();
        this.n = new Paint(1);
        this.o = new HashMap();
        this.p = new ArrayList();
        this.s = 20;
        this.t = 4;
        this.u = 5;
        this.x = new float[2];
        this.L = true;
        this.M = -7829368;
        this.O = true;
        this.S = 0;
        this.T = 0;
        this.V = new ArrayList();
        a(context, attributeSet);
        this.t = e.t.a.h.f.k.m.b.a(this.t);
        this.D = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ViewConfiguration.get(context).getScaledEdgeSlop();
        this.G = new Scroller(context);
        this.H = new EdgeEffect(context);
        this.I = new EdgeEffect(context);
        setEdgeEffectColor(this.M);
        this.f5073d.setColor(this.f5077h);
        this.f5073d.setStyle(Paint.Style.STROKE);
        this.f5073d.setStrokeWidth(e.t.a.h.f.k.m.b.a(2.0f));
        this.n.setStyle(Paint.Style.STROKE);
        this.n.setStrokeWidth(e.t.a.h.f.k.m.b.a(5.0f));
        setLineStyle(0);
        this.f5074e.setTextSize(e.t.a.h.f.k.m.b.a(this.f5078i, getContext()));
        this.f5074e.setColor(this.f5077h);
        this.f5075f.setTextSize(e.t.a.h.f.k.m.b.a(12.0f, getContext()));
        this.f5075f.setColor(this.f5076g);
        this.f5075f.setStyle(Paint.Style.STROKE);
        this.f5075f.setStrokeWidth(2.0f);
        this.f5075f.setTextAlign(Paint.Align.CENTER);
        new Paint();
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.suitlines);
        this.f5078i = obtainStyledAttributes.getFloat(R$styleable.suitlines_fq_xySize, this.f5078i);
        this.f5077h = obtainStyledAttributes.getColor(R$styleable.suitlines_fq_xyColor, this.f5077h);
        this.S = obtainStyledAttributes.getInt(R$styleable.suitlines_fq_lineType, 0);
        this.T = obtainStyledAttributes.getInt(R$styleable.suitlines_fq_lineStyle, 0);
        this.L = obtainStyledAttributes.getBoolean(R$styleable.suitlines_fq_needEdgeEffect, this.L);
        this.M = obtainStyledAttributes.getColor(R$styleable.suitlines_fq_colorEdgeEffect, this.M);
        this.O = obtainStyledAttributes.getBoolean(R$styleable.suitlines_fq_needClickHint, this.O);
        this.f5076g = obtainStyledAttributes.getColor(R$styleable.suitlines_fq_colorHint, this.f5076g);
        this.s = obtainStyledAttributes.getInt(R$styleable.suitlines_fq_maxOfVisible, this.s);
        this.u = obtainStyledAttributes.getInt(R$styleable.suitlines_fq_countOfY, this.u);
        obtainStyledAttributes.recycle();
    }

    public final void b(Canvas canvas, int i2, int i3) {
        this.l.reset();
        for (int i4 = i2; i4 <= i3; i4++) {
            e.t.a.h.f.k.m.a aVar = this.V.get(i4);
            float f2 = this.R;
            float c2 = f2 - ((f2 - aVar.e().y) * aVar.c());
            if (i4 == i2) {
                this.l.moveTo(aVar.e().x, c2);
            } else {
                int i5 = this.S;
                if (i5 == 1) {
                    this.l.lineTo(aVar.e().x, c2);
                } else if (i5 == 0) {
                    e.t.a.h.f.k.m.a aVar2 = this.V.get(i4 - 1);
                    this.l.quadTo((aVar2.e().x + aVar.e().x) / 2.0f, (aVar2.e().y + c2) / 2.0f, aVar.e().x, c2);
                }
                if (!this.N && n() && i4 == i3) {
                    this.l.lineTo(aVar.e().x, this.f5072c.bottom);
                    this.l.lineTo(this.V.get(i2).e().x, this.f5072c.bottom);
                    this.l.close();
                }
            }
        }
        b(canvas);
    }

    public final boolean a(float f2) {
        return this.Q != null && this.o.get(0).get(this.Q[0]).e().x <= this.f5072c.left - f2 && this.o.get(0).get(this.Q[1]).e().x >= this.f5072c.right - f2;
    }

    public final void a(Canvas canvas, int i2, int i3) {
        for (int i4 = 0; i4 < this.k.size(); i4++) {
            this.k.get(i4).reset();
        }
        for (int i5 = i2; i5 <= i3; i5++) {
            for (int i6 = 0; i6 < this.o.size(); i6++) {
                e.t.a.h.f.k.m.a aVar = this.o.get(Integer.valueOf(i6)).get(i5);
                float f2 = this.R;
                float c2 = f2 - ((f2 - aVar.e().y) * aVar.c());
                if (i5 == i2) {
                    this.k.get(i6).moveTo(aVar.e().x, c2);
                } else {
                    int i7 = this.S;
                    if (i7 == 1) {
                        this.k.get(i6).lineTo(aVar.e().x, c2);
                    } else if (i7 == 0) {
                        e.t.a.h.f.k.m.a aVar2 = this.o.get(Integer.valueOf(i6)).get(i5 - 1);
                        float f3 = this.R;
                        this.k.get(i6).cubicTo((aVar2.e().x + aVar.e().x) / 2.0f, f3 - ((f3 - aVar2.e().y) * aVar2.c()), (aVar2.e().x + aVar.e().x) / 2.0f, c2, aVar.e().x, c2);
                    }
                    if (!this.N && n() && i5 == i3) {
                        this.k.get(i6).lineTo(aVar.e().x, this.f5072c.bottom);
                        this.k.get(i6).lineTo(this.o.get(Integer.valueOf(i6)).get(i2).e().x, this.f5072c.bottom);
                        this.k.get(i6).close();
                    }
                }
            }
        }
        a(canvas);
    }

    public final void b(Canvas canvas) {
        canvas.drawPath(this.l, this.f5073d);
    }

    public final void b() {
        float max = Math.max(this.f5074e.measureText("00"), Math.max(this.f5074e.measureText(String.valueOf(this.x[0])), this.f5074e.measureText(String.valueOf(this.x[1]))));
        RectF rectF = new RectF(getPaddingLeft() + this.t, getPaddingTop() + this.t, (getMeasuredWidth() - getPaddingRight()) - this.t, getMeasuredHeight() - getPaddingBottom());
        float f2 = rectF.left;
        float f3 = rectF.top;
        int i2 = this.t;
        RectF rectF2 = new RectF(f2, f3, max + f2 + i2, rectF.bottom - (i2 * 2));
        this.f5072c = new RectF(rectF2.right + 1.0f, rectF2.top, rectF.right, rectF2.bottom);
        Log.i("meme", "linesArea = " + this.f5072c);
    }

    public final void a(Canvas canvas) {
        boolean z;
        for (int i2 = 0; i2 < this.o.size(); i2++) {
            if (!n() || !(z = this.N)) {
                canvas.drawPath(this.k.get(i2), this.j.get(i2));
            } else if (z) {
                this.n.setColor(e.t.a.h.f.k.m.b.a((LinearGradient) this.j.get(i2).getShader()));
                canvas.save();
                RectF rectF = this.f5072c;
                float f2 = rectF.left;
                float f3 = this.A;
                canvas.clipRect(f2 - f3, rectF.top, rectF.right - f3, rectF.bottom);
                canvas.drawPath(this.k.get(i2), this.n);
                canvas.restore();
                this.m.set(this.k.get(i2));
                this.m.lineTo(this.o.get(Integer.valueOf(i2)).get(this.Q[1]).e().x, this.f5072c.bottom);
                this.m.lineTo(this.o.get(Integer.valueOf(i2)).get(this.Q[0]).e().x, this.f5072c.bottom);
                this.m.close();
                canvas.drawPath(this.m, this.j.get(i2));
                this.m.reset();
            }
        }
    }

    public final Paint a() {
        Paint paint = new Paint();
        paint.set(this.f5073d);
        return paint;
    }

    public final void a(Map<Integer, List<e.t.a.h.f.k.m.a>> map, List<Paint> list, boolean z) {
        e();
        p();
        if (map.isEmpty()) {
            invalidate();
        } else if (map.size() == list.size()) {
            this.j.clear();
            this.j.addAll(list);
            if (map.size() != this.k.size()) {
                this.k.clear();
                for (int i2 = 0; i2 < map.size(); i2++) {
                    this.k.add(new Path());
                }
            }
            this.o.putAll(map);
            b();
            c();
            this.P = true;
            invalidate();
        } else {
            throw new IllegalArgumentException("线的数量应该和画笔数量对应");
        }
    }

    public void a(e.t.a.h.f.k.m.a aVar) {
        if (this.U && !this.W) {
            this.f5071b.post(new a(aVar));
        }
    }

    public void a(List<e.t.a.h.f.k.m.a> list) {
        if (list != null && !list.isEmpty()) {
            HashMap hashMap = new HashMap();
            hashMap.put(0, list);
            this.f5071b.post(new b(hashMap));
        }
    }
}
