package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
//import android.support.annotation.ColorInt;
//import android.support.annotation.NonNull;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import android.util.AttributeSet;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

public class BezierCircleHeader extends InternalAbstract implements RefreshHeader {
    protected static final int TARGET_DEGREE = 270;
    protected Paint mBackPaint;
    protected float mBollRadius;
    protected float mBollY;
    protected float mFinishRatio;
    protected Paint mFrontPaint;
    protected float mHeadHeight;
    protected int mHeight;
    protected RefreshKernel mKernel;
    protected boolean mOuterIsStart;
    protected Paint mOuterPaint;
    protected Path mPath;
    protected int mRefreshStart;
    protected int mRefreshStop;
    protected boolean mShowBoll;
    protected boolean mShowBollTail;
    protected boolean mShowOuter;
    protected float mSpringRatio;
    protected float mWaveHeight;
    protected boolean mWavePulling;

    public BezierCircleHeader(Context context) {
        this(context, null);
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
        this.mOuterPaint.setStrokeWidth((float) SmartUtil.dp2px(2.0f));
        this.mPath = new Path();
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int i = this.mHeight;
        RefreshKernel refreshKernel = this.mKernel;
        boolean z = refreshKernel != null && equals(refreshKernel.getRefreshLayout().getRefreshFooter());
        if (z) {
            canvas.save();
            canvas.translate(0.0f, (float) getHeight());
            canvas.scale(1.0f, -1.0f);
        }
        if (isInEditMode()) {
            this.mShowBoll = true;
            this.mShowOuter = true;
            this.mHeadHeight = (float) i;
            this.mRefreshStop = 270;
            float f = this.mHeadHeight;
            this.mBollY = f / 2.0f;
            this.mBollRadius = f / 6.0f;
        }
        drawWave(canvas, width, i);
        drawSpringUp(canvas, width);
        drawBoll(canvas, width);
        drawOuter(canvas, width);
        drawFinish(canvas, width);
        if (z) {
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public void drawWave(Canvas canvas, int i, int i2) {
        float min = Math.min(this.mHeadHeight, (float) i2);
        if (this.mWaveHeight != 0.0f) {
            this.mPath.reset();
            float f = (float) i;
            this.mPath.lineTo(f, 0.0f);
            this.mPath.lineTo(f, min);
            this.mPath.quadTo(f / 2.0f, (this.mWaveHeight * 2.0f) + min, 0.0f, min);
            this.mPath.close();
            canvas.drawPath(this.mPath, this.mBackPaint);
            return;
        }
        canvas.drawRect(0.0f, 0.0f, (float) i, min, this.mBackPaint);
    }

    /* access modifiers changed from: protected */
    public void drawSpringUp(Canvas canvas, int i) {
        float f = this.mSpringRatio;
        if (f > 0.0f) {
            float f2 = (float) i;
            float f3 = f2 / 2.0f;
            float f4 = this.mBollRadius;
            float f5 = (f3 - (4.0f * f4)) + (3.0f * f * f4);
            if (((double) f) < 0.9d) {
                this.mPath.reset();
                this.mPath.moveTo(f5, this.mBollY);
                Path path = this.mPath;
                float f6 = this.mBollY;
                path.quadTo(f3, f6 - ((this.mBollRadius * this.mSpringRatio) * 2.0f), f2 - f5, f6);
                canvas.drawPath(this.mPath, this.mFrontPaint);
                return;
            }
            canvas.drawCircle(f3, this.mBollY, f4, this.mFrontPaint);
        }
    }

    /* access modifiers changed from: protected */
    public void drawBoll(Canvas canvas, int i) {
        if (this.mShowBoll) {
            canvas.drawCircle(((float) i) / 2.0f, this.mBollY, this.mBollRadius, this.mFrontPaint);
            float f = this.mHeadHeight;
            drawBollTail(canvas, i, (this.mWaveHeight + f) / f);
        }
    }

    /* access modifiers changed from: protected */
    public void drawBollTail(Canvas canvas, int i, float f) {
        if (this.mShowBollTail) {
            float f2 = this.mHeadHeight + this.mWaveHeight;
            float f3 = this.mBollY;
            float f4 = this.mBollRadius;
            float f5 = f3 + ((f4 * f) / 2.0f);
            float f6 = (float) i;
            float f7 = f6 / 2.0f;
            float sqrt = ((float) Math.sqrt((double) (f4 * f4 * (1.0f - ((f * f) / 4.0f))))) + f7;
            float f8 = this.mBollRadius;
            float f9 = f7 + (((3.0f * f8) / 4.0f) * (1.0f - f));
            float f10 = f8 + f9;
            this.mPath.reset();
            this.mPath.moveTo(sqrt, f5);
            this.mPath.quadTo(f9, f2, f10, f2);
            this.mPath.lineTo(f6 - f10, f2);
            this.mPath.quadTo(f6 - f9, f2, f6 - sqrt, f5);
            canvas.drawPath(this.mPath, this.mFrontPaint);
        }
    }

    /* access modifiers changed from: protected */
    public void drawOuter(Canvas canvas, int i) {
        if (this.mShowOuter) {
            float strokeWidth = this.mBollRadius + (this.mOuterPaint.getStrokeWidth() * 2.0f);
            int i2 = 3;
            this.mRefreshStart += this.mOuterIsStart ? 3 : 10;
            int i3 = this.mRefreshStop;
            if (this.mOuterIsStart) {
                i2 = 10;
            }
            this.mRefreshStop = i3 + i2;
            this.mRefreshStart %= 360;
            this.mRefreshStop %= 360;
            int i4 = this.mRefreshStop - this.mRefreshStart;
            if (i4 < 0) {
                i4 += 360;
            }
            float f = ((float) i) / 2.0f;
            float f2 = this.mBollY;
            canvas.drawArc(new RectF(f - strokeWidth, f2 - strokeWidth, f + strokeWidth, f2 + strokeWidth), (float) this.mRefreshStart, (float) i4, false, this.mOuterPaint);
            if (i4 >= 270) {
                this.mOuterIsStart = false;
            } else if (i4 <= 10) {
                this.mOuterIsStart = true;
            }
            invalidate();
        }
    }

    /* access modifiers changed from: protected */
    public void drawFinish(Canvas canvas, int i) {
        if (this.mFinishRatio > 0.0f) {
            int color = this.mOuterPaint.getColor();
            if (((double) this.mFinishRatio) < 0.3d) {
                float f = ((float) i) / 2.0f;
                canvas.drawCircle(f, this.mBollY, this.mBollRadius, this.mFrontPaint);
                float f2 = this.mBollRadius;
                float f3 = this.mFinishRatio;
                this.mOuterPaint.setColor(ColorUtils.setAlphaComponent(color, (int) ((1.0f - (f3 / 0.3f)) * 255.0f)));
                float strokeWidth = (float) ((int) (f2 + (this.mOuterPaint.getStrokeWidth() * 2.0f * ((f3 / 0.3f) + 1.0f))));
                float f4 = this.mBollY;
                canvas.drawArc(new RectF(f - strokeWidth, f4 - strokeWidth, f + strokeWidth, f4 + strokeWidth), 0.0f, 360.0f, false, this.mOuterPaint);
            }
            this.mOuterPaint.setColor(color);
            float f5 = this.mFinishRatio;
            if (((double) f5) >= 0.3d && ((double) f5) < 0.7d) {
                float f6 = (f5 - 0.3f) / 0.4f;
                float f7 = this.mHeadHeight;
                this.mBollY = (float) ((int) ((f7 / 2.0f) + ((f7 - (f7 / 2.0f)) * f6)));
                canvas.drawCircle(((float) i) / 2.0f, this.mBollY, this.mBollRadius, this.mFrontPaint);
                if (this.mBollY >= this.mHeadHeight - (this.mBollRadius * 2.0f)) {
                    this.mShowBollTail = true;
                    drawBollTail(canvas, i, f6);
                }
                this.mShowBollTail = false;
            }
            float f8 = this.mFinishRatio;
            if (((double) f8) >= 0.7d && f8 <= 1.0f) {
                float f9 = (f8 - 0.7f) / 0.3f;
                float f10 = ((float) i) / 2.0f;
                float f11 = this.mBollRadius;
                int i2 = (int) ((f10 - f11) - ((f11 * 2.0f) * f9));
                this.mPath.reset();
                this.mPath.moveTo((float) i2, this.mHeadHeight);
                Path path = this.mPath;
                float f12 = this.mHeadHeight;
                path.quadTo(f10, f12 - (this.mBollRadius * (1.0f - f9)), (float) (i - i2), f12);
                canvas.drawPath(this.mPath, this.mFrontPaint);
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mKernel = refreshKernel;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        this.mHeight = i;
        if (z || this.mWavePulling) {
            this.mWavePulling = true;
            this.mHeadHeight = (float) i2;
            this.mWaveHeight = ((float) Math.max(i - i2, 0)) * 0.8f;
        }
        invalidate();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        this.mWavePulling = false;
        float f = (float) i;
        this.mHeadHeight = f;
        this.mBollRadius = f / 6.0f;
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        final float min = Math.min(this.mWaveHeight * 0.8f, this.mHeadHeight / 2.0f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.mWaveHeight, 0.0f, -(1.0f * min), 0.0f, -(0.4f * min), 0.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.BezierCircleHeader.AnonymousClass1 */
            float speed = 0.0f;
            float springBollY;
            float springRatio = 0.0f;
            int status = 0;

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (this.status == 0 && floatValue <= 0.0f) {
                    this.status = 1;
                    this.speed = Math.abs(floatValue - BezierCircleHeader.this.mWaveHeight);
                }
                if (this.status == 1) {
                    this.springRatio = (-floatValue) / min;
                    float f = this.springRatio;
                    BezierCircleHeader bezierCircleHeader = BezierCircleHeader.this;
                    if (f >= bezierCircleHeader.mSpringRatio) {
                        bezierCircleHeader.mSpringRatio = f;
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
                    float f2 = bezierCircleHeader2.mBollY;
                    float f3 = bezierCircleHeader2.mHeadHeight;
                    if (f2 > f3 / 2.0f) {
                        bezierCircleHeader2.mBollY = Math.max(f3 / 2.0f, f2 - this.speed);
                        float animatedFraction = valueAnimator.getAnimatedFraction();
                        BezierCircleHeader bezierCircleHeader3 = BezierCircleHeader.this;
                        float f4 = this.springBollY;
                        float f5 = (animatedFraction * ((bezierCircleHeader3.mHeadHeight / 2.0f) - f4)) + f4;
                        if (bezierCircleHeader3.mBollY > f5) {
                            bezierCircleHeader3.mBollY = f5;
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

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mShowBoll = false;
        this.mShowOuter = false;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.BezierCircleHeader.AnonymousClass2 */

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

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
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
}
