package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupUnsafe;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.ui.view.widget.pop.blur.PopupBlurOption;
import com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public final class BasePopupHelper implements KeyboardUtils.OnKeyboardChangeListener, BasePopupFlag, ClearMemoryObject {
    private static final int CONTENT_VIEW_ID = R.id.base_popup_content_root;
    static final int DEFAULT_OVERLAY_NAVIGATION_BAR_MODE = 268435456;
    static final int DEFAULT_OVERLAY_STATUS_BAR_MODE = 805306368;
    static int showCount;
    int animationStyleRes;
    long dismissDuration;
    BasePopupWindow.GravityMode horizontalGravityMode;
    View keybaordAlignView;
    int keybaordAlignViewId;
    int lastOverLayStatusBarMode;
    int lastOverlayNavigationBarMode;
    ViewGroup.MarginLayoutParams layoutParams;
    EditText mAutoShowInputEdittext;
    View mBackgroundView;
    PopupBlurOption mBlurOption;
    Animation mDismissAnimation;
    Animator mDismissAnimator;
    ViewTreeObserver.OnGlobalLayoutListener mGlobalLayoutListener;
    BasePopupWindow.KeyEventListener mKeyEventListener;
    KeyboardUtils.OnKeyboardChangeListener mKeyboardStateChangeListener;
    View mLinkedTarget;
    LinkedViewLayoutChangeListenerWrapper mLinkedViewLayoutChangeListenerWrapper;
    BasePopupWindow.OnBeforeShowCallback mOnBeforeShowCallback;
    BasePopupWindow.OnDismissListener mOnDismissListener;
    BasePopupWindow.OnPopupWindowShowListener mOnPopupWindowShowListener;
    BasePopupWindow mPopupWindow;
    Animation mShowAnimation;
    Animator mShowAnimator;
    InnerShowInfo mShowInfo;
    KeyboardUtils.OnKeyboardChangeListener mUserKeyboardStateChangeListener;
    int maskOffsetX;
    int maskOffsetY;
    int maxHeight;
    int maxWidth;
    int minHeight;
    int minWidth;
    int offsetX;
    int offsetY;
    int preMeasureHeight;
    int preMeasureWidth;
    long showDuration;
    BasePopupWindow.GravityMode verticalGravityMode;
    Animation DEFAULT_MASK_SHOW_ANIMATION = new AlphaAnimation(0.0f, 1.0f) { // from class: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper.1
        {
            setFillAfter(true);
            setInterpolator(new DecelerateInterpolator());
            setDuration(Resources.getSystem().getInteger(17694720));
        }
    };
    Animation DEFAULT_MASK_DISMISS_ANIMATION = new AlphaAnimation(1.0f, 0.0f) { // from class: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper.2
        {
            setFillAfter(true);
            setInterpolator(new DecelerateInterpolator());
            setDuration(Resources.getSystem().getInteger(17694720));
        }
    };
    ShowMode mShowMode = ShowMode.SCREEN;
    int contentRootId = CONTENT_VIEW_ID;
    int flag = BasePopupFlag.IDLE;
    int popupGravity = 0;
    int popupViewWidth = 0;
    int popupViewHeight = 0;
    int layoutDirection = 0;
    Drawable mBackgroundDrawable = new ColorDrawable(BasePopupWindow.DEFAULT_BACKGROUND_COLOR);
    int alignBackgroundGravity = 48;
    int mSoftInputMode = 16;
    int overlayStatusBarMode = DEFAULT_OVERLAY_STATUS_BAR_MODE;
    int overlayNavigationBarMode = 268435456;
    private Runnable dismissAnimationDelayRunnable = new Runnable() { // from class: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper.5
        @Override // java.lang.Runnable
        public void run() {
            BasePopupHelper basePopupHelper = BasePopupHelper.this;
            basePopupHelper.flag &= -8388609;
            BasePopupWindow basePopupWindow = basePopupHelper.mPopupWindow;
            if (basePopupWindow != null) {
                basePopupWindow.superDismiss();
            }
        }
    };
    Rect mAnchorViewBound = new Rect();
    Rect navigationBarBounds = new Rect();
    Rect cutoutSafeRect = new Rect();
    WeakHashMap<Object, BasePopupEvent.EventObserver> eventObserverMap = new WeakHashMap<>();
    Animation mMaskViewShowAnimation = this.DEFAULT_MASK_SHOW_ANIMATION;
    Animation mMaskViewDismissAnimation = this.DEFAULT_MASK_DISMISS_ANIMATION;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes11.dex */
    public enum ShowMode {
        RELATIVE_TO_ANCHOR,
        SCREEN,
        POSITION
    }

    void onAnchorBottom() {
    }

    void onAnchorTop() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper(BasePopupWindow basePopupWindow) {
        BasePopupWindow.GravityMode gravityMode = BasePopupWindow.GravityMode.RELATIVE_TO_ANCHOR;
        this.horizontalGravityMode = gravityMode;
        this.verticalGravityMode = gravityMode;
        this.mPopupWindow = basePopupWindow;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void observerEvent(Object obj, BasePopupEvent.EventObserver eventObserver) {
        this.eventObserverMap.put(obj, eventObserver);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeEventObserver(Object obj) {
        this.eventObserverMap.remove(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void sendEvent(Message message) {
        if (message != null && message.what >= 0) {
            for (Map.Entry<Object, BasePopupEvent.EventObserver> entry : this.eventObserverMap.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().onEvent(message);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View inflate(Context context, int i) {
        try {
            View inflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new FrameLayout(context), false);
            ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
            if (layoutParams != null) {
                checkAndSetGravity(layoutParams);
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    this.layoutParams = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
                } else {
                    this.layoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
                }
                if (!(this.popupViewWidth == 0 || this.layoutParams.width == this.popupViewWidth)) {
                    this.layoutParams.width = this.popupViewWidth;
                }
                if (!(this.popupViewHeight == 0 || this.layoutParams.height == this.popupViewHeight)) {
                    this.layoutParams.height = this.popupViewHeight;
                }
            }
            return inflate;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void preMeasurePopupView(View view, int i, int i2) {
        if (view != null) {
            int i3 = 0;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(i, 0), i == -2 ? 0 : 1073741824);
            int max = Math.max(i, i2);
            if (i2 != -2) {
                i3 = 1073741824;
            }
            view.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(max, i3));
            this.preMeasureWidth = view.getMeasuredWidth();
            this.preMeasureHeight = view.getMeasuredHeight();
            view.setFocusableInTouchMode(true);
        }
    }

    void checkAndSetGravity(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null && this.popupGravity == 0) {
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                this.popupGravity = ((LinearLayout.LayoutParams) layoutParams).gravity;
            } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                this.popupGravity = ((FrameLayout.LayoutParams) layoutParams).gravity;
            }
        }
    }

    void startShowAnimate(int i, int i2) {
        if (getShowAnimation(i, i2) == null) {
            getShowAnimator(i, i2);
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        sendEvent(obtain);
        Animation animation = this.mShowAnimation;
        if (animation != null) {
            animation.cancel();
            this.mPopupWindow.mDisplayAnimateView.startAnimation(this.mShowAnimation);
            return;
        }
        Animator animator = this.mShowAnimator;
        if (animator != null) {
            animator.setTarget(this.mPopupWindow.getDisplayAnimateView());
            this.mShowAnimator.cancel();
            this.mShowAnimator.start();
        }
    }

    void startDismissAnimate(int i, int i2) {
        if (getDismissAnimation(i, i2) == null) {
            getDismissAnimator(i, i2);
        }
        Animation animation = this.mDismissAnimation;
        if (animation != null) {
            animation.cancel();
            this.mPopupWindow.mDisplayAnimateView.startAnimation(this.mDismissAnimation);
            BasePopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
            if (onDismissListener != null) {
                onDismissListener.onDismissAnimationStart();
            }
            setFlag(8388608, true);
            return;
        }
        Animator animator = this.mDismissAnimator;
        if (animator != null) {
            animator.setTarget(this.mPopupWindow.getDisplayAnimateView());
            this.mDismissAnimator.cancel();
            this.mDismissAnimator.start();
            BasePopupWindow.OnDismissListener onDismissListener2 = this.mOnDismissListener;
            if (onDismissListener2 != null) {
                onDismissListener2.onDismissAnimationStart();
            }
            setFlag(8388608, true);
        }
    }

    Animation getShowAnimation(int i, int i2) {
        if (this.mShowAnimation == null) {
            this.mShowAnimation = this.mPopupWindow.onCreateShowAnimation(i, i2);
            Animation animation = this.mShowAnimation;
            if (animation != null) {
                this.showDuration = PopupUtils.getAnimationDuration(animation, 0L);
                setToBlur(this.mBlurOption);
            }
        }
        return this.mShowAnimation;
    }

    Animator getShowAnimator(int i, int i2) {
        if (this.mShowAnimator == null) {
            this.mShowAnimator = this.mPopupWindow.onCreateShowAnimator(i, i2);
            Animator animator = this.mShowAnimator;
            if (animator != null) {
                this.showDuration = PopupUtils.getAnimatorDuration(animator, 0L);
                setToBlur(this.mBlurOption);
            }
        }
        return this.mShowAnimator;
    }

    Animation getDismissAnimation(int i, int i2) {
        if (this.mDismissAnimation == null) {
            this.mDismissAnimation = this.mPopupWindow.onCreateDismissAnimation(i, i2);
            Animation animation = this.mDismissAnimation;
            if (animation != null) {
                this.dismissDuration = PopupUtils.getAnimationDuration(animation, 0L);
                setToBlur(this.mBlurOption);
            }
        }
        return this.mDismissAnimation;
    }

    Animator getDismissAnimator(int i, int i2) {
        if (this.mDismissAnimator == null) {
            this.mDismissAnimator = this.mPopupWindow.onCreateDismissAnimator(i, i2);
            Animator animator = this.mDismissAnimator;
            if (animator != null) {
                this.dismissDuration = PopupUtils.getAnimatorDuration(animator, 0L);
                setToBlur(this.mBlurOption);
            }
        }
        return this.mDismissAnimator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setToBlur(PopupBlurOption popupBlurOption) {
        this.mBlurOption = popupBlurOption;
        if (popupBlurOption != null) {
            if (popupBlurOption.getBlurInDuration() <= 0) {
                long j = this.showDuration;
                if (j > 0) {
                    popupBlurOption.setBlurInDuration(j);
                }
            }
            if (popupBlurOption.getBlurOutDuration() <= 0) {
                long j2 = this.dismissDuration;
                if (j2 > 0) {
                    popupBlurOption.setBlurOutDuration(j2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setShowAnimation(Animation animation) {
        Animation animation2 = this.mShowAnimation;
        if (animation2 != animation) {
            if (animation2 != null) {
                animation2.cancel();
            }
            this.mShowAnimation = animation;
            this.showDuration = PopupUtils.getAnimationDuration(this.mShowAnimation, 0L);
            setToBlur(this.mBlurOption);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setShowAnimator(Animator animator) {
        Animator animator2;
        if (this.mShowAnimation == null && (animator2 = this.mShowAnimator) != animator) {
            if (animator2 != null) {
                animator2.cancel();
            }
            this.mShowAnimator = animator;
            this.showDuration = PopupUtils.getAnimatorDuration(this.mShowAnimator, 0L);
            setToBlur(this.mBlurOption);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDismissAnimation(Animation animation) {
        Animation animation2 = this.mDismissAnimation;
        if (animation2 != animation) {
            if (animation2 != null) {
                animation2.cancel();
            }
            this.mDismissAnimation = animation;
            this.dismissDuration = PopupUtils.getAnimationDuration(this.mDismissAnimation, 0L);
            setToBlur(this.mBlurOption);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDismissAnimator(Animator animator) {
        Animator animator2;
        if (this.mDismissAnimation == null && (animator2 = this.mDismissAnimator) != animator) {
            if (animator2 != null) {
                animator2.cancel();
            }
            this.mDismissAnimator = animator;
            this.dismissDuration = PopupUtils.getAnimatorDuration(this.mDismissAnimator, 0L);
            setToBlur(this.mBlurOption);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setPopupViewWidth(int i) {
        if (i != 0) {
            getLayoutParams().width = i;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setPopupViewHeight(int i) {
        if (i != 0) {
            getLayoutParams().height = i;
        }
        return this;
    }

    int getPreMeasureWidth() {
        return this.preMeasureWidth;
    }

    int getPreMeasureHeight() {
        return this.preMeasureHeight;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isPopupFadeEnable() {
        return (this.flag & 128) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isWithAnchor() {
        return (this.flag & 512) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isFitsizable() {
        return (this.flag & 4096) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper withAnchor(boolean z) {
        setFlag(512, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setShowLocation(int i, int i2) {
        this.mAnchorViewBound.set(i, i2, i + 1, i2 + 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getPopupGravity() {
        return Gravity.getAbsoluteGravity(this.popupGravity, this.layoutDirection);
    }

    BasePopupHelper setLayoutDirection(int i) {
        this.layoutDirection = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setPopupGravity(BasePopupWindow.GravityMode gravityMode, int i) {
        setPopupGravityMode(gravityMode, gravityMode);
        this.popupGravity = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setPopupGravityMode(BasePopupWindow.GravityMode gravityMode, BasePopupWindow.GravityMode gravityMode2) {
        this.horizontalGravityMode = gravityMode;
        this.verticalGravityMode = gravityMode2;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getOffsetX() {
        return this.offsetX;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getOffsetY() {
        return this.offsetY;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isAutoShowInputMethod() {
        return (this.flag & 1024) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isAutoLocatePopup() {
        return (this.flag & 256) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isOutSideDismiss() {
        return (this.flag & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isOutSideTouchable() {
        return (this.flag & 2) != 0;
    }

    BasePopupHelper getAnchorLocation(View view) {
        if (view == null) {
            return this;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.mAnchorViewBound.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
        return this;
    }

    public Rect getAnchorViewBound() {
        return this.mAnchorViewBound;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isBackPressEnable() {
        return (this.flag & 4) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isOverlayStatusbar() {
        return (this.flag & 8) != 0;
    }

    boolean isOverlayNavigationBar() {
        return (this.flag & 32) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void refreshNavigationBarBounds() {
        PopupUiUtils.getNavigationBarBounds(this.navigationBarBounds, this.mPopupWindow.getContext());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getNavigationBarSize() {
        return Math.min(this.navigationBarBounds.width(), this.navigationBarBounds.height());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getNavigationBarGravity() {
        return PopupUiUtils.getNavigationBarGravity(this.navigationBarBounds);
    }

    public int getCutoutGravity() {
        getSafeInsetBounds(this.cutoutSafeRect);
        Rect rect = this.cutoutSafeRect;
        if (rect.left > 0) {
            return 3;
        }
        if (rect.top > 0) {
            return 48;
        }
        if (rect.right > 0) {
            return 5;
        }
        return rect.bottom > 0 ? 80 : 0;
    }

    void getSafeInsetBounds(Rect rect) {
        if (rect != null) {
            if (Build.VERSION.SDK_INT < 28) {
                rect.setEmpty();
                return;
            }
            try {
                DisplayCutout displayCutout = this.mPopupWindow.getContext().getWindow().getDecorView().getRootWindowInsets().getDisplayCutout();
                if (displayCutout == null) {
                    rect.setEmpty();
                } else {
                    rect.set(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                }
            } catch (Exception e) {
                PopupLog.e(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper overlayStatusbar(boolean z) {
        if (!z && PopupUiUtils.isActivityFullScreen(this.mPopupWindow.getContext())) {
            Log.e("BasePopupWindow", "setOverlayStatusbar: 全屏Activity下没有StatusBar，此处不能设置为false");
            z = true;
        }
        setFlag(8, z);
        if (!z) {
            this.lastOverLayStatusBarMode = this.overlayStatusBarMode;
            this.overlayStatusBarMode = 0;
        } else {
            this.overlayStatusBarMode = this.lastOverLayStatusBarMode;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setOverlayStatusbarMode(int i) {
        if (!isOverlayStatusbar()) {
            this.lastOverLayStatusBarMode = i;
        } else {
            this.overlayStatusBarMode = i;
            this.lastOverLayStatusBarMode = i;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper overlayNavigationBar(boolean z) {
        setFlag(32, z);
        if (!z) {
            this.lastOverlayNavigationBarMode = this.overlayNavigationBarMode;
            this.overlayNavigationBarMode = 0;
        } else {
            this.overlayNavigationBarMode = this.lastOverlayNavigationBarMode;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setOverlayNavigationBarMode(int i) {
        if (!isOverlayNavigationBar()) {
            this.lastOverlayNavigationBarMode = i;
        } else {
            this.overlayNavigationBarMode = i;
            this.lastOverlayNavigationBarMode = i;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PopupBlurOption getBlurOption() {
        return this.mBlurOption;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Drawable getPopupBackground() {
        return this.mBackgroundDrawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setPopupBackground(Drawable drawable) {
        this.mBackgroundDrawable = drawable;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isAlignBackground() {
        return (this.flag & 2048) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setAlignBackgound(boolean z) {
        setFlag(2048, z);
        if (!z) {
            setAlignBackgroundGravity(0);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getAlignBackgroundGravity() {
        if (isAlignBackground() && this.alignBackgroundGravity == 0) {
            this.alignBackgroundGravity = 48;
        }
        return this.alignBackgroundGravity;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setAlignBackgroundGravity(int i) {
        this.alignBackgroundGravity = i;
        return this;
    }

    BasePopupHelper setForceAdjustKeyboard(boolean z) {
        setFlag(1048576, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isAllowToBlur() {
        PopupBlurOption popupBlurOption = this.mBlurOption;
        return popupBlurOption != null && popupBlurOption.isAllowToBlur();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isClipChildren() {
        return (this.flag & 16) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public ViewGroup.MarginLayoutParams getLayoutParams() {
        if (this.layoutParams == null) {
            int i = this.popupViewWidth;
            if (i == 0) {
                i = -1;
            }
            int i2 = this.popupViewHeight;
            if (i2 == 0) {
                i2 = -2;
            }
            this.layoutParams = new ViewGroup.MarginLayoutParams(i, i2);
        }
        if (this.layoutParams.width > 0) {
            if (this.minWidth > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = this.layoutParams;
                marginLayoutParams.width = Math.max(marginLayoutParams.width, this.minWidth);
            }
            if (this.maxWidth > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = this.layoutParams;
                marginLayoutParams2.width = Math.min(marginLayoutParams2.width, this.maxWidth);
            }
        }
        if (this.layoutParams.height > 0) {
            if (this.minHeight > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = this.layoutParams;
                marginLayoutParams3.height = Math.max(marginLayoutParams3.height, this.minHeight);
            }
            if (this.maxHeight > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = this.layoutParams;
                marginLayoutParams4.height = Math.min(marginLayoutParams4.height, this.maxHeight);
            }
        }
        return this.layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getShowCount() {
        return showCount;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setContentRootId(View view) {
        if (view == null) {
            return this;
        }
        if (view.getId() == -1) {
            view.setId(CONTENT_VIEW_ID);
        }
        this.contentRootId = view.getId();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSoftInputMode() {
        return this.mSoftInputMode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View getBackgroundView() {
        return this.mBackgroundView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper setBackgroundView(View view) {
        this.mBackgroundView = view;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMaxWidth() {
        return this.maxWidth;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMaxHeight() {
        return this.maxHeight;
    }

    ShowMode getShowMode() {
        return this.mShowMode;
    }

    BasePopupHelper setShowMode(ShowMode showMode) {
        this.mShowMode = showMode;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMinWidth() {
        return this.minWidth;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMinHeight() {
        return this.minHeight;
    }

    boolean isResizeable() {
        return (this.flag & 4096) != 0;
    }

    public BasePopupHelper linkTo(View view) {
        if (view == null) {
            LinkedViewLayoutChangeListenerWrapper linkedViewLayoutChangeListenerWrapper = this.mLinkedViewLayoutChangeListenerWrapper;
            if (linkedViewLayoutChangeListenerWrapper != null) {
                linkedViewLayoutChangeListenerWrapper.detach();
                this.mLinkedViewLayoutChangeListenerWrapper = null;
            }
            this.mLinkedTarget = null;
            return this;
        }
        this.mLinkedTarget = view;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isSyncMaskAnimationDuration() {
        return (this.flag & 16777216) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isAlignAnchorWidth() {
        if (!isWithAnchor()) {
            return false;
        }
        InnerShowInfo innerShowInfo = this.mShowInfo;
        return (innerShowInfo == null || !innerShowInfo.positionMode) && (this.flag & BasePopupFlag.AS_WIDTH_AS_ANCHOR) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isAlignAnchorHeight() {
        if (!isWithAnchor()) {
            return false;
        }
        InnerShowInfo innerShowInfo = this.mShowInfo;
        return (innerShowInfo == null || !innerShowInfo.positionMode) && (this.flag & BasePopupFlag.AS_HEIGHT_AS_ANCHOR) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void prepare(View view, boolean z) {
        InnerShowInfo innerShowInfo = this.mShowInfo;
        if (innerShowInfo == null) {
            this.mShowInfo = new InnerShowInfo(view, z);
        } else {
            innerShowInfo.mAnchorView = view;
            innerShowInfo.positionMode = z;
        }
        if (z) {
            setShowMode(ShowMode.POSITION);
        } else {
            setShowMode(view == null ? ShowMode.SCREEN : ShowMode.RELATIVE_TO_ANCHOR);
        }
        getAnchorLocation(view);
        applyToPopupWindow();
    }

    private void applyToPopupWindow() {
        PopupWindowProxy popupWindowProxy;
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow != null && (popupWindowProxy = basePopupWindow.mPopupWindowProxy) != null) {
            popupWindowProxy.setSoftInputMode(this.mSoftInputMode);
            this.mPopupWindow.mPopupWindowProxy.setAnimationStyle(this.animationStyleRes);
            this.mPopupWindow.mPopupWindowProxy.setTouchable((this.flag & BasePopupFlag.TOUCHABLE) != 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onDismiss() {
        int i = Build.VERSION.SDK_INT;
        if (i == 21 || i == 22) {
            showCount--;
            showCount = Math.max(0, showCount);
        }
        if (isAutoShowInputMethod()) {
            KeyboardUtils.close(this.mPopupWindow.getContext());
        }
        LinkedViewLayoutChangeListenerWrapper linkedViewLayoutChangeListenerWrapper = this.mLinkedViewLayoutChangeListenerWrapper;
        if (linkedViewLayoutChangeListenerWrapper != null) {
            linkedViewLayoutChangeListenerWrapper.detach();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setFlag(int i, boolean z) {
        if (!z) {
            this.flag = (i ^ (-1)) & this.flag;
            return;
        }
        this.flag |= i;
        if (i == 256) {
            this.flag |= 512;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean onDispatchKeyEvent(KeyEvent keyEvent) {
        BasePopupWindow.KeyEventListener keyEventListener = this.mKeyEventListener;
        if (keyEventListener == null || !keyEventListener.onKey(keyEvent)) {
            return this.mPopupWindow.onDispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.mPopupWindow.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.mPopupWindow.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean onBackPressed() {
        return this.mPopupWindow.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean onOutSideTouch() {
        return this.mPopupWindow.onOutSideTouch();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onShow() {
        prepareShow();
        if ((this.flag & 4194304) == 0) {
            if (this.mShowAnimation == null || this.mShowAnimator == null) {
                this.mPopupWindow.mDisplayAnimateView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper.3
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        BasePopupHelper.this.mPopupWindow.mDisplayAnimateView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        BasePopupHelper basePopupHelper = BasePopupHelper.this;
                        basePopupHelper.startShowAnimate(basePopupHelper.mPopupWindow.mDisplayAnimateView.getWidth(), BasePopupHelper.this.mPopupWindow.mDisplayAnimateView.getHeight());
                    }
                });
            } else {
                startShowAnimate(this.mPopupWindow.mDisplayAnimateView.getWidth(), this.mPopupWindow.mDisplayAnimateView.getHeight());
            }
            int i = Build.VERSION.SDK_INT;
            if (i == 21 || i == 22) {
                showCount++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onAttachToWindow() {
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow != null) {
            basePopupWindow.onShowing();
        }
        BasePopupWindow.OnPopupWindowShowListener onPopupWindowShowListener = this.mOnPopupWindowShowListener;
        if (onPopupWindowShowListener != null) {
            onPopupWindowShowListener.onShowing();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onPopupLayout(@NonNull Rect rect, @NonNull Rect rect2) {
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow != null) {
            basePopupWindow.onPopupLayout(rect, rect2);
        }
    }

    private void prepareShow() {
        if (this.mGlobalLayoutListener == null) {
            this.mGlobalLayoutListener = KeyboardUtils.observerKeyboardChange(this.mPopupWindow.getContext(), new KeyboardUtils.OnKeyboardChangeListener() { // from class: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper.4
                @Override // com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils.OnKeyboardChangeListener
                public void onKeyboardChange(Rect rect, boolean z) {
                    BasePopupHelper.this.onKeyboardChange(rect, z);
                    if (!BasePopupHelper.this.mPopupWindow.isShowing()) {
                        PopupUiUtils.safeRemoveGlobalLayoutListener(BasePopupHelper.this.mPopupWindow.getContext().getWindow().getDecorView(), BasePopupHelper.this.mGlobalLayoutListener);
                    }
                }
            });
        }
        PopupUiUtils.safeAddGlobalLayoutListener(this.mPopupWindow.getContext().getWindow().getDecorView(), this.mGlobalLayoutListener);
        View view = this.mLinkedTarget;
        if (view != null) {
            if (this.mLinkedViewLayoutChangeListenerWrapper == null) {
                this.mLinkedViewLayoutChangeListenerWrapper = new LinkedViewLayoutChangeListenerWrapper(view);
            }
            if (!this.mLinkedViewLayoutChangeListenerWrapper.isAdded) {
                this.mLinkedViewLayoutChangeListenerWrapper.attach();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void dismiss(boolean z) {
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow != null && basePopupWindow.onBeforeDismissInternal(this.mOnDismissListener) && this.mPopupWindow.mDisplayAnimateView != null) {
            if (!z || (this.flag & 8388608) == 0) {
                Message message = BasePopupEvent.getMessage(2);
                if (z) {
                    startDismissAnimate(this.mPopupWindow.mDisplayAnimateView.getWidth(), this.mPopupWindow.mDisplayAnimateView.getHeight());
                    message.arg1 = 1;
                    this.mPopupWindow.mDisplayAnimateView.removeCallbacks(this.dismissAnimationDelayRunnable);
                    this.mPopupWindow.mDisplayAnimateView.postDelayed(this.dismissAnimationDelayRunnable, Math.max(this.dismissDuration, 0L));
                } else {
                    message.arg1 = 0;
                    this.mPopupWindow.superDismiss();
                }
                BasePopupUnsafe.StackFetcher.remove(this.mPopupWindow);
                sendEvent(message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void forceDismiss() {
        Animation animation = this.mDismissAnimation;
        if (animation != null) {
            animation.cancel();
        }
        Animator animator = this.mDismissAnimator;
        if (animator != null) {
            animator.cancel();
        }
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow != null) {
            KeyboardUtils.close(basePopupWindow.getContext());
        }
        Runnable runnable = this.dismissAnimationDelayRunnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils.OnKeyboardChangeListener
    public void onKeyboardChange(Rect rect, boolean z) {
        KeyboardUtils.OnKeyboardChangeListener onKeyboardChangeListener = this.mKeyboardStateChangeListener;
        if (onKeyboardChangeListener != null) {
            onKeyboardChangeListener.onKeyboardChange(rect, z);
        }
        KeyboardUtils.OnKeyboardChangeListener onKeyboardChangeListener2 = this.mUserKeyboardStateChangeListener;
        if (onKeyboardChangeListener2 != null) {
            onKeyboardChangeListener2.onKeyboardChange(rect, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void update(View view, boolean z) {
        if (this.mPopupWindow.isShowing() && this.mPopupWindow.mContentView != null) {
            prepare(view, z);
            this.mPopupWindow.mPopupWindowProxy.update();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onUpdate() {
        InnerShowInfo innerShowInfo = this.mShowInfo;
        if (innerShowInfo != null) {
            View view = innerShowInfo.mAnchorView;
            if (view == null) {
                view = null;
            }
            prepare(view, this.mShowInfo.positionMode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void dispatchOutSideEvent(MotionEvent motionEvent) {
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (basePopupWindow != null) {
            basePopupWindow.dispatchOutSideEvent(motionEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes11.dex */
    public static class InnerShowInfo {
        View mAnchorView;
        boolean positionMode;

        InnerShowInfo(View view, boolean z) {
            this.mAnchorView = view;
            this.positionMode = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes11.dex */
    public class LinkedViewLayoutChangeListenerWrapper implements ViewTreeObserver.OnPreDrawListener {
        private boolean hasChange;
        private boolean isAdded;
        private int lastHeight;
        private boolean lastShowState;
        private int lastVisible;
        private int lastWidth;
        private float lastX;
        private float lastY;
        private View mTarget;
        Rect lastLocationRect = new Rect();
        Rect newLocationRect = new Rect();

        public LinkedViewLayoutChangeListenerWrapper(View view) {
            this.mTarget = view;
        }

        void attach() {
            View view = this.mTarget;
            if (view != null && !this.isAdded) {
                view.getGlobalVisibleRect(this.lastLocationRect);
                refreshViewParams();
                this.mTarget.getViewTreeObserver().addOnPreDrawListener(this);
                this.isAdded = true;
            }
        }

        void detach() {
            View view = this.mTarget;
            if (view != null && this.isAdded) {
                try {
                    view.getViewTreeObserver().removeOnPreDrawListener(this);
                } catch (Exception unused) {
                }
                this.isAdded = false;
            }
        }

        void refreshViewParams() {
            View view = this.mTarget;
            if (view != null) {
                float x = view.getX();
                float y = this.mTarget.getY();
                int width = this.mTarget.getWidth();
                int height = this.mTarget.getHeight();
                int visibility = this.mTarget.getVisibility();
                boolean isShown = this.mTarget.isShown();
                this.hasChange = !(x == this.lastX && y == this.lastY && width == this.lastWidth && height == this.lastHeight && visibility == this.lastVisible) && this.isAdded;
                if (!this.hasChange) {
                    this.mTarget.getGlobalVisibleRect(this.newLocationRect);
                    if (!this.newLocationRect.equals(this.lastLocationRect)) {
                        this.lastLocationRect.set(this.newLocationRect);
                        if (!handleShowChange(this.mTarget, this.lastShowState, isShown)) {
                            this.hasChange = true;
                        }
                    }
                }
                this.lastX = x;
                this.lastY = y;
                this.lastWidth = width;
                this.lastHeight = height;
                this.lastVisible = visibility;
                this.lastShowState = isShown;
            }
        }

        private boolean handleShowChange(View view, boolean z, boolean z2) {
            if (!z || z2) {
                if (!z && z2 && !BasePopupHelper.this.mPopupWindow.isShowing()) {
                    BasePopupHelper.this.mPopupWindow.tryToShowPopup(view, false);
                    return true;
                }
            } else if (BasePopupHelper.this.mPopupWindow.isShowing()) {
                BasePopupHelper.this.dismiss(false);
                return true;
            }
            return false;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (this.mTarget == null) {
                return true;
            }
            refreshViewParams();
            if (this.hasChange) {
                BasePopupHelper.this.update(this.mTarget, false);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public static Activity findActivity(Object obj) {
        return findActivity(obj, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public static Activity findActivity(Object obj, boolean z) {
        Activity activity;
        if (obj instanceof Context) {
            activity = PopupUtils.getActivity((Context) obj);
        } else if (obj instanceof Fragment) {
            activity = ((Fragment) obj).getActivity();
        } else {
            activity = obj instanceof Dialog ? PopupUtils.getActivity(((Dialog) obj).getContext()) : null;
        }
        return (activity != null || !z) ? activity : BasePopupSDK.getInstance().getTopActivity();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static View findDecorView(Object r2) {
        /*
            boolean r0 = r2 instanceof android.app.Dialog
            r1 = 0
            if (r0 == 0) goto L_0x000e
            android.app.Dialog r2 = (android.app.Dialog) r2
            android.view.Window r2 = r2.getWindow()
        L_0x000b:
            r0 = r2
            r2 = r1
            goto L_0x004c
        L_0x000e:
            boolean r0 = r2 instanceof androidx.fragment.app.DialogFragment
            if (r0 == 0) goto L_0x0028
            androidx.fragment.app.DialogFragment r2 = (androidx.fragment.app.DialogFragment) r2
            android.app.Dialog r0 = r2.getDialog()
            if (r0 != 0) goto L_0x001f
            android.view.View r2 = r2.getView()
            goto L_0x0032
        L_0x001f:
            android.app.Dialog r2 = r2.getDialog()
            android.view.Window r2 = r2.getWindow()
            goto L_0x000b
        L_0x0028:
            boolean r0 = r2 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L_0x0034
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            android.view.View r2 = r2.getView()
        L_0x0032:
            r0 = r1
            goto L_0x004c
        L_0x0034:
            boolean r0 = r2 instanceof android.content.Context
            if (r0 == 0) goto L_0x004a
            android.content.Context r2 = (android.content.Context) r2
            android.app.Activity r2 = com.slzhibo.library.ui.view.widget.pop.util.PopupUtils.getActivity(r2)
            if (r2 != 0) goto L_0x0042
            r2 = r1
            goto L_0x0032
        L_0x0042:
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r2 = r2.findViewById(r0)
            goto L_0x0032
        L_0x004a:
            r2 = r1
            r0 = r2
        L_0x004c:
            if (r2 == 0) goto L_0x004f
            return r2
        L_0x004f:
            if (r0 != 0) goto L_0x0052
            goto L_0x0056
        L_0x0052:
            android.view.View r1 = r0.getDecorView()
        L_0x0056:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper.findDecorView(java.lang.Object):android.view.View");
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.ClearMemoryObject
    public void clear(boolean z) {
        View view;
        BasePopupWindow basePopupWindow = this.mPopupWindow;
        if (!(basePopupWindow == null || (view = basePopupWindow.mDisplayAnimateView) == null)) {
            view.removeCallbacks(this.dismissAnimationDelayRunnable);
        }
        WeakHashMap<Object, BasePopupEvent.EventObserver> weakHashMap = this.eventObserverMap;
        if (weakHashMap != null) {
            weakHashMap.clear();
        }
        Animation animation = this.mShowAnimation;
        if (animation != null) {
            animation.cancel();
            this.mShowAnimation.setAnimationListener(null);
        }
        Animation animation2 = this.mDismissAnimation;
        if (animation2 != null) {
            animation2.cancel();
            this.mDismissAnimation.setAnimationListener(null);
        }
        Animator animator = this.mShowAnimator;
        if (animator != null) {
            animator.cancel();
            this.mShowAnimator.removeAllListeners();
        }
        Animator animator2 = this.mDismissAnimator;
        if (animator2 != null) {
            animator2.cancel();
            this.mDismissAnimator.removeAllListeners();
        }
        PopupBlurOption popupBlurOption = this.mBlurOption;
        if (popupBlurOption != null) {
            popupBlurOption.clear();
        }
        InnerShowInfo innerShowInfo = this.mShowInfo;
        if (innerShowInfo != null) {
            innerShowInfo.mAnchorView = null;
        }
        if (this.mGlobalLayoutListener != null) {
            PopupUiUtils.safeRemoveGlobalLayoutListener(this.mPopupWindow.getContext().getWindow().getDecorView(), this.mGlobalLayoutListener);
        }
        LinkedViewLayoutChangeListenerWrapper linkedViewLayoutChangeListenerWrapper = this.mLinkedViewLayoutChangeListenerWrapper;
        if (linkedViewLayoutChangeListenerWrapper != null) {
            linkedViewLayoutChangeListenerWrapper.detach();
        }
        this.dismissAnimationDelayRunnable = null;
        this.mShowAnimation = null;
        this.mDismissAnimation = null;
        this.mShowAnimator = null;
        this.mDismissAnimator = null;
        this.eventObserverMap = null;
        this.mPopupWindow = null;
        this.mOnPopupWindowShowListener = null;
        this.mOnDismissListener = null;
        this.mOnBeforeShowCallback = null;
        this.mBlurOption = null;
        this.mBackgroundDrawable = null;
        this.mBackgroundView = null;
        this.mAutoShowInputEdittext = null;
        this.mKeyboardStateChangeListener = null;
        this.mShowInfo = null;
        this.mLinkedViewLayoutChangeListenerWrapper = null;
        this.mLinkedTarget = null;
        this.mGlobalLayoutListener = null;
        this.mUserKeyboardStateChangeListener = null;
        this.mKeyEventListener = null;
        this.keybaordAlignView = null;
    }
}
