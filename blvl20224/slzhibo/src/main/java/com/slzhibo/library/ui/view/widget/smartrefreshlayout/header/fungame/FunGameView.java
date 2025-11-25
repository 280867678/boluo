package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.support.v4.graphics.ColorUtils;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$string;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

/* loaded from: classes2.dex */
public abstract class FunGameView<T extends FunGameView> extends FunGameBase {
    public static final int STATUS_GAME_FAIL = 4;
    public static final int STATUS_GAME_FINISHED = 3;
    public static final int STATUS_GAME_OVER = 2;
    public static final int STATUS_GAME_PLAY = 1;
    public static final int STATUS_GAME_PREPARE = 0;
    public static final float VIEW_HEIGHT_RATIO = 0.161f;
    public float DIVIDING_LINE_SIZE;
    public float controllerPosition;
    public int controllerSize;
    public int lModelColor;
    public int mBackColor;
    public int mHalfHeaderHeight;
    public String mMaskTextBottom;
    public String mMaskTextTopPull;
    public String mMaskTextTopRelease;
    public TextView mMaskViewBottom;
    public TextView mMaskViewTop;
    public int mModelColor;
    public Paint mPaint;
    public Paint mPaintText;
    public View mShadowView;
    public String mTextGameOver;
    public String mTextLoading;
    public String mTextLoadingFailed;
    public String mTextLoadingFinish;
    public int rModelColor;
    public int status = 0;
    public int mBoundaryColor = -10461088;

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = new int[RefreshState.values().length];

