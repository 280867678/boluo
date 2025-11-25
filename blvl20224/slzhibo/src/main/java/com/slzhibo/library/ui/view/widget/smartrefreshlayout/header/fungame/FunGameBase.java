package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.fungame;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshContent;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes2.dex */
public abstract class FunGameBase extends InternalAbstract implements RefreshHeader {
    public int mHeaderHeight;
    public boolean mIsFinish;
    public boolean mLastFinish;
    public boolean mManualOperation;
    public int mOffset;
    public RefreshContent mRefreshContent;
    public RefreshKernel mRefreshKernel;
    public int mScreenHeightPixels = getResources().getDisplayMetrics().heightPixels;
    public RefreshState mState;
    public float mTouchY;

    public FunGameBase(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        setMinimumHeight(SmartUtil.dp2px(100.0f));
        this.mSpinnerStyle = SpinnerStyle.MatchLayout;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mLastFinish = z;
        if (!this.mIsFinish) {
            this.mIsFinish = true;
            if (this.mManualOperation) {
                if (this.mTouchY != -1.0f) {
                    return Integer.MAX_VALUE;
                }
                onManualOperationRelease();
                onFinish(refreshLayout, z);
                return 0;
            }
        }
        return 0;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i2, int i3) {
        this.mRefreshKernel = refreshKernel;
        this.mHeaderHeight = i2;
        if (!isInEditMode()) {
            setTranslationY(this.mOffset - this.mHeaderHeight);
            refreshKernel.requestNeedTouchEventFor(this, true);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.mState == RefreshState.Refreshing || super.onInterceptTouchEvent(motionEvent);
    }

    public abstract void onManualOperationMove(float f2, int i2, int i3, int i4);

    public void onManualOperationRelease() {
        if (this.mIsFinish) {
            this.mManualOperation = false;
            if (this.mTouchY != -1.0f) {
                onFinish(this.mRefreshKernel.getRefreshLayout(), this.mLastFinish);
                this.mRefreshKernel.setState(RefreshState.RefreshFinish);
                this.mRefreshKernel.animSpinner(0);
            } else {
                this.mRefreshKernel.moveSpinner(this.mHeaderHeight, true);
            }
            View view = this.mRefreshContent.getView();
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.topMargin -= this.mHeaderHeight;
            view.setLayoutParams(marginLayoutParams);
            return;
        }
        this.mRefreshKernel.moveSpinner(0, true);
    }

    public void onManualOperationStart() {
        if (!this.mManualOperation) {
            this.mManualOperation = true;
            this.mRefreshContent = this.mRefreshKernel.getRefreshContent();
            View view = this.mRefreshContent.getView();
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.topMargin += this.mHeaderHeight;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onMoving(boolean z, float f2, int i2, int i3, int i4) {
        if (this.mManualOperation) {
            onManualOperationMove(f2, i2, i3, i4);
            return;
        }
        this.mOffset = i2;
        setTranslationY(this.mOffset - this.mHeaderHeight);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i2, int i3) {
        this.mIsFinish = false;
        setTranslationY(0.0f);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        this.mState = refreshState2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        RefreshState refreshState = this.mState;
        if (refreshState != RefreshState.Refreshing && refreshState != RefreshState.RefreshFinish) {
            return super.onTouchEvent(motionEvent);
        }
        if (!this.mManualOperation) {
            onManualOperationStart();
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float rawY = motionEvent.getRawY() - this.mTouchY;
                    if (rawY >= 0.0f) {
                        double d2 = this.mHeaderHeight * 2;
                        double d3 = (this.mScreenHeightPixels * 2) / 3.0f;
                        double d4 = rawY;
                        Double.isNaN(d4);
                        double max = Math.max(0.0d, d4 * 0.5d);
                        Double.isNaN(d3);
                        Double.isNaN(d2);
                        this.mRefreshKernel.moveSpinner(Math.max(1, (int) Math.min(d2 * (1.0d - Math.pow(100.0d, (-max) / d3)), max)), false);
                        return true;
                    }
                    this.mRefreshKernel.moveSpinner(1, false);
                    return true;
                } else if (action != 3) {
                    return true;
                }
            }
            onManualOperationRelease();
            this.mTouchY = -1.0f;
            if (!this.mIsFinish) {
                return true;
            }
            this.mRefreshKernel.moveSpinner(this.mHeaderHeight, true);
            return true;
        }
        this.mTouchY = motionEvent.getRawY();
        this.mRefreshKernel.moveSpinner(0, true);
        return true;
    }
}
