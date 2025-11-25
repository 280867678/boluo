package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.v4.view.InputDeviceCompat;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.pathview.PathsDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* loaded from: classes2.dex */
public class TaurusHeader extends InternalAbstract implements RefreshHeader {
    public static final int ANIMATION_DURATION = 1000;
    public static final float CENTER_CLOUDS_FINAL_SCALE = 1.0f;
    public static final float CENTER_CLOUDS_INITIAL_SCALE = 0.8f;
    public static final int LOADING_ANIMATION_COEFFICIENT = 80;
    public static final int MAX_WIND_LINE_WIDTH = 300;
    public static final int MAX_WIND_X_OFFSET = 2000;
    public static final int MIN_WIND_LINE_WIDTH = 50;
    public static final int MIN_WIND_X_OFFSET = 1000;
    public static final int RANDOM_Y_COEFFICIENT = 5;
    public static final float SCALE_START_PERCENT = 0.5f;
    public static final float SIDE_CLOUDS_FINAL_SCALE = 1.0f;
    public static final float SIDE_CLOUDS_INITIAL_SCALE = 0.6f;
    public static final int SLOW_DOWN_ANIMATION_COEFFICIENT = 6;
    public static final int WIND_SET_AMOUNT = 10;
    public static final int X_SIDE_CLOUDS_SLOW_DOWN_COF = 2;
    public static final int Y_SIDE_CLOUDS_SLOW_DOWN_COF = 4;
    public boolean isRefreshing;
    public Drawable mAirplane;
    public Animation mAnimation;
    public int mBackgroundColor;
    public Drawable mCloudCenter;
    public float mFinishTransformation;
    public int mHeaderHeight;
    public int mHeight;
    public boolean mInverseDirection;
    public RefreshKernel mKernel;
    public float mLastAnimationTime;
    public float mLoadingAnimationTime;
    public Matrix mMatrix;
    public boolean mNewWindSet;
    public float mPercent;
    public Random mRandom;
    public float mWindLineWidth;
    public Paint mWindPaint;
    public Map<Float, Float> mWinds;
    public static String[] airplanePaths = {"m23.01,81.48c-0.21,-0.3 -0.38,-0.83 -0.38,-1.19 0,-0.55 0.24,-0.78 1.5,-1.48 1.78,-0.97 2.62,-1.94 2.24,-2.57 -0.57,-0.93 -1.97,-1.24 -11.64,-2.59 -5.35,-0.74 -10.21,-1.44 -10.82,-1.54l-1.09,-0.18 1.19,-0.91c0.99,-0.76 1.38,-0.91 2.35,-0.91 0.64,0 6.39,0.33 12.79,0.74 6.39,0.41 12.09,0.71 12.65,0.67l1.03,-0.07 -1.24,-2.19C30.18,66.77 15.91,42 15.13,40.68l-0.51,-0.87 4.19,-1.26c2.3,-0.69 4.27,-1.26 4.37,-1.26 0.1,0 5.95,3.85 13,8.55 14.69,9.81 17.1,11.31 19.7,12.31 4.63,1.78 6.45,1.69 12.94,-0.64 13.18,-4.73 25.22,-9.13 25.75,-9.4 0.69,-0.36 3.6,1.33 -24.38,-14.22L50.73,23.07 46.74,16.42 42.75,9.77 43.63,8.89c0.83,-0.83 0.91,-0.86 1.46,-0.52 0.32,0.2 3.72,3.09 7.55,6.44 3.83,3.34 7.21,6.16 7.5,6.27 0.29,0.11 13.6,2.82 29.58,6.03 15.98,3.21 31.86,6.4 35.3,7.1l6.26,1.26 3.22,-1.13c41.63,-14.63 67.88,-23.23 85.38,-28 14.83,-4.04 23.75,-4.75 32.07,-2.57 7.04,1.84 9.87,4.88 7.71,8.27 -1.6,2.5 -4.6,4.63 -10.61,7.54 -5.94,2.88 -10.22,4.46 -25.4,9.41 -8.15,2.66 -16.66,5.72 -39.01,14.02 -66.79,24.82 -88.49,31.25 -121.66,36.07 -14.56,2.11 -24.17,2.95 -34.08,2.95 -5.43,0 -5.52,-0.01 -5.89,-0.54z"};
    public static int[] airplaneColors = {-1};
    public static String[] cloudPaths = {"M551.81,1.01A65.42,65.42 0,0 0,504.38 21.5A50.65,50.65 0,0 0,492.4 20A50.65,50.65 0,0 0,441.75 70.65A50.65,50.65 0,0 0,492.4 121.3A50.65,50.65 0,0 0,511.22 117.64A65.42,65.42 0,0 0,517.45 122L586.25,122A65.42,65.42 0,0 0,599.79 110.78A59.79,59.79 0,0 0,607.81 122L696.34,122A59.79,59.79 0,0 0,711.87 81.9A59.79,59.79 0,0 0,652.07 22.11A59.79,59.79 0,0 0,610.93 38.57A65.42,65.42 0,0 0,551.81 1.01zM246.2,1.71A54.87,54.87 0,0 0,195.14 36.64A46.78,46.78 0,0 0,167.77 27.74A46.78,46.78 0,0 0,120.99 74.52A46.78,46.78 0,0 0,167.77 121.3A46.78,46.78 0,0 0,208.92 96.74A54.87,54.87 0,0 0,246.2 111.45A54.87,54.87 0,0 0,268.71 106.54A39.04,39.04 0,0 0,281.09 122L327.6,122A39.04,39.04 0,0 0,343.38 90.7A39.04,39.04 0,0 0,304.34 51.66A39.04,39.04 0,0 0,300.82 51.85A54.87,54.87 0,0 0,246.2 1.71z", "m506.71,31.37a53.11,53.11 0,0 0,-53.11 53.11,53.11 53.11,0 0,0 15.55,37.5h75.12a53.11,53.11 0,0 0,1.88 -2.01,28.49 28.49,0 0,0 0.81,2.01h212.96a96.72,96.72 0,0 0,-87.09 -54.85,96.72 96.72,0 0,0 -73.14,33.52 28.49,28.49 0,0 0,-26.74 -18.74,28.49 28.49,0 0,0 -13.16,3.23 53.11,53.11 0,0 0,0.03 -0.66,53.11 53.11,0 0,0 -53.11,-53.11zM206.23,31.81a53.81,53.81 0,0 0,-49.99 34.03,74.91 74.91,0 0,0 -47.45,-17 74.91,74.91 0,0 0,-73.54 60.82,31.3 31.3,0 0,0 -10.17,-1.73 31.3,31.3 0,0 0,-26.09 14.05L300.86,121.98a37.63,37.63 0,0 0,0.2 -3.85,37.63 37.63,0 0,0 -37.63,-37.63 37.63,37.63 0,0 0,-3.65 0.21,53.81 53.81,0 0,0 -53.54,-48.9z", "m424.05,36.88a53.46,53.46 0,0 0,-40.89 19.02,53.46 53.46,0 0,0 -1.34,1.76 62.6,62.6 0,0 0,-5.39 -0.27,62.6 62.6,0 0,0 -61.36,50.17 62.6,62.6 0,0 0,-0.53 3.51,15.83 15.83,0 0,0 -10.33,-3.84 15.83,15.83 0,0 0,-8.06 2.23,21.1 21.1,0 0,0 -18.31,-10.67 21.1,21.1 0,0 0,-19.47 12.97,21.81 21.81,0 0,0 -6.56,-1.01 21.81,21.81 0,0 0,-19.09 11.32L522.84,122.07a43.61,43.61 0,0 0,-43.11 -37.35,43.61 43.61,0 0,0 -2.57,0.09 53.46,53.46 0,0 0,-53.11 -47.93zM129.08,38.4a50.29,50.29 0,0 0,-50.29 50.29,50.29 50.29,0 0,0 2.37,15.06 15.48,15.83 0,0 0,-5.87 1.68,15.48 15.83,0 0,0 -0.98,0.58 16.53,16.18 0,0 0,-0.19 -0.21,16.53 16.18,0 0,0 -11.86,-4.91 16.53,16.18 0,0 0,-16.38 14.13,20.05 16.18,0 0,0 -14.97,7.04L223.95,122.07a42.56,42.56 0,0 0,1.14 -9.56,42.56 42.56,0 0,0 -42.56,-42.56 42.56,42.56 0,0 0,-6.58 0.54,50.29 50.29,0 0,0 -0,-0.01 50.29,50.29 0,0 0,-46.88 -32.07zM631.67,82.61a64.01,64.01 0,0 0,-44.9 18.42,26.73 26.73,0 0,0 -10.67,-2.24 26.73,26.73 0,0 0,-22.72 12.71,16.88 16.88,0 0,0 -0.25,-0.12 16.88,16.88 0,0 0,-6.57 -1.33,16.88 16.88,0 0,0 -16.15,12.03h160.36a64.01,64.01 0,0 0,-59.1 -39.46z"};
    public static int[] cloudColors = {-1429742351, -571935747, -131587};
    public static final Interpolator ACCELERATE_DECELERATE_INTERPOLATOR = new AccelerateDecelerateInterpolator();

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.TaurusHeader$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart = new int[AnimationPart.values().length];

