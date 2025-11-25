package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent;
import com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public class PopupMaskLayout extends FrameLayout implements BasePopupEvent.EventObserver, ClearMemoryObject {
    private int[] location;
    private BackgroundViewHolder mBackgroundViewHolder;
    BlurImageView mBlurImageView;
    private BasePopupHelper mPopupHelper;

    private PopupMaskLayout(Context context) {
        super(context);
        this.location = null;
    }

    private PopupMaskLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private PopupMaskLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.location = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PopupMaskLayout(Context context, BasePopupHelper basePopupHelper) {
        this(context);
        init(context, basePopupHelper);
        setOnClickListener(new OnClickListener() { // from class: com.slzhibo.library.ui.view.widget.pop.basepopup.PopupMaskLayout.1
            @Override // android.view.View.OnClickListener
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

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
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

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r4 != 8388613) goto L_0x0026;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleAlignBackground(int r7, int r8, int r9, int r10, int r11) {
        /*
            r6 = this;
            int r0 = r6.getLeft()
            int r1 = r6.getTop()
            int r2 = r6.getRight()
            int r3 = r6.getBottom()
            r4 = r7 & 7
            r5 = 3
            if (r4 == r5) goto L_0x0025
            r5 = 5
            if (r4 == r5) goto L_0x0023
            r5 = 8388611(0x800003, float:1.1754948E-38)
            if (r4 == r5) goto L_0x0025
            r8 = 8388613(0x800005, float:1.175495E-38)
            if (r4 == r8) goto L_0x0023
            goto L_0x0026
        L_0x0023:
            r2 = r10
            goto L_0x0026
        L_0x0025:
            r0 = r8
        L_0x0026:
            r7 = r7 & 112(0x70, float:1.57E-43)
            r8 = 48
            if (r7 == r8) goto L_0x0033
            r8 = 80
            if (r7 == r8) goto L_0x0031
            goto L_0x0034
        L_0x0031:
            r3 = r11
            goto L_0x0034
        L_0x0033:
            r1 = r9
        L_0x0034:
            com.slzhibo.library.ui.view.widget.pop.basepopup.PopupMaskLayout$BackgroundViewHolder r7 = r6.mBackgroundViewHolder
            if (r7 == 0) goto L_0x003b
            r7.handleAlignBackground(r0, r1, r2, r3)
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.basepopup.PopupMaskLayout.handleAlignBackground(int, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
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

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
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
            handleDismiss(message.arg1 == 1 ? -2L : 0L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.mPopupHelper;
        if (basePopupHelper != null && basePopupHelper.isOutSideTouchable()) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (!this.mPopupHelper.isOverlayStatusbar()) {
                obtain.offsetLocation(0.0f, PopupUiUtils.getStatusBarHeight());
            }
            this.mPopupHelper.dispatchOutSideEvent(obtain);
            obtain.recycle();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.ClearMemoryObject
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes11.dex */
    public final class BackgroundViewHolder implements ClearMemoryObject {
        View mBackgroundView;
        BasePopupHelper mHelper;

        BackgroundViewHolder(View view, BasePopupHelper basePopupHelper) {
            this.mBackgroundView = view;
            this.mHelper = basePopupHelper;
        }

        void addInLayout() {
            View view = this.mBackgroundView;
            if (view != null) {
                PopupMaskLayout popupMaskLayout = PopupMaskLayout.this;
                popupMaskLayout.addViewInLayout(view, -1, popupMaskLayout.generateDefaultLayoutParams());
            }
        }

        void handleAlignBackground(int i, int i2, int i3, int i4) {
            View view = this.mBackgroundView;
            if (view != null) {
                view.layout(i, i2, i3, i4);
            }
        }

        void update() {
            View view = this.mBackgroundView;
            if (view instanceof PopupBackgroundView) {
                ((PopupBackgroundView) view).update();
            }
        }

        void dismiss() {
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

        void destroy() {
            View view = this.mBackgroundView;
            if (view instanceof PopupBackgroundView) {
                ((PopupBackgroundView) view).destroy();
                this.mBackgroundView = null;
                return;
            }
            this.mBackgroundView = null;
        }

        void handleShow() {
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

        @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.ClearMemoryObject
        public void clear(boolean z) {
            if (z) {
                this.mBackgroundView = null;
                this.mHelper = null;
            }
        }
    }
}
