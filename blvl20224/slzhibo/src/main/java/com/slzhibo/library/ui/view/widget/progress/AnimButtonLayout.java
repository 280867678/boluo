package com.slzhibo.library.ui.view.widget.progress;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import com.slzhibo.library.R$drawable;

/* loaded from: classes2.dex */
public class AnimButtonLayout extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public AnimDownloadProgressButton f5515b;

    /* renamed from: c  reason: collision with root package name */
    public Drawable f5516c;

    /* renamed from: d  reason: collision with root package name */
    public TimeInterpolator f5517d;

    /* renamed from: e  reason: collision with root package name */
    public ValueAnimator f5518e;

    /* renamed from: f  reason: collision with root package name */
    public ValueAnimator f5519f;

    /* renamed from: g  reason: collision with root package name */
    public float f5520g;

    /* renamed from: h  reason: collision with root package name */
    public float f5521h;

    /* renamed from: i  reason: collision with root package name */
    public float f5522i;
    public int j;
    public int k;
    public float l = 1.0f;

    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AnimButtonLayout.this.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AnimButtonLayout.this.invalidate();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AnimButtonLayout.this.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AnimButtonLayout.this.invalidate();
        }
    }

    public AnimButtonLayout(Context context) {
        super(context);
        this.f5515b = new AnimDownloadProgressButton(context);
        this.f5515b.setLayoutParams(new LayoutParams(-1, -1));
        addView(this.f5515b);
        a(context, (AttributeSet) null);
    }

    public final void b(MotionEvent motionEvent) {
        b();
        this.f5519f.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        float f2 = this.l;
        canvas.scale(f2, f2, this.f5521h, this.f5522i);
        Log.w("tan", this.l + "");
        a(canvas);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (!isEnabled() || !isClickable()) {
            return false;
        }
        if (action == 0) {
            a(motionEvent);
            Log.w("tan", "action down");
        } else if (action == 1) {
            b(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public float getButtonRadius() {
        return this.f5515b.getButtonRadius();
    }

    public int getMaxProgress() {
        return this.f5515b.getMaxProgress();
    }

    public int getMinProgress() {
        return this.f5515b.getMinProgress();
    }

    public float getProgress() {
        return this.f5515b.getProgress();
    }

    public int getState() {
        return this.f5515b.getState();
    }

    public int getTextColor() {
        return this.f5515b.getTextColor();
    }

    public int getTextCoverColor() {
        return this.f5515b.getTextCoverColor();
    }

    public float getTextSize() {
        return this.f5515b.getTextSize();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.f5515b.invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        Log.w("tan", "onsize change");
        this.j = i2;
        this.k = i3;
        this.f5521h = this.j / 2;
        this.f5522i = this.k / 2;
        Drawable drawable = this.f5516c;
        if (drawable != null) {
            drawable.setColorFilter(-7829368, PorterDuff.Mode.SRC_IN);
            this.f5516c.setBounds(0, 0, this.j, this.k);
            if (getParent() instanceof ViewGroup) {
                ((ViewGroup) getParent()).setClipChildren(false);
            }
        }
    }

    public void setButtonRadius(float f2) {
        this.f5515b.setButtonRadius(f2);
    }

    public void setCurrentText(CharSequence charSequence) {
        this.f5515b.setCurrentText(charSequence);
    }

    public void setMaxProgress(int i2) {
        this.f5515b.setMaxProgress(i2);
    }

    public void setMinProgress(int i2) {
        this.f5515b.setMinProgress(i2);
    }

    public void setProgress(float f2) {
        this.f5515b.setProgress(f2);
    }

    public void setProgressText(String str, float f2) {
        this.f5515b.setProgressText(str, f2);
    }

    public void setState(int i2) {
        this.f5515b.setState(i2);
    }

    public void setTextColor(int i2) {
        this.f5515b.setTextColor(i2);
    }

    public void setTextCoverColor(int i2) {
        this.f5515b.setTextCoverColor(i2);
    }

    public void setTextSize(float f2) {
        this.f5515b.setTextSize(f2);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f5517d = new PathInterpolator(0.33f, 0.0f, 0.33f, 1.0f);
        } else {
            this.f5517d = new AccelerateDecelerateInterpolator();
        }
        this.f5516c = getResources().getDrawable(R$drawable.gradient_layout_shadow);
        this.f5520g = getResources().getDisplayMetrics().density;
    }

    public final void b() {
        this.f5519f = ValueAnimator.ofFloat(0.95f, 1.0f);
        this.f5519f.addUpdateListener(new b());
        this.f5519f.setInterpolator(this.f5517d);
        this.f5519f.setDuration(352L);
    }

    public final void a(Canvas canvas) {
        if (this.f5516c != null) {
            canvas.save();
            float f2 = 1.0f - ((1.0f - this.l) * 6.0f);
            canvas.scale(f2, f2, this.f5521h, this.f5522i);
            int i2 = this.k;
            canvas.translate(0.0f, ((this.l - 1.0f) * i2 * 6.0f) + (i2 * 0.4f) + this.f5520g);
            this.f5516c.draw(canvas);
            canvas.restore();
        }
    }

    public AnimButtonLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
        this.f5515b = new AnimDownloadProgressButton(context, attributeSet);
        this.f5515b.setLayoutParams(new LayoutParams(-1, -1));
        addView(this.f5515b);
    }

    public final void a(MotionEvent motionEvent) {
        a();
        this.f5518e.start();
    }

    public final void a() {
        this.f5518e = ValueAnimator.ofFloat(1.0f, 0.95f);
        this.f5518e.addUpdateListener(new a());
        this.f5518e.setInterpolator(this.f5517d);
        this.f5518e.setDuration(128L);
    }
}
