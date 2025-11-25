package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
//import android.support.annotation.ColorInt;
//import android.support.annotation.NonNull;
//import android.support.v4.graphics.ColorUtils;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import com.tencent.smtt.sdk.TbsListener;

public abstract class FunGameView<T extends FunGameView> extends FunGameBase {
    protected static final int STATUS_GAME_FAIL = 4;
    protected static final int STATUS_GAME_FINISHED = 3;
    protected static final int STATUS_GAME_OVER = 2;
    protected static final int STATUS_GAME_PLAY = 1;
    protected static final int STATUS_GAME_PREPARE = 0;
    protected static final float VIEW_HEIGHT_RATIO = 0.161f;
    protected float DIVIDING_LINE_SIZE = 1.0f;
    protected float controllerPosition;
    protected int controllerSize;
    protected int lModelColor;
    protected int mBackColor;
    protected int mBoundaryColor = -10461088;
    protected int mHalfHeaderHeight;
    public String mMaskTextBottom;
    public String mMaskTextTopPull;
    public String mMaskTextTopRelease;
    protected TextView mMaskViewBottom;
    protected TextView mMaskViewTop;
    protected int mModelColor;
    protected Paint mPaint;
    protected Paint mPaintText;
    protected View mShadowView;
    public String mTextGameOver;
    public String mTextLoading;
    public String mTextLoadingFailed;
    public String mTextLoadingFinish;
    protected int rModelColor;
    protected int status = 0;

    /* access modifiers changed from: protected */
    public abstract void drawGame(Canvas canvas, int i, int i2);

    /* access modifiers changed from: protected */
    public abstract void resetConfigParams();

