package com.slzhibo.library.ui.view.widget.progress;

import android.animation.ValueAnimator;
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
import android.view.animation.LinearInterpolator;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.ui.view.custom.YYLikeSeatView;
import e.b.a.b.d;

/* loaded from: classes2.dex */
public class YYLikeSeatProgressView extends View {

    /* renamed from: b  reason: collision with root package name */
    public float f5568b;

    /* renamed from: c  reason: collision with root package name */
    public int f5569c;

    /* renamed from: d  reason: collision with root package name */
    public float f5570d;

    /* renamed from: e  reason: collision with root package name */
    public float f5571e;

    /* renamed from: f  reason: collision with root package name */
    public Paint f5572f;

    /* renamed from: g  reason: collision with root package name */
    public Paint f5573g;

    /* renamed from: h  reason: collision with root package name */
    public float f5574h;

    /* renamed from: i  reason: collision with root package name */
    public int f5575i;
    public int j;
    public int k;
    public RectF l;
    public LinearGradient m;
    public CharSequence n;
    public int o;
    public int p;
    public int q;
    public ValueAnimator r;
    public YYLikeSeatView.a s;
    public boolean t;
    public String u;

    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            YYLikeSeatProgressView yYLikeSeatProgressView = YYLikeSeatProgressView.this;
            yYLikeSeatProgressView.f5571e = (int) (yYLikeSeatProgressView.f5569c * (1.0f - floatValue));
            YYLikeSeatProgressView.this.invalidate();
            if (YYLikeSeatProgressView.this.f5571e == 0.0f && YYLikeSeatProgressView.this.t) {
                YYLikeSeatProgressView.this.t = false;
                if (YYLikeSeatProgressView.this.s != null) {
                    YYLikeSeatProgressView.this.s.onFinish();
                }
            }
        }
    }

    public YYLikeSeatProgressView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a(canvas);
        b(canvas);
    }

    public void setCurrentText(String str) {
        this.n = str;
        invalidate();
    }

    public void setListener(YYLikeSeatView.a aVar) {
        this.s = aVar;
    }

    public void setUserId(String str) {
        this.u = str;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 == 0) {
            this.f5571e = this.f5569c;
        }
    }

    public YYLikeSeatProgressView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void b(Canvas canvas) {
        float height = (canvas.getHeight() / 2) - ((this.f5573g.descent() / 2.0f) + (this.f5573g.ascent() / 2.0f));
        if (this.n == null) {
            this.n = "";
        }
        float measureText = this.f5573g.measureText(this.n.toString());
        this.f5573g.setColor(this.f5575i);
        this.f5573g.setTextSize(this.f5574h);
        canvas.drawText(this.n.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f5573g);
    }

    public final void c() {
        this.r = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(5000L);
        this.r.setInterpolator(new LinearInterpolator());
        this.r.addUpdateListener(new a());
    }

    public YYLikeSeatProgressView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5571e = -1.0f;
        this.f5574h = d.c(10.0f);
        this.o = 0;
        this.t = true;
        a(context, attributeSet);
        a();
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.YYLikeSeatProgressView);
        this.j = obtainStyledAttributes.getColor(R$styleable.YYLikeSeatProgressView_background_origin_color, -1);
        this.p = obtainStyledAttributes.getColor(R$styleable.YYLikeSeatProgressView_background_gradient1_color, Color.parseColor("#6699ff"));
        this.q = obtainStyledAttributes.getColor(R$styleable.YYLikeSeatProgressView_background_gradient2_color, -3355444);
        this.f5568b = obtainStyledAttributes.getFloat(R$styleable.YYLikeSeatProgressView_yy_radius, getMeasuredHeight() / 2);
        this.f5574h = obtainStyledAttributes.getDimension(R$styleable.YYLikeSeatProgressView_yy_text_size, d.c(10.0f));
        this.f5575i = obtainStyledAttributes.getColor(R$styleable.YYLikeSeatProgressView_yy_text_color, -1);
        this.o = obtainStyledAttributes.getInt(R$styleable.YYLikeSeatProgressView_yy_stork_width, 0);
        this.k = obtainStyledAttributes.getColor(R$styleable.YYLikeSeatProgressView_background_unfinished_color, -7829368);
        obtainStyledAttributes.recycle();
    }

    public void b() {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void a() {
        this.f5569c = 100;
        this.f5571e = this.f5569c;
        this.f5572f = new Paint();
        this.f5572f.setAntiAlias(true);
        this.f5572f.setStyle(Paint.Style.FILL);
        this.f5573g = new Paint();
        this.f5573g.setAntiAlias(true);
        this.f5573g.setTextSize(this.f5574h);
        if (Build.VERSION.SDK_INT >= 11) {
            setLayerType(1, this.f5573g);
        }
        c();
        invalidate();
    }

    public final void a(Canvas canvas) {
        this.l = new RectF();
        if (this.f5568b == 0.0f) {
            this.f5568b = getMeasuredHeight() / 2;
        }
        RectF rectF = this.l;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        rectF.right = getMeasuredWidth();
        this.l.bottom = getMeasuredHeight();
        this.f5572f.setShader(null);
        this.f5572f.setColor(this.j);
        RectF rectF2 = this.l;
        float f2 = this.f5568b;
        canvas.drawRoundRect(rectF2, f2, f2, this.f5572f);
        RectF rectF3 = this.l;
        int i2 = this.o;
        rectF3.set(i2, i2, getMeasuredWidth() - this.o, getMeasuredHeight() - this.o);
        this.f5570d = this.f5571e / (this.f5569c * 1.0f);
        int[] iArr = {this.p, this.q, this.k};
        float f3 = this.f5570d;
        this.m = new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, iArr, new float[]{0.0f, f3, f3}, Shader.TileMode.CLAMP);
        this.f5572f.setShader(this.m);
        RectF rectF4 = this.l;
        float f4 = this.f5568b;
        canvas.drawRoundRect(rectF4, f4, f4, this.f5572f);
    }

    public void a(boolean z) {
        YYLikeSeatView.a aVar = this.s;
        if (aVar != null) {
            aVar.a(z, this.u);
        }
        this.t = true;
        this.r.start();
    }
}
