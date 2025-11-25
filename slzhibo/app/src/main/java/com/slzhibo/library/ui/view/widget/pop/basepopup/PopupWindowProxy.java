package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public class PopupWindowProxy extends PopupWindow implements ClearMemoryObject {
    private static final int FULL_SCREEN_FLAG = 5894;
    private static final String TAG = "PopupWindowProxy";
    private boolean isHandledFullScreen;
    BasePopupContextWrapper mBasePopupContextWrapper;
    private boolean oldFocusable = true;

    public PopupWindowProxy(BasePopupContextWrapper basePopupContextWrapper) {
        super(basePopupContextWrapper);
        this.mBasePopupContextWrapper = basePopupContextWrapper;
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable());
        setInputMethodMode(1);
    }

    @Override // android.widget.PopupWindow
    public void update() {
        try {
            this.mBasePopupContextWrapper.mWindowManagerProxy.update();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleFullScreenFocusable() {
        this.oldFocusable = isFocusable();
        setFocusable(false);
        this.isHandledFullScreen = true;
    }

    private void restoreFocusable() {
        updateFocusable(this.oldFocusable);
        setFocusable(this.oldFocusable);
        this.isHandledFullScreen = false;
    }

    void updateFocusable(boolean z) {
        WindowManagerProxy windowManagerProxy;
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null && (windowManagerProxy = basePopupContextWrapper.mWindowManagerProxy) != null) {
            windowManagerProxy.updateFocus(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updateFlag(int i, boolean z, int... iArr) {
        WindowManagerProxy windowManagerProxy;
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null && (windowManagerProxy = basePopupContextWrapper.mWindowManagerProxy) != null) {
            windowManagerProxy.updateFlag(i, z, iArr);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View view, int i, int i2, int i3) {
        Activity activity;
        if (!isShowing() && (activity = PopupUtils.getActivity(view.getContext(), false)) != null) {
            onBeforeShowExec(activity);
            super.showAtLocation(view, i, i2, i3);
            onAfterShowExec(activity);
        }
    }

    void onBeforeShowExec(Activity activity) {
        if (isFullScreen(activity)) {
            handleFullScreenFocusable();
        }
    }

    void onAfterShowExec(Activity activity) {
        if (this.isHandledFullScreen) {
            int i = FULL_SCREEN_FLAG;
            if (activity != null) {
                i = activity.getWindow().getDecorView().getSystemUiVisibility();
            }
            getContentView().setSystemUiVisibility(i);
            restoreFocusable();
        }
    }

    boolean isFullScreen(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i = activity.getWindow().getAttributes().flags;
            int windowSystemUiVisibility = decorView.getWindowSystemUiVisibility();
            return ((i & 1024) == 0 && (windowSystemUiVisibility & 2) == 0 && (windowSystemUiVisibility & 512) == 0) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        BasePopupHelper basePopupHelper;
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null && (basePopupHelper = basePopupContextWrapper.helper) != null) {
            basePopupHelper.dismiss(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void superDismiss() {
        try {
            try {
                super.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            clear(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public WindowManagerProxy prevWindow() {
        WindowManagerProxy windowManagerProxy;
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper == null || (windowManagerProxy = basePopupContextWrapper.mWindowManagerProxy) == null) {
            return null;
        }
        return windowManagerProxy.preWindow();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.ClearMemoryObject
    public void clear(boolean z) {
        BasePopupContextWrapper basePopupContextWrapper = this.mBasePopupContextWrapper;
        if (basePopupContextWrapper != null) {
            basePopupContextWrapper.clear(z);
        }
        PopupUtils.clearViewFromParent(getContentView());
        if (z) {
            this.mBasePopupContextWrapper = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes11.dex */
    public static class BasePopupContextWrapper extends ContextWrapper implements ClearMemoryObject {
        BasePopupHelper helper;
        WindowManagerProxy mWindowManagerProxy;

        public BasePopupContextWrapper(Context context, BasePopupHelper basePopupHelper) {
            super(context);
            this.helper = basePopupHelper;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            if (!TextUtils.equals(str, "window")) {
                return super.getSystemService(str);
            }
            WindowManagerProxy windowManagerProxy = this.mWindowManagerProxy;
            if (windowManagerProxy != null) {
                return windowManagerProxy;
            }
            this.mWindowManagerProxy = new WindowManagerProxy((WindowManager) super.getSystemService(str), this.helper);
            return this.mWindowManagerProxy;
        }

        @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.ClearMemoryObject
        public void clear(boolean z) {
            WindowManagerProxy windowManagerProxy = this.mWindowManagerProxy;
            if (windowManagerProxy != null) {
                windowManagerProxy.clear(z);
            }
            if (z) {
                this.helper = null;
                this.mWindowManagerProxy = null;
            }
        }
    }
}
