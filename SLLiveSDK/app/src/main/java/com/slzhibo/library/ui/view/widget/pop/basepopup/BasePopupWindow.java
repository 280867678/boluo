package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
//import android.arch.lifecycle.Lifecycle;
//import android.arch.lifecycle.LifecycleObserver;
//import android.arch.lifecycle.LifecycleOwner;
//import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
//import android.support.annotation.NonNull;
//import android.support.annotation.Nullable;
//import android.support.v4.app.Fragment;
import android.util.AndroidRuntimeException;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.PopupWindow;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;

import com.slzhibo.library.ui.view.widget.pop.basepopup.PopupWindowProxy;
import com.slzhibo.library.ui.view.widget.pop.blur.PopupBlurOption;
import com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

public abstract class BasePopupWindow implements PopupWindow.OnDismissListener, LifecycleObserver {
    public static int DEFAULT_BACKGROUND_COLOR = Color.parseColor("#8f000000");
    private boolean isDestroyed;
    private View mAnchorDecorView;
    View mContentView;
    Activity mContext;
    View mDisplayAnimateView;
    private final BasePopupHelper mHelper;
    PopupWindowProxy mPopupWindowProxy;
    Object ownerAnchorParent;
    boolean pendingPopupWindow;

    public enum GravityMode {
        RELATIVE_TO_ANCHOR,
        ALIGN_TO_ANCHOR_SIDE
    }

    public interface KeyEventListener {
        boolean onKey(KeyEvent keyEvent);
    }

    public interface OnBeforeShowCallback {
        boolean onBeforeShow(View view, View view2, boolean z);
    }

    public interface OnBlurOptionInitListener {
        void onCreateBlurOption(PopupBlurOption popupBlurOption);
    }

    public static abstract class OnDismissListener implements PopupWindow.OnDismissListener {
        public boolean onBeforeDismiss() {
            return true;
        }

        public void onDismissAnimationStart() {
        }
    }

    public interface OnPopupWindowShowListener {
        void onShowing();
    }

    public boolean onBeforeDismiss() {
        return true;
    }

    public boolean onBeforeShow() {
        return true;
    }

    /* access modifiers changed from: protected */
    public View onCreateAnimateView() {
        return null;
    }

    /* access modifiers changed from: package-private */
    public void onCreateConstructor(Object obj, int i, int i2) {
    }

    public abstract View onCreateContentView();

    /* access modifiers changed from: protected */
    public Animation onCreateDismissAnimation() {
        return null;
    }

    /* access modifiers changed from: protected */
    public Animator onCreateDismissAnimator() {
        return null;
    }

    /* access modifiers changed from: protected */
    public Animation onCreateShowAnimation() {
        return null;
    }

    /* access modifiers changed from: protected */
    public Animator onCreateShowAnimator() {
        return null;
    }

    public boolean onDispatchKeyEvent(KeyEvent keyEvent) {
        return false;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void onPopupLayout(@NonNull Rect rect, @NonNull Rect rect2) {
    }

    public void onShowing() {
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void onViewCreated(@NonNull View view) {
    }

    public void onWindowFocusChanged(View view, boolean z) {
    }

    public BasePopupWindow(Context context) {
        this(context, 0, 0);
    }

    public BasePopupWindow(Context context, int i, int i2) {
        this(context, i, i2, 0);
    }

    public BasePopupWindow(Fragment fragment) {
        this(fragment, 0, 0);
    }

    public BasePopupWindow(Fragment fragment, int i, int i2) {
        this(fragment, i, i2, 0);
    }

    public BasePopupWindow(Dialog dialog, int i, int i2) {
        this(dialog, i, i2, 0);
    }

    BasePopupWindow(Object obj, int i, int i2, int i3) {
        this.ownerAnchorParent = obj;
        Activity findActivity = BasePopupHelper.findActivity(obj);
        if (findActivity != null) {
            if (findActivity instanceof LifecycleOwner) {
                bindLifecycleOwner((LifecycleOwner) findActivity);
            } else {
                listenForLifeCycle(findActivity);
            }
            onCreateConstructor(obj, i, i2);
            this.mContext = findActivity;
            this.mHelper = new BasePopupHelper(this);
            initView(i, i2);
            return;
        }
        throw new NullPointerException();
    }

    public BasePopupWindow bindLifecycleOwner(LifecycleOwner lifecycleOwner) {
        if (getContext() instanceof LifecycleOwner) {
            ((LifecycleOwner) getContext()).getLifecycle().removeObserver(this);
        }
        lifecycleOwner.getLifecycle().addObserver(this);
        return this;
    }

    private void listenForLifeCycle(Activity activity) {
        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
            /* class com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow.AnonymousClass1 */

            public void onViewAttachedToWindow(View view) {
            }

            public void onViewDetachedFromWindow(View view) {
                view.removeOnAttachStateChangeListener(this);
                BasePopupWindow.this.onDestroy();
            }
        });
    }

