package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.app.Activity;
import android.os.Build;
//import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

import androidx.annotation.Nullable;

import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import java.util.HashMap;
import java.util.LinkedList;

/* access modifiers changed from: package-private */
public final class WindowManagerProxy implements WindowManager, ClearMemoryObject {
    static final WindowFlagCompat FLAG_COMPAT;
    boolean isAddedToQueue;
    PopupDecorViewProxy mPopupDecorViewProxy;
    BasePopupHelper mPopupHelper;
    private WindowManager mWindowManager;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            FLAG_COMPAT = new WindowFlagCompat.Api30Impl();
        } else {
            FLAG_COMPAT = new WindowFlagCompat.BeforeApi30Impl();
        }
    }

    WindowManagerProxy(WindowManager windowManager, BasePopupHelper basePopupHelper) {
        this.mWindowManager = windowManager;
        this.mPopupHelper = basePopupHelper;
    }

    public Display getDefaultDisplay() {
        WindowManager windowManager = this.mWindowManager;
        if (windowManager == null) {
            return null;
        }
        return windowManager.getDefaultDisplay();
    }

    public void removeViewImmediate(View view) {
        String str;
        PopupDecorViewProxy popupDecorViewProxy;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.removeViewImmediate  >>>  ");
        if (view == null) {
            str = null;
        } else {
            str = view.getClass().getSimpleName();
        }
        sb.append(str);
        objArr[0] = sb.toString();
        PopupLog.i("WindowManagerProxy", objArr);
        PopupWindowQueueManager.getInstance().remove(this);
        if (this.mWindowManager != null && view != null) {
            if (!isPopupInnerDecorView(view) || (popupDecorViewProxy = this.mPopupDecorViewProxy) == null) {
                this.mWindowManager.removeViewImmediate(view);
            } else if (Build.VERSION.SDK_INT < 19 || popupDecorViewProxy.isAttachedToWindow()) {
                this.mWindowManager.removeViewImmediate(popupDecorViewProxy);
                this.mPopupDecorViewProxy.clear(true);
                this.mPopupDecorViewProxy = null;
            }
        }
    }

    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        String str;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.addView  >>>  ");
        if (view == null) {
            str = null;
        } else {
            str = view.getClass().getName();
        }
        sb.append(str);
        objArr[0] = sb.toString();
        PopupLog.i("WindowManagerProxy", objArr);
        PopupWindowQueueManager.getInstance().put(this);
        if (this.mWindowManager != null && view != null) {
            if (isPopupInnerDecorView(view)) {
                FLAG_COMPAT.setupFlag(layoutParams, this.mPopupHelper);
                this.mPopupDecorViewProxy = new PopupDecorViewProxy(view.getContext(), this.mPopupHelper);
                this.mPopupDecorViewProxy.wrapPopupDecorView(view, (WindowManager.LayoutParams) layoutParams);
                WindowManager windowManager = this.mWindowManager;
                PopupDecorViewProxy popupDecorViewProxy = this.mPopupDecorViewProxy;
                fitLayoutParamsPosition(layoutParams);
                windowManager.addView(popupDecorViewProxy, layoutParams);
                return;
            }
            this.mWindowManager.addView(view, layoutParams);
        }
    }

    private ViewGroup.LayoutParams fitLayoutParamsPosition(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof WindowManager.LayoutParams) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            BasePopupHelper basePopupHelper = this.mPopupHelper;
            if (basePopupHelper != null) {
                if (basePopupHelper.getShowCount() > 1) {
                    layoutParams2.type = 1002;
                }
                layoutParams2.y = 0;
                layoutParams2.x = 0;
                layoutParams2.width = -1;
                layoutParams2.height = -1;
            }
            FLAG_COMPAT.setupFlag(layoutParams2, this.mPopupHelper);
        }
        return layoutParams;
    }

    public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        String str;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.updateViewLayout  >>>  ");
        if (view == null) {
            str = null;
        } else {
            str = view.getClass().getName();
        }
        sb.append(str);
        objArr[0] = sb.toString();
        PopupLog.i("WindowManagerProxy", objArr);
        if (this.mWindowManager != null && view != null) {
            if ((!isPopupInnerDecorView(view) || this.mPopupDecorViewProxy == null) && view != this.mPopupDecorViewProxy) {
                this.mWindowManager.updateViewLayout(view, layoutParams);
                return;
            }
            WindowManager windowManager = this.mWindowManager;
            PopupDecorViewProxy popupDecorViewProxy = this.mPopupDecorViewProxy;
            fitLayoutParamsPosition(layoutParams);
            windowManager.updateViewLayout(popupDecorViewProxy, layoutParams);
        }
    }

    /* access modifiers changed from: package-private */
    public void updateFocus(boolean z) {
        PopupDecorViewProxy popupDecorViewProxy;
        if (this.mWindowManager != null && (popupDecorViewProxy = this.mPopupDecorViewProxy) != null) {
            ViewGroup.LayoutParams layoutParams = popupDecorViewProxy.getLayoutParams();
            if (layoutParams instanceof WindowManager.LayoutParams) {
                if (z) {
                    ((WindowManager.LayoutParams) layoutParams).flags &= -131081;
                } else {
                    ((WindowManager.LayoutParams) layoutParams).flags |= 8;
                }
            }
            this.mWindowManager.updateViewLayout(popupDecorViewProxy, layoutParams);
        }
    }

    public void update() {
        PopupDecorViewProxy popupDecorViewProxy;
        if (this.mWindowManager != null && (popupDecorViewProxy = this.mPopupDecorViewProxy) != null) {
            popupDecorViewProxy.updateLayout();
        }
    }

    public void removeView(View view) {
        String str;
        PopupDecorViewProxy popupDecorViewProxy;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder();
        sb.append("WindowManager.removeView  >>>  ");
        if (view == null) {
            str = null;
        } else {
            str = view.getClass().getSimpleName();
        }
        sb.append(str);
        objArr[0] = sb.toString();
        PopupLog.i("WindowManagerProxy", objArr);
        PopupWindowQueueManager.getInstance().remove(this);
        if (this.mWindowManager != null && view != null) {
            if (!isPopupInnerDecorView(view) || (popupDecorViewProxy = this.mPopupDecorViewProxy) == null) {
                this.mWindowManager.removeView(view);
                return;
            }
            this.mWindowManager.removeView(popupDecorViewProxy);
            this.mPopupDecorViewProxy = null;
        }
    }

    private boolean isPopupInnerDecorView(View view) {
        return PopupUiUtils.isPopupDecorView(view) || PopupUiUtils.isPopupViewContainer(view);
    }

    public void clear(boolean z) {
        try {
            if (this.mPopupDecorViewProxy != null) {
                removeViewImmediate(this.mPopupDecorViewProxy);
            }
        } catch (Exception unused) {
        }
        if (z) {
            PopupWindowQueueManager.getInstance().clear(PopupWindowQueueManager.getInstance().getKey(this));
            this.mWindowManager = null;
            this.mPopupDecorViewProxy = null;
            this.mPopupHelper = null;
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public WindowManagerProxy preWindow() {
        return PopupWindowQueueManager.getInstance().preWindow(this);
    }

    /* access modifiers changed from: package-private */
    public void dispatchToDecorProxy(MotionEvent motionEvent) {
        PopupDecorViewProxy popupDecorViewProxy = this.mPopupDecorViewProxy;
        if (popupDecorViewProxy != null) {
            popupDecorViewProxy.dispatchTouchEvent(motionEvent);
        }
    }

    /* access modifiers changed from: package-private */
    public static class PopupWindowQueueManager {
        static final HashMap<String, LinkedList<WindowManagerProxy>> sQueueMap = new HashMap<>();

        /* access modifiers changed from: private */
        public static class SingleTonHolder {
            private static final PopupWindowQueueManager INSTANCE = new PopupWindowQueueManager();
        }

        private PopupWindowQueueManager() {
        }

        static PopupWindowQueueManager getInstance() {
            return SingleTonHolder.INSTANCE;
        }

        /* access modifiers changed from: package-private */
        public String getKey(WindowManagerProxy windowManagerProxy) {
            BasePopupHelper basePopupHelper;
            BasePopupWindow basePopupWindow;
            if (windowManagerProxy == null || (basePopupHelper = windowManagerProxy.mPopupHelper) == null || (basePopupWindow = basePopupHelper.mPopupWindow) == null) {
                return null;
            }
            return String.valueOf(basePopupWindow.getContext());
        }

        /* access modifiers changed from: package-private */
        public void put(WindowManagerProxy windowManagerProxy) {
            if (windowManagerProxy != null && !windowManagerProxy.isAddedToQueue) {
                String key = getKey(windowManagerProxy);
                if (!TextUtils.isEmpty(key)) {
                    LinkedList<WindowManagerProxy> linkedList = sQueueMap.get(key);
                    if (linkedList == null) {
                        linkedList = new LinkedList<>();
                        sQueueMap.put(key, linkedList);
                    }
                    linkedList.addLast(windowManagerProxy);
                    windowManagerProxy.isAddedToQueue = true;
                    PopupLog.d("WindowManagerProxy", linkedList);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void remove(WindowManagerProxy windowManagerProxy) {
            if (windowManagerProxy != null && windowManagerProxy.isAddedToQueue) {
                String key = getKey(windowManagerProxy);
                if (!TextUtils.isEmpty(key)) {
                    LinkedList<WindowManagerProxy> linkedList = sQueueMap.get(key);
                    if (linkedList != null) {
                        linkedList.remove(windowManagerProxy);
                    }
                    windowManagerProxy.isAddedToQueue = false;
                    PopupLog.d("WindowManagerProxy", linkedList);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void clear(String str) {
            LinkedList<WindowManagerProxy> linkedList = sQueueMap.get(str);
            if (linkedList != null) {
                linkedList.clear();
            }
            sQueueMap.remove(str);
            PopupLog.d("WindowManagerProxy", linkedList, sQueueMap);
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public WindowManagerProxy preWindow(WindowManagerProxy windowManagerProxy) {
            LinkedList<WindowManagerProxy> linkedList;
            int indexOf;
            if (windowManagerProxy == null) {
                return null;
            }
            String key = getKey(windowManagerProxy);
            if (!TextUtils.isEmpty(key) && (linkedList = sQueueMap.get(key)) != null && linkedList.indexOf(windowManagerProxy) - 1 >= 0 && indexOf < linkedList.size()) {
                return linkedList.get(indexOf);
            }
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public interface WindowFlagCompat {
        void setupFlag(ViewGroup.LayoutParams layoutParams, BasePopupHelper basePopupHelper);

        class BeforeApi30Impl implements WindowFlagCompat {
            @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.WindowManagerProxy.WindowFlagCompat
            public void setupFlag(ViewGroup.LayoutParams layoutParams, BasePopupHelper basePopupHelper) {
                int cutoutGravity;
                Activity context;
                if ((layoutParams instanceof WindowManager.LayoutParams) && basePopupHelper != null) {
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    if (Build.VERSION.SDK_INT >= 28 && (context = basePopupHelper.mPopupWindow.getContext()) != null) {
                        layoutParams2.layoutInDisplayCutoutMode = context.getWindow().getAttributes().layoutInDisplayCutoutMode;
                    }
                    if (basePopupHelper.isOverlayStatusbar()) {
                        PopupLog.i("WindowManagerProxy", "applyHelper  >>>  覆盖状态栏");
                        if (Build.VERSION.SDK_INT >= 28 && ((cutoutGravity = basePopupHelper.getCutoutGravity()) == 48 || cutoutGravity == 80)) {
                            layoutParams2.layoutInDisplayCutoutMode = 1;
                        }
                    }
                    layoutParams2.flags |= 256;
                    layoutParams2.flags |= 512;
                    if (Build.VERSION.SDK_INT >= 18) {
                        layoutParams2.flags |= 33554432;
                    }
                }
            }
        }

        class Api30Impl implements WindowFlagCompat {
            @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.WindowManagerProxy.WindowFlagCompat
            public void setupFlag(ViewGroup.LayoutParams layoutParams, BasePopupHelper basePopupHelper) {
                Activity context;
                if ((layoutParams instanceof WindowManager.LayoutParams) && basePopupHelper != null) {
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    if (Build.VERSION.SDK_INT >= 28 && (context = basePopupHelper.mPopupWindow.getContext()) != null) {
                        layoutParams2.layoutInDisplayCutoutMode = context.getWindow().getAttributes().layoutInDisplayCutoutMode;
                    }
                    if (basePopupHelper.isOverlayStatusbar()) {
                        PopupLog.i("WindowManagerProxy", "applyHelper  >>>  覆盖状态栏");
                        if (Build.VERSION.SDK_INT >= 28) {
                            int cutoutGravity = basePopupHelper.getCutoutGravity();
                            if (cutoutGravity == 48 || cutoutGravity == 80) {
                                layoutParams2.layoutInDisplayCutoutMode = 1;
                            }
                        }
                    }
                }
            }
        }
    }
}