        static {
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart[AnimationPart.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart[AnimationPart.SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart[AnimationPart.THIRD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart[AnimationPart.FOURTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public enum AnimationPart {
        FIRST,
        SECOND,
        THIRD,
        FOURTH
    }

    public TaurusHeader(Context context) {
        this(context, null);
    }

    public boolean checkCurrentAnimationPart(AnimationPart animationPart) {
        int i2 = AnonymousClass3.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart[animationPart.ordinal()];
        return i2 != 1 ? (i2 == 2 || i2 == 3) ? this.mLoadingAnimationTime < ((float) getAnimationTimePart(animationPart)) : i2 == 4 && this.mLoadingAnimationTime > ((float) getAnimationTimePart(AnimationPart.THIRD)) : this.mLoadingAnimationTime < ((float) getAnimationTimePart(AnimationPart.FOURTH));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int i2 = this.mHeight;
        RefreshKernel refreshKernel = this.mKernel;
        boolean z = refreshKernel != null && equals(refreshKernel.getRefreshLayout().getRefreshFooter());
        if (z) {
            canvas.save();
            canvas.translate(0.0f, getHeight() - this.mHeight);
        }
        drawWinds(canvas, width);
        drawAirplane(canvas, width, i2);
        drawSideClouds(canvas, width, i2);
        drawCenterClouds(canvas, width, i2);
        if (z) {
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    public void drawAirplane(Canvas canvas, int i2, int i3) {
        float f2;
        float animationPartValue;
        float animationPartValue2;
        Matrix matrix = this.mMatrix;
        matrix.reset();
        float f3 = this.mPercent;
        if (isInEditMode()) {
            this.mHeaderHeight = i3;
            f3 = 1.0f;
        }
        if (f3 > 1.0f) {
            f2 = ((float) (1.0d - Math.pow(100.0d, (-(f3 - 1.0f)) / 2.0f))) * 20.0f;
            f3 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        float width = ((i2 * f3) / 2.0f) - (this.mAirplane.getBounds().width() / 2.0f);
        float height = (this.mHeaderHeight * (1.0f - (f3 / 2.0f))) - (this.mAirplane.getBounds().height() / 2.0f);
        float f4 = this.mFinishTransformation;
        if (f4 > 0.0f) {
            height += (0.0f - height) * f4;
            width += ((i2 + this.mAirplane.getBounds().width()) - width) * this.mFinishTransformation;
        }
        if (this.isRefreshing) {
            if (checkCurrentAnimationPart(AnimationPart.FIRST)) {
                animationPartValue2 = getAnimationPartValue(AnimationPart.FIRST);
            } else if (checkCurrentAnimationPart(AnimationPart.SECOND)) {
                animationPartValue2 = getAnimationPartValue(AnimationPart.SECOND);
            } else {
                if (checkCurrentAnimationPart(AnimationPart.THIRD)) {
                    animationPartValue = getAnimationPartValue(AnimationPart.THIRD);
                } else if (checkCurrentAnimationPart(AnimationPart.FOURTH)) {
                    animationPartValue = getAnimationPartValue(AnimationPart.FOURTH);
                }
                height += animationPartValue;
            }
            height -= animationPartValue2;
        }
        if (f2 > 0.0f) {
            matrix.postRotate(f2, this.mAirplane.getBounds().width() / 2.0f, this.mAirplane.getBounds().height() / 2.0f);
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.translate(width, height);
        canvas.concat(matrix);
        this.mAirplane.draw(canvas);
        canvas.restoreToCount(saveCount);
    }

    public void drawCenterClouds(Canvas canvas, int i2, int i3) {
        float f2;
        boolean z;
        float f3;
        float animationPartValue;
        float animationPartValue2;
        Matrix matrix = this.mMatrix;
        matrix.reset();
        float min = Math.min(1.0f, Math.abs(this.mPercent));
        if (isInEditMode()) {
            this.mHeaderHeight = i3;
            min = 1.0f;
        }
        float f4 = this.mPercent;
        boolean z2 = true;
        if (f4 > 1.0f) {
            f2 = Math.abs(1.0f - f4);
            z = true;
        } else {
            z = false;
            f2 = 0.0f;
        }
        float f5 = min - 0.5f;
        float f6 = 0.8f;
        if (f5 > 0.0f) {
            f6 = 0.8f + ((f5 / 0.5f) * 0.19999999f);
        }
        int i4 = this.mHeaderHeight;
        float f7 = i4 * min;
        float height = i4 - (this.mCloudCenter.getBounds().height() / 2);
        if (f7 > height) {
            f3 = f7 - height;
        } else {
            f3 = 0.0f;
            z2 = false;
        }
        float width = (i2 / 2.0f) - (this.mCloudCenter.getBounds().width() / 2.0f);
        float height2 = f7 - (z2 ? (this.mCloudCenter.getBounds().height() / 2.0f) + f3 : this.mCloudCenter.getBounds().height() / 2.0f);
        float f8 = z ? (f2 / 4.0f) + f6 : f6;
        float f9 = z ? (f2 / 2.0f) + f6 : f6;
        if (this.isRefreshing && !z) {
            if (checkCurrentAnimationPart(AnimationPart.FIRST)) {
                animationPartValue2 = getAnimationPartValue(AnimationPart.FIRST);
            } else if (checkCurrentAnimationPart(AnimationPart.SECOND)) {
                animationPartValue2 = getAnimationPartValue(AnimationPart.SECOND);
            } else {
                if (checkCurrentAnimationPart(AnimationPart.THIRD)) {
                    animationPartValue = getAnimationPartValue(AnimationPart.THIRD);
                } else {
                    if (checkCurrentAnimationPart(AnimationPart.FOURTH)) {
                        animationPartValue = getAnimationPartValue(AnimationPart.FOURTH);
                    }
                    f9 = f8;
                }
                f8 = f6 + ((animationPartValue / 80.0f) / 6.0f);
                f9 = f8;
            }
            f8 = f6 - ((animationPartValue2 / 80.0f) / 8.0f);
            f9 = f8;
        }
        matrix.postScale(f8, f9, this.mCloudCenter.getBounds().width() / 2.0f, 0.0f);
        float f10 = i3 + 2;
        if ((this.mCloudCenter.getBounds().height() * f9) + height2 < f10) {
            height2 = f10 - (f9 * this.mCloudCenter.getBounds().height());
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.translate(width, height2);
        canvas.concat(matrix);
        this.mCloudCenter.draw(canvas);
        canvas.restoreToCount(saveCount);
    }

    public void drawSideClouds(Canvas canvas, int i2, int i3) {
        float animationPartValue;
        float animationPartValue2;
        Matrix matrix = this.mMatrix;
        matrix.reset();
        Drawable drawable = this.mCloudCenter;
        float min = Math.min(1.0f, Math.abs(this.mPercent));
        if (isInEditMode()) {
            this.mHeaderHeight = i3;
            min = 1.0f;
        }
        float f2 = min - 0.5f;
        float f3 = 0.6f;
        if (f2 > 0.0f) {
            f3 = 0.6f + ((f2 / 0.5f) * 0.39999998f);
        }
        float f4 = this.mHeaderHeight * (1.0f - min);
        float width = 0.0f - (drawable.getBounds().width() / 2.0f);
        float width2 = i2 - (drawable.getBounds().width() / 2.0f);
        if (this.isRefreshing) {
            if (checkCurrentAnimationPart(AnimationPart.FIRST)) {
                width -= (getAnimationPartValue(AnimationPart.FIRST) * 2.0f) / 4.0f;
                animationPartValue2 = getAnimationPartValue(AnimationPart.FIRST);
            } else if (checkCurrentAnimationPart(AnimationPart.SECOND)) {
                width -= (getAnimationPartValue(AnimationPart.SECOND) * 2.0f) / 4.0f;
                animationPartValue2 = getAnimationPartValue(AnimationPart.SECOND);
            } else if (checkCurrentAnimationPart(AnimationPart.THIRD)) {
                width -= getAnimationPartValue(AnimationPart.THIRD) / 4.0f;
                animationPartValue2 = getAnimationPartValue(AnimationPart.THIRD) * 2.0f;
            } else if (checkCurrentAnimationPart(AnimationPart.FOURTH)) {
                width -= getAnimationPartValue(AnimationPart.FOURTH) / 2.0f;
                animationPartValue = (getAnimationPartValue(AnimationPart.FOURTH) * 2.0f) / 4.0f;
                width2 += animationPartValue;
            }
            animationPartValue = animationPartValue2 / 2.0f;
            width2 += animationPartValue;
        }
        float f5 = i3 + 2;
        float height = (((float) drawable.getBounds().height()) * f3) + f4 < f5 ? f5 - (drawable.getBounds().height() * f3) : f4;
        if ((drawable.getBounds().height() * f3) + f4 < f5) {
            f4 = f5 - (drawable.getBounds().height() * f3);
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.translate(width, height);
        matrix.postScale(f3, f3, (drawable.getBounds().width() * 3) / 4.0f, drawable.getBounds().height());
        canvas.concat(matrix);
        drawable.setAlpha(100);
        drawable.draw(canvas);
        drawable.setAlpha(255);
        canvas.restoreToCount(saveCount);
        canvas.save();
        canvas.translate(width2, f4);
        matrix.postScale(f3, f3, 0.0f, drawable.getBounds().height());
        canvas.concat(matrix);
        drawable.setAlpha(100);
        drawable.draw(canvas);
        drawable.setAlpha(255);
        canvas.restoreToCount(saveCount);
    }

    public void drawWind(Canvas canvas, float f2, float f3, int i2) {
        float f4 = i2;
        float f5 = (f4 + f3) / 13.333333f;
        float f6 = this.mLoadingAnimationTime;
        if (this.mLastAnimationTime - f6 > 0.0f) {
            this.mInverseDirection = true;
            f6 = 13.333333f - f6;
        } else {
            this.mNewWindSet = true;
            this.mInverseDirection = false;
        }
        float f7 = (f4 - (f6 * f5)) + f3;
        float f8 = this.mWindLineWidth;
        float f9 = f7 - f8;
        canvas.drawLine(f9, f2, f9 + f8, f2, this.mWindPaint);
    }

    public void drawWinds(Canvas canvas, int i2) {
        float f2;
        if (this.isRefreshing) {
            while (this.mWinds.size() < 10) {
                double d2 = this.mHeaderHeight;
                Double.isNaN(d2);
                float random = (float) (d2 / (Math.random() * 5.0d));
                float random2 = random(1000, 2000);
                if (this.mWinds.size() > 1) {
                    while (true) {
                        f2 = 0.0f;
                        while (f2 == 0.0f) {
                            double d3 = this.mHeaderHeight;
                            Double.isNaN(d3);
                            float random3 = (float) (d3 / (Math.random() * 5.0d));
                            for (Map.Entry<Float, Float> entry : this.mWinds.entrySet()) {
                                if (Math.abs(entry.getKey().floatValue() - random3) > this.mHeaderHeight / 5) {
                                    f2 = random3;
                                }
                            }
                        }
                    }
                    random = f2;
                }
                this.mWinds.put(Float.valueOf(random), Float.valueOf(random2));
                drawWind(canvas, random, random2, i2);
            }
            if (this.mWinds.size() >= 10) {
                for (Map.Entry<Float, Float> entry2 : this.mWinds.entrySet()) {
                    drawWind(canvas, entry2.getKey().floatValue(), entry2.getValue().floatValue(), i2);
                }
            }
            if (this.mInverseDirection && this.mNewWindSet) {
                this.mWinds.clear();
                this.mNewWindSet = false;
                this.mWindLineWidth = random(50, 300);
            }
            this.mLastAnimationTime = this.mLoadingAnimationTime;
        }
    }

    public float getAnimationPartValue(AnimationPart animationPart) {
        float animationTimePart;
        float f2;
        int animationTimePart2;
        float f3;
        int i2 = AnonymousClass3.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart[animationPart.ordinal()];
        if (i2 == 1) {
            return this.mLoadingAnimationTime;
        }
        if (i2 == 2) {
            animationTimePart = getAnimationTimePart(AnimationPart.FOURTH);
            f2 = this.mLoadingAnimationTime;
            animationTimePart2 = getAnimationTimePart(AnimationPart.FOURTH);
        } else if (i2 == 3) {
            animationTimePart = this.mLoadingAnimationTime;
            f3 = getAnimationTimePart(AnimationPart.SECOND);
            return animationTimePart - f3;
        } else if (i2 != 4) {
            return 0.0f;
        } else {
            animationTimePart = getAnimationTimePart(AnimationPart.THIRD);
            f2 = this.mLoadingAnimationTime;
            animationTimePart2 = getAnimationTimePart(AnimationPart.FOURTH);
        }
        f3 = f2 - animationTimePart2;
        return animationTimePart - f3;
    }

    public int getAnimationTimePart(AnimationPart animationPart) {
        int i2 = AnonymousClass3.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$header$TaurusHeader$AnimationPart[animationPart.ordinal()];
        if (i2 == 2) {
            return 40;
        }
        if (i2 != 3) {
            return i2 != 4 ? 0 : 20;
        }
        return getAnimationTimePart(AnimationPart.FOURTH) * 3;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        clearAnimation();
        if (z) {
            startAnimation(new Animation() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.TaurusHeader.2
                {
                    super.setDuration(100L);
                    super.setInterpolator(new AccelerateInterpolator());
                }

                @Override // android.view.animation.Animation
                public void applyTransformation(float f2, Transformation transformation) {
                    if (f2 == 1.0f) {
                        TaurusHeader.this.isRefreshing = false;
                    }
                    TaurusHeader.this.mFinishTransformation = f2;
                    this.invalidate();
                }
            });
            return 200;
        }
        this.isRefreshing = false;
        return 0;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i2, int i3) {
        this.mKernel = refreshKernel;
        refreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onMoving(boolean z, float f2, int i2, int i3, int i4) {
        this.mHeight = i2;
        this.mPercent = f2;
        this.mHeaderHeight = i3;
        if (z) {
            this.mFinishTransformation = 0.0f;
        }
        invalidate();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i2, int i3) {
        this.isRefreshing = true;
        this.mFinishTransformation = 0.0f;
        startAnimation(this.mAnimation);
    }

    public float random(int i2, int i3) {
        return this.mRandom.nextInt((i3 - i2) + 1) + i2;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        this.mBackgroundColor = iArr[0];
        RefreshKernel refreshKernel = this.mKernel;
        if (refreshKernel != null) {
            refreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
        }
    }

    public TaurusHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.isRefreshing = false;
        setMinimumHeight(SmartUtil.dp2px(100.0f));
        this.mMatrix = new Matrix();
        this.mWinds = new HashMap();
        this.mRandom = new Random();
        this.mWindPaint = new Paint();
        this.mWindPaint.setColor(-1);
        this.mWindPaint.setStrokeWidth(SmartUtil.dp2px(3.0f));
        this.mWindPaint.setAlpha(50);
        this.mSpinnerStyle = SpinnerStyle.FixedBehind;
        this.mAnimation = new Animation() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.TaurusHeader.1
            @Override // android.view.animation.Animation
            public void applyTransformation(float f2, @NonNull Transformation transformation) {
                TaurusHeader.this.mLoadingAnimationTime = (f2 / 6.0f) * 80.0f;
                this.invalidate();
            }
        };
        this.mAnimation.setRepeatCount(-1);
        this.mAnimation.setRepeatMode(2);
        this.mAnimation.setInterpolator(ACCELERATE_DECELERATE_INTERPOLATOR);
        this.mAnimation.setDuration(1000L);
        PathsDrawable pathsDrawable = new PathsDrawable();
        if (!pathsDrawable.parserPaths(airplanePaths)) {
            pathsDrawable.declareOriginal(3, 3, InputDeviceCompat.SOURCE_KEYBOARD, 79);
        }
        pathsDrawable.parserColors(airplaneColors);
        PathsDrawable pathsDrawable2 = new PathsDrawable();
        if (!pathsDrawable2.parserPaths(cloudPaths)) {
            pathsDrawable2.declareOriginal(-1, 1, 761, 121);
        }
        pathsDrawable2.parserColors(cloudColors);
        this.mAirplane = pathsDrawable;
        this.mCloudCenter = pathsDrawable2;
        this.mAirplane.setBounds(0, 0, SmartUtil.dp2px(65.0f), SmartUtil.dp2px(20.0f));
        this.mCloudCenter.setBounds(0, 0, SmartUtil.dp2px(260.0f), SmartUtil.dp2px(45.0f));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Common_TaurusHeader);
        int color = obtainStyledAttributes.getColor(R$styleable.Common_TaurusHeader_common_thPrimaryColor, 0);
        if (color != 0) {
            this.mBackgroundColor = color;
        } else {
            this.mBackgroundColor = -15614977;
        }
        obtainStyledAttributes.recycle();
    }
}
