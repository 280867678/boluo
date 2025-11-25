package com.slzhibo.library.ui.view.sticker.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RadioButton;
import com.slzhibo.library.R$styleable;

/* loaded from: classes2.dex */
public class IMGColorRadio extends RadioButton implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: b  reason: collision with root package name */
    public int f4882b;

    /* renamed from: c  reason: collision with root package name */
    public int f4883c;

    /* renamed from: d  reason: collision with root package name */
    public float f4884d;

    /* renamed from: e  reason: collision with root package name */
    public ValueAnimator f4885e;

    /* renamed from: f  reason: collision with root package name */
    public Paint f4886f;

    public IMGColorRadio(Context context) {
        this(context, null, 0);
    }

    private ValueAnimator getAnimator() {
        if (this.f4885e == null) {
            this.f4885e = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f4885e.addUpdateListener(this);
            this.f4885e.setDuration(200L);
            this.f4885e.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        return this.f4885e;
    }

    public final void a(Context context, AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.IMGColorRadio);
        this.f4882b = obtainStyledAttributes.getColor(R$styleable.IMGColorRadio_image_color, -1);
        this.f4883c = obtainStyledAttributes.getColor(R$styleable.IMGColorRadio_image_stroke_color, -1);
        obtainStyledAttributes.recycle();
        setButtonDrawable((Drawable) null);
        this.f4886f.setColor(this.f4882b);
        this.f4886f.setStrokeWidth(5.0f);
    }

    public final float b(float f2) {
        return f2 * ((this.f4884d * 0.29999995f) + 0.6f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float min = Math.min(width, height);
        canvas.save();
        this.f4886f.setColor(this.f4882b);
        this.f4886f.setStyle(Paint.Style.FILL);
        canvas.drawCircle(width, height, a(min), this.f4886f);
        this.f4886f.setColor(this.f4883c);
        this.f4886f.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(width, height, b(min), this.f4886f);
        canvas.restore();
    }

    public int getColor() {
        return this.f4882b;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f4884d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        boolean z2 = z != isChecked();
        super.setChecked(z);
        if (z2) {
            ValueAnimator animator = getAnimator();
            if (z) {
                animator.start();
            } else {
                animator.reverse();
            }
        }
    }

    public void setColor(int i2) {
        this.f4882b = i2;
        this.f4886f.setColor(this.f4882b);
    }

    public IMGColorRadio(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4882b = -1;
        this.f4883c = -1;
        this.f4884d = 0.0f;
        this.f4886f = new Paint(1);
        a(context, attributeSet, 0);
    }

    public IMGColorRadio(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4882b = -1;
        this.f4883c = -1;
        this.f4884d = 0.0f;
        this.f4886f = new Paint(1);
        a(context, attributeSet, i2);
    }

    public final float a(float f2) {
        return f2 * ((this.f4884d * 0.120000005f) + 0.6f);
    }
}
