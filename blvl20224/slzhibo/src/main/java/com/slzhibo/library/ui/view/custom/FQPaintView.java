package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$styleable;
import e.b.a.b.d;

/* loaded from: classes2.dex */
public class FQPaintView extends RelativeLayout implements View.OnTouchListener {
    public float A;
    public boolean B;

    /* renamed from: b  reason: collision with root package name */
    public Paint f3694b;

    /* renamed from: c  reason: collision with root package name */
    public Paint f3695c;

    /* renamed from: d  reason: collision with root package name */
    public String f3696d;

    /* renamed from: e  reason: collision with root package name */
    public String f3697e;

    /* renamed from: f  reason: collision with root package name */
    public int f3698f;

    /* renamed from: g  reason: collision with root package name */
    public int f3699g;

    /* renamed from: h  reason: collision with root package name */
    public b f3700h;

    /* renamed from: i  reason: collision with root package name */
    public Rect f3701i;
    public int j;
    public int k;
    public ImageView l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public int x;
    public int y;
    public float z;

    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FQPaintView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            FQPaintView fQPaintView = FQPaintView.this;
            fQPaintView.j = fQPaintView.getHeight();
            FQPaintView fQPaintView2 = FQPaintView.this;
            fQPaintView2.k = fQPaintView2.getWidth();
            FQPaintView.this.f3701i = new Rect();
            FQPaintView fQPaintView3 = FQPaintView.this;
            fQPaintView3.q = fQPaintView3.l.getHeight();
            Paint paint = FQPaintView.this.f3695c;
            String str = FQPaintView.this.f3696d;
            paint.getTextBounds(str, 0, str.length(), FQPaintView.this.f3701i);
            FQPaintView fQPaintView4 = FQPaintView.this;
            fQPaintView4.m = fQPaintView4.getPaddingStart() + (FQPaintView.this.f3701i.right - FQPaintView.this.f3701i.left) + FQPaintView.this.p;
            FQPaintView fQPaintView5 = FQPaintView.this;
            fQPaintView5.n = fQPaintView5.getPaddingTop() + FQPaintView.this.q;
            FQPaintView fQPaintView6 = FQPaintView.this;
            fQPaintView6.v = fQPaintView6.n;
            FQPaintView fQPaintView7 = FQPaintView.this;
            fQPaintView7.o = (((fQPaintView7.j - FQPaintView.this.getPaddingBottom()) - FQPaintView.this.getPaddingTop()) - (FQPaintView.this.q * 2.0f)) / (FQPaintView.this.y - 1);
            FQPaintView fQPaintView8 = FQPaintView.this;
            fQPaintView8.w = fQPaintView8.n + (FQPaintView.this.o * (FQPaintView.this.y - 1));
            FQPaintView fQPaintView9 = FQPaintView.this;
            fQPaintView9.r = (fQPaintView9.n + (FQPaintView.this.o * (FQPaintView.this.y - 1))) - (FQPaintView.this.l.getHeight() / 2);
            FQPaintView fQPaintView10 = FQPaintView.this;
            fQPaintView10.s = fQPaintView10.n - (FQPaintView.this.l.getHeight() / 2);
            FQPaintView fQPaintView11 = FQPaintView.this;
            fQPaintView11.t = fQPaintView11.m - (FQPaintView.this.l.getWidth() / 2);
            FQPaintView fQPaintView12 = FQPaintView.this;
            fQPaintView12.u = (fQPaintView12.k - FQPaintView.this.getPaddingEnd()) - FQPaintView.this.l.getWidth();
            FQPaintView.this.l.setY(FQPaintView.this.r);
            FQPaintView fQPaintView13 = FQPaintView.this;
            fQPaintView13.z = fQPaintView13.l.getX();
            FQPaintView fQPaintView14 = FQPaintView.this;
            fQPaintView14.A = fQPaintView14.l.getY();
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void a(float f2);
    }

    public FQPaintView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        a(canvas);
        super.draw(canvas);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        if (r7 != 3) goto L_0x00af;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.B
            if (r0 == 0) goto L_0x0006
            r6 = 0
            return r6
        L_0x0006:
            float r0 = r7.getX()
            int r0 = (int) r0
            float r1 = r7.getY()
            int r1 = (int) r1
            int r7 = r7.getAction()
            r2 = 1
            if (r7 == 0) goto L_0x00ab
            if (r7 == r2) goto L_0x00a5
            r3 = 2
            if (r7 == r3) goto L_0x0021
            r6 = 3
            if (r7 == r6) goto L_0x00a5
            goto L_0x00af
        L_0x0021:
            int r7 = r5.f3698f
            int r0 = r0 - r7
            int r7 = r5.f3699g
            int r1 = r1 - r7
            float r7 = r6.getY()
            float r4 = r5.r
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 < 0) goto L_0x0037
            if (r1 <= 0) goto L_0x0037
            r6.setY(r4)
            goto L_0x0050
        L_0x0037:
            float r7 = r6.getY()
            float r4 = r5.s
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 > 0) goto L_0x0047
            if (r1 >= 0) goto L_0x0047
            r6.setY(r4)
            goto L_0x0050
        L_0x0047:
            float r7 = r6.getY()
            float r1 = (float) r1
            float r7 = r7 + r1
            r6.setY(r7)
        L_0x0050:
            float r7 = r6.getX()
            float r1 = r5.u
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 < 0) goto L_0x0060
            if (r0 <= 0) goto L_0x0060
            r6.setX(r1)
            goto L_0x0079
        L_0x0060:
            float r7 = r6.getX()
            float r1 = r5.t
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 > 0) goto L_0x0070
            if (r0 >= 0) goto L_0x0070
            r6.setX(r1)
            goto L_0x0079
        L_0x0070:
            float r7 = r6.getX()
            float r0 = (float) r0
            float r7 = r7 + r0
            r6.setX(r7)
        L_0x0079:
            com.slzhibo.library.ui.view.custom.FQPaintView$b r7 = r5.f3700h
            if (r7 == 0) goto L_0x00af
            float r7 = r6.getY()
            int r6 = r6.getHeight()
            int r6 = r6 / r3
            float r6 = (float) r6
            float r7 = r7 + r6
            float r6 = r5.v
            float r7 = r7 - r6
            float r0 = r5.w
            float r0 = r0 - r6
            float r7 = r7 / r0
            r6 = 1065353216(0x3f800000, float:1.0)
            float r7 = r6 - r7
            r0 = 0
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x0099
            r7 = 0
        L_0x0099:
            int r0 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r0 <= 0) goto L_0x009e
            goto L_0x009f
        L_0x009e:
            r6 = r7
        L_0x009f:
            com.slzhibo.library.ui.view.custom.FQPaintView$b r7 = r5.f3700h
            r7.a(r6)
            goto L_0x00af
        L_0x00a5:
            com.slzhibo.library.ui.view.custom.FQPaintView$b r6 = r5.f3700h
            r6.a()
            goto L_0x00af
        L_0x00ab:
            r5.f3698f = r0
            r5.f3699g = r1
        L_0x00af:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.custom.FQPaintView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void setFrozen(boolean z) {
        this.B = z;
    }

    public void setMoveListener(b bVar) {
        this.f3700h = bVar;
    }

    public FQPaintView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FQPaintView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(attributeSet);
    }

    public final void a(AttributeSet attributeSet) {
        setBackgroundColor(0);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.FQPaintView);
        this.p = obtainStyledAttributes.getDimension(R$styleable.FQPaintView_fq_paint_text_line_offset, d.a(15.0f));
        this.x = obtainStyledAttributes.getResourceId(R$styleable.FQPaintView_fq_paint_button_drawable, -1);
        this.f3696d = obtainStyledAttributes.getString(R$styleable.FQPaintView_fq_paint_top_text);
        this.f3697e = obtainStyledAttributes.getString(R$styleable.FQPaintView_fq_paint_bottom_text);
        this.y = obtainStyledAttributes.getInt(R$styleable.FQPaintView_fq_paint_line_count, 5);
        if (TextUtils.isEmpty(this.f3696d)) {
            this.f3696d = "";
        }
        if (TextUtils.isEmpty(this.f3697e)) {
            this.f3697e = "";
        }
        int color = obtainStyledAttributes.getColor(R$styleable.FQPaintView_fq_paint_line_color, -7829368);
        this.f3694b = new Paint();
        this.f3694b.setColor(color);
        this.f3694b.setStyle(Paint.Style.STROKE);
        int color2 = obtainStyledAttributes.getColor(R$styleable.FQPaintView_fq_paint_text_color, -7829368);
        this.f3695c = new Paint(1);
        this.f3695c.setColor(color2);
        this.f3695c.setTextSize(obtainStyledAttributes.getDimension(R$styleable.FQPaintView_fq_paint_text_size, d.c(12.0f)));
        this.f3695c.setStyle(Paint.Style.FILL);
        this.l = new ImageView(getContext());
        this.l.setImageResource(this.x);
        this.l.setOnTouchListener(this);
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        layoutParams.addRule(14);
        addView(this.l, layoutParams);
        getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    public void a() {
        this.l.setX(this.z);
        this.l.setY(this.A);
    }

    public final void a(Canvas canvas) {
        for (int i2 = 0; i2 < this.y; i2++) {
            float f2 = i2;
            canvas.drawLine(this.m, this.n + (this.o * f2), this.k - getPaddingEnd(), this.n + (this.o * f2), this.f3694b);
            if (i2 == 0) {
                float f3 = this.n;
                Rect rect = this.f3701i;
                canvas.drawText(this.f3696d, getPaddingStart(), f3 + ((rect.bottom - rect.top) / 2) + (this.o * f2), this.f3695c);
            }
            if (i2 == this.y - 1) {
                float f4 = this.n;
                Rect rect2 = this.f3701i;
                canvas.drawText(this.f3697e, getPaddingStart(), f4 + ((rect2.bottom - rect2.top) / 2) + (this.o * f2), this.f3695c);
            }
        }
    }
}
