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
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.BounceInterpolator;
import androidx.annotation.ColorInt;

/* loaded from: classes11.dex */
public class WaveView extends View implements ViewTreeObserver.OnPreDrawListener {
    protected static final long DROP_BOUNCE_ANIMATOR_DURATION = 500;
    protected static final long DROP_CIRCLE_ANIMATOR_DURATION = 500;
    protected static final int DROP_REMOVE_ANIMATOR_DURATION = 200;
    protected static final long DROP_VERTEX_ANIMATION_DURATION = 500;
    protected static final float MAX_WAVE_HEIGHT = 0.2f;
    protected static final int SHADOW_COLOR = -1728053248;
    protected static final int WAVE_ANIMATOR_DURATION = 1000;
    protected float mCurrentCircleCenterY;
    protected ValueAnimator mDisappearCircleAnimator;
    protected ValueAnimator mDropBounceHorizontalAnimator;
    protected ValueAnimator mDropBounceVerticalAnimator;
    protected ValueAnimator mDropCircleAnimator;
    protected ValueAnimator mDropVertexAnimator;
    protected int mMaxDropHeight;
    protected int mUpdateMaxDropHeight;
    protected ValueAnimator mWaveReverseAnimator;
    protected int mWidth;
    protected static final float[][] BEGIN_PHASE_POINTS = {new float[]{0.1655f, 0.0f}, new float[]{0.4188f, -0.0109f}, new float[]{0.4606f, -0.0049f}, new float[]{0.4893f, 0.0f}, new float[]{0.4893f, 0.0f}, new float[]{0.5f, 0.0f}};
    protected static final float[][] APPEAR_PHASE_POINTS = {new float[]{0.1655f, 0.0f}, new float[]{0.5237f, 0.0553f}, new float[]{0.4557f, 0.0936f}, new float[]{0.3908f, 0.1302f}, new float[]{0.4303f, 0.2173f}, new float[]{0.5f, 0.2173f}};
    protected static final float[][] EXPAND_PHASE_POINTS = {new float[]{0.1655f, 0.0f}, new float[]{0.5909f, 0.0f}, new float[]{0.4557f, 0.1642f}, new float[]{0.3941f, 0.2061f}, new float[]{0.4303f, 0.2889f}, new float[]{0.5f, 0.2889f}};
    protected float mDropCircleRadius = 100.0f;
    protected boolean mIsManualRefreshing = false;
    protected boolean mDropHeightUpdated = false;
    protected ValueAnimator.AnimatorUpdateListener mAnimatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waveswipe.WaveView.1
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            WaveView.this.postInvalidate();
        }
    };
    protected Paint mPaint = new Paint();
    protected Path mWavePath = new Path();
    protected Path mDropTangentPath = new Path();
    protected Path mDropCirclePath = new Path();
    protected Path mShadowPath = new Path();
    protected RectF mDropRect = new RectF();

    public WaveView(Context context) {
        super(context);
        float f = getResources().getDisplayMetrics().density;
        this.mPaint.setColor(-14575885);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setShadowLayer((int) ((f * 2.0f) + 0.5f), 0.0f, 0.0f, SHADOW_COLOR);
        resetAnimator();
        setLayerType(1, null);
        getViewTreeObserver().addOnPreDrawListener(this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        this.mWidth = i;
        this.mDropCircleRadius = i / 14.4f;
        updateMaxDropHeight((int) Math.min(Math.min(i, i2), getHeight() - this.mDropCircleRadius));
        super.onSizeChanged(i, i2, i3, i4);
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
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.mWavePath, this.mPaint);
        if (!isInEditMode()) {
            this.mWavePath.rewind();
            this.mDropTangentPath.rewind();
            this.mDropCirclePath.rewind();
        }
        float floatValue = ((Float) this.mDropCircleAnimator.getAnimatedValue()).floatValue();
        float f = this.mWidth / 2.0f;
        float floatValue2 = ((Float) this.mDisappearCircleAnimator.getAnimatedValue()).floatValue();
        float floatValue3 = ((Float) this.mDropBounceVerticalAnimator.getAnimatedValue()).floatValue();
        float floatValue4 = ((Float) this.mDropBounceHorizontalAnimator.getAnimatedValue()).floatValue();
        RectF rectF = this.mDropRect;
        float f2 = this.mDropCircleRadius;
        float f3 = floatValue3 + 1.0f;
        float f4 = 1.0f + floatValue4;
        rectF.set((f - ((f2 * f3) * floatValue2)) + ((f2 * floatValue4) / 2.0f), (((f2 * f4) * floatValue2) + floatValue) - ((f2 * floatValue3) / 2.0f), (((f3 * f2) * floatValue2) + f) - ((floatValue4 * f2) / 2.0f), (floatValue - ((f4 * f2) * floatValue2)) + ((f2 * floatValue3) / 2.0f));
        float floatValue5 = ((Float) this.mDropVertexAnimator.getAnimatedValue()).floatValue();
        this.mDropTangentPath.moveTo(f, floatValue5);
        double pow = Math.pow(this.mDropCircleRadius, 2.0d);
        double d = floatValue * floatValue5;
        Double.isNaN(d);
        double d2 = pow + d;
        double d3 = floatValue;
        double pow2 = d2 - Math.pow(d3, 2.0d);
        double d4 = floatValue5 - floatValue;
        Double.isNaN(d4);
        double d5 = pow2 / d4;
        double d6 = this.mWidth;
        Double.isNaN(d6);
        double d7 = (d6 * (-2.0d)) / 2.0d;
        Double.isNaN(d3);
        double d8 = -d7;
        double pow3 = (d7 * d7) - (((Math.pow(d5 - d3, 2.0d) + Math.pow(f, 2.0d)) - Math.pow(this.mDropCircleRadius, 2.0d)) * 4.0d);
        float f5 = (float) d5;
        this.mDropTangentPath.lineTo((float) ((Math.sqrt(pow3) + d8) / 2.0d), f5);
        this.mDropTangentPath.lineTo((float) ((d8 - Math.sqrt(pow3)) / 2.0d), f5);
        this.mDropTangentPath.close();
        this.mShadowPath.set(this.mDropTangentPath);
        this.mShadowPath.addOval(this.mDropRect, Path.Direction.CCW);
        this.mDropCirclePath.addOval(this.mDropRect, Path.Direction.CCW);
        canvas.drawPath(this.mDropTangentPath, this.mPaint);
        canvas.drawPath(this.mDropCirclePath, this.mPaint);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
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

    protected void resetAnimator() {
        this.mDropVertexAnimator = ValueAnimator.ofFloat(0.0f, 0.0f);
        this.mDropBounceVerticalAnimator = ValueAnimator.ofFloat(0.0f, 0.0f);
        this.mDropBounceHorizontalAnimator = ValueAnimator.ofFloat(0.0f, 0.0f);
        this.mDropCircleAnimator = ValueAnimator.ofFloat(-1000.0f, -1000.0f);
        this.mDropCircleAnimator.start();
        this.mDisappearCircleAnimator = ValueAnimator.ofFloat(1.0f, 1.0f);
        this.mDisappearCircleAnimator.setDuration(1L);
        this.mDisappearCircleAnimator.start();
    }

    protected void onPreDragWave() {
        ValueAnimator valueAnimator = this.mWaveReverseAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mWaveReverseAnimator.cancel();
        }
    }

    public void manualRefresh() {
        if (!this.mIsManualRefreshing) {
            this.mIsManualRefreshing = true;
            int i = this.mMaxDropHeight;
            this.mDropCircleAnimator = ValueAnimator.ofFloat(i, i);
            this.mDropCircleAnimator.start();
            int i2 = this.mMaxDropHeight;
            float f = this.mDropCircleRadius;
            this.mDropVertexAnimator = ValueAnimator.ofFloat(i2 - f, i2 - f);
            this.mDropVertexAnimator.start();
            this.mCurrentCircleCenterY = this.mMaxDropHeight;
            postInvalidate();
        }
    }

    public void beginPhase(float f) {
        onPreDragWave();
        this.mWavePath.moveTo(0.0f, 0.0f);
        Path path = this.mWavePath;
        int i = this.mWidth;
        float[][] fArr = BEGIN_PHASE_POINTS;
        path.cubicTo(i * fArr[0][0], fArr[0][1], i * fArr[1][0], i * (fArr[1][1] + f), i * fArr[2][0], i * (fArr[2][1] + f));
        Path path2 = this.mWavePath;
        int i2 = this.mWidth;
        float[][] fArr2 = BEGIN_PHASE_POINTS;
        path2.cubicTo(i2 * fArr2[3][0], i2 * (fArr2[3][1] + f), i2 * fArr2[4][0], i2 * (fArr2[4][1] + f), i2 * fArr2[5][0], i2 * (fArr2[5][1] + f));
        Path path3 = this.mWavePath;
        int i3 = this.mWidth;
        float[][] fArr3 = BEGIN_PHASE_POINTS;
        path3.cubicTo(i3 - (i3 * fArr3[4][0]), i3 * (fArr3[4][1] + f), i3 - (i3 * fArr3[3][0]), i3 * (fArr3[3][1] + f), i3 - (i3 * fArr3[2][0]), i3 * (fArr3[2][1] + f));
        Path path4 = this.mWavePath;
        int i4 = this.mWidth;
        float[][] fArr4 = BEGIN_PHASE_POINTS;
        path4.cubicTo(i4 - (i4 * fArr4[1][0]), i4 * (fArr4[1][1] + f), i4 - (i4 * fArr4[0][0]), fArr4[0][1], i4, 0.0f);
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    public void appearPhase(float f, float f2) {
        onPreDragWave();
        this.mWavePath.moveTo(0.0f, 0.0f);
        Path path = this.mWavePath;
        int i = this.mWidth;
        float[][] fArr = APPEAR_PHASE_POINTS;
        path.cubicTo(i * fArr[0][0], i * fArr[0][1], i * Math.min(BEGIN_PHASE_POINTS[1][0] + f2, fArr[1][0]), this.mWidth * Math.max((BEGIN_PHASE_POINTS[1][1] + f) - f2, APPEAR_PHASE_POINTS[1][1]), this.mWidth * Math.max(BEGIN_PHASE_POINTS[2][0] - f2, APPEAR_PHASE_POINTS[2][0]), this.mWidth * Math.max((BEGIN_PHASE_POINTS[2][1] + f) - f2, APPEAR_PHASE_POINTS[2][1]));
        Path path2 = this.mWavePath;
        float max = this.mWidth * Math.max(BEGIN_PHASE_POINTS[3][0] - f2, APPEAR_PHASE_POINTS[3][0]);
        float min = this.mWidth * Math.min(BEGIN_PHASE_POINTS[3][1] + f + f2, APPEAR_PHASE_POINTS[3][1]);
        float max2 = this.mWidth * Math.max(BEGIN_PHASE_POINTS[4][0] - f2, APPEAR_PHASE_POINTS[4][0]);
        float min2 = this.mWidth * Math.min(BEGIN_PHASE_POINTS[4][1] + f + f2, APPEAR_PHASE_POINTS[4][1]);
        int i2 = this.mWidth;
        float[][] fArr2 = APPEAR_PHASE_POINTS;
        path2.cubicTo(max, min, max2, min2, i2 * fArr2[5][0], i2 * Math.min(BEGIN_PHASE_POINTS[0][1] + f + f2, fArr2[5][1]));
        Path path3 = this.mWavePath;
        int i3 = this.mWidth;
        float max3 = i3 - (i3 * Math.max(BEGIN_PHASE_POINTS[4][0] - f2, APPEAR_PHASE_POINTS[4][0]));
        float min3 = this.mWidth * Math.min(BEGIN_PHASE_POINTS[4][1] + f + f2, APPEAR_PHASE_POINTS[4][1]);
        int i4 = this.mWidth;
        float max4 = i4 - (i4 * Math.max(BEGIN_PHASE_POINTS[3][0] - f2, APPEAR_PHASE_POINTS[3][0]));
        float min4 = this.mWidth * Math.min(BEGIN_PHASE_POINTS[3][1] + f + f2, APPEAR_PHASE_POINTS[3][1]);
        int i5 = this.mWidth;
        path3.cubicTo(max3, min3, max4, min4, i5 - (i5 * Math.max(BEGIN_PHASE_POINTS[2][0] - f2, APPEAR_PHASE_POINTS[2][0])), this.mWidth * Math.max((BEGIN_PHASE_POINTS[2][1] + f) - f2, APPEAR_PHASE_POINTS[2][1]));
        Path path4 = this.mWavePath;
        int i6 = this.mWidth;
        float min5 = i6 - (i6 * Math.min(BEGIN_PHASE_POINTS[1][0] + f2, APPEAR_PHASE_POINTS[1][0]));
        float max5 = this.mWidth * Math.max((BEGIN_PHASE_POINTS[1][1] + f) - f2, APPEAR_PHASE_POINTS[1][1]);
        int i7 = this.mWidth;
        float[][] fArr3 = APPEAR_PHASE_POINTS;
        path4.cubicTo(min5, max5, i7 - (i7 * fArr3[0][0]), i7 * fArr3[0][1], i7, 0.0f);
        this.mCurrentCircleCenterY = (this.mWidth * Math.min(BEGIN_PHASE_POINTS[3][1] + f + f2, APPEAR_PHASE_POINTS[3][1])) + this.mDropCircleRadius;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    public void expandPhase(float f, float f2, float f3) {
        onPreDragWave();
        this.mWavePath.moveTo(0.0f, 0.0f);
        Path path = this.mWavePath;
        int i = this.mWidth;
        float[][] fArr = EXPAND_PHASE_POINTS;
        path.cubicTo(i * fArr[0][0], i * fArr[0][1], i * Math.min(Math.min(BEGIN_PHASE_POINTS[1][0] + f2, APPEAR_PHASE_POINTS[1][0]) + f3, EXPAND_PHASE_POINTS[1][0]), this.mWidth * Math.max(Math.max((BEGIN_PHASE_POINTS[1][1] + f) - f2, APPEAR_PHASE_POINTS[1][1]) - f3, EXPAND_PHASE_POINTS[1][1]), this.mWidth * Math.max(BEGIN_PHASE_POINTS[2][0] - f2, EXPAND_PHASE_POINTS[2][0]), this.mWidth * Math.min(Math.max((BEGIN_PHASE_POINTS[2][1] + f) - f2, APPEAR_PHASE_POINTS[2][1]) + f3, EXPAND_PHASE_POINTS[2][1]));
        Path path2 = this.mWavePath;
        float min = this.mWidth * Math.min(Math.max(BEGIN_PHASE_POINTS[3][0] - f2, APPEAR_PHASE_POINTS[3][0]) + f3, EXPAND_PHASE_POINTS[3][0]);
        float min2 = this.mWidth * Math.min(Math.min(BEGIN_PHASE_POINTS[3][1] + f + f2, APPEAR_PHASE_POINTS[3][1]) + f3, EXPAND_PHASE_POINTS[3][1]);
        float max = this.mWidth * Math.max(BEGIN_PHASE_POINTS[4][0] - f2, EXPAND_PHASE_POINTS[4][0]);
        float min3 = this.mWidth * Math.min(Math.min(BEGIN_PHASE_POINTS[4][1] + f + f2, APPEAR_PHASE_POINTS[4][1]) + f3, EXPAND_PHASE_POINTS[4][1]);
        int i2 = this.mWidth;
        path2.cubicTo(min, min2, max, min3, i2 * EXPAND_PHASE_POINTS[5][0], i2 * Math.min(Math.min(BEGIN_PHASE_POINTS[0][1] + f + f2, APPEAR_PHASE_POINTS[5][1]) + f3, EXPAND_PHASE_POINTS[5][1]));
        Path path3 = this.mWavePath;
        int i3 = this.mWidth;
        float max2 = i3 - (i3 * Math.max(BEGIN_PHASE_POINTS[4][0] - f2, EXPAND_PHASE_POINTS[4][0]));
        float min4 = this.mWidth * Math.min(Math.min(BEGIN_PHASE_POINTS[4][1] + f + f2, APPEAR_PHASE_POINTS[4][1]) + f3, EXPAND_PHASE_POINTS[4][1]);
        int i4 = this.mWidth;
        float min5 = i4 - (i4 * Math.min(Math.max(BEGIN_PHASE_POINTS[3][0] - f2, APPEAR_PHASE_POINTS[3][0]) + f3, EXPAND_PHASE_POINTS[3][0]));
        float min6 = this.mWidth * Math.min(Math.min(BEGIN_PHASE_POINTS[3][1] + f + f2, APPEAR_PHASE_POINTS[3][1]) + f3, EXPAND_PHASE_POINTS[3][1]);
        int i5 = this.mWidth;
        path3.cubicTo(max2, min4, min5, min6, i5 - (i5 * Math.max(BEGIN_PHASE_POINTS[2][0] - f2, EXPAND_PHASE_POINTS[2][0])), this.mWidth * Math.min(Math.max((BEGIN_PHASE_POINTS[2][1] + f) - f2, APPEAR_PHASE_POINTS[2][1]) + f3, EXPAND_PHASE_POINTS[2][1]));
        Path path4 = this.mWavePath;
        int i6 = this.mWidth;
        float min7 = i6 - (i6 * Math.min(Math.min(BEGIN_PHASE_POINTS[1][0] + f2, APPEAR_PHASE_POINTS[1][0]) + f3, EXPAND_PHASE_POINTS[1][0]));
        float max3 = this.mWidth * Math.max(Math.max((BEGIN_PHASE_POINTS[1][1] + f) - f2, APPEAR_PHASE_POINTS[1][1]) - f3, EXPAND_PHASE_POINTS[1][1]);
        int i7 = this.mWidth;
        float[][] fArr2 = EXPAND_PHASE_POINTS;
        path4.cubicTo(min7, max3, i7 - (i7 * fArr2[0][0]), i7 * fArr2[0][1], i7, 0.0f);
        this.mCurrentCircleCenterY = (this.mWidth * Math.min(Math.min(BEGIN_PHASE_POINTS[3][1] + f + f2, APPEAR_PHASE_POINTS[3][1]) + f3, EXPAND_PHASE_POINTS[3][1])) + this.mDropCircleRadius;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            invalidate();
        }
    }

    protected void updateMaxDropHeight(int i) {
        float f = i;
        if ((this.mWidth / 1440.0f) * 500.0f <= f) {
            this.mMaxDropHeight = (int) Math.min(f, getHeight() - this.mDropCircleRadius);
            if (this.mIsManualRefreshing) {
                this.mIsManualRefreshing = false;
                manualRefresh();
            }
        }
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

    public void startWaveAnimation(float f) {
        this.mWaveReverseAnimator = ValueAnimator.ofFloat(Math.min(f, (float) MAX_WAVE_HEIGHT) * this.mWidth, 0.0f);
        this.mWaveReverseAnimator.setDuration(1000L);
        this.mWaveReverseAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waveswipe.WaveView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                WaveView.this.mWavePath.moveTo(0.0f, 0.0f);
                WaveView waveView = WaveView.this;
                Path path = waveView.mWavePath;
                int i = waveView.mWidth;
                float f2 = floatValue * 0.5f;
                path.quadTo(i * 0.25f, 0.0f, i * 0.333f, f2);
                WaveView waveView2 = WaveView.this;
                Path path2 = waveView2.mWavePath;
                int i2 = waveView2.mWidth;
                path2.quadTo(i2 * 0.5f, floatValue * 1.4f, i2 * 0.666f, f2);
                WaveView waveView3 = WaveView.this;
                Path path3 = waveView3.mWavePath;
                int i3 = waveView3.mWidth;
                path3.quadTo(i3 * 0.75f, 0.0f, i3, 0.0f);
                WaveView.this.postInvalidate();
            }
        });
        this.mWaveReverseAnimator.setInterpolator(new BounceInterpolator());
        this.mWaveReverseAnimator.start();
    }

    public void animationDropCircle() {
        if (!this.mDisappearCircleAnimator.isRunning()) {
            startDropAnimation();
            startWaveAnimation(0.1f);
        }
    }

    public float getCurrentCircleCenterY() {
        return this.mCurrentCircleCenterY;
    }

    public void setShadow(int i, int i2) {
        this.mPaint.setShadowLayer(i, 0.0f, 0.0f, i2);
    }

    public void setWaveColor(@ColorInt int i) {
        this.mPaint.setColor(i);
        invalidate();
    }
}
