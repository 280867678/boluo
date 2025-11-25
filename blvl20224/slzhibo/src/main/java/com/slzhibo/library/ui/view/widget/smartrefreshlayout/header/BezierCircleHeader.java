package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.v4.graphics.ColorUtils;
import android.util.AttributeSet;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

/* loaded from: classes2.dex */
public class BezierCircleHeader extends InternalAbstract implements RefreshHeader {
    public static final int TARGET_DEGREE = 270;
    public Paint mBackPaint;
    public float mBollRadius;
    public float mBollY;
    public float mFinishRatio;
    public Paint mFrontPaint;
    public float mHeadHeight;
    public int mHeight;
    public RefreshKernel mKernel;
    public boolean mOuterIsStart;
    public Paint mOuterPaint;
    public Path mPath;
    public int mRefreshStart;
    public int mRefreshStop;
    public boolean mShowBoll;
    public boolean mShowBollTail;
    public boolean mShowOuter;
    public float mSpringRatio;
    public float mWaveHeight;
    public boolean mWavePulling;

    public BezierCircleHeader(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int i2 = this.mHeight;
        RefreshKernel refreshKernel = this.mKernel;
        boolean z = refreshKernel != null && equals(refreshKernel.getRefreshLayout().getRefreshFooter());
        if (z) {
            canvas.save();
            canvas.translate(0.0f, getHeight());
            canvas.scale(1.0f, -1.0f);
        }
        if (isInEditMode()) {
            this.mShowBoll = true;
            this.mShowOuter = true;
            this.mHeadHeight = i2;
            this.mRefreshStop = 270;
            float f2 = this.mHeadHeight;
            this.mBollY = f2 / 2.0f;
            this.mBollRadius = f2 / 6.0f;
        }
        drawWave(canvas, width, i2);
        drawSpringUp(canvas, width);
        drawBoll(canvas, width);
        drawOuter(canvas, width);
        drawFinish(canvas, width);
        if (z) {
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    public void drawBoll(Canvas canvas, int i2) {
        if (this.mShowBoll) {
            canvas.drawCircle(i2 / 2.0f, this.mBollY, this.mBollRadius, this.mFrontPaint);
            float f2 = this.mHeadHeight;
            drawBollTail(canvas, i2, (this.mWaveHeight + f2) / f2);
        }
    }

    public void drawBollTail(Canvas canvas, int i2, float f2) {
        float f3;
        if (this.mShowBollTail) {
            float f4 = this.mHeadHeight + this.mWaveHeight;
            float f5 = this.mBollY + ((this.mBollRadius * f2) / 2.0f);
            float f6 = i2;
            float f7 = f6 / 2.0f;
            float sqrt = ((float) Math.sqrt(f3 * f3 * (1.0f - ((f2 * f2) / 4.0f)))) + f7;
            float f8 = this.mBollRadius;
            float f9 = f7 + (((3.0f * f8) / 4.0f) * (1.0f - f2));
            float f10 = f8 + f9;
            this.mPath.reset();
            this.mPath.moveTo(sqrt, f5);
            this.mPath.quadTo(f9, f4, f10, f4);
            this.mPath.lineTo(f6 - f10, f4);
            this.mPath.quadTo(f6 - f9, f4, f6 - sqrt, f5);
            canvas.drawPath(this.mPath, this.mFrontPaint);
        }
    }

    public void drawFinish(Canvas canvas, int i2) {
        int i3;
        if (this.mFinishRatio > 0.0f) {
            int color = this.mOuterPaint.getColor();
            if (this.mFinishRatio < 0.3d) {
                float f2 = i2 / 2.0f;
                canvas.drawCircle(f2, this.mBollY, this.mBollRadius, this.mFrontPaint);
                float f3 = this.mBollRadius;
                float f4 = this.mFinishRatio;
                this.mOuterPaint.setColor(ColorUtils.setAlphaComponent(color, (int) ((1.0f - (f4 / 0.3f)) * 255.0f)));
                float strokeWidth = (int) (f3 + (this.mOuterPaint.getStrokeWidth() * 2.0f * ((f4 / 0.3f) + 1.0f)));
                float f5 = this.mBollY;
                canvas.drawArc(new RectF(f2 - strokeWidth, f5 - strokeWidth, f2 + strokeWidth, f5 + strokeWidth), 0.0f, 360.0f, false, this.mOuterPaint);
            }
            this.mOuterPaint.setColor(color);
            float f6 = this.mFinishRatio;
            if (f6 >= 0.3d && f6 < 0.7d) {
                float f7 = (f6 - 0.3f) / 0.4f;
                float f8 = this.mHeadHeight;
                this.mBollY = (int) ((f8 / 2.0f) + ((f8 - (f8 / 2.0f)) * f7));
                canvas.drawCircle(i2 / 2.0f, this.mBollY, this.mBollRadius, this.mFrontPaint);
                if (this.mBollY >= this.mHeadHeight - (this.mBollRadius * 2.0f)) {
                    this.mShowBollTail = true;
                    drawBollTail(canvas, i2, f7);
                }
                this.mShowBollTail = false;
            }
            float f9 = this.mFinishRatio;
            if (f9 >= 0.7d && f9 <= 1.0f) {
                float f10 = (f9 - 0.7f) / 0.3f;
                float f11 = i2 / 2.0f;
                float f12 = this.mBollRadius;
                this.mPath.reset();
                this.mPath.moveTo((int) ((f11 - f12) - ((f12 * 2.0f) * f10)), this.mHeadHeight);
                Path path = this.mPath;
                float f13 = this.mHeadHeight;
                path.quadTo(f11, f13 - (this.mBollRadius * (1.0f - f10)), i2 - i3, f13);
                canvas.drawPath(this.mPath, this.mFrontPaint);
            }
        }
    }

    public void drawOuter(Canvas canvas, int i2) {
        if (this.mShowOuter) {
            float strokeWidth = this.mBollRadius + (this.mOuterPaint.getStrokeWidth() * 2.0f);
            int i3 = 3;
            this.mRefreshStart += this.mOuterIsStart ? 3 : 10;
            int i4 = this.mRefreshStop;
            if (this.mOuterIsStart) {
                i3 = 10;
            }
            this.mRefreshStop = i4 + i3;
            this.mRefreshStart %= 360;
            this.mRefreshStop %= 360;
            int i5 = this.mRefreshStop - this.mRefreshStart;
            if (i5 < 0) {
                i5 += 360;
            }
            float f2 = i2 / 2.0f;
            float f3 = this.mBollY;
            canvas.drawArc(new RectF(f2 - strokeWidth, f3 - strokeWidth, f2 + strokeWidth, f3 + strokeWidth), this.mRefreshStart, i5, false, this.mOuterPaint);
            if (i5 >= 270) {
                this.mOuterIsStart = false;
            } else if (i5 <= 10) {
                this.mOuterIsStart = true;
            }
            invalidate();
        }
    }

    public void drawSpringUp(Canvas canvas, int i2) {
        float f2 = this.mSpringRatio;
        if (f2 > 0.0f) {
            float f3 = i2;
            float f4 = f3 / 2.0f;
            float f5 = this.mBollRadius;
            float f6 = (f4 - (4.0f * f5)) + (3.0f * f2 * f5);
            if (f2 < 0.9d) {
                this.mPath.reset();
                this.mPath.moveTo(f6, this.mBollY);
                Path path = this.mPath;
                float f7 = this.mBollY;
                path.quadTo(f4, f7 - ((this.mBollRadius * this.mSpringRatio) * 2.0f), f3 - f6, f7);
                canvas.drawPath(this.mPath, this.mFrontPaint);
                return;
            }
            canvas.drawCircle(f4, this.mBollY, f5, this.mFrontPaint);
        }
    }

    public void drawWave(Canvas canvas, int i2, int i3) {
        float min = Math.min(this.mHeadHeight, i3);
        if (this.mWaveHeight != 0.0f) {
            this.mPath.reset();
            float f2 = i2;
            this.mPath.lineTo(f2, 0.0f);
            this.mPath.lineTo(f2, min);
            this.mPath.quadTo(f2 / 2.0f, (this.mWaveHeight * 2.0f) + min, 0.0f, min);
            this.mPath.close();
            canvas.drawPath(this.mPath, this.mBackPaint);
            return;
        }
        canvas.drawRect(0.0f, 0.0f, i2, min, this.mBackPaint);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mShowBoll = false;
        this.mShowOuter = false;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.BezierCircleHeader.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BezierCircleHeader bezierCircleHeader = BezierCircleHeader.this;
                bezierCircleHeader.mFinishRatio = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bezierCircleHeader.invalidate();
            }
        });
        ofFloat.setInterpolator(new AccelerateInterpolator());
        ofFloat.setDuration(800L);
        ofFloat.start();
        return 800;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i2, int i3) {
        this.mKernel = refreshKernel;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onMoving(boolean z, float f2, int i2, int i3, int i4) {
        this.mHeight = i2;
        if (z || this.mWavePulling) {
            this.mWavePulling = true;
            this.mHeadHeight = i3;
            this.mWaveHeight = Math.max(i2 - i3, 0) * 0.8f;
        }
        invalidate();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onReleased(@NonNull RefreshLayout refreshLayout, int i2, int i3) {
        this.mWavePulling = false;
        float f2 = i2;
        this.mHeadHeight = f2;
        this.mBollRadius = f2 / 6.0f;
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        final float min = Math.min(this.mWaveHeight * 0.8f, this.mHeadHeight / 2.0f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.mWaveHeight, 0.0f, -(1.0f * min), 0.0f, -(0.4f * min), 0.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.BezierCircleHeader.1
            public float springBollY;
            public float speed = 0.0f;
            public float springRatio = 0.0f;
            public int status = 0;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (this.status == 0 && floatValue <= 0.0f) {
                    this.status = 1;
                    this.speed = Math.abs(floatValue - BezierCircleHeader.this.mWaveHeight);
                }
                if (this.status == 1) {
                    this.springRatio = (-floatValue) / min;
                    float f3 = this.springRatio;
                    BezierCircleHeader bezierCircleHeader = BezierCircleHeader.this;
                    if (f3 >= bezierCircleHeader.mSpringRatio) {
                        bezierCircleHeader.mSpringRatio = f3;
                        bezierCircleHeader.mBollY = bezierCircleHeader.mHeadHeight + floatValue;
                        this.speed = Math.abs(floatValue - bezierCircleHeader.mWaveHeight);
                    } else {
                        this.status = 2;
                        bezierCircleHeader.mSpringRatio = 0.0f;
                        bezierCircleHeader.mShowBoll = true;
                        bezierCircleHeader.mShowBollTail = true;
                        this.springBollY = bezierCircleHeader.mBollY;
                    }
                }
                if (this.status == 2) {
                    BezierCircleHeader bezierCircleHeader2 = BezierCircleHeader.this;
                    float f4 = bezierCircleHeader2.mBollY;
                    float f5 = bezierCircleHeader2.mHeadHeight;
                    if (f4 > f5 / 2.0f) {
                        bezierCircleHeader2.mBollY = Math.max(f5 / 2.0f, f4 - this.speed);
                        float animatedFraction = valueAnimator.getAnimatedFraction();
                        BezierCircleHeader bezierCircleHeader3 = BezierCircleHeader.this;
                        float f6 = this.springBollY;
                        float f7 = (animatedFraction * ((bezierCircleHeader3.mHeadHeight / 2.0f) - f6)) + f6;
                        if (bezierCircleHeader3.mBollY > f7) {
                            bezierCircleHeader3.mBollY = f7;
                        }
                    }
                }
                BezierCircleHeader bezierCircleHeader4 = BezierCircleHeader.this;
                if (bezierCircleHeader4.mShowBollTail && floatValue < bezierCircleHeader4.mWaveHeight) {
                    bezierCircleHeader4.mShowOuter = true;
                    bezierCircleHeader4.mShowBollTail = false;
                    bezierCircleHeader4.mOuterIsStart = true;
                    bezierCircleHeader4.mRefreshStart = 90;
                    bezierCircleHeader4.mRefreshStop = 90;
                }
                BezierCircleHeader bezierCircleHeader5 = BezierCircleHeader.this;
                if (!bezierCircleHeader5.mWavePulling) {
                    bezierCircleHeader5.mWaveHeight = floatValue;
                    bezierCircleHeader5.invalidate();
                }
            }
        });
        ofFloat.setInterpolator(decelerateInterpolator);
        ofFloat.setDuration(1000L);
        ofFloat.start();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.mBackPaint.setColor(iArr[0]);
            if (iArr.length > 1) {
                this.mFrontPaint.setColor(iArr[1]);
                this.mOuterPaint.setColor(iArr[1]);
            }
        }
    }

    public BezierCircleHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mRefreshStop = 90;
        this.mRefreshStart = 90;
        this.mOuterIsStart = true;
        this.mWavePulling = false;
        this.mSpinnerStyle = SpinnerStyle.FixedBehind;
        setMinimumHeight(SmartUtil.dp2px(100.0f));
        this.mBackPaint = new Paint();
        this.mBackPaint.setColor(-15614977);
        this.mBackPaint.setAntiAlias(true);
        this.mFrontPaint = new Paint();
        this.mFrontPaint.setColor(-1);
        this.mFrontPaint.setAntiAlias(true);
        this.mOuterPaint = new Paint();
        this.mOuterPaint.setAntiAlias(true);
        this.mOuterPaint.setColor(-1);
        this.mOuterPaint.setStyle(Paint.Style.STROKE);
        this.mOuterPaint.setStrokeWidth(SmartUtil.dp2px(2.0f));
        this.mPath = new Path();
    }
}
