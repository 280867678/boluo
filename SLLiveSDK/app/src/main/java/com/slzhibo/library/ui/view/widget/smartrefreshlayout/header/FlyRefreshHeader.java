package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
//import android.support.annotation.ColorInt;
//import android.support.annotation.NonNull;
//import android.support.annotation.Nullable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.flyrefresh.MountainSceneView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.FalsifyHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

public class FlyRefreshHeader extends FalsifyHeader implements RefreshHeader {
    protected float mCurrentPercent;
    protected AnimatorSet mFlyAnimator;
    protected View mFlyView;
    protected boolean mIsRefreshing = false;
    protected int mOffset = 0;
    protected RefreshKernel mRefreshKernel;
    protected RefreshLayout mRefreshLayout;
    protected MountainSceneView mSceneView;

    public FlyRefreshHeader(Context context) {
        super(context);
    }

    public FlyRefreshHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        if (z || !this.mIsRefreshing) {
            if (i < 0) {
                if (this.mOffset > 0) {
                    i = 0;
                    f = 0.0f;
                } else {
                    return;
                }
            }
            this.mOffset = i;
            this.mCurrentPercent = f;
            MountainSceneView mountainSceneView = this.mSceneView;
            if (mountainSceneView != null) {
                mountainSceneView.updatePercent(f);
                this.mSceneView.postInvalidate();
            }
            View view = this.mFlyView;
            if (view != null) {
                int i4 = i2 + i3;
                if (i4 > 0) {
                    view.setRotation((((float) i) * -45.0f) / ((float) i4));
                } else {
                    view.setRotation(f * -45.0f);
                }
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.FalsifyHeader
    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        this.mRefreshKernel.animSpinner(0);
        float f = this.mCurrentPercent;
        if (f > 0.0f) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            ofFloat.setDuration(300L);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                /* class com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.FlyRefreshHeader.AnonymousClass1 */

                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    FlyRefreshHeader.this.onMoving(true, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 0, 0, 0);
                }
            });
            ofFloat.start();
            this.mCurrentPercent = 0.0f;
        }
        if (this.mFlyView != null && !this.mIsRefreshing) {
            AnimatorSet animatorSet = this.mFlyAnimator;
            if (animatorSet != null) {
                animatorSet.end();
                this.mFlyView.clearAnimation();
            }
            this.mIsRefreshing = true;
            refreshLayout.setEnableRefresh(false);
            int width = ((View) this.mRefreshLayout).getWidth() - this.mFlyView.getLeft();
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.mFlyView, "translationX", 0.0f, (float) width);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.mFlyView, "translationY", 0.0f, (float) (((-(this.mFlyView.getTop() - this.mOffset)) * 2) / 3));
            ofFloat3.setInterpolator(PathInterpolatorCompat.create(0.7f, 1.0f));
            View view = this.mFlyView;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "rotation", view.getRotation(), 0.0f);
            ofFloat4.setInterpolator(new DecelerateInterpolator());
            View view2 = this.mFlyView;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view2, "rotationX", view2.getRotationX(), 50.0f);
            ofFloat5.setInterpolator(new DecelerateInterpolator());
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setDuration(800L);
            View view3 = this.mFlyView;
            float[] fArr = {view3.getScaleX(), 0.5f};
            View view4 = this.mFlyView;
            animatorSet2.playTogether(ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(view3, "scaleX", fArr), ObjectAnimator.ofFloat(view4, "scaleY", view4.getScaleY(), 0.5f));
            this.mFlyAnimator = animatorSet2;
            this.mFlyAnimator.start();
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        MountainSceneView mountainSceneView;
        if (iArr.length > 0 && (mountainSceneView = this.mSceneView) != null) {
            mountainSceneView.setPrimaryColor(iArr[0]);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.header.FalsifyHeader
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mRefreshKernel = refreshKernel;
        this.mRefreshLayout = refreshKernel.getRefreshLayout();
        this.mRefreshLayout.setEnableOverScrollDrag(false);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        if (this.mIsRefreshing) {
            finishRefresh();
        }
        return super.onFinish(refreshLayout, z);
    }

    public void setUp(@Nullable MountainSceneView mountainSceneView, @Nullable View view) {
        this.mFlyView = view;
        this.mSceneView = mountainSceneView;
    }

    public void finishRefresh() {
        finishRefresh(null);
    }

    public void finishRefresh(final AnimatorListenerAdapter animatorListenerAdapter) {
        if (this.mFlyView != null && this.mIsRefreshing && this.mRefreshLayout != null) {
            AnimatorSet animatorSet = this.mFlyAnimator;
            if (animatorSet != null) {
                animatorSet.end();
                this.mFlyView.clearAnimation();
            }
            this.mIsRefreshing = false;
            this.mRefreshLayout.finishRefresh(0);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setDuration(800L);
            View view = this.mFlyView;
            float f = (float) (-this.mFlyView.getRight());
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), f);
            View view2 = this.mFlyView;
            float f2 = (float) (-SmartUtil.dp2px(10.0f));
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view2, "translationY", view2.getTranslationY(), f2);
            ofFloat2.setInterpolator(PathInterpolatorCompat.create(0.1f, 1.0f));
            View view3 = this.mFlyView;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view3, "rotation", view3.getRotation(), 0.0f);
            View view4 = this.mFlyView;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view4, "rotationX", view4.getRotationX(), 30.0f);
            ofFloat3.setInterpolator(new AccelerateInterpolator());
            View view5 = this.mFlyView;
            float[] fArr = {view5.getScaleX(), 0.9f};
            View view6 = this.mFlyView;
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ObjectAnimator.ofFloat(view5, "scaleX", fArr), ObjectAnimator.ofFloat(view6, "scaleY", view6.getScaleY(), 0.9f));
            animatorSet2.addListener(new AnimatorListenerAdapter() {
                /* class com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.FlyRefreshHeader.AnonymousClass2 */

                public void onAnimationStart(Animator animator) {
                    View view = FlyRefreshHeader.this.mFlyView;
                    if (view != null) {
                        view.setRotationY(180.0f);
                    }
                }
            });
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.setDuration(800L);
            animatorSet3.setInterpolator(new DecelerateInterpolator());
            animatorSet3.playTogether(ObjectAnimator.ofFloat(this.mFlyView, "translationX", f, 0.0f), ObjectAnimator.ofFloat(this.mFlyView, "translationY", f2, 0.0f), ObjectAnimator.ofFloat(this.mFlyView, "rotationX", 30.0f, 0.0f), ObjectAnimator.ofFloat(this.mFlyView, "scaleX", 0.9f, 1.0f), ObjectAnimator.ofFloat(this.mFlyView, "scaleY", 0.9f, 1.0f));
            animatorSet3.setStartDelay(100);
            animatorSet3.addListener(new AnimatorListenerAdapter() {
                /* class com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.FlyRefreshHeader.AnonymousClass3 */

                public void onAnimationStart(Animator animator) {
                    View view = FlyRefreshHeader.this.mFlyView;
                    if (view != null) {
                        view.setRotationY(0.0f);
                    }
                }

                public void onAnimationEnd(Animator animator) {
                    RefreshLayout refreshLayout = FlyRefreshHeader.this.mRefreshLayout;
                    if (refreshLayout != null) {
                        refreshLayout.setEnableRefresh(true);
                    }
                    AnimatorListenerAdapter animatorListenerAdapter = animatorListenerAdapter;
                    if (animatorListenerAdapter != null) {
                        animatorListenerAdapter.onAnimationEnd(animator);
                    }
                }
            });
            this.mFlyAnimator = new AnimatorSet();
            this.mFlyAnimator.playSequentially(animatorSet2, animatorSet3);
            this.mFlyAnimator.start();
        }
    }
}
