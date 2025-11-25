package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.content.Context;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent;
import com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUtils;

/* access modifiers changed from: package-private */
public class PopupMaskLayout extends FrameLayout implements BasePopupEvent.EventObserver, ClearMemoryObject {
    private int[] location;
    private BackgroundViewHolder mBackgroundViewHolder;
    BlurImageView mBlurImageView;
    private BasePopupHelper mPopupHelper;

    private PopupMaskLayout(Context context) {
        super(context);
        this.location = null;
    }

    PopupMaskLayout(Context context, BasePopupHelper basePopupHelper) {
        this(context);
        init(context, basePopupHelper);
        setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.widget.pop.basepopup.PopupMaskLayout.AnonymousClass1 */

            public void onClick(View view) {
                if (PopupMaskLayout.this.mPopupHelper.isOutSideDismiss()) {
                    PopupMaskLayout.this.mPopupHelper.onOutSideTouch();
                }
            }
        });
    }

    private void init(Context context, BasePopupHelper basePopupHelper) {
        this.mPopupHelper = basePopupHelper;
        this.location = null;
        setLayoutAnimation(null);
        if (basePopupHelper == null) {
            setBackgroundColor(0);
            return;
        }
        basePopupHelper.observerEvent(this, this);
        if (basePopupHelper.isAllowToBlur()) {
            this.mBlurImageView = new BlurImageView(context);
            addViewInLayout(this.mBlurImageView, -1, generateDefaultLayoutParams());
        }
        if (basePopupHelper.getBackgroundView() != null) {
            this.mBackgroundViewHolder = new BackgroundViewHolder(basePopupHelper.getBackgroundView(), basePopupHelper);
        } else if (!PopupUtils.isBackgroundInvalidated(basePopupHelper.getPopupBackground())) {
            this.mBackgroundViewHolder = new BackgroundViewHolder(PopupBackgroundView.creaete(context, basePopupHelper), basePopupHelper);
        }
        BackgroundViewHolder backgroundViewHolder = this.mBackgroundViewHolder;
        if (backgroundViewHolder != null) {
            backgroundViewHolder.addInLayout();
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        BasePopupHelper basePopupHelper;
        if (this.location == null && (basePopupHelper = this.mPopupHelper) != null && basePopupHelper.isAllowToBlur() && this.mBlurImageView != null) {
            this.location = new int[2];
            getLocationOnScreen(this.location);
            this.mBlurImageView.setCutoutX(this.location[0]);
            this.mBlurImageView.setCutoutY(this.location[1]);
            this.mBlurImageView.applyBlurOption(this.mPopupHelper.getBlurOption());
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0020, code lost:
        if (r4 != 8388613) goto L_0x0026;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    public void handleAlignBackground(int i, int i2, int i3, int i4, int i5) {
        int i6;
        BackgroundViewHolder backgroundViewHolder;
        int left = getLeft();
        int top = getTop();
        int right = getRight();
        int bottom = getBottom();
        int i7 = i & 7;
        if (i7 != 3) {
            if (i7 != 5) {
                if (i7 != 8388611) {
                }
            }
            right = i4;
            i6 = i & 112;
            if (i6 != 48) {
                top = i3;
            } else if (i6 == 80) {
                bottom = i5;
            }
            backgroundViewHolder = this.mBackgroundViewHolder;
            if (backgroundViewHolder == null) {
                backgroundViewHolder.handleAlignBackground(left, top, right, bottom);
                return;
            }
            return;
        }
        left = i2;
        i6 = i & 112;
        if (i6 != 48) {
        }
        backgroundViewHolder = this.mBackgroundViewHolder;
        if (backgroundViewHolder == null) {
        }
    }

    /* access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.widget.FrameLayout
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public void update() {
        BlurImageView blurImageView = this.mBlurImageView;
        if (blurImageView != null) {
            blurImageView.update();
        }
        BackgroundViewHolder backgroundViewHolder = this.mBackgroundViewHolder;
        if (backgroundViewHolder != null) {
            backgroundViewHolder.update();
        }
    }

    public void handleStart(long j) {
        BlurImageView blurImageView = this.mBlurImageView;
        if (blurImageView != null) {
            blurImageView.start(j);
        }
    }

    public void handleDismiss(long j) {
        BlurImageView blurImageView = this.mBlurImageView;
        if (blurImageView != null) {
            blurImageView.dismiss(j);
        }
        BackgroundViewHolder backgroundViewHolder = this.mBackgroundViewHolder;
        if (backgroundViewHolder != null) {
            backgroundViewHolder.dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
        BackgroundViewHolder backgroundViewHolder = this.mBackgroundViewHolder;
        if (backgroundViewHolder != null) {
            backgroundViewHolder.destroy();
            this.mBackgroundViewHolder = null;
        }
        BlurImageView blurImageView = this.mBlurImageView;
        if (blurImageView != null) {
            blurImageView.destroy();
            this.mBlurImageView = null;
        }
        BasePopupHelper basePopupHelper = this.mPopupHelper;
        if (basePopupHelper != null) {
            basePopupHelper.removeEventObserver(this);
            this.mPopupHelper = null;
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent.EventObserver
    public void onEvent(Message message) {
        int i = message.what;
        if (i == 1) {
            handleShow();
        } else if (i == 2) {
            handleDismiss(message.arg1 == 1 ? -2 : 0);
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.mPopupHelper;
        if (basePopupHelper != null && basePopupHelper.isOutSideTouchable()) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (!this.mPopupHelper.isOverlayStatusbar()) {
                obtain.offsetLocation(0.0f, (float) PopupUiUtils.getStatusBarHeight());
            }
            this.mPopupHelper.dispatchOutSideEvent(obtain);
            obtain.recycle();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void clear(boolean z) {
        BlurImageView blurImageView = this.mBlurImageView;
        if (blurImageView != null) {
            blurImageView.destroy();
        }
        BackgroundViewHolder backgroundViewHolder = this.mBackgroundViewHolder;
        if (backgroundViewHolder != null) {
            backgroundViewHolder.clear(z);
        }
        if (z) {
            this.mPopupHelper = null;
            this.mBackgroundViewHolder = null;
            this.mBlurImageView = null;
        }
    }

    public void handleShow() {
        BackgroundViewHolder backgroundViewHolder = this.mBackgroundViewHolder;
        if (backgroundViewHolder != null) {
            backgroundViewHolder.handleShow();
        }
    }

    /* access modifiers changed from: package-private */
    public final class BackgroundViewHolder implements ClearMemoryObject {
        View mBackgroundView;
        BasePopupHelper mHelper;

        BackgroundViewHolder(View view, BasePopupHelper basePopupHelper) {
            this.mBackgroundView = view;
            this.mHelper = basePopupHelper;
        }

        /* access modifiers changed from: package-private */
        public void addInLayout() {
            View view = this.mBackgroundView;
            if (view != null) {
                PopupMaskLayout popupMaskLayout = PopupMaskLayout.this;
                popupMaskLayout.addViewInLayout(view, -1, popupMaskLayout.generateDefaultLayoutParams());
            }
        }

        /* access modifiers changed from: package-private */
        public void handleAlignBackground(int i, int i2, int i3, int i4) {
            View view = this.mBackgroundView;
            if (view != null) {
                view.layout(i, i2, i3, i4);
            }
        }

        /* access modifiers changed from: package-private */
        public void update() {
            View view = this.mBackgroundView;
            if (view instanceof PopupBackgroundView) {
                ((PopupBackgroundView) view).update();
            }
        }

        /* access modifiers changed from: package-private */
        public void dismiss() {
            View view;
            Animation animation;
            BasePopupHelper basePopupHelper = this.mHelper;
            if (basePopupHelper != null && basePopupHelper.isPopupFadeEnable() && (view = this.mBackgroundView) != null) {
                if ((view instanceof PopupBackgroundView) || view.getAnimation() == null) {
                    BasePopupHelper basePopupHelper2 = this.mHelper;
                    if (basePopupHelper2.mMaskViewDismissAnimation != null) {
                        if (basePopupHelper2.isSyncMaskAnimationDuration()) {
                            BasePopupHelper basePopupHelper3 = this.mHelper;
                            long j = basePopupHelper3.dismissDuration;
                            if (j > 0 && (animation = basePopupHelper3.mMaskViewDismissAnimation) == basePopupHelper3.DEFAULT_MASK_DISMISS_ANIMATION) {
                                animation.setDuration(j + 50);
                            }
                        }
                        this.mBackgroundView.startAnimation(this.mHelper.mMaskViewDismissAnimation);
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void destroy() {
            View view = this.mBackgroundView;
            if (view instanceof PopupBackgroundView) {
                ((PopupBackgroundView) view).destroy();
                this.mBackgroundView = null;
                return;
            }
            this.mBackgroundView = null;
        }

        /* access modifiers changed from: package-private */
        public void handleShow() {
            View view;
            Animation animation;
            BasePopupHelper basePopupHelper = this.mHelper;
            if (basePopupHelper != null && basePopupHelper.isPopupFadeEnable() && (view = this.mBackgroundView) != null) {
                if ((view instanceof PopupBackgroundView) || view.getAnimation() == null) {
                    BasePopupHelper basePopupHelper2 = this.mHelper;
                    if (basePopupHelper2.mMaskViewShowAnimation != null) {
                        if (basePopupHelper2.isSyncMaskAnimationDuration()) {
                            BasePopupHelper basePopupHelper3 = this.mHelper;
                            long j = basePopupHelper3.showDuration;
                            if (j > 0 && (animation = basePopupHelper3.mMaskViewShowAnimation) == basePopupHelper3.DEFAULT_MASK_SHOW_ANIMATION) {
                                animation.setDuration(j + 50);
                            }
                        }
                        this.mBackgroundView.startAnimation(this.mHelper.mMaskViewShowAnimation);
                    }
                }
            }
        }

        public void clear(boolean z) {
            if (z) {
                this.mBackgroundView = null;
                this.mHelper = null;
            }
        }
    }
}
