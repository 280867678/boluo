package com.slzhibo.library.ui.view.custom.luckpan;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.ui.view.custom.luckpan.WheelSurfPanView;
import e.t.a.h.f.a.y1.c;
import e.t.a.i.e0;
import f.a.a0.h;
import f.a.m;
import f.a.r;
import f.a.y.b;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class WheelSurfPanView extends View {
    public boolean A;
    public int C;
    public PaintFlagsDrawFilter D;
    public Rect E;
    public RectF F;
    public StringBuilder G;
    public RectF H;
    public RectF I;
    public RectF J;
    public Path K;

    /* renamed from: b  reason: collision with root package name */
    public Context f4059b;

    /* renamed from: d  reason: collision with root package name */
    public Integer f4061d;

    /* renamed from: e  reason: collision with root package name */
    public float f4062e;

    /* renamed from: f  reason: collision with root package name */
    public int f4063f;

    /* renamed from: g  reason: collision with root package name */
    public int f4064g;

    /* renamed from: h  reason: collision with root package name */
    public Paint f4065h;

    /* renamed from: i  reason: collision with root package name */
    public Paint f4066i;
    public Bitmap j;
    public int k;
    public int l;
    public float m;
    public String[] n;
    public String[] o;
    public Integer[] p;
    public List<Bitmap> q;
    public c r;
    public Paint s;
    public Paint.FontMetrics t;
    public b u;
    public Bitmap v;
    public Bitmap w;
    public Bitmap x;
    public Bitmap y;
    public boolean z;

    /* renamed from: c  reason: collision with root package name */
    public int f4060c = 6;
    public int B = -1;

    /* loaded from: classes2.dex */
    public class a implements r<Boolean> {
        public a() {
        }

        /* renamed from: a */
        public void onNext(Boolean bool) {
            WheelSurfPanView wheelSurfPanView = WheelSurfPanView.this;
            wheelSurfPanView.A = !wheelSurfPanView.A;
            if (WheelSurfPanView.this.j != null) {
                WheelSurfPanView.this.invalidate();
            }
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            WheelSurfPanView.this.u = bVar;
        }
    }

    public WheelSurfPanView(Context context) {
        super(context);
        a(context);
    }

    public void c() {
        m.a(0L, 200L, TimeUnit.MILLISECONDS).c(new h() { // from class: e.t.a.h.f.a.y1.b
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return WheelSurfPanView.this.a((Long) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new a());
    }

    public void d() {
        b bVar = this.u;
        if (bVar != null && !bVar.isDisposed()) {
            this.u.dispose();
        }
    }

    public c getRotateListener() {
        return this.r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.graphics.Rect, android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(Canvas r19) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.custom.luckpan.WheelSurfPanView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        setMeasuredDimension(i2, i3);
        int min = Math.min(MeasureSpec.getSize(i2), MeasureSpec.getSize(i3));
        this.f4064g = min;
        int i4 = this.f4064g;
        this.k = i4 / 2;
        this.l = (((i4 - getPaddingLeft()) - getPaddingRight()) / 2) - (this.f4064g / 10);
        setMeasuredDimension(min, min);
    }

    public void setBoomMultiple(int i2) {
        this.C = i2;
    }

    public void setBoomStatus(int i2) {
        this.B = i2;
    }

    public void setName(String[] strArr) {
        this.o = strArr;
    }

    public void setNum(String[] strArr) {
        this.n = strArr;
    }

    public void setRotateListener(c cVar) {
        this.r = cVar;
    }

    public void setmColors(Integer[] numArr) {
        this.p = numArr;
    }

    public void setmHuanImgRes(Integer num) {
        this.f4061d = num;
    }

    public void setmIcons(List<Bitmap> list) {
        this.q = list;
    }

    public void setmTypeNum(int i2) {
        this.f4060c = i2;
    }

    public void b() {
        Integer num = this.f4061d;
        if (num == null || num.intValue() == 0) {
            this.j = BitmapFactory.decodeResource(this.f4059b.getResources(), R$drawable.fq_ic_lottery_turntable_bg_yellow);
        } else {
            this.j = BitmapFactory.decodeResource(this.f4059b.getResources(), this.f4061d.intValue());
        }
        if (this.f4062e == 0.0f) {
            this.f4062e = e0.b(8.0f);
        }
        if (this.f4063f == 0) {
            this.f4063f = Color.parseColor("#521F77");
        }
        if (this.f4066i == null) {
            this.f4066i = new Paint();
            this.f4066i.setStyle(Paint.Style.FILL);
            this.f4066i.setAntiAlias(true);
            this.f4066i.setDither(true);
            this.f4066i.setColor(this.f4063f);
            this.f4066i.setTextSize(this.f4062e);
            this.f4066i.setFakeBoldText(true);
            if (Build.VERSION.SDK_INT >= 21) {
                this.f4066i.setLetterSpacing(0.1f);
            }
        }
        int i2 = this.f4060c;
        if (i2 != 0) {
            double d2 = i2;
            Double.isNaN(d2);
            this.m = (float) (360.0d / d2);
        }
        invalidate();
    }

    public final void a(Context context) {
        this.f4059b = context;
        setBackgroundColor(0);
        this.t = new Paint.FontMetrics();
        this.s = new Paint(1);
        this.s.setColor(-1);
        this.s.setTextSize(e0.b(6.0f));
        this.s.setStyle(Paint.Style.FILL);
        this.s.setTextAlign(Paint.Align.CENTER);
        this.v = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_lottery_turntable_bg_full_white);
        this.w = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_lottery_turntable_bg_full_yellow);
        this.x = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_lottery_turntable_bg_white);
        this.y = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_lottery_turntable_bg_yellow);
        this.f4065h = new Paint();
        this.f4065h.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f4065h.setAntiAlias(true);
        this.f4065h.setDither(true);
        this.D = new PaintFlagsDrawFilter(0, 3);
        this.E = new Rect();
        this.F = new RectF();
        this.H = new RectF();
        this.I = new RectF();
        this.J = new RectF();
        this.K = new Path();
        this.G = new StringBuilder();
    }

    public WheelSurfPanView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(boolean z) {
        this.z = z;
        if (z) {
            this.j = this.A ? this.v : this.w;
        } else {
            this.j = this.A ? this.x : this.y;
        }
        if (this.j != null) {
            invalidate();
        }
    }

    public /* synthetic */ Boolean a(Long l) throws Exception {
        if (this.z) {
            this.j = this.A ? this.v : this.w;
        } else {
            this.j = this.A ? this.x : this.y;
        }
        return true;
    }

    public final void a(float f2, String str, int i2, Paint paint, Canvas canvas) {
        RectF rectF = this.J;
        int i3 = this.k;
        rectF.set(i3 - i2, i3 - i2, i3 + i2, i3 + i2);
        this.K.reset();
        this.K.addArc(this.J, f2, this.m);
        float measureText = paint.measureText(str);
        double d2 = i2;
        Double.isNaN(d2);
        double d3 = this.m;
        Double.isNaN(d3);
        canvas.drawTextOnPath(str, this.K, (((float) (((d2 * 3.141592653589793d) * d3) / 180.0d)) / 2.0f) - (measureText / 2.0f), i2 / 6, paint);
    }

    public void a() {
        a(this.v);
        a(this.w);
        a(this.x);
        a(this.y);
    }

    public void a(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }
}
