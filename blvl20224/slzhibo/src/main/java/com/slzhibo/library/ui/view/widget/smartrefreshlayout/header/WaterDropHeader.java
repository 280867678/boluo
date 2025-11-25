package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waterdrop.WaterDropView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.ProgressDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

/* loaded from: classes2.dex */
public class WaterDropHeader extends InternalAbstract implements RefreshHeader {
    public static final float MAX_PROGRESS_ANGLE = 0.8f;
    public ImageView mImageView;
    public MaterialProgressDrawable mProgress;
    public ProgressDrawable mProgressDrawable;
    public RefreshState mState;
    public WaterDropView mWaterDropView;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.WaterDropHeader$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = new int[RefreshState.values().length];

        static {
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.PullDownCanceled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.ReleaseToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.Refreshing.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.RefreshFinish.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public WaterDropHeader(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        WaterDropView waterDropView = this.mWaterDropView;
        ProgressDrawable progressDrawable = this.mProgressDrawable;
        if (this.mState == RefreshState.Refreshing) {
            canvas.save();
            canvas.translate((getWidth() / 2.0f) - (progressDrawable.getBounds().width() / 2.0f), (this.mWaterDropView.getMaxCircleRadius() + waterDropView.getPaddingTop()) - (progressDrawable.getBounds().height() / 2.0f));
            progressDrawable.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        invalidate();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mProgressDrawable.stop();
        return 0;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        ImageView imageView = this.mImageView;
        WaterDropView waterDropView = this.mWaterDropView;
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = waterDropView.getMeasuredWidth();
        int i6 = measuredWidth / 2;
        int i7 = measuredWidth2 / 2;
        int i8 = i6 - i7;
        waterDropView.layout(i8, 0, i8 + measuredWidth2, waterDropView.getMeasuredHeight() + 0);
        int measuredWidth3 = imageView.getMeasuredWidth();
        int measuredHeight = imageView.getMeasuredHeight();
        int i9 = measuredWidth3 / 2;
        int i10 = i6 - i9;
        int i11 = i7 - i9;
        int i12 = (measuredWidth2 - measuredWidth3) / 2;
        if (i11 + measuredHeight > waterDropView.getBottom() - i12) {
            i11 = (waterDropView.getBottom() - i12) - measuredHeight;
        }
        imageView.layout(i10, i11, measuredWidth3 + i10, measuredHeight + i11);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        ImageView imageView = this.mImageView;
        WaterDropView waterDropView = this.mWaterDropView;
        LayoutParams layoutParams = (LayoutParams) imageView.getLayoutParams();
        imageView.measure(MeasureSpec.makeMeasureSpec(layoutParams.width, AntiCollisionHashMap.MAXIMUM_CAPACITY), MeasureSpec.makeMeasureSpec(layoutParams.height, AntiCollisionHashMap.MAXIMUM_CAPACITY));
        waterDropView.measure(MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(i2), Integer.MIN_VALUE), i3);
        super.setMeasuredDimension(View.resolveSize(Math.max(imageView.getMeasuredWidth(), waterDropView.getMeasuredWidth()), i2), View.resolveSize(Math.max(imageView.getMeasuredHeight(), waterDropView.getMeasuredHeight()), i3));
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onMoving(boolean z, float f2, int i2, int i3, int i4) {
        RefreshState refreshState;
        if (z || !((refreshState = this.mState) == RefreshState.Refreshing || refreshState == RefreshState.RefreshReleased)) {
            WaterDropView waterDropView = this.mWaterDropView;
            waterDropView.updateCompleteState(Math.max(i2, 0), i4 + i3);
            waterDropView.postInvalidate();
        }
        if (z) {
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
            this.mProgress.setProgressRotation((((0.4f * max) - 0.25f) + (((float) (max2 - pow)) * 2.0f * 2.0f)) * 0.5f);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onReleased(@NonNull RefreshLayout refreshLayout, int i2, int i3) {
        ImageView imageView = this.mImageView;
        final WaterDropView waterDropView = this.mWaterDropView;
        this.mProgressDrawable.start();
        imageView.setVisibility(8);
        this.mWaterDropView.createAnimator().start();
        waterDropView.animate().setDuration(150L).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.WaterDropHeader.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                waterDropView.setVisibility(8);
                waterDropView.setAlpha(1.0f);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        WaterDropView waterDropView = this.mWaterDropView;
        ImageView imageView = this.mImageView;
        this.mState = refreshState2;
        switch (AnonymousClass2.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()]) {
            case 1:
                waterDropView.setVisibility(0);
                imageView.setVisibility(0);
                return;
            case 2:
                waterDropView.setVisibility(0);
                imageView.setVisibility(0);
                return;
            case 3:
            case 5:
            default:
                return;
            case 4:
                waterDropView.setVisibility(0);
                imageView.setVisibility(0);
                return;
            case 6:
                waterDropView.setVisibility(8);
                imageView.setVisibility(8);
                return;
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.mWaterDropView.setIndicatorColor(iArr[0]);
        }
    }

    public WaterDropHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        SpinnerStyle[] spinnerStyleArr = SpinnerStyle.values;
        int length = spinnerStyleArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            SpinnerStyle spinnerStyle = spinnerStyleArr[i2];
            if (spinnerStyle.scale) {
                this.mSpinnerStyle = spinnerStyle;
                break;
            }
            i2++;
        }
        this.mWaterDropView = new WaterDropView(context);
        this.mWaterDropView.updateCompleteState(0);
        addView(this.mWaterDropView, -1, -1);
        this.mProgressDrawable = new ProgressDrawable();
        ProgressDrawable progressDrawable = this.mProgressDrawable;
        progressDrawable.setCallback(this);
        progressDrawable.setBounds(0, 0, SmartUtil.dp2px(20.0f), SmartUtil.dp2px(20.0f));
        this.mImageView = new ImageView(context);
        this.mProgress = new MaterialProgressDrawable(this.mImageView);
        this.mProgress.setAlpha(255);
        this.mProgress.setColorSchemeColors(-1, -16737844, -48060, -10053376, -5609780, -30720);
        this.mImageView.setImageDrawable(this.mProgress);
        addView(this.mImageView, SmartUtil.dp2px(30.0f), SmartUtil.dp2px(30.0f));
    }
}
