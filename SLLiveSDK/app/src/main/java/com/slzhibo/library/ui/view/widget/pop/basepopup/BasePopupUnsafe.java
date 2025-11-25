package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.annotation.SuppressLint;
//import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
//import com.gen.mh.webapp_extensions.matisse.internal.entity.Album;
import androidx.annotation.Nullable;

import com.slzhibo.library.ui.view.widget.pop.basepopup.WindowManagerProxy;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;

@SuppressLint({Album.ALBUM_NAME_ALL})
@Deprecated
public enum BasePopupUnsafe {
    INSTANCE;

    @Deprecated
    public void dismissAllPopup(boolean z) {
        BasePopupWindow basePopupWindow;
        HashMap<String, LinkedList<WindowManagerProxy>> hashMap = WindowManagerProxy.PopupWindowQueueManager.sQueueMap;
        if (!hashMap.isEmpty()) {
            for (LinkedList<WindowManagerProxy> linkedList : hashMap.values()) {
                Iterator<WindowManagerProxy> it2 = linkedList.iterator();
                while (it2.hasNext()) {
                    BasePopupHelper basePopupHelper = it2.next().mPopupHelper;
                    if (!(basePopupHelper == null || (basePopupWindow = basePopupHelper.mPopupWindow) == null)) {
                        basePopupWindow.dismiss(z);
                    }
                }
            }
        }
    }

    @Nullable
    @Deprecated
    public StackDumpInfo dump(BasePopupWindow basePopupWindow) {
        if (basePopupWindow == null) {
            return null;
        }
        return StackFetcher.record(basePopupWindow);
    }

    @Nullable
    @Deprecated
    public StackDumpInfo getDump(BasePopupWindow basePopupWindow) {
        return StackFetcher.get(basePopupWindow);
    }

    @Nullable
    @Deprecated
    public WindowManager getWindowManager(BasePopupWindow basePopupWindow) {
        try {
            return (WindowManager) Objects.requireNonNull(basePopupWindow.mPopupWindowProxy.mBasePopupContextWrapper.mWindowManagerProxy);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    @Deprecated
    public View getBasePopupDecorViewProxy(BasePopupWindow basePopupWindow) {
        try {
            return (View) Objects.requireNonNull(((WindowManagerProxy) getWindowManager(basePopupWindow)).mPopupDecorViewProxy);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    @Deprecated
    public ViewGroup.LayoutParams getDecorViewLayoutParams(BasePopupWindow basePopupWindow) {
        try {
            return getBasePopupDecorViewProxy(basePopupWindow).getLayoutParams();
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public static class StackFetcher {
        private static final Map<String, StackDumpInfo> STACK_MAP = new HashMap();

        StackFetcher() {
        }

        private static StackTraceElement getCurrentStackTrace() {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            int stackOffset = PopupLog.getStackOffset(stackTrace, BasePopupUnsafe.class);
            if (stackOffset == -1 && (stackOffset = PopupLog.getStackOffset(stackTrace, StackFetcher.class)) == -1) {
                return null;
            }
            return stackTrace[stackOffset];
        }

        /* access modifiers changed from: private */
        public static StackDumpInfo record(BasePopupWindow basePopupWindow) {
            return STACK_MAP.put(key(basePopupWindow), StackDumpInfo.obtain(getCurrentStackTrace()));
        }

        static void remove(BasePopupWindow basePopupWindow) {
            StackDumpInfo.CACHE = STACK_MAP.remove(key(basePopupWindow));
        }

        /* access modifiers changed from: private */
        public static StackDumpInfo get(BasePopupWindow basePopupWindow) {
            String key = key(basePopupWindow);
            StackDumpInfo stackDumpInfo = STACK_MAP.get(key(basePopupWindow));
            if (!TextUtils.isEmpty(key) && stackDumpInfo != null) {
                String[] split = key.split("@");
                if (split.length == 2) {
                    stackDumpInfo.popupClassName = split[0];
                    stackDumpInfo.popupAddress = split[1];
                }
            }
            return stackDumpInfo;
        }

        private static String key(BasePopupWindow basePopupWindow) {
            return String.valueOf(basePopupWindow);
        }
    }

    public static class StackDumpInfo {
        static volatile StackDumpInfo CACHE;
        public String className;
        public String lineNum;
        public String methodName;
        public String popupAddress;
        public String popupClassName;

        public StackDumpInfo(StackTraceElement stackTraceElement) {
            record(stackTraceElement);
        }

        /* access modifiers changed from: package-private */
        public void record(StackTraceElement stackTraceElement) {
            if (stackTraceElement != null) {
                this.className = stackTraceElement.getFileName();
                this.methodName = stackTraceElement.getMethodName();
                this.lineNum = String.valueOf(stackTraceElement.getLineNumber());
            }
            this.popupClassName = null;
            this.popupAddress = null;
        }

        static StackDumpInfo obtain(StackTraceElement stackTraceElement) {
            if (CACHE == null) {
                return new StackDumpInfo(stackTraceElement);
            }
            CACHE.record(stackTraceElement);
            return CACHE;
        }

        public String toString() {
            return "StackDumpInfo{className='" + this.className + '\'' + ", methodName='" + this.methodName + '\'' + ", lineNum='" + this.lineNum + '\'' + ", popupClassName='" + this.popupClassName + '\'' + ", popupAddress='" + this.popupAddress + '\'' + '}';
        }
    }
}
