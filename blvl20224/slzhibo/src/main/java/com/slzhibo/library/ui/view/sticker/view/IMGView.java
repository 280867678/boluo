package com.slzhibo.library.ui.view.sticker.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.slzhibo.library.ui.view.sticker.core.IMGMode;
import e.t.a.h.f.i.b.b;
import e.t.a.h.f.i.b.h.e;

/* loaded from: classes2.dex */
public class IMGView extends FrameLayout implements Runnable, ScaleGestureDetector.OnScaleGestureListener, ValueAnimator.AnimatorUpdateListener, e.a, Animator.AnimatorListener {

    /* renamed from: b  reason: collision with root package name */
    public e.t.a.h.f.i.b.a f4895b;

    /* renamed from: c  reason: collision with root package name */
    public e.t.a.h.f.i.b.e.a f4896c;

    /* renamed from: d  reason: collision with root package name */
    public a f4897d;

    /* renamed from: e  reason: collision with root package name */
    public int f4898e;

    /* renamed from: f  reason: collision with root package name */
    public Paint f4899f;

    /* renamed from: g  reason: collision with root package name */
    public Paint f4900g;

    /* loaded from: classes2.dex */
    public static class a extends b {
        public a() {
        }

        public /* synthetic */ a(e.t.a.h.f.i.c.a aVar) {
            this();
        }
    }

    public IMGView(Context context) {
        this(context, null, 0);
    }

    public final void a(Context context) {
        this.f4897d.a(this.f4895b.b());
    }

    public final void b() {
        invalidate();
        d();
        a(this.f4895b.c(getScrollX(), getScrollY()), this.f4895b.b(getScrollX(), getScrollY()));
    }

    public boolean c() {
        Log.d("IMGView", "onSteady: isHoming=" + a());
        if (a()) {
            return false;
        }
        this.f4895b.e(getScrollX(), getScrollY());
        b();
        return true;
    }

    public final void d() {
        e.t.a.h.f.i.b.e.a aVar = this.f4896c;
        if (aVar != null) {
            aVar.cancel();
        }
    }

