package com.slzhibo.library.ui.view.widget.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$string;
import com.slzhibo.library.R$styleable;
import e.b.a.b.d;

/* loaded from: classes2.dex */
public class QMTaskProgressView extends View {

    /* renamed from: b  reason: collision with root package name */
    public float f5560b;

    /* renamed from: c  reason: collision with root package name */
    public int f5561c;

    /* renamed from: d  reason: collision with root package name */
    public int f5562d;

    /* renamed from: e  reason: collision with root package name */
    public float f5563e;

    /* renamed from: f  reason: collision with root package name */
    public float f5564f;

    /* renamed from: g  reason: collision with root package name */
    public Paint f5565g;

    /* renamed from: h  reason: collision with root package name */
    public Paint f5566h;

    /* renamed from: i  reason: collision with root package name */
    public float f5567i;
    public int j;
    public int k;
    public int[] l;
    public int m;
    public RectF n;
    public boolean o;
    public LinearGradient p;
    public CharSequence q;
    public int r;

    public QMTaskProgressView(Context context) {
        this(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.QMTaskProgressView);
        this.m = obtainStyledAttributes.getColor(R$styleable.QMTaskProgressView_qm_background_origin_color, -1);
        int color = obtainStyledAttributes.getColor(R$styleable.QMTaskProgressView_qm_background_color, Color.parseColor("#6699ff"));
        int color2 = obtainStyledAttributes.getColor(R$styleable.QMTaskProgressView_qm_background_gradient_color, Color.parseColor("#6699ff"));
        a(color, color);
        this.j = obtainStyledAttributes.getColor(R$styleable.QMTaskProgressView_qm_background_second_color, -3355444);
        this.f5560b = obtainStyledAttributes.getFloat(R$styleable.QMTaskProgressView_qm_radius, d.a(6.0f));
        this.f5567i = obtainStyledAttributes.getFloat(R$styleable.QMTaskProgressView_qm_text_size, d.c(8.0f));
        this.k = obtainStyledAttributes.getColor(R$styleable.QMTaskProgressView_qm_text_color, -1);
        this.o = obtainStyledAttributes.getBoolean(R$styleable.QMTaskProgressView_qm_enable_gradient, false);
        if (this.o) {
            a(color, color2);
        }
        obtainStyledAttributes.recycle();
    }

    public final void b(Canvas canvas) {
        float height = (canvas.getHeight() / 2) - ((this.f5566h.descent() / 2.0f) + (this.f5566h.ascent() / 2.0f));
        if (this.q == null) {
            this.q = "";
        }
        float measureText = this.f5566h.measureText(this.q.toString());
        this.f5566h.setColor(this.k);
        this.f5566h.setTextSize(this.f5567i);
        canvas.drawText(this.q.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f5566h);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a(canvas);
        b(canvas);
    }

    public void setMaxProgress(int i2) {
        this.f5561c = i2;
    }

    public void setProgressValue(int i2) {
        int i3 = this.f5562d;
        if (i2 < i3) {
            i2 = i3;
        }
        this.f5564f = i2;
        this.q = getResources().getString(R$string.fq_qm_task_progress_text, Integer.valueOf(i2), Integer.valueOf(this.f5561c));
        invalidate();
    }

    public QMTaskProgressView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QMTaskProgressView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5564f = -1.0f;
        this.f5567i = d.c(8.0f);
        this.r = d.a(1.0f);
        a(context, attributeSet);
        a();
    }

    public final int[] a(int i2, int i3) {
        this.l = new int[2];
        int[] iArr = this.l;
        iArr[0] = i2;
        iArr[1] = i3;
        return iArr;
    }

    public final void a() {
        this.f5561c = 100;
        this.f5562d = 0;
        this.f5564f = 0.0f;
        this.f5565g = new Paint();
        this.f5565g.setAntiAlias(true);
        this.f5565g.setStyle(Paint.Style.FILL);
        this.f5566h = new Paint();
        this.f5566h.setAntiAlias(true);
        this.f5566h.setTextSize(this.f5567i);
        if (Build.VERSION.SDK_INT >= 11) {
            setLayerType(1, this.f5566h);
        }
        invalidate();
    }

    public final void a(Canvas canvas) {
        this.n = new RectF();
        if (this.f5560b == 0.0f) {
            this.f5560b = getMeasuredHeight() / 2;
        }
        RectF rectF = this.n;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getMeasuredWidth();
        this.n.bottom = getMeasuredHeight();
        this.f5565g.setShader(null);
        this.f5565g.setColor(this.m);
        RectF rectF2 = this.n;
        float f2 = this.f5560b;
        canvas.drawRoundRect(rectF2, f2, f2, this.f5565g);
        RectF rectF3 = this.n;
        int i2 = this.r;
        rectF3.set(i2, i2, getMeasuredWidth() - this.r, getMeasuredHeight() - this.r);
        if (this.o) {
            this.f5563e = this.f5564f / (this.f5561c + 0.0f);
            int[] iArr = this.l;
            int[] iArr2 = {iArr[0], iArr[1], this.j};
            float f3 = this.f5563e;
            this.p = new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, iArr2, new float[]{0.0f, f3, f3 + 0.001f}, Shader.TileMode.CLAMP);
            this.f5565g.setShader(this.p);
        } else {
            this.f5563e = this.f5564f / (this.f5561c + 0.0f);
            float measuredWidth = getMeasuredWidth();
            int[] iArr3 = {this.l[0], this.j};
            float f4 = this.f5563e;
            this.p = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr3, new float[]{f4, f4 + 0.001f}, Shader.TileMode.CLAMP);
            this.f5565g.setColor(this.l[0]);
            this.f5565g.setShader(this.p);
        }
        RectF rectF4 = this.n;
        float f5 = this.f5560b;
        canvas.drawRoundRect(rectF4, f5, f5, this.f5565g);
    }
}
