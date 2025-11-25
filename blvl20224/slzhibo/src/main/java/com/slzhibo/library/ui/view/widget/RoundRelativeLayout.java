package com.slzhibo.library.ui.view.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$styleable;

/* loaded from: classes2.dex */
public class RoundRelativeLayout extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public Path f4947b;

    /* renamed from: c  reason: collision with root package name */
    public Paint f4948c;

    /* renamed from: d  reason: collision with root package name */
    public RectF f4949d;

    /* renamed from: e  reason: collision with root package name */
    public float f4950e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4951f;

    public RoundRelativeLayout(Context context) {
        this(context, null);
    }

    public final void a(Canvas canvas) {
        canvas.saveLayer(this.f4949d, null, 31);
        super.dispatchDraw(canvas);
        canvas.drawPath(a(), this.f4948c);
        canvas.restore();
    }

    public final void b(Canvas canvas) {
        canvas.save();
        canvas.clipPath(a());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void c(Canvas canvas) {
        if (this.f4951f) {
            canvas.saveLayer(this.f4949d, null, 31);
            super.draw(canvas);
            canvas.drawPath(a(), this.f4948c);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    public final void d(Canvas canvas) {
        if (this.f4951f) {
            canvas.save();
            canvas.clipPath(a());
            super.draw(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 28) {
            b(canvas);
        } else {
            a(canvas);
        }
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 28) {
            d(canvas);
        } else {
            c(canvas);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f4949d.set(0.0f, 0.0f, i2, i3);
    }

    public void setRadius(float f2) {
        this.f4950e = f2;
        postInvalidate();
    }

    public RoundRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundRelativeLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundRelativeLayout);
        this.f4950e = obtainStyledAttributes.getDimension(R$styleable.RoundRelativeLayout_rlRadius, 0.0f);
        this.f4951f = obtainStyledAttributes.getBoolean(R$styleable.RoundRelativeLayout_rlClipBackground, true);
        obtainStyledAttributes.recycle();
        this.f4947b = new Path();
        this.f4948c = new Paint();
        this.f4948c.setAntiAlias(true);
        this.f4948c.setDither(true);
        this.f4949d = new RectF();
        this.f4948c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public final Path a() {
        this.f4947b.reset();
        Path path = this.f4947b;
        RectF rectF = this.f4949d;
        float f2 = this.f4950e;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
        return this.f4947b;
    }
}