    public IMGMode getMode() {
        return this.f4895b.b();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f4895b.a(this.f4896c.a());
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.f4895b.a(getScrollX(), getScrollY(), this.f4896c.a())) {
            a(this.f4895b.a(getScrollX(), getScrollY()));
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f4895b.b(this.f4896c.a());
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f4895b.a(valueAnimator.getAnimatedFraction());
        a((e.t.a.h.f.i.b.g.a) valueAnimator.getAnimatedValue());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this);
        this.f4895b.n();
    }

    @Override // e.t.a.h.f.i.b.h.e.a
    public <V extends View & e.t.a.h.f.i.b.h.a> void onDismiss(V v) {
        this.f4895b.c(v);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        a(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            return a(motionEvent) || super.onInterceptTouchEvent(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            this.f4895b.h(i4 - i2, i5 - i3);
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        if (this.f4898e <= 1) {
            return false;
        }
        this.f4895b.a(scaleGestureDetector.getScaleFactor(), getScrollX() + scaleGestureDetector.getFocusX(), getScrollY() + scaleGestureDetector.getFocusY());
        invalidate();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        if (this.f4898e <= 1) {
            return false;
        }
        this.f4895b.l();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.f4895b.m();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            removeCallbacks(this);
        } else if (actionMasked == 1 || actionMasked == 3) {
            postDelayed(this, 1200L);
        }
        return b(motionEvent);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!c()) {
            postDelayed(this, 500L);
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f4895b.a(bitmap);
        invalidate();
    }

    public void setMode(IMGMode iMGMode) {
        this.f4895b.b();
        this.f4895b.a(iMGMode);
        this.f4897d.a(iMGMode);
        b();
    }

    public void setPenColor(int i2) {
        this.f4897d.a(i2);
    }

    public IMGView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean a() {
        e.t.a.h.f.i.b.e.a aVar = this.f4896c;
        return aVar != null && aVar.isRunning();
    }

    public IMGView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        IMGMode iMGMode = IMGMode.NONE;
        this.f4895b = new e.t.a.h.f.i.b.a();
        this.f4897d = new a(null);
        this.f4898e = 0;
        this.f4899f = new Paint(1);
        this.f4900g = new Paint(1);
        this.f4899f.setStyle(Paint.Style.STROKE);
        this.f4899f.setStrokeWidth(20.0f);
        this.f4899f.setColor(-65536);
        this.f4899f.setPathEffect(new CornerPathEffect(20.0f));
        this.f4899f.setStrokeCap(Paint.Cap.ROUND);
        this.f4899f.setStrokeJoin(Paint.Join.ROUND);
        this.f4900g.setStyle(Paint.Style.STROKE);
        this.f4900g.setStrokeWidth(72.0f);
        this.f4900g.setColor(-16777216);
        this.f4900g.setPathEffect(new CornerPathEffect(72.0f));
        this.f4900g.setStrokeCap(Paint.Cap.ROUND);
        this.f4900g.setStrokeJoin(Paint.Join.ROUND);
        a(context);
    }

    public final void a(e.t.a.h.f.i.b.g.a aVar, e.t.a.h.f.i.b.g.a aVar2) {
        if (this.f4896c == null) {
            this.f4896c = new e.t.a.h.f.i.b.e.a();
            this.f4896c.addUpdateListener(this);
            this.f4896c.addListener(this);
        }
        this.f4896c.a(aVar, aVar2);
        this.f4896c.start();
    }

    public boolean b(MotionEvent motionEvent) {
        if (a()) {
            return false;
        }
        this.f4898e = motionEvent.getPointerCount();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f4895b.f(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f4895b.g(getScrollX(), getScrollY());
            b();
        }
        return true;
    }

    public final void a(Canvas canvas) {
        canvas.save();
        RectF a2 = this.f4895b.a();
        canvas.rotate(this.f4895b.c(), a2.centerX(), a2.centerY());
        if (this.f4895b.g()) {
            this.f4895b.c(canvas);
        }
        this.f4895b.a(canvas);
        canvas.restore();
        if (!this.f4895b.g()) {
            this.f4895b.b(canvas);
            this.f4895b.c(canvas);
        }
        if (this.f4895b.b() == IMGMode.CLIP) {
            canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            this.f4895b.a(canvas, getScrollX(), getScrollY());
            canvas.restore();
        }
    }

    @Override // e.t.a.h.f.i.b.h.e.a
    public <V extends View & e.t.a.h.f.i.b.h.a> boolean b(V v) {
        e.t.a.h.f.i.b.a aVar = this.f4895b;
        if (aVar != null) {
            aVar.d(v);
        }
        ((e) v).a(this);
        ViewParent parent = v.getParent();
        if (parent == null) {
            return true;
        }
        ((ViewGroup) parent).removeView(v);
        return true;
    }

    public boolean a(MotionEvent motionEvent) {
        if (!a()) {
            return this.f4895b.b() == IMGMode.CLIP;
        }
        d();
        return true;
    }

    public final void a(e.t.a.h.f.i.b.g.a aVar) {
        this.f4895b.d(aVar.f13118c);
        this.f4895b.c(aVar.f13119d);
        if (!a(Math.round(aVar.f13116a), Math.round(aVar.f13117b))) {
            invalidate();
        }
    }

    public final boolean a(int i2, int i3) {
        if (getScrollX() == i2 && getScrollY() == i3) {
            return false;
        }
        scrollTo(i2, i3);
        return true;
    }

    @Override // e.t.a.h.f.i.b.h.e.a
    public <V extends View & e.t.a.h.f.i.b.h.a> void a(V v) {
        this.f4895b.e(v);
        invalidate();
    }
}
