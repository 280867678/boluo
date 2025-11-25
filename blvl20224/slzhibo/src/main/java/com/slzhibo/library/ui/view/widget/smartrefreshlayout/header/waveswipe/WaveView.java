package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waveswipe;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.support.annotation.ColorInt;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;

/* loaded from: classes2.dex */
public class WaveView extends View implements ViewTreeObserver.OnPreDrawListener {
    public static final long DROP_BOUNCE_ANIMATOR_DURATION = 500;
    public static final long DROP_CIRCLE_ANIMATOR_DURATION = 500;
    public static final int DROP_REMOVE_ANIMATOR_DURATION = 200;
    public static final long DROP_VERTEX_ANIMATION_DURATION = 500;
    public static final float MAX_WAVE_HEIGHT = 0.2f;
    public static final int SHADOW_COLOR = -1728053248;
    public static final int WAVE_ANIMATOR_DURATION = 1000;
    public float mCurrentCircleCenterY;
    public ValueAnimator mDisappearCircleAnimator;
    public ValueAnimator mDropBounceHorizontalAnimator;
    public ValueAnimator mDropBounceVerticalAnimator;
    public ValueAnimator mDropCircleAnimator;
    public ValueAnimator mDropVertexAnimator;
    public int mMaxDropHeight;
    public int mUpdateMaxDropHeight;
    public ValueAnimator mWaveReverseAnimator;
    public int mWidth;
    public static final float[][] BEGIN_PHASE_POINTS = {new float[]{0.1655f, 0.0f}, new float[]{0.4188f, -0.0109f}, new float[]{0.4606f, -0.0049f}, new float[]{0.4893f, 0.0f}, new float[]{0.4893f, 0.0f}, new float[]{0.5f, 0.0f}};
    public static final float[][] APPEAR_PHASE_POINTS = {new float[]{0.1655f, 0.0f}, new float[]{0.5237f, 0.0553f}, new float[]{0.4557f, 0.0936f}, new float[]{0.3908f, 0.1302f}, new float[]{0.4303f, 0.2173f}, new float[]{0.5f, 0.2173f}};
    public static final float[][] EXPAND_PHASE_POINTS = {new float[]{0.1655f, 0.0f}, new float[]{0.5909f, 0.0f}, new float[]{0.4557f, 0.1642f}, new float[]{0.3941f, 0.2061f}, new float[]{0.4303f, 0.2889f}, new float[]{0.5f, 0.2889f}};
    public float mDropCircleRadius = 100.0f;
    public boolean mIsManualRefreshing = false;
    public boolean mDropHeightUpdated = false;
    public ValueAnimator.AnimatorUpdateListener mAnimatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waveswipe.WaveView.1
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            WaveView.this.postInvalidate();
        }
    };
    public Paint mPaint = new Paint();
    public Path mWavePath = new Path();
    public Path mDropTangentPath = new Path();
    public Path mDropCirclePath = new Path();
    public Path mShadowPath = new Path();
    public RectF mDropRect = new RectF();

    public WaveView(Context context) {
        super(context);
        float f2 = getResources().getDisplayMetrics().density;
        this.mPaint.setColor(-14575885);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setShadowLayer((int) ((f2 * 2.0f) + 0.5f), 0.0f, 0.0f, -1728053248);
        resetAnimator();
        setLayerType(1, null);
        getViewTreeObserver().addOnPreDrawListener(this);
    }

    public void animationDropCircle() {
        if (!this.mDisappearCircleAnimator.isRunning()) {
            startDropAnimation();
            startWaveAnimation(0.1f);
        }
    }

    public void appearPhase(float f2, float f3) {
        onPreDragWave();
        this.mWavePath.moveTo(0.0f, 0.0f);
        Path path = this.mWavePath;
        int i2 = this.mWidth;
        float[][] fArr = APPEAR_PHASE_POINTS;
        path.cubicTo(i2 * fArr[0][0], i2 * fArr[0][1], i2 * Math.min(BEGIN_PHASE_POINTS[1][0] + f3, fArr[1][0]), this.mWidth * Math.max((BEGIN_PHASE_POINTS[1][1] + f2) - f3, APPEAR_PHASE_POINTS[1][1]), this.mWidth * Math.max(BEGIN_PHASE_POINTS[2][0] - f3, APPEAR_PHASE_POINTS[2][0]), this.mWidth * Math.max((BEGIN_PHASE_POINTS[2][1] + f2) - f3, APPEAR_PHASE_POINTS[2][1]));
        Path path2 = this.mWavePath;
        float max = this.mWidth * Math.max(BEGIN_PHASE_POINTS[3][0] - f3, APPEAR_PHASE_POINTS[3][0]);
        float min = this.mWidth * Math.min(BEGIN_PHASE_POINTS[3][1] + f2 + f3, APPEAR_PHASE_POINTS[3][1]);
        float max2 = this.mWidth * Math.max(BEGIN_PHASE_POINTS[4][0] - f3, APPEAR_PHASE_POINTS[4][0]);
        float min2 = this.mWidth * Math.min(BEGIN_PHASE_POINTS[4][1] + f2 + f3, APPEAR_PHASE_POINTS[4][1]);
        int i3 = this.mWidth;
        float[][] fArr2 = APPEAR_PHASE_POINTS;
        path2.cubicTo(max, min, max2, min2, i3 * fArr2[5][0], i3 * Math.min(BEGIN_PHASE_POINTS[0][1] + f2 + f3, fArr2[5][1]));
        Path path3 = this.mWavePath;
        int i4 = this.mWidth;
        float max3 = i4 - (i4 * Math.max(BEGIN_PHASE_POINTS[4][0] - f3, APPEAR_PHASE_POINTS[4][0]));
        float min3 = this.mWidth * Math.min(BEGIN_PHASE_POINTS[4][1] + f2 + f3, APPEAR_PHASE_POINTS[4][1]);
        int i5 = this.mWidth;
        float max4 = i5 - (i5 * Math.max(BEGIN_PHASE_POINTS[3][0] - f3, APPEAR_PHASE_POINTS[3][0]));
        float min4 = this.mWidth * Math.min(BEGIN_PHASE_POINTS[3][1] + f2 + f3, APPEAR_PHASE_POINTS[3][1]);
        int i6 = this.mWidth;
        path3.cubicTo(max3, min3, max4, min4, i6 - (i6 * Math.max(BEGIN_PHASE_POINTS[2][0] - f3, APPEAR_PHASE_POINTS[2][0])), this.mWidth * Math.max((BEGIN_PHASE_POINTS[2][1] + f2) - f3, APPEAR_PHASE_POINTS[2][1]));
        Path path4 = this.mWavePath;
        int i7 = this.mWidth;
        float min5 = i7 - (i7 * Math.min(BEGIN_PHASE_POINTS[1][0] + f3, APPEAR_PHASE_POINTS[1][0]));
        float max5 = this.mWidth * Math.max((BEGIN_PHASE_POINTS[1][1] + f2) - f3, APPEAR_PHASE_POINTS[1][1]);
        int i8 = this.mWidth;
        float[][] fArr3 = APPEAR_PHASE_POINTS;
        path4.cubicTo(min5, max5, i8 - (i8 * fArr3[0][0]), i8 * fArr3[0][1], i8, 0.0f);
        this.mCurrentCircleCenterY = (this.mWidth * Math.min(BEGIN_PHASE_POINTS[3][1] + f2 + f3, APPEAR_PHASE_POINTS[3][1])) + this.mDropCircleRadius;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    public void beginPhase(float f2) {
        onPreDragWave();
        this.mWavePath.moveTo(0.0f, 0.0f);
        Path path = this.mWavePath;
        int i2 = this.mWidth;
        float[][] fArr = BEGIN_PHASE_POINTS;
        path.cubicTo(i2 * fArr[0][0], fArr[0][1], i2 * fArr[1][0], i2 * (fArr[1][1] + f2), i2 * fArr[2][0], i2 * (fArr[2][1] + f2));
        Path path2 = this.mWavePath;
        int i3 = this.mWidth;
        float[][] fArr2 = BEGIN_PHASE_POINTS;
        path2.cubicTo(i3 * fArr2[3][0], i3 * (fArr2[3][1] + f2), i3 * fArr2[4][0], i3 * (fArr2[4][1] + f2), i3 * fArr2[5][0], i3 * (fArr2[5][1] + f2));
        Path path3 = this.mWavePath;
        int i4 = this.mWidth;
        float[][] fArr3 = BEGIN_PHASE_POINTS;
        path3.cubicTo(i4 - (i4 * fArr3[4][0]), i4 * (fArr3[4][1] + f2), i4 - (i4 * fArr3[3][0]), i4 * (fArr3[3][1] + f2), i4 - (i4 * fArr3[2][0]), i4 * (fArr3[2][1] + f2));
        Path path4 = this.mWavePath;
        int i5 = this.mWidth;
        float[][] fArr4 = BEGIN_PHASE_POINTS;
        path4.cubicTo(i5 - (i5 * fArr4[1][0]), i5 * (fArr4[1][1] + f2), i5 - (i5 * fArr4[0][0]), fArr4[0][1], i5, 0.0f);
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    public void expandPhase(float f2, float f3, float f4) {
        onPreDragWave();
        this.mWavePath.moveTo(0.0f, 0.0f);
        Path path = this.mWavePath;
        int i2 = this.mWidth;
        float[][] fArr = EXPAND_PHASE_POINTS;
        path.cubicTo(i2 * fArr[0][0], i2 * fArr[0][1], i2 * Math.min(Math.min(BEGIN_PHASE_POINTS[1][0] + f3, APPEAR_PHASE_POINTS[1][0]) + f4, EXPAND_PHASE_POINTS[1][0]), this.mWidth * Math.max(Math.max((BEGIN_PHASE_POINTS[1][1] + f2) - f3, APPEAR_PHASE_POINTS[1][1]) - f4, EXPAND_PHASE_POINTS[1][1]), this.mWidth * Math.max(BEGIN_PHASE_POINTS[2][0] - f3, EXPAND_PHASE_POINTS[2][0]), this.mWidth * Math.min(Math.max((BEGIN_PHASE_POINTS[2][1] + f2) - f3, APPEAR_PHASE_POINTS[2][1]) + f4, EXPAND_PHASE_POINTS[2][1]));
        Path path2 = this.mWavePath;
        float min = this.mWidth * Math.min(Math.max(BEGIN_PHASE_POINTS[3][0] - f3, APPEAR_PHASE_POINTS[3][0]) + f4, EXPAND_PHASE_POINTS[3][0]);
        float min2 = this.mWidth * Math.min(Math.min(BEGIN_PHASE_POINTS[3][1] + f2 + f3, APPEAR_PHASE_POINTS[3][1]) + f4, EXPAND_PHASE_POINTS[3][1]);
        float max = this.mWidth * Math.max(BEGIN_PHASE_POINTS[4][0] - f3, EXPAND_PHASE_POINTS[4][0]);
        float min3 = this.mWidth * Math.min(Math.min(BEGIN_PHASE_POINTS[4][1] + f2 + f3, APPEAR_PHASE_POINTS[4][1]) + f4, EXPAND_PHASE_POINTS[4][1]);
        int i3 = this.mWidth;
        path2.cubicTo(min, min2, max, min3, i3 * EXPAND_PHASE_POINTS[5][0], i3 * Math.min(Math.min(BEGIN_PHASE_POINTS[0][1] + f2 + f3, APPEAR_PHASE_POINTS[5][1]) + f4, EXPAND_PHASE_POINTS[5][1]));
        Path path3 = this.mWavePath;
        int i4 = this.mWidth;
        float max2 = i4 - (i4 * Math.max(BEGIN_PHASE_POINTS[4][0] - f3, EXPAND_PHASE_POINTS[4][0]));
        float min4 = this.mWidth * Math.min(Math.min(BEGIN_PHASE_POINTS[4][1] + f2 + f3, APPEAR_PHASE_POINTS[4][1]) + f4, EXPAND_PHASE_POINTS[4][1]);
        int i5 = this.mWidth;
        float min5 = i5 - (i5 * Math.min(Math.max(BEGIN_PHASE_POINTS[3][0] - f3, APPEAR_PHASE_POINTS[3][0]) + f4, EXPAND_PHASE_POINTS[3][0]));
        float min6 = this.mWidth * Math.min(Math.min(BEGIN_PHASE_POINTS[3][1] + f2 + f3, APPEAR_PHASE_POINTS[3][1]) + f4, EXPAND_PHASE_POINTS[3][1]);
        int i6 = this.mWidth;
        path3.cubicTo(max2, min4, min5, min6, i6 - (i6 * Math.max(BEGIN_PHASE_POINTS[2][0] - f3, EXPAND_PHASE_POINTS[2][0])), this.mWidth * Math.min(Math.max((BEGIN_PHASE_POINTS[2][1] + f2) - f3, APPEAR_PHASE_POINTS[2][1]) + f4, EXPAND_PHASE_POINTS[2][1]));
        Path path4 = this.mWavePath;
        int i7 = this.mWidth;
        float min7 = i7 - (i7 * Math.min(Math.min(BEGIN_PHASE_POINTS[1][0] + f3, APPEAR_PHASE_POINTS[1][0]) + f4, EXPAND_PHASE_POINTS[1][0]));
        float max3 = this.mWidth * Math.max(Math.max((BEGIN_PHASE_POINTS[1][1] + f2) - f3, APPEAR_PHASE_POINTS[1][1]) - f4, EXPAND_PHASE_POINTS[1][1]);
        int i8 = this.mWidth;
        float[][] fArr2 = EXPAND_PHASE_POINTS;
        path4.cubicTo(min7, max3, i8 - (i8 * fArr2[0][0]), i8 * fArr2[0][1], i8, 0.0f);
        this.mCurrentCircleCenterY = (this.mWidth * Math.min(Math.min(BEGIN_PHASE_POINTS[3][1] + f2 + f3, APPEAR_PHASE_POINTS[3][1]) + f4, EXPAND_PHASE_POINTS[3][1])) + this.mDropCircleRadius;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    public float getCurrentCircleCenterY() {
        return this.mCurrentCircleCenterY;
    }

    public void manualRefresh() {
        if (!this.mIsManualRefreshing) {
            this.mIsManualRefreshing = true;
            int i2 = this.mMaxDropHeight;
            this.mDropCircleAnimator = ValueAnimator.ofFloat(i2, i2);
            this.mDropCircleAnimator.start();
            int i3 = this.mMaxDropHeight;
            float f2 = this.mDropCircleRadius;
            this.mDropVertexAnimator = ValueAnimator.ofFloat(i3 - f2, i3 - f2);
            this.mDropVertexAnimator.start();
            this.mCurrentCircleCenterY = this.mMaxDropHeight;
            postInvalidate();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.mDisappearCircleAnimator;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.mDisappearCircleAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.mDropCircleAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.end();
            this.mDropCircleAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator3 = this.mDropVertexAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.end();
            this.mDropVertexAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator4 = this.mWaveReverseAnimator;
        if (valueAnimator4 != null) {
            valueAnimator4.end();
            this.mWaveReverseAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator5 = this.mDropBounceHorizontalAnimator;
        if (valueAnimator5 != null) {
            valueAnimator5.end();
            this.mDropBounceHorizontalAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator6 = this.mDropBounceVerticalAnimator;
        if (valueAnimator6 != null) {
            valueAnimator6.end();
            this.mDropBounceVerticalAnimator.removeAllUpdateListeners();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.mWavePath, this.mPaint);
        if (!isInEditMode()) {
            this.mWavePath.rewind();
            this.mDropTangentPath.rewind();
            this.mDropCirclePath.rewind();
        }
        float floatValue = ((Float) this.mDropCircleAnimator.getAnimatedValue()).floatValue();
        float f2 = this.mWidth / 2.0f;
        float floatValue2 = ((Float) this.mDisappearCircleAnimator.getAnimatedValue()).floatValue();
        float floatValue3 = ((Float) this.mDropBounceVerticalAnimator.getAnimatedValue()).floatValue();
        float floatValue4 = ((Float) this.mDropBounceHorizontalAnimator.getAnimatedValue()).floatValue();
        RectF rectF = this.mDropRect;
        float f3 = this.mDropCircleRadius;
        float f4 = floatValue3 + 1.0f;
        float f5 = 1.0f + floatValue4;
        rectF.set((f2 - ((f3 * f4) * floatValue2)) + ((f3 * floatValue4) / 2.0f), (((f3 * f5) * floatValue2) + floatValue) - ((f3 * floatValue3) / 2.0f), (((f4 * f3) * floatValue2) + f2) - ((floatValue4 * f3) / 2.0f), (floatValue - ((f5 * f3) * floatValue2)) + ((f3 * floatValue3) / 2.0f));
        float floatValue5 = ((Float) this.mDropVertexAnimator.getAnimatedValue()).floatValue();
        this.mDropTangentPath.moveTo(f2, floatValue5);
        double pow = Math.pow(this.mDropCircleRadius, 2.0d);
        double d2 = floatValue * floatValue5;
        Double.isNaN(d2);
        double d3 = pow + d2;
        double d4 = floatValue;
        double pow2 = d3 - Math.pow(d4, 2.0d);
        double d5 = floatValue5 - floatValue;
        Double.isNaN(d5);
        double d6 = pow2 / d5;
        double d7 = this.mWidth;
        Double.isNaN(d7);
        double d8 = (d7 * (-2.0d)) / 2.0d;
        Double.isNaN(d4);
        double d9 = -d8;
        double pow3 = (d8 * d8) - (((Math.pow(d6 - d4, 2.0d) + Math.pow(f2, 2.0d)) - Math.pow(this.mDropCircleRadius, 2.0d)) * 4.0d);
        float f6 = (float) d6;
        this.mDropTangentPath.lineTo((float) ((Math.sqrt(pow3) + d9) / 2.0d), f6);
        this.mDropTangentPath.lineTo((float) ((d9 - Math.sqrt(pow3)) / 2.0d), f6);
        this.mDropTangentPath.close();
        this.mShadowPath.set(this.mDropTangentPath);
        this.mShadowPath.addOval(this.mDropRect, Path.Direction.CCW);
        this.mDropCirclePath.addOval(this.mDropRect, Path.Direction.CCW);
        canvas.drawPath(this.mDropTangentPath, this.mPaint);
        canvas.drawPath(this.mDropCirclePath, this.mPaint);
    }

    public void onPreDragWave() {
        ValueAnimator valueAnimator = this.mWaveReverseAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mWaveReverseAnimator.cancel();
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        getViewTreeObserver().removeOnPreDrawListener(this);
        if (!this.mDropHeightUpdated) {
            return false;
        }
        updateMaxDropHeight(this.mUpdateMaxDropHeight);
        return false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        this.mWidth = i2;
        this.mDropCircleRadius = i2 / 14.4f;
        updateMaxDropHeight((int) Math.min(Math.min(i2, i3), getHeight() - this.mDropCircleRadius));
        super.onSizeChanged(i2, i3, i4, i5);
    }

    public void resetAnimator() {
        this.mDropVertexAnimator = ValueAnimator.ofFloat(0.0f, 0.0f);
        this.mDropBounceVerticalAnimator = ValueAnimator.ofFloat(0.0f, 0.0f);
        this.mDropBounceHorizontalAnimator = ValueAnimator.ofFloat(0.0f, 0.0f);
        this.mDropCircleAnimator = ValueAnimator.ofFloat(-1000.0f, -1000.0f);
        this.mDropCircleAnimator.start();
        this.mDisappearCircleAnimator = ValueAnimator.ofFloat(1.0f, 1.0f);
        this.mDisappearCircleAnimator.setDuration(1L);
        this.mDisappearCircleAnimator.start();
    }

    public void setShadow(int i2, int i3) {
        this.mPaint.setShadowLayer(i2, 0.0f, 0.0f, i3);
    }

    public void setWaveColor(@ColorInt int i2) {
        this.mPaint.setColor(i2);
        invalidate();
    }

    public void startDisappearCircleAnimation() {
        this.mDisappearCircleAnimator = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.mDisappearCircleAnimator.addUpdateListener(this.mAnimatorUpdateListener);
        this.mDisappearCircleAnimator.setDuration(200L);
        this.mDisappearCircleAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waveswipe.WaveView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                WaveView.this.resetAnimator();
                WaveView.this.mIsManualRefreshing = false;
            }
        });
        this.mDisappearCircleAnimator.start();
    }

    public void startDropAnimation() {
        this.mDisappearCircleAnimator = ValueAnimator.ofFloat(1.0f, 1.0f);
        this.mDisappearCircleAnimator.setDuration(1L);
        this.mDisappearCircleAnimator.start();
        this.mDropCircleAnimator = ValueAnimator.ofFloat((this.mWidth / 1440.0f) * 500.0f, this.mMaxDropHeight);
        this.mDropCircleAnimator.setDuration(500L);
        this.mDropCircleAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waveswipe.WaveView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                WaveView.this.mCurrentCircleCenterY = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WaveView waveView = WaveView.this;
                if (Build.VERSION.SDK_INT >= 16) {
                    waveView.postInvalidateOnAnimation();
                } else {
                    waveView.invalidate();
                }
            }
        });
        this.mDropCircleAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        this.mDropCircleAnimator.start();
        this.mDropVertexAnimator = ValueAnimator.ofFloat(0.0f, this.mMaxDropHeight - this.mDropCircleRadius);
        this.mDropVertexAnimator.setDuration(500L);
        this.mDropVertexAnimator.addUpdateListener(this.mAnimatorUpdateListener);
        this.mDropVertexAnimator.start();
        this.mDropBounceVerticalAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mDropBounceVerticalAnimator.setDuration(500L);
        this.mDropBounceVerticalAnimator.addUpdateListener(this.mAnimatorUpdateListener);
        this.mDropBounceVerticalAnimator.setInterpolator(new DropBounceInterpolator());
        this.mDropBounceVerticalAnimator.setStartDelay(500L);
        this.mDropBounceVerticalAnimator.start();
        this.mDropBounceHorizontalAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mDropBounceHorizontalAnimator.setDuration(500L);
        this.mDropBounceHorizontalAnimator.addUpdateListener(this.mAnimatorUpdateListener);
        this.mDropBounceHorizontalAnimator.setInterpolator(new DropBounceInterpolator());
        this.mDropBounceHorizontalAnimator.setStartDelay(625L);
        this.mDropBounceHorizontalAnimator.start();
    }

    public void startWaveAnimation(float f2) {
        this.mWaveReverseAnimator = ValueAnimator.ofFloat(Math.min(f2, 0.2f) * this.mWidth, 0.0f);
        this.mWaveReverseAnimator.setDuration(1000L);
        this.mWaveReverseAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waveswipe.WaveView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WaveView.this.mWavePath.moveTo(0.0f, 0.0f);
                WaveView waveView = WaveView.this;
                Path path = waveView.mWavePath;
                int i2 = waveView.mWidth;
                float f3 = floatValue * 0.5f;
                path.quadTo(i2 * 0.25f, 0.0f, i2 * 0.333f, f3);
                WaveView waveView2 = WaveView.this;
                Path path2 = waveView2.mWavePath;
                int i3 = waveView2.mWidth;
                path2.quadTo(i3 * 0.5f, floatValue * 1.4f, i3 * 0.666f, f3);
                WaveView waveView3 = WaveView.this;
                Path path3 = waveView3.mWavePath;
                int i4 = waveView3.mWidth;
                path3.quadTo(i4 * 0.75f, 0.0f, i4, 0.0f);
                WaveView.this.postInvalidate();
            }
        });
        this.mWaveReverseAnimator.setInterpolator(new BounceInterpolator());
        this.mWaveReverseAnimator.start();
    }

    public void updateMaxDropHeight(int i2) {
        float f2 = i2;
        if ((this.mWidth / 1440.0f) * 500.0f <= f2) {
            this.mMaxDropHeight = (int) Math.min(f2, getHeight() - this.mDropCircleRadius);
            if (this.mIsManualRefreshing) {
                this.mIsManualRefreshing = false;
                manualRefresh();
            }
        }
    }
}
