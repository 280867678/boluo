package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.animation.Animator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import android.view.animation.Animation;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.ui.view.widget.pop.blur.PopupBlurOption;
import com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils;
import com.slzhibo.library.ui.view.widget.pop.util.animation.AnimationHelper;
import com.slzhibo.library.ui.view.widget.pop.util.animation.ScaleConfig;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class QuickPopupConfig implements BasePopupFlag, ClearMemoryObject {
    protected int contentViewLayoutid;
    volatile boolean destroyed;
    protected Animation mDismissAnimation;
    protected Animator mDismissAnimator;
    protected BasePopupWindow.OnDismissListener mDismissListener;
    protected BasePopupWindow.KeyEventListener mKeyEventListener;
    protected View mLinkedView;
    HashMap<Integer, Pair<View.OnClickListener, Boolean>> mListenersHolderMap;
    protected BasePopupWindow.OnBlurOptionInitListener mOnBlurOptionInitListener;
    protected KeyboardUtils.OnKeyboardChangeListener mOnKeyboardChangeListener;
    protected PopupBlurOption mPopupBlurOption;
    protected Animation mShowAnimation;
    protected Animator mShowAnimator;
    protected int maskOffsetX;
    protected int maskOffsetY;
    protected int maxHeight;
    protected int maxWidth;
    protected int minHeight;
    protected int minWidth;
    protected int offsetX;
    protected int offsetY;
    public int flag = BasePopupFlag.IDLE;
    protected int gravity = 17;
    protected int alignBackgroundGravity = 48;
    protected int overlayStatusBarMode = 805306368;
    protected int overlayNavigationBarMode = 268435456;
    protected Drawable background = new ColorDrawable(BasePopupWindow.DEFAULT_BACKGROUND_COLOR);

    public QuickPopupConfig() {
        if (Build.VERSION.SDK_INT == 23) {
            this.flag &= -129;
        }
    }

    public static QuickPopupConfig generateDefault() {
        return new QuickPopupConfig().withShowAnimation(AnimationHelper.asAnimation().withScale(ScaleConfig.CENTER).toShow()).withDismissAnimation(AnimationHelper.asAnimation().withScale(ScaleConfig.CENTER).toDismiss()).fadeInAndOut(Build.VERSION.SDK_INT != 23);
    }

    public QuickPopupConfig withShowAnimation(Animation animation) {
        this.mShowAnimation = animation;
        return this;
    }

    public QuickPopupConfig withDismissAnimation(Animation animation) {
        this.mDismissAnimation = animation;
        return this;
    }

    public QuickPopupConfig withShowAnimator(Animator animator) {
        this.mShowAnimator = animator;
        return this;
    }

    public QuickPopupConfig withDismissAnimator(Animator animator) {
        this.mDismissAnimator = animator;
        return this;
    }

    public QuickPopupConfig dismissListener(BasePopupWindow.OnDismissListener onDismissListener) {
        this.mDismissListener = onDismissListener;
        return this;
    }

    public QuickPopupConfig blurBackground(boolean z) {
        return blurBackground(z, null);
    }

    public QuickPopupConfig blurBackground(boolean z, BasePopupWindow.OnBlurOptionInitListener onBlurOptionInitListener) {
        setFlag(16384, z);
        this.mOnBlurOptionInitListener = onBlurOptionInitListener;
        return this;
    }

    public QuickPopupConfig withBlurOption(PopupBlurOption popupBlurOption) {
        this.mPopupBlurOption = popupBlurOption;
        return this;
    }

    public QuickPopupConfig withClick(int i, View.OnClickListener onClickListener) {
        return withClick(i, onClickListener, false);
    }

    public QuickPopupConfig withClick(int i, View.OnClickListener onClickListener, boolean z) {
        if (this.mListenersHolderMap == null) {
            this.mListenersHolderMap = new HashMap<>();
        }
        this.mListenersHolderMap.put(Integer.valueOf(i), Pair.create(onClickListener, Boolean.valueOf(z)));
        return this;
    }

    public QuickPopupConfig fadeInAndOut(boolean z) {
        setFlag(128, z);
        return this;
    }

    public QuickPopupConfig offsetX(int i) {
        this.offsetX = i;
        return this;
    }

    public QuickPopupConfig maskOffsetX(int i) {
        this.maskOffsetX = i;
        return this;
    }

    public QuickPopupConfig offsetY(int i) {
        this.offsetY = i;
        return this;
    }

    public QuickPopupConfig maskOffsetY(int i) {
        this.maskOffsetY = i;
        return this;
    }

    public QuickPopupConfig overlayStatusbarMode(int i) {
        this.overlayStatusBarMode = i;
        return this;
    }

    public QuickPopupConfig overlayNavigationBarMode(int i) {
        this.overlayNavigationBarMode = i;
        return this;
    }

    public QuickPopupConfig overlayStatusbar(boolean z) {
        if (!z) {
            this.flag &= -9;
        } else {
            this.flag |= 8;
        }
        return this;
    }

    public QuickPopupConfig overlayNavigationBar(boolean z) {
        if (!z) {
            this.flag &= -33;
        } else {
            this.flag |= 32;
        }
        return this;
    }

    public QuickPopupConfig alignBackground(boolean z) {
        setFlag(2048, z);
        return this;
    }

    public QuickPopupConfig alignBackgroundGravity(int i) {
        this.alignBackgroundGravity = i;
        return this;
    }

    public QuickPopupConfig autoLocated(boolean z) {
        setFlag(256, z);
        return this;
    }

    public QuickPopupConfig background(Drawable drawable) {
        this.background = drawable;
        return this;
    }

    public QuickPopupConfig backgroundColor(int i) {
        return background(new ColorDrawable(i));
    }

    public QuickPopupConfig gravity(int i) {
        this.gravity = i;
        return this;
    }

    public QuickPopupConfig clipChildren(boolean z) {
        setFlag(16, z);
        return this;
    }

    @Deprecated
    public QuickPopupConfig allowInterceptTouchEvent(boolean z) {
        setFlag(2, !z);
        return this;
    }

    public QuickPopupConfig outSideTouchable(boolean z) {
        setFlag(2, z);
        return this;
    }

    public QuickPopupConfig linkTo(View view) {
        this.mLinkedView = view;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public QuickPopupConfig contentViewLayoutid(int i) {
        this.contentViewLayoutid = i;
        return this;
    }

    @Deprecated
    public QuickPopupConfig dismissOnOutSideTouch(boolean z) {
        setFlag(1, z);
        return this;
    }

    public QuickPopupConfig minWidth(int i) {
        this.minWidth = i;
        return this;
    }

    public QuickPopupConfig maxWidth(int i) {
        this.maxWidth = i;
        return this;
    }

    public QuickPopupConfig minHeight(int i) {
        this.minHeight = i;
        return this;
    }

    public QuickPopupConfig maxHeight(int i) {
        this.maxHeight = i;
        return this;
    }

    public QuickPopupConfig backpressEnable(boolean z) {
        setFlag(4, z);
        return this;
    }

    public QuickPopupConfig fullScreen(boolean z) {
        setFlag(8, z);
        return this;
    }

    public QuickPopupConfig fitSize(boolean z) {
        setFlag(4096, z);
        return this;
    }

    public QuickPopupConfig outSideDismiss(boolean z) {
        setFlag(1, z);
        return this;
    }

    public QuickPopupConfig keyEventListener(BasePopupWindow.KeyEventListener keyEventListener) {
        this.mKeyEventListener = keyEventListener;
        return this;
    }

    public QuickPopupConfig keyBoardChangeListener(KeyboardUtils.OnKeyboardChangeListener onKeyboardChangeListener) {
        this.mOnKeyboardChangeListener = onKeyboardChangeListener;
        return this;
    }

    public Animation getShowAnimation() {
        return this.mShowAnimation;
    }

    public Animation getDismissAnimation() {
        return this.mDismissAnimation;
    }

    public Animator getShowAnimator() {
        return this.mShowAnimator;
    }

    public Animator getDismissAnimator() {
        return this.mDismissAnimator;
    }

    public PopupBlurOption getPopupBlurOption() {
        return this.mPopupBlurOption;
    }

    public int getOffsetX() {
        return this.offsetX;
    }

    public int getOffsetY() {
        return this.offsetY;
    }

    public HashMap<Integer, Pair<View.OnClickListener, Boolean>> getListenersHolderMap() {
        return this.mListenersHolderMap;
    }

    public BasePopupWindow.OnBlurOptionInitListener getOnBlurOptionInitListener() {
        return this.mOnBlurOptionInitListener;
    }

    public int getAlignBackgroundGravity() {
        return this.alignBackgroundGravity;
    }

    public BasePopupWindow.OnDismissListener getDismissListener() {
        return this.mDismissListener;
    }

    public Drawable getBackground() {
        return this.background;
    }

    public int getGravity() {
        return this.gravity;
    }

    public int getContentViewLayoutid() {
        return this.contentViewLayoutid;
    }

    public View getLinkedView() {
        return this.mLinkedView;
    }

    public int getMinWidth() {
        return this.minWidth;
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    public int getMinHeight() {
        return this.minHeight;
    }

    public int getMaxHeight() {
        return this.maxHeight;
    }

    private void setFlag(int i, boolean z) {
        if (!z) {
            this.flag = (i ^ (-1)) & this.flag;
            return;
        }
        this.flag = i | this.flag;
    }

    public int getMaskOffsetX() {
        return this.maskOffsetX;
    }

    public int getMaskOffsetY() {
        return this.maskOffsetY;
    }

    public int getOverlayStatusBarMode() {
        return this.overlayStatusBarMode;
    }

    public int getOverlayNavigationBarMode() {
        return this.overlayNavigationBarMode;
    }

    public KeyboardUtils.OnKeyboardChangeListener getOnKeyboardChangeListener() {
        return this.mOnKeyboardChangeListener;
    }

    public BasePopupWindow.KeyEventListener getKeyEventListener() {
        return this.mKeyEventListener;
    }

    public boolean isDestroyed() {
        return this.destroyed;
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.ClearMemoryObject
    public void clear(boolean z) {
        this.destroyed = true;
        PopupBlurOption popupBlurOption = this.mPopupBlurOption;
        if (popupBlurOption != null) {
            popupBlurOption.clear();
        }
        this.mShowAnimation = null;
        this.mDismissAnimation = null;
        this.mShowAnimator = null;
        this.mDismissAnimator = null;
        this.mDismissListener = null;
        this.mOnBlurOptionInitListener = null;
        this.background = null;
        this.mLinkedView = null;
        HashMap<Integer, Pair<View.OnClickListener, Boolean>> hashMap = this.mListenersHolderMap;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.mKeyEventListener = null;
        this.mOnKeyboardChangeListener = null;
        this.mListenersHolderMap = null;
    }
}
