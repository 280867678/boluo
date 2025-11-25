package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.support.annotation.ColorInt;
import android.support.annotation.ColorRes;
import android.support.annotation.NonNull;
import android.support.annotation.VisibleForTesting;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.material.CircleImageView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

/* loaded from: classes2.dex */
public class MaterialHeader extends InternalAbstract implements RefreshHeader {
    public static final int CIRCLE_BG_LIGHT = -328966;
    @VisibleForTesting
    public static final int CIRCLE_DIAMETER = 40;
    @VisibleForTesting
    public static final int CIRCLE_DIAMETER_LARGE = 56;
    public static final float MAX_PROGRESS_ANGLE = 0.8f;
    public static final int SIZE_DEFAULT = 1;
    public static final int SIZE_LARGE = 0;
    public Paint mBezierPaint;
    public Path mBezierPath;
    public int mCircleDiameter;
    public ImageView mCircleView;
    public boolean mFinished;
    public int mHeadHeight;
    public MaterialProgressDrawable mProgress;
    public boolean mScrollableWhenRefreshing;
    public boolean mShowBezierWave;
    public RefreshState mState;
    public int mWaveHeight;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.MaterialHeader$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = new int[RefreshState.values().length];

        static {
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.Refreshing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.ReleaseToRefresh.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public MaterialHeader(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.mShowBezierWave) {
            this.mBezierPath.reset();
            this.mBezierPath.lineTo(0.0f, this.mHeadHeight);
            this.mBezierPath.quadTo(getMeasuredWidth() / 2.0f, this.mHeadHeight + (this.mWaveHeight * 1.9f), getMeasuredWidth(), this.mHeadHeight);
            this.mBezierPath.lineTo(getMeasuredWidth(), 0.0f);
            canvas.drawPath(this.mBezierPath, this.mBezierPaint);
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        ImageView imageView = this.mCircleView;
        this.mProgress.stop();
        imageView.animate().scaleX(0.0f).scaleY(0.0f);
        this.mFinished = true;
        return 0;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i2, int i3) {
        if (!this.mShowBezierWave) {
            refreshKernel.requestDefaultTranslationContentFor(this, false);
        }
        if (isInEditMode()) {
            int i4 = i2 / 2;
            this.mHeadHeight = i4;
            this.mWaveHeight = i4;
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        if (getChildCount() != 0) {
            ImageView imageView = this.mCircleView;
            int measuredWidth = getMeasuredWidth();
            int measuredWidth2 = imageView.getMeasuredWidth();
            int measuredHeight = imageView.getMeasuredHeight();
            if (!isInEditMode() || (i6 = this.mHeadHeight) <= 0) {
                int i7 = measuredWidth / 2;
                int i8 = measuredWidth2 / 2;
                imageView.layout(i7 - i8, -measuredHeight, i7 + i8, 0);
                return;
            }
            int i9 = i6 - (measuredHeight / 2);
            int i10 = measuredWidth / 2;
            int i11 = measuredWidth2 / 2;
            imageView.layout(i10 - i11, i9, i10 + i11, measuredHeight + i9);
            this.mProgress.showArrow(true);
            this.mProgress.setStartEndTrim(0.0f, 0.8f);
            this.mProgress.setArrowScale(1.0f);
            imageView.setAlpha(1.0f);
            imageView.setVisibility(0);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.setMeasuredDimension(MeasureSpec.getSize(i2), MeasureSpec.getSize(i3));
        this.mCircleView.measure(MeasureSpec.makeMeasureSpec(this.mCircleDiameter, AntiCollisionHashMap.MAXIMUM_CAPACITY), MeasureSpec.makeMeasureSpec(this.mCircleDiameter, AntiCollisionHashMap.MAXIMUM_CAPACITY));
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onMoving(boolean z, float f2, int i2, int i3, int i4) {
        if (this.mState != RefreshState.Refreshing) {
            if (this.mShowBezierWave) {
                this.mHeadHeight = Math.min(i2, i3);
                this.mWaveHeight = Math.max(0, i2 - i3);
                postInvalidate();
            }
            if (z || (!this.mProgress.isRunning() && !this.mFinished)) {
                if (this.mState != RefreshState.Refreshing) {
                    float f3 = i3;
                    double min = Math.min(1.0f, Math.abs((i2 * 1.0f) / f3));
                    Double.isNaN(min);
                    float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                    double max2 = Math.max(0.0f, Math.min(Math.abs(i2) - i3, f3 * 2.0f) / f3) / 4.0f;
                    double pow = Math.pow(max2, 2.0d);
                    Double.isNaN(max2);
                    this.mProgress.showArrow(true);
                    this.mProgress.setStartEndTrim(0.0f, Math.min(0.8f, max * 0.8f));
                    this.mProgress.setArrowScale(Math.min(1.0f, max));
                    this.mProgress.setProgressRotation((((max * 0.4f) - 0.25f) + (((float) (max2 - pow)) * 2.0f * 2.0f)) * 0.5f);
                }
                ImageView imageView = this.mCircleView;
                float f4 = i2;
                imageView.setTranslationY(Math.min(f4, (f4 / 2.0f) + (this.mCircleDiameter / 2.0f)));
                imageView.setAlpha(Math.min(1.0f, (f4 * 4.0f) / this.mCircleDiameter));
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onReleased(@NonNull RefreshLayout refreshLayout, int i2, int i3) {
        this.mProgress.start();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.mCircleView;
        this.mState = refreshState2;
        int i2 = AnonymousClass1.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3 && i2 == 4) {
            this.mFinished = false;
            imageView.setVisibility(0);
            imageView.setTranslationY(0.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        }
    }

    public MaterialHeader setColorSchemeColors(@ColorInt int... iArr) {
        this.mProgress.setColorSchemeColors(iArr);
        return this;
    }

    public MaterialHeader setColorSchemeResources(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = ContextCompat.getColor(context, iArr[i2]);
        }
        return setColorSchemeColors(iArr2);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.mBezierPaint.setColor(iArr[0]);
        }
    }

    public MaterialHeader setProgressBackgroundColorSchemeColor(@ColorInt int i2) {
        this.mCircleView.setBackgroundColor(i2);
        return this;
    }

    public MaterialHeader setProgressBackgroundColorSchemeResource(@ColorRes int i2) {
        return setProgressBackgroundColorSchemeColor(ContextCompat.getColor(getContext(), i2));
    }

    public MaterialHeader setScrollableWhenRefreshing(boolean z) {
        this.mScrollableWhenRefreshing = z;
        return this;
    }

    public MaterialHeader setShowBezierWave(boolean z) {
        this.mShowBezierWave = z;
        return this;
    }

    public MaterialHeader setSize(int i2) {
        if (i2 != 0 && i2 != 1) {
            return this;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (i2 == 0) {
            this.mCircleDiameter = (int) (displayMetrics.density * 56.0f);
        } else {
            this.mCircleDiameter = (int) (displayMetrics.density * 40.0f);
        }
        this.mCircleView.setImageDrawable(null);
        this.mProgress.updateSizes(i2);
        this.mCircleView.setImageDrawable(this.mProgress);
        return this;
    }

    public MaterialHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mShowBezierWave = false;
        this.mScrollableWhenRefreshing = true;
        this.mSpinnerStyle = SpinnerStyle.MatchLayout;
        setMinimumHeight(SmartUtil.dp2px(100.0f));
        this.mProgress = new MaterialProgressDrawable(this);
        this.mProgress.setColorSchemeColors(-16737844, -48060, -10053376, -5609780, -30720);
        this.mCircleView = new CircleImageView(context, -328966);
        this.mCircleView.setImageDrawable(this.mProgress);
        this.mCircleView.setAlpha(0.0f);
        addView(this.mCircleView);
        this.mCircleDiameter = (int) (getResources().getDisplayMetrics().density * 40.0f);
        this.mBezierPath = new Path();
        this.mBezierPaint = new Paint();
        this.mBezierPaint.setAntiAlias(true);
        this.mBezierPaint.setStyle(Paint.Style.FILL);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Common_MaterialHeader);
        this.mShowBezierWave = obtainStyledAttributes.getBoolean(R$styleable.Common_MaterialHeader_common_mhShowBezierWave, this.mShowBezierWave);
        this.mScrollableWhenRefreshing = obtainStyledAttributes.getBoolean(R$styleable.Common_MaterialHeader_common_mhScrollableWhenRefreshing, this.mScrollableWhenRefreshing);
        this.mBezierPaint.setColor(obtainStyledAttributes.getColor(R$styleable.Common_MaterialHeader_common_mhPrimaryColor, -15614977));
        if (obtainStyledAttributes.hasValue(R$styleable.Common_MaterialHeader_common_mhShadowRadius)) {
            int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.Common_MaterialHeader_common_mhShadowRadius, 0);
            this.mBezierPaint.setShadowLayer(dimensionPixelOffset, 0.0f, 0.0f, obtainStyledAttributes.getColor(R$styleable.Common_MaterialHeader_common_mhShadowColor, -16777216));
            setLayerType(1, null);
        }
        obtainStyledAttributes.recycle();
    }
}