    /* access modifiers changed from: package-private */
    public void initView(int i, int i2) {
        this.mContentView = onCreateContentView();
        this.mHelper.setContentRootId(this.mContentView);
        this.mDisplayAnimateView = onCreateAnimateView();
        if (this.mDisplayAnimateView == null) {
            this.mDisplayAnimateView = this.mContentView;
        }
        setWidth(i);
        setHeight(i2);
        this.mPopupWindowProxy = new PopupWindowProxy(new PopupWindowProxy.BasePopupContextWrapper(getContext(), this.mHelper));
        this.mPopupWindowProxy.setContentView(this.mContentView);
        this.mPopupWindowProxy.setOnDismissListener(this);
        setPopupAnimationStyle(0);
        View view = this.mContentView;
        if (view != null) {
            onViewCreated(view);
        }
    }

    /* access modifiers changed from: protected */
    public Animation onCreateShowAnimation(int i, int i2) {
        return onCreateShowAnimation();
    }

    /* access modifiers changed from: protected */
    public Animation onCreateDismissAnimation(int i, int i2) {
        return onCreateDismissAnimation();
    }

    /* access modifiers changed from: protected */
    public Animator onCreateShowAnimator(int i, int i2) {
        return onCreateShowAnimator();
    }

    /* access modifiers changed from: protected */
    public Animator onCreateDismissAnimator(int i, int i2) {
        return onCreateDismissAnimator();
    }

    public BasePopupWindow setPopupFadeEnable(boolean z) {
        this.mHelper.setFlag(128, z);
        return this;
    }

    public BasePopupWindow setPopupAnimationStyle(int i) {
        this.mHelper.animationStyleRes = i;
        return this;
    }

    public void showPopupWindow(View view) {
        if (checkPerformShow(view)) {
            if (view != null) {
                this.mHelper.withAnchor(true);
            }
            tryToShowPopup(view, false);
        }
    }

