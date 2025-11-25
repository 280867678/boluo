package com.slzhibo.library.ui.view.widget.pop.widget;

import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BaseLazyPopupWindow;
import com.slzhibo.library.ui.view.widget.pop.basepopup.QuickPopupConfig;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class QuickPopup extends BaseLazyPopupWindow {
    private QuickPopupConfig mConfig;

    public QuickPopup(Fragment fragment, int i, int i2, QuickPopupConfig quickPopupConfig) {
        super(fragment, i, i2);
        this.mConfig = quickPopupConfig;
        if (this.mConfig == null) {
            throw new NullPointerException("QuickPopupConfig must be not null!");
        }
    }

    public QuickPopup(Dialog dialog, int i, int i2, QuickPopupConfig quickPopupConfig) {
        super(dialog, i, i2);
        this.mConfig = quickPopupConfig;
        if (this.mConfig == null) {
            throw new NullPointerException("QuickPopupConfig must be not null!");
        }
    }

    public QuickPopup(Context context, int i, int i2, QuickPopupConfig quickPopupConfig) {
        super(context, i, i2);
        this.mConfig = quickPopupConfig;
        if (this.mConfig == null) {
            throw new NullPointerException("QuickPopupConfig must be not null!");
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public void onViewCreated(View view) {
        super.onViewCreated(view);
        applyConfigSetting(this.mConfig);
    }

    protected <C extends QuickPopupConfig> void applyConfigSetting(C c) {
        boolean z = false;
        if (c.getPopupBlurOption() != null) {
            setBlurOption(c.getPopupBlurOption());
        } else {
            setBlurBackgroundEnable((c.flag & 16384) != 0, c.getOnBlurOptionInitListener());
        }
        setPopupFadeEnable((c.flag & 128) != 0);
        applyClick();
        setOffsetX(c.getOffsetX());
        setOffsetY(c.getOffsetY());
        setMaskOffsetX(c.getMaskOffsetX());
        setMaskOffsetY(c.getMaskOffsetY());
        setClipChildren((c.flag & 16) != 0);
        setOutSideDismiss((c.flag & 1) != 0);
        setOutSideTouchable((c.flag & 2) != 0);
        setBackPressEnable((c.flag & 4) != 0);
        setPopupGravity(c.getGravity());
        setAlignBackground((c.flag & 2048) != 0);
        setAlignBackgroundGravity(c.getAlignBackgroundGravity());
        setAutoLocatePopup((c.flag & 256) != 0);
        setOverlayStatusbar((c.flag & 8) != 0);
        if ((c.flag & 32) != 0) {
            z = true;
        }
        setOverlayNavigationBar(z);
        setOverlayStatusbarMode(c.getOverlayStatusBarMode());
        setOverlayNavigationBarMode(c.getOverlayNavigationBarMode());
        setOnDismissListener(c.getDismissListener());
        setBackground(c.getBackground());
        linkTo(c.getLinkedView());
        setMinWidth(c.getMinWidth());
        setMaxWidth(c.getMaxWidth());
        setMinHeight(c.getMinHeight());
        setMaxHeight(c.getMaxHeight());
        setOnKeyboardChangeListener(c.getOnKeyboardChangeListener());
        setKeyEventListener(c.getKeyEventListener());
    }

    private void applyClick() {
        HashMap<Integer, Pair<View.OnClickListener, Boolean>> listenersHolderMap = this.mConfig.getListenersHolderMap();
        if (!(listenersHolderMap == null || listenersHolderMap.isEmpty())) {
            for (Map.Entry<Integer, Pair<View.OnClickListener, Boolean>> entry : listenersHolderMap.entrySet()) {
                int intValue = entry.getKey().intValue();
                final Pair<View.OnClickListener, Boolean> value = entry.getValue();
                View findViewById = findViewById(intValue);
                if (findViewById != null) {
                    if (((Boolean) value.second).booleanValue()) {
                        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.widget.pop.widget.QuickPopup.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                Object obj = value.first;
                                if (obj != null) {
                                    if (obj instanceof OnQuickPopupClickListenerWrapper) {
                                        ((OnQuickPopupClickListenerWrapper) obj).mQuickPopup = QuickPopup.this;
                                    }
                                    ((View.OnClickListener) value.first).onClick(view);
                                }
                                QuickPopup.this.dismiss();
                            }
                        });
                    } else {
                        findViewById.setOnClickListener((View.OnClickListener) value.first);
                    }
                }
            }
        }
    }

    @Nullable
    public QuickPopupConfig getConfig() {
        return this.mConfig;
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    protected Animation onCreateShowAnimation() {
        if (isConfigDestroyed()) {
            return null;
        }
        return this.mConfig.getShowAnimation();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    protected Animation onCreateDismissAnimation() {
        if (isConfigDestroyed()) {
            return null;
        }
        return this.mConfig.getDismissAnimation();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    protected Animator onCreateDismissAnimator() {
        if (isConfigDestroyed()) {
            return null;
        }
        return this.mConfig.getDismissAnimator();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    protected Animator onCreateShowAnimator() {
        if (isConfigDestroyed()) {
            return null;
        }
        return this.mConfig.getShowAnimator();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public View onCreateContentView() {
        if (isConfigDestroyed()) {
            return null;
        }
        return createPopupById(this.mConfig.getContentViewLayoutid());
    }

    boolean isConfigDestroyed() {
        QuickPopupConfig quickPopupConfig = this.mConfig;
        return quickPopupConfig == null || quickPopupConfig.isDestroyed();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public void onDestroy() {
        QuickPopupConfig quickPopupConfig = this.mConfig;
        if (quickPopupConfig != null) {
            quickPopupConfig.clear(true);
        }
        this.mConfig = null;
        super.onDestroy();
    }
}