        static {
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.PullDownToRefresh.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.ReleaseToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public FunGameView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.DIVIDING_LINE_SIZE = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Common_FunGameView);
        this.mMaskTextBottom = getResources().getString(R$string.common_fgh_mask_bottom);
        this.mMaskTextTopPull = getResources().getString(R$string.common_fgh_mask_top_pull);
        this.mMaskTextTopRelease = getResources().getString(R$string.common_fgh_mask_top_release);
        if (obtainStyledAttributes.hasValue(R$styleable.Common_FunGameView_common_fghMaskTextTop)) {
            String string = obtainStyledAttributes.getString(R$styleable.Common_FunGameView_common_fghMaskTextTop);
            this.mMaskTextTopRelease = string;
            this.mMaskTextTopPull = string;
        }
        if (obtainStyledAttributes.hasValue(R$styleable.Common_FunGameView_common_fghMaskTextTopPull)) {
            this.mMaskTextTopPull = obtainStyledAttributes.getString(R$styleable.Common_FunGameView_common_fghMaskTextTopPull);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.Common_FunGameView_common_fghMaskTextTopRelease)) {
            this.mMaskTextTopRelease = obtainStyledAttributes.getString(R$styleable.Common_FunGameView_common_fghMaskTextTopRelease);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.Common_FunGameView_common_fghMaskTextBottom)) {
            this.mMaskTextBottom = obtainStyledAttributes.getString(R$styleable.Common_FunGameView_common_fghMaskTextBottom);
        }
        int applyDimension = (int) TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics());
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.Common_FunGameView_common_fghMaskTextSizeTop, applyDimension);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.Common_FunGameView_common_fghMaskTextSizeBottom, (applyDimension * 14) / 16);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.mShadowView = new RelativeLayout(context);
        this.mShadowView.setBackgroundColor(-12961222);
        this.mMaskViewTop = createMaskView(context, this.mMaskTextTopPull, dimensionPixelSize, 80);
        this.mMaskViewBottom = createMaskView(context, this.mMaskTextBottom, dimensionPixelSize2, 48);
        if (!isInEditMode()) {
            int dp2px = SmartUtil.dp2px(100.0f);
            LayoutParams layoutParams = new LayoutParams(-1, dp2px);
            addView(this.mShadowView, layoutParams);
            addView(relativeLayout, layoutParams);
            this.mHalfHeaderHeight = (int) (dp2px * 0.5f);
            LayoutParams layoutParams2 = new LayoutParams(-1, this.mHalfHeaderHeight);
            LayoutParams layoutParams3 = new LayoutParams(-1, this.mHalfHeaderHeight);
            layoutParams3.topMargin = dp2px - this.mHalfHeaderHeight;
            relativeLayout.addView(this.mMaskViewTop, layoutParams2);
            relativeLayout.addView(this.mMaskViewBottom, layoutParams3);
        }
        this.DIVIDING_LINE_SIZE = Math.max(1, SmartUtil.dp2px(0.5f));
        this.mPaint = new Paint(1);
        this.mPaint.setStrokeWidth(this.DIVIDING_LINE_SIZE);
        this.controllerPosition = this.DIVIDING_LINE_SIZE;
        this.mPaintText = new TextPaint(1);
        this.mPaintText.setColor(-4078910);
        this.mTextGameOver = context.getString(R$string.common_fgh_text_game_over);
        this.mTextLoading = context.getString(R$string.common_fgh_text_loading);
        this.mTextLoadingFinish = context.getString(R$string.common_fgh_text_loading_finish);
        this.mTextLoadingFailed = context.getString(R$string.common_fgh_text_loading_failed);
        this.mBackColor = obtainStyledAttributes.getColor(R$styleable.Common_FunGameView_common_fghBackColor, 0);
        this.lModelColor = obtainStyledAttributes.getColor(R$styleable.Common_FunGameView_common_fghLeftColor, -16777216);
        this.mModelColor = obtainStyledAttributes.getColor(R$styleable.Common_FunGameView_common_fghMiddleColor, -16777216);
        this.rModelColor = obtainStyledAttributes.getColor(R$styleable.Common_FunGameView_common_fghRightColor, -5921371);
        if (obtainStyledAttributes.hasValue(R$styleable.Common_FunGameView_common_fghTextGameOver)) {
            this.mTextGameOver = obtainStyledAttributes.getString(R$styleable.Common_FunGameView_common_fghTextGameOver);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.Common_FunGameView_common_fghTextLoading)) {
            this.mTextLoading = obtainStyledAttributes.getString(R$styleable.Common_FunGameView_common_fghTextLoading);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.Common_FunGameView_common_fghTextLoadingFinished)) {
            this.mTextLoadingFinish = obtainStyledAttributes.getString(R$styleable.Common_FunGameView_common_fghTextLoadingFinished);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.Common_FunGameView_common_fghTextLoadingFailed)) {
            this.mTextLoadingFailed = obtainStyledAttributes.getString(R$styleable.Common_FunGameView_common_fghTextLoadingFailed);
        }
        obtainStyledAttributes.recycle();
    }

    public TextView createMaskView(Context context, String str, int i2, int i3) {
        TextView textView = new TextView(context);
        textView.setTextColor(-16777216);
        textView.setGravity(i3 | 1);
        textView.setTextSize(0, i2);
        textView.setText(str);
        textView.setBackgroundColor(-1);
        return textView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int i2 = this.mHeaderHeight;
        drawBoundary(canvas, width, i2);
        drawText(canvas, width, i2);
        drawGame(canvas, width, i2);
        super.dispatchDraw(canvas);
    }

    public void drawBoundary(Canvas canvas, int i2, int i3) {
        this.mPaint.setColor(this.mBackColor);
        float f2 = i2;
        float f3 = i3;
        canvas.drawRect(0.0f, 0.0f, f2, f3, this.mPaint);
        this.mPaint.setColor(this.mBoundaryColor);
        canvas.drawLine(0.0f, 0.0f, f2, 0.0f, this.mPaint);
        float f4 = this.DIVIDING_LINE_SIZE;
        canvas.drawLine(0.0f, f3 - f4, f2, f3 - f4, this.mPaint);
    }

    public abstract void drawGame(Canvas canvas, int i2, int i3);

    public void drawText(Canvas canvas, int i2, int i3) {
        int i4 = this.status;
        if (i4 == 0 || i4 == 1) {
            this.mPaintText.setTextSize(SmartUtil.dp2px(25.0f));
            promptText(canvas, this.mTextLoading, i2, i3);
        } else if (i4 == 2) {
            this.mPaintText.setTextSize(SmartUtil.dp2px(25.0f));
            promptText(canvas, this.mTextGameOver, i2, i3);
        } else if (i4 == 3) {
            this.mPaintText.setTextSize(SmartUtil.dp2px(20.0f));
            promptText(canvas, this.mTextLoadingFinish, i2, i3);
        } else if (i4 == 4) {
            this.mPaintText.setTextSize(SmartUtil.dp2px(20.0f));
            promptText(canvas, this.mTextLoadingFailed, i2, i3);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        if (this.mManualOperation) {
            postStatus(z ? 3 : 4);
        } else {
            postStatus(0);
            TextView textView = this.mMaskViewTop;
            TextView textView2 = this.mMaskViewBottom;
            View view = this.mShadowView;
            textView.setTranslationY(textView.getTranslationY() + this.mHalfHeaderHeight);
            textView2.setTranslationY(textView2.getTranslationY() - this.mHalfHeaderHeight);
            view.setAlpha(1.0f);
            textView.setVisibility(0);
            textView2.setVisibility(0);
            view.setVisibility(0);
        }
        return super.onFinish(refreshLayout, z);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i2, int i3) {
        if (this.mHeaderHeight != i2 && !isInEditMode()) {
            TextView textView = this.mMaskViewTop;
            TextView textView2 = this.mMaskViewBottom;
            this.mHalfHeaderHeight = (int) (i2 * 0.5f);
            LayoutParams layoutParams = (LayoutParams) textView.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) textView2.getLayoutParams();
            int i4 = this.mHalfHeaderHeight;
            layoutParams2.height = i4;
            layoutParams.height = i4;
            layoutParams2.topMargin = i2 - i4;
            textView.setLayoutParams(layoutParams);
            textView2.setLayoutParams(layoutParams2);
        }
        super.onInitialized(refreshKernel, i2, i3);
        postStatus(0);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase
    public void onManualOperationMove(float f2, int i2, int i3, int i4) {
        float max = Math.max(i2, 0);
        float f3 = (this.mHeaderHeight - (this.DIVIDING_LINE_SIZE * 2.0f)) - this.controllerSize;
        if (max > f3) {
            max = f3;
        }
        this.controllerPosition = max;
        postInvalidate();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i2, int i3) {
        super.onStartAnimator(refreshLayout, i2, i3);
        final TextView textView = this.mMaskViewTop;
        final View view = this.mShadowView;
        final TextView textView2 = this.mMaskViewBottom;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(textView, "translationY", textView.getTranslationY(), -this.mHalfHeaderHeight)).with(ObjectAnimator.ofFloat(textView2, "translationY", textView2.getTranslationY(), this.mHalfHeaderHeight)).with(ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 0.0f));
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                textView.setVisibility(8);
                textView2.setVisibility(8);
                view.setVisibility(8);
                FunGameView.this.postStatus(1);
            }
        });
        animatorSet.setDuration(800L);
        animatorSet.setStartDelay(200L);
        animatorSet.start();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        super.onStateChanged(refreshLayout, refreshState, refreshState2);
        int i2 = AnonymousClass2.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()];
        if (i2 == 1) {
            this.mMaskViewTop.setText(this.mMaskTextTopPull);
        } else if (i2 == 2) {
            this.mMaskViewTop.setText(this.mMaskTextTopRelease);
        }
    }

    public void postStatus(int i2) {
        this.status = i2;
        if (i2 == 0) {
            resetConfigParams();
        }
        postInvalidate();
    }

    public void promptText(Canvas canvas, String str, int i2, int i3) {
        canvas.drawText(str, (i2 - this.mPaintText.measureText(str)) * 0.5f, (i3 * 0.5f) - ((this.mPaintText.ascent() + this.mPaintText.descent()) * 0.5f), this.mPaintText);
    }

    public abstract void resetConfigParams();

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        super.setPrimaryColors(iArr);
        if (iArr.length > 0) {
            this.mMaskViewTop.setTextColor(iArr[0]);
            this.mMaskViewBottom.setTextColor(iArr[0]);
            int i2 = iArr[0];
            this.mBackColor = i2;
            this.mBoundaryColor = i2;
            int i3 = this.mBackColor;
            if (i3 == 0 || i3 == -1) {
                this.mBoundaryColor = -10461088;
            }
            if (iArr.length > 1) {
                TextView textView = this.mMaskViewTop;
                TextView textView2 = this.mMaskViewBottom;
                this.mShadowView.setBackgroundColor(iArr[1]);
                textView.setBackgroundColor(iArr[1]);
                textView2.setBackgroundColor(iArr[1]);
                this.mModelColor = iArr[1];
                this.lModelColor = ColorUtils.setAlphaComponent(iArr[1], 225);
                this.rModelColor = ColorUtils.setAlphaComponent(iArr[1], 200);
                this.mPaintText.setColor(ColorUtils.setAlphaComponent(iArr[1], 150));
            }
        }
    }
}