    /* access modifiers changed from: package-private */
    public void tryToShowPopup(View view, boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("CalledFromWrongThreadException");
        } else if (!isShowing() && this.mContentView != null) {
            if (this.isDestroyed) {
                onShowError(new IllegalAccessException("IllegalAccessException"));
                return;
            }
            View decorView = getDecorView();
            if (decorView == null) {
                onShowError(new NullPointerException());
            } else if (decorView.getWindowToken() == null) {
                onShowError(new IllegalStateException("IllegalStateException"));
                pendingPopupWindow(decorView, view, z);
            } else if (onBeforeShow()) {
                this.mHelper.prepare(view, z);
                try {
                    if (isShowing()) {
                        onShowError(new IllegalStateException("IllegalStateException"));
                        return;
                    }
                    this.mHelper.onShow();
                    this.mPopupWindowProxy.showAtLocation(decorView, 0, 0, 0);
                } catch (Exception e) {
                    e.printStackTrace();
                    superDismiss();
                    onShowError(e);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean onBeforeDismissInternal(@Nullable OnDismissListener onDismissListener) {
        boolean onBeforeDismiss = onBeforeDismiss();
        if (onDismissListener != null) {
            return onBeforeDismiss && onDismissListener.onBeforeDismiss();
        }
        return onBeforeDismiss;
    }

    /* access modifiers changed from: protected */
    public void onShowError(Exception exc) {
        PopupLog.e("BasePopupWindow", "onShowError: ", exc);
        onLogInternal(exc.getMessage());
    }

    @Nullable
    private View getDecorView() {
        this.mAnchorDecorView = BasePopupHelper.findDecorView(this.ownerAnchorParent);
        return this.mAnchorDecorView;
    }

    /* access modifiers changed from: package-private */
    public void dispatchOutSideEvent(MotionEvent motionEvent) {
        if (this.mHelper.isOutSideTouchable()) {
            WindowManagerProxy prevWindow = this.mPopupWindowProxy.prevWindow();
            if (prevWindow == null) {
                View view = this.mAnchorDecorView;
                if (view != null) {
                    view.getRootView().dispatchTouchEvent(motionEvent);
                } else {
                    this.mContext.getWindow().getDecorView().getRootView().dispatchTouchEvent(motionEvent);
                }
            } else {
                prevWindow.dispatchToDecorProxy(motionEvent);
            }
        }
    }

    private void pendingPopupWindow(@NonNull View view, @Nullable final View view2, final boolean z) {
        if (!this.pendingPopupWindow) {
            this.pendingPopupWindow = true;
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
                /* class com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow.AnonymousClass2 */

                public void onViewDetachedFromWindow(View view) {
                }

                public void onViewAttachedToWindow(View view) {
                    BasePopupWindow.this.pendingPopupWindow = false;
                    view.removeOnAttachStateChangeListener(this);
                    view.post(new Runnable() {
                        /* class com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow.AnonymousClass2.AnonymousClass1 */

                        public void run() {
//                            AnonymousClass2 r0 = AnonymousClass2.this;
                            BasePopupWindow.this.tryToShowPopup(view2, z);
                        }
                    });
                }
            });
        }
    }

    public BasePopupWindow setBackPressEnable(boolean z) {
        this.mHelper.setFlag(4, z);
        return this;
    }

    public View createPopupById(int i) {
        return this.mHelper.inflate(getContext(), i);
    }

    public <T extends View> T findViewById(int i) {
        View view = this.mContentView;
        if (view == null || i == 0) {
            return null;
        }
        return (T) view.findViewById(i);
    }

    @Deprecated
    public BasePopupWindow setPopupWindowFullScreen(boolean z) {
        return setOverlayStatusbar(z);
    }

    public BasePopupWindow setOverlayStatusbar(boolean z) {
        this.mHelper.overlayStatusbar(z);
        return this;
    }

    public BasePopupWindow setOverlayStatusbarMode(int i) {
        this.mHelper.setOverlayStatusbarMode(i);
        return this;
    }

    public BasePopupWindow setOverlayNavigationBar(boolean z) {
        this.mHelper.overlayNavigationBar(z);
        return this;
    }

    public BasePopupWindow setOverlayNavigationBarMode(int i) {
        this.mHelper.setOverlayNavigationBarMode(i);
        return this;
    }

    public BasePopupWindow setBackground(int i) {
        if (i == 0) {
            return setBackground((Drawable) null);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return setBackground(getContext().getDrawable(i));
        }
        return setBackground(getContext().getResources().getDrawable(i));
    }

    public BasePopupWindow setBackground(Drawable drawable) {
        this.mHelper.setPopupBackground(drawable);
        return this;
    }

    @SuppressLint("ResourceType")
    public BasePopupWindow setBlurBackgroundEnable(boolean z, OnBlurOptionInitListener onBlurOptionInitListener) {
        Activity context = getContext();
        if (context == null) {
            onLogInternal("无法配置默认模糊脚本，因为context不是activity");
            return this;
        }
        PopupBlurOption popupBlurOption = null;
        if (z) {
            popupBlurOption = new PopupBlurOption();
            popupBlurOption.setFullScreen(true);
            popupBlurOption.setBlurInDuration(-1);
            popupBlurOption.setBlurOutDuration(-1);
            if (onBlurOptionInitListener != null) {
                onBlurOptionInitListener.onCreateBlurOption(popupBlurOption);
            }
            View decorView = getDecorView();
            if (!(decorView instanceof ViewGroup) || decorView.getId() != 16908290) {
                popupBlurOption.setBlurView(decorView);
            } else {
                popupBlurOption.setBlurView(((ViewGroup) context.getWindow().getDecorView()).getChildAt(0));
                popupBlurOption.setFullScreen(true);
            }
        }
        return setBlurOption(popupBlurOption);
    }

    public BasePopupWindow setBlurOption(PopupBlurOption popupBlurOption) {
        this.mHelper.setToBlur(popupBlurOption);
        return this;
    }

    public boolean isShowing() {
        PopupWindowProxy popupWindowProxy = this.mPopupWindowProxy;
        if (popupWindowProxy == null) {
            return false;
        }
        return popupWindowProxy.isShowing();
    }

    public BasePopupWindow setOnDismissListener(OnDismissListener onDismissListener) {
        this.mHelper.mOnDismissListener = onDismissListener;
        return this;
    }

    public Activity getContext() {
        return this.mContext;
    }

    public View getDisplayAnimateView() {
        return this.mDisplayAnimateView;
    }

    public BasePopupWindow setOffsetX(int i) {
        this.mHelper.offsetX = i;
        return this;
    }

    public BasePopupWindow setMaskOffsetX(int i) {
        this.mHelper.maskOffsetX = i;
        return this;
    }

    public BasePopupWindow setOffsetY(int i) {
        this.mHelper.offsetY = i;
        return this;
    }

    public BasePopupWindow setMaskOffsetY(int i) {
        this.mHelper.maskOffsetY = i;
        return this;
    }

    public BasePopupWindow setPopupGravity(int i) {
        this.mHelper.popupGravity = i;
        return this;
    }

    public BasePopupWindow setPopupGravity(GravityMode gravityMode, int i) {
        this.mHelper.setPopupGravity(gravityMode, i);
        return this;
    }

    public BasePopupWindow setAutoLocatePopup(boolean z) {
        this.mHelper.setFlag(256, z);
        return this;
    }

    public BasePopupWindow setOutSideDismiss(boolean z) {
        this.mHelper.setFlag(1, z);
        return this;
    }

    public BasePopupWindow setOutSideTouchable(boolean z) {
        this.mHelper.setFlag(2, z);
        return this;
    }

    public BasePopupWindow setClipChildren(boolean z) {
        this.mHelper.setFlag(16, z);
        return this;
    }

    public BasePopupWindow setAlignBackground(boolean z) {
        this.mHelper.setAlignBackgound(z);
        return this;
    }

    public BasePopupWindow setAlignBackgroundGravity(int i) {
        this.mHelper.setAlignBackgroundGravity(i);
        return this;
    }

    public BasePopupWindow linkTo(View view) {
        this.mHelper.linkTo(view);
        return this;
    }

    public BasePopupWindow setWidth(int i) {
        this.mHelper.setPopupViewWidth(i);
        return this;
    }

    public BasePopupWindow setHeight(int i) {
        this.mHelper.setPopupViewHeight(i);
        return this;
    }

    public BasePopupWindow setMaxWidth(int i) {
        this.mHelper.maxWidth = i;
        return this;
    }

    public BasePopupWindow setMaxHeight(int i) {
        this.mHelper.maxHeight = i;
        return this;
    }

    public BasePopupWindow setMinWidth(int i) {
        this.mHelper.minWidth = i;
        return this;
    }

    public BasePopupWindow setMinHeight(int i) {
        this.mHelper.minHeight = i;
        return this;
    }

    public BasePopupWindow setOnKeyboardChangeListener(KeyboardUtils.OnKeyboardChangeListener onKeyboardChangeListener) {
        this.mHelper.mUserKeyboardStateChangeListener = onKeyboardChangeListener;
        return this;
    }

    public BasePopupWindow setKeyEventListener(KeyEventListener keyEventListener) {
        this.mHelper.mKeyEventListener = keyEventListener;
        return this;
    }

    /* access modifiers changed from: package-private */
    public void superDismiss() {
        try {
            this.mPopupWindowProxy.superDismiss();
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            this.mHelper.onDismiss();
            throw th;
        }
        this.mHelper.onDismiss();
    }

    public void dismiss() {
        dismiss(true);
    }

    public void dismiss(boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("CalledFromWrongThreadException");
        } else if (isShowing() && this.mContentView != null) {
            this.mHelper.dismiss(z);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.isDestroyed = true;
        onLogInternal("onDestroy");
        this.mHelper.forceDismiss();
        PopupWindowProxy popupWindowProxy = this.mPopupWindowProxy;
        if (popupWindowProxy != null) {
            popupWindowProxy.clear(true);
        }
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null) {
            basePopupHelper.clear(true);
        }
        this.ownerAnchorParent = null;
        this.mAnchorDecorView = null;
        this.mPopupWindowProxy = null;
        this.mDisplayAnimateView = null;
        this.mContentView = null;
        this.mContext = null;
    }

    private boolean checkPerformShow(View view) {
        BasePopupHelper basePopupHelper = this.mHelper;
        OnBeforeShowCallback onBeforeShowCallback = basePopupHelper.mOnBeforeShowCallback;
        boolean z = true;
        if (onBeforeShowCallback == null) {
            return true;
        }
        View view2 = this.mContentView;
        if (basePopupHelper.mShowAnimation == null && basePopupHelper.mShowAnimator == null) {
            z = false;
        }
        return onBeforeShowCallback.onBeforeShow(view2, view, z);
    }

    public boolean onBackPressed() {
        if (!this.mHelper.isBackPressEnable()) {
            return false;
        }
        dismiss();
        return true;
    }

    public boolean onOutSideTouch() {
        if (this.mHelper.isOutSideDismiss()) {
            dismiss();
            return true;
        } else return !this.mHelper.isOutSideTouchable();
    }

    public void onDismiss() {
        OnDismissListener onDismissListener = this.mHelper.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void onLogInternal(String str) {
        PopupLog.d("BasePopupWindow", str);
    }

    public static final class CalledFromWrongThreadException extends AndroidRuntimeException {
        public CalledFromWrongThreadException(String str) {
            super(str);
        }
    }
}