    public FunGameView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Common_FunGameView);
        this.mMaskTextBottom = getResources().getString(R.string.common_fgh_mask_bottom);
        this.mMaskTextTopPull = getResources().getString(R.string.common_fgh_mask_top_pull);
        this.mMaskTextTopRelease = getResources().getString(R.string.common_fgh_mask_top_release);
        if (obtainStyledAttributes.hasValue(R.styleable.Common_FunGameView_common_fghMaskTextTop)) {
            String string = obtainStyledAttributes.getString(R.styleable.Common_FunGameView_common_fghMaskTextTop);
            this.mMaskTextTopRelease = string;
            this.mMaskTextTopPull = string;
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_FunGameView_common_fghMaskTextTopPull)) {
            this.mMaskTextTopPull = obtainStyledAttributes.getString(R.styleable.Common_FunGameView_common_fghMaskTextTopPull);
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_FunGameView_common_fghMaskTextTopRelease)) {
            this.mMaskTextTopRelease = obtainStyledAttributes.getString(R.styleable.Common_FunGameView_common_fghMaskTextTopRelease);
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_FunGameView_common_fghMaskTextBottom)) {
            this.mMaskTextBottom = obtainStyledAttributes.getString(R.styleable.Common_FunGameView_common_fghMaskTextBottom);
        }
        int applyDimension = (int) TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics());
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.Common_FunGameView_common_fghMaskTextSizeTop, applyDimension);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.Common_FunGameView_common_fghMaskTextSizeBottom, (applyDimension * 14) / 16);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.mShadowView = new RelativeLayout(context);
        this.mShadowView.setBackgroundColor(-12961222);
        this.mMaskViewTop = createMaskView(context, this.mMaskTextTopPull, dimensionPixelSize, 80);
        this.mMaskViewBottom = createMaskView(context, this.mMaskTextBottom, dimensionPixelSize2, 48);
        if (!isInEditMode()) {
            int dp2px = SmartUtil.dp2px(100.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, dp2px);
            addView(this.mShadowView, layoutParams);
            addView(relativeLayout, layoutParams);
            this.mHalfHeaderHeight = (int) (((float) dp2px) * 0.5f);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, this.mHalfHeaderHeight);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, this.mHalfHeaderHeight);
            layoutParams3.topMargin = dp2px - this.mHalfHeaderHeight;
            relativeLayout.addView(this.mMaskViewTop, layoutParams2);
            relativeLayout.addView(this.mMaskViewBottom, layoutParams3);
        }
        this.DIVIDING_LINE_SIZE = (float) Math.max(1, SmartUtil.dp2px(0.5f));
        this.mPaint = new Paint(1);
        this.mPaint.setStrokeWidth(this.DIVIDING_LINE_SIZE);
        this.controllerPosition = this.DIVIDING_LINE_SIZE;
        this.mPaintText = new TextPaint(1);
        this.mPaintText.setColor(-4078910);
        this.mTextGameOver = context.getString(R.string.common_fgh_text_game_over);
        this.mTextLoading = context.getString(R.string.common_fgh_text_loading);
        this.mTextLoadingFinish = context.getString(R.string.common_fgh_text_loading_finish);
        this.mTextLoadingFailed = context.getString(R.string.common_fgh_text_loading_failed);
        this.mBackColor = obtainStyledAttributes.getColor(R.styleable.Common_FunGameView_common_fghBackColor, 0);
        this.lModelColor = obtainStyledAttributes.getColor(R.styleable.Common_FunGameView_common_fghLeftColor, -16777216);
        this.mModelColor = obtainStyledAttributes.getColor(R.styleable.Common_FunGameView_common_fghMiddleColor, -16777216);
        this.rModelColor = obtainStyledAttributes.getColor(R.styleable.Common_FunGameView_common_fghRightColor, -5921371);
        if (obtainStyledAttributes.hasValue(R.styleable.Common_FunGameView_common_fghTextGameOver)) {
            this.mTextGameOver = obtainStyledAttributes.getString(R.styleable.Common_FunGameView_common_fghTextGameOver);
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_FunGameView_common_fghTextLoading)) {
            this.mTextLoading = obtainStyledAttributes.getString(R.styleable.Common_FunGameView_common_fghTextLoading);
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_FunGameView_common_fghTextLoadingFinished)) {
            this.mTextLoadingFinish = obtainStyledAttributes.getString(R.styleable.Common_FunGameView_common_fghTextLoadingFinished);
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_FunGameView_common_fghTextLoadingFailed)) {
            this.mTextLoadingFailed = obtainStyledAttributes.getString(R.styleable.Common_FunGameView_common_fghTextLoadingFailed);
        }
        obtainStyledAttributes.recycle();
    }

    /* access modifiers changed from: protected */
    public TextView createMaskView(Context context, String str, int i, int i2) {
        TextView textView = new TextView(context);
        textView.setTextColor(-16777216);
        textView.setGravity(i2 | 1);
        textView.setTextSize(0, (float) i);
        textView.setText(str);
        textView.setBackgroundColor(-1);
        return textView;
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int i = this.mHeaderHeight;
        drawBoundary(canvas, width, i);
        drawText(canvas, width, i);
        drawGame(canvas, width, i);
        super.dispatchDraw(canvas);
    }

    /* access modifiers changed from: protected */
    public void drawBoundary(Canvas canvas, int i, int i2) {
        this.mPaint.setColor(this.mBackColor);
        float f = (float) i;
        float f2 = (float) i2;
        canvas.drawRect(0.0f, 0.0f, f, f2, this.mPaint);
        this.mPaint.setColor(this.mBoundaryColor);
        canvas.drawLine(0.0f, 0.0f, f, 0.0f, this.mPaint);
        float f3 = this.DIVIDING_LINE_SIZE;
        canvas.drawLine(0.0f, f2 - f3, f, f2 - f3, this.mPaint);
    }

    /* access modifiers changed from: protected */
    public void drawText(Canvas canvas, int i, int i2) {
        int i3 = this.status;
        if (i3 == 0 || i3 == 1) {
            this.mPaintText.setTextSize((float) SmartUtil.dp2px(25.0f));
            promptText(canvas, this.mTextLoading, i, i2);
        } else if (i3 == 2) {
            this.mPaintText.setTextSize((float) SmartUtil.dp2px(25.0f));
            promptText(canvas, this.mTextGameOver, i, i2);
        } else if (i3 == 3) {
            this.mPaintText.setTextSize((float) SmartUtil.dp2px(20.0f));
            promptText(canvas, this.mTextLoadingFinish, i, i2);
        } else if (i3 == 4) {
            this.mPaintText.setTextSize((float) SmartUtil.dp2px(20.0f));
            promptText(canvas, this.mTextLoadingFailed, i, i2);
        }
    }

    /* access modifiers changed from: protected */
    public void promptText(Canvas canvas, String str, int i, int i2) {
        canvas.drawText(str, (((float) i) - this.mPaintText.measureText(str)) * 0.5f, (((float) i2) * 0.5f) - ((this.mPaintText.ascent() + this.mPaintText.descent()) * 0.5f), this.mPaintText);
    }

    public void postStatus(int i) {
        this.status = i;
        if (i == 0) {
            resetConfigParams();
        }
        postInvalidate();
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase
    public void onManualOperationMove(float f, int i, int i2, int i3) {
        float max = (float) Math.max(i, 0);
        float f2 = (((float) this.mHeaderHeight) - (this.DIVIDING_LINE_SIZE * 2.0f)) - ((float) this.controllerSize);
        if (max > f2) {
            max = f2;
        }
        this.controllerPosition = max;
        postInvalidate();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        if (this.mHeaderHeight != i && !isInEditMode()) {
            TextView textView = this.mMaskViewTop;
            TextView textView2 = this.mMaskViewBottom;
            this.mHalfHeaderHeight = (int) (((float) i) * 0.5f);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) textView2.getLayoutParams();
            int i3 = this.mHalfHeaderHeight;
            layoutParams2.height = i3;
            layoutParams.height = i3;
            layoutParams2.topMargin = i - i3;
            textView.setLayoutParams(layoutParams);
            textView2.setLayoutParams(layoutParams2);
        }
        super.onInitialized(refreshKernel, i, i2);
        postStatus(0);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        super.setPrimaryColors(iArr);
        if (iArr.length > 0) {
            this.mMaskViewTop.setTextColor(iArr[0]);
            this.mMaskViewBottom.setTextColor(iArr[0]);
            int i = iArr[0];
            this.mBackColor = i;
            this.mBoundaryColor = i;
            int i2 = this.mBackColor;
            if (i2 == 0 || i2 == -1) {
                this.mBoundaryColor = -10461088;
            }
            if (iArr.length > 1) {
                TextView textView = this.mMaskViewTop;
                TextView textView2 = this.mMaskViewBottom;
                this.mShadowView.setBackgroundColor(iArr[1]);
                textView.setBackgroundColor(iArr[1]);
                textView2.setBackgroundColor(iArr[1]);
                this.mModelColor = iArr[1];
                this.lModelColor = ColorUtils.setAlphaComponent(iArr[1], TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR);
                this.rModelColor = ColorUtils.setAlphaComponent(iArr[1], 200);
                this.mPaintText.setColor(ColorUtils.setAlphaComponent(iArr[1], 150));
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView$2  reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState = new int[RefreshState.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        static {
            $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.PullDownToRefresh.ordinal()] = 1;
            $SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[RefreshState.ReleaseToRefresh.ordinal()] = 2;
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        super.onStateChanged(refreshLayout, refreshState, refreshState2);
        int i = AnonymousClass2.$SwitchMap$com$slzhibo$library$ui$view$widget$smartrefreshlayout$layout$constant$RefreshState[refreshState2.ordinal()];
        if (i == 1) {
            this.mMaskViewTop.setText(this.mMaskTextTopPull);
        } else if (i == 2) {
            this.mMaskViewTop.setText(this.mMaskTextTopRelease);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase
    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        super.onStartAnimator(refreshLayout, i, i2);
        final TextView textView = this.mMaskViewTop;
        final View view = this.mShadowView;
        final TextView textView2 = this.mMaskViewBottom;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(textView, "translationY", textView.getTranslationY(), (float) (-this.mHalfHeaderHeight))).with(ObjectAnimator.ofFloat(textView2, "translationY", textView2.getTranslationY(), (float) this.mHalfHeaderHeight)).with(ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 0.0f));
        animatorSet.addListener(new AnimatorListenerAdapter() {
            /* class com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameView.AnonymousClass1 */

            public void onAnimationEnd(Animator animator) {
                textView.setVisibility(8);
                textView2.setVisibility(8);
                view.setVisibility(8);
                FunGameView.this.postStatus(1);
            }
        });
        animatorSet.setDuration(800L);
        animatorSet.setStartDelay(200);
        animatorSet.start();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame.FunGameBase
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        if (this.mManualOperation) {
            postStatus(z ? 3 : 4);
        } else {
            postStatus(0);
            TextView textView = this.mMaskViewTop;
            TextView textView2 = this.mMaskViewBottom;
            View view = this.mShadowView;
            textView.setTranslationY(textView.getTranslationY() + ((float) this.mHalfHeaderHeight));
            textView2.setTranslationY(textView2.getTranslationY() - ((float) this.mHalfHeaderHeight));
            view.setAlpha(1.0f);
            textView.setVisibility(0);
            textView2.setVisibility(0);
            view.setVisibility(0);
        }
        return super.onFinish(refreshLayout, z);
    }
}
