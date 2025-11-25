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

/* loaded from: classes3.dex */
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
    public int flag = 151912637;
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
        QuickPopupConfig quickPopupConfig = new QuickPopupConfig();
        AnimationHelper.AnimationBuilder asAnimation = AnimationHelper.asAnimation();
        asAnimation.withScale(ScaleConfig.CENTER);
        quickPopupConfig.withShowAnimation(asAnimation.toShow());
        AnimationHelper.AnimationBuilder asAnimation2 = AnimationHelper.asAnimation();
        asAnimation2.withScale(ScaleConfig.CENTER);
        quickPopupConfig.withDismissAnimation(asAnimation2.toDismiss());
        quickPopupConfig.fadeInAndOut(Build.VERSION.SDK_INT != 23);
        return quickPopupConfig;
    }

    public QuickPopupConfig withShowAnimation(Animation animation) {
        this.mShowAnimation = animation;
        return this;
    }

    public QuickPopupConfig withDismissAnimation(Animation animation) {
        this.mDismissAnimation = animation;
        return this;
    }

    public QuickPopupConfig fadeInAndOut(boolean z) {
        setFlag(128, z);
        return this;
    }

    public QuickPopupConfig gravity(int i) {
        this.gravity = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public QuickPopupConfig contentViewLayoutid(int i) {
        this.contentViewLayoutid = i;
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
            this.flag = (~i) & this.flag;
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
