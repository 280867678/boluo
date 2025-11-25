package com.slzhibo.library.analytics.util;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.ToggleButton;

import com.slzhibo.library.analytics.AppSateManager;
import com.slzhibo.library.analytics.visual.ViewNode;

import org.apache.commons.cli.HelpFormatter;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class ViewUtil {
    private static LruCache<Class, String> sClassNameCache;
    private static boolean sHaveCustomRecyclerView;
    private static boolean sHaveRecyclerView = haveRecyclerView();
    private static Class sRecyclerViewClass;
    private static Method sRecyclerViewGetChildAdapterPositionMethod;
    private static SparseArray sViewCache;

    private static String getCanonicalName(Class cls) {
        String str;
        if (Build.VERSION.SDK_INT >= 12) {
            if (sClassNameCache == null) {
                sClassNameCache = new LruCache<>(100);
            }
            str = sClassNameCache.get(cls);
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = cls.getCanonicalName();
            if (TextUtils.isEmpty(str)) {
                str = "Anonymous";
            }
            if (Build.VERSION.SDK_INT >= 12) {
                synchronized (ViewUtil.class) {
                    sClassNameCache.put(cls, str);
                }
            }
            checkCustomRecyclerView(cls, str);
        }
        return str;
    }

    private static boolean instanceOfSupportViewPager(Object obj) {
        try {
            return Class.forName("androidx.viewpager.widget.ViewPager").isInstance(obj);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static boolean instanceOfAndroidXViewPager(Object obj) {
        try {
            return Class.forName("androidx.viewpager.widget.ViewPager").isInstance(obj);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean instanceOfRecyclerView(Object obj) {
        Class cls;
        Class<?> cls2;
        try {
            try {
                cls2 = Class.forName("androidx.recyclerview.widget.RecyclerView");
            } catch (ClassNotFoundException unused) {
                cls2 = Class.forName("androidx.recyclerview.widget.RecyclerView");
            }
            return cls2.isInstance(obj);
        } catch (ClassNotFoundException unused2) {
            return sHaveCustomRecyclerView && obj != null && (cls = sRecyclerViewClass) != null && cls.isAssignableFrom(obj.getClass());
        }
    }

    private static boolean instanceOfSupportSwipeRefreshLayout(Object obj) {
        Class<?> cls;
        try {
            try {
                cls = Class.forName("androidx.swiperefreshlayout.widget.SwipeRefreshLayout");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("androidx.swiperefreshlayout.widget.SwipeRefreshLayout");
            }
            return cls.isInstance(obj);
        } catch (ClassNotFoundException unused2) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean instanceOfSupportListMenuItemView(Object obj) {
        try {
            return Class.forName("androidx.appcompat.view.menu.ListMenuItemView").isInstance(obj);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean instanceOfAndroidXListMenuItemView(Object obj) {
        try {
            return Class.forName("androidx.appcompat.view.menu.ListMenuItemView").isInstance(obj);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean instanceOfBottomNavigationItemView(Object obj) {
        try {
            return Class.forName("com.google.android.material.bottomnavigation.BottomNavigationItemView").isInstance(obj);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static Object instanceOfFragmentRootView(View view, View view2) {
        Object fragmentFromView = AopUtil.getFragmentFromView(view);
        Object fragmentFromView2 = AopUtil.getFragmentFromView(view2);
        if (fragmentFromView != null || fragmentFromView2 == null) {
            return null;
        }
        return fragmentFromView2;
    }

    public static boolean instanceOfX5WebView(Object obj) {
        try {
            return Class.forName("com.tencent.smtt.sdk.WebView").isInstance(obj);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static int getChildAdapterPositionInRecyclerView(View view, ViewGroup viewGroup) {
        Object invoke;
        if (instanceOfRecyclerView(viewGroup)) {
            try {
                sRecyclerViewGetChildAdapterPositionMethod = viewGroup.getClass().getDeclaredMethod("getChildAdapterPosition", View.class);
            } catch (NoSuchMethodException unused) {
            }
            if (sRecyclerViewGetChildAdapterPositionMethod == null) {
                try {
                    sRecyclerViewGetChildAdapterPositionMethod = viewGroup.getClass().getDeclaredMethod("getChildPosition", View.class);
                } catch (NoSuchMethodException unused2) {
                }
            }
            try {
                if (sRecyclerViewGetChildAdapterPositionMethod == null || (invoke = sRecyclerViewGetChildAdapterPositionMethod.invoke(viewGroup, view)) == null) {
                    return -1;
                }
                return ((Integer) invoke).intValue();
            } catch (IllegalAccessException | InvocationTargetException unused3) {
                return -1;
            }
        } else if (sHaveCustomRecyclerView) {
            return invokeCRVGetChildAdapterPositionMethod(viewGroup, view);
        } else {
            return -1;
        }
    }

    private static int getCurrentItem(View view) {
        try {
            Object invoke = view.getClass().getMethod("getCurrentItem", new Class[0]).invoke(view, new Object[0]);
            if (invoke != null) {
                return ((Integer) invoke).intValue();
            }
            return -1;
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object getItemData(View view) {
        try {
            return view.getClass().getMethod("getItemData", new Class[0]).invoke(view, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static boolean haveRecyclerView() {
        try {
            try {
                Class.forName("androidx.recyclerview.widget.RecyclerView");
                return true;
            } catch (ClassNotFoundException unused) {
                Class.forName("androidx.recyclerview.widget.RecyclerView");
                return true;
            }
        } catch (ClassNotFoundException unused2) {
            return false;
        }
    }

    @TargetApi(12)
    private static void checkCustomRecyclerView(Class<?> cls, String str) {
        if (!sHaveRecyclerView && !sHaveCustomRecyclerView && str != null && str.contains("RecyclerView")) {
            try {
                if (findRecyclerInSuper(cls) != null && sRecyclerViewGetChildAdapterPositionMethod != null) {
                    sRecyclerViewClass = cls;
                    sHaveCustomRecyclerView = true;
                }
            } catch (Exception unused) {
            }
        }
    }

    private static Class<?> findRecyclerInSuper(Class<?> cls) {
        while (cls != null && !cls.equals(ViewGroup.class)) {
            try {
                sRecyclerViewGetChildAdapterPositionMethod = cls.getDeclaredMethod("getChildAdapterPosition", View.class);
            } catch (NoSuchMethodException unused) {
            }
            if (sRecyclerViewGetChildAdapterPositionMethod == null) {
                try {
                    sRecyclerViewGetChildAdapterPositionMethod = cls.getDeclaredMethod("getChildPosition", View.class);
                } catch (NoSuchMethodException unused2) {
                }
            }
            if (sRecyclerViewGetChildAdapterPositionMethod != null) {
                return cls;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    private static int invokeCRVGetChildAdapterPositionMethod(View view, View view2) {
        try {
            if (view.getClass() == sRecyclerViewClass) {
                return ((Integer) sRecyclerViewGetChildAdapterPositionMethod.invoke(view, view2)).intValue();
            }
            return -1;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return -1;
        }
    }

    private static boolean isListView(View view) {
        return (view instanceof AdapterView) || instanceOfRecyclerView(view) || instanceOfAndroidXViewPager(view) || instanceOfSupportViewPager(view);
    }

    @SuppressLint({"NewApi"})
    private static boolean isViewSelfVisible(View view) {
        if (view == null || view.getWindowVisibility() == View.GONE) {
            return false;
        }
        if (WindowHelper.isDecorView(view.getClass())) {
            return true;
        }
        if (view.getWidth() <= 0 || view.getHeight() <= 0 || view.getAlpha() <= 0.0f || !view.getLocalVisibleRect(new Rect())) {
            return false;
        }
        return !(view.getVisibility() == View.GONE || view.getAnimation() == null || !view.getAnimation().getFillAfter()) || view.getVisibility() == View.GONE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean viewVisibilityInParents(View r2) {
        /*
            r0 = 0
            if (r2 != 0) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = isViewSelfVisible(r2)
            if (r1 != 0) goto L_0x000b
            return r0
        L_0x000b:
            android.view.ViewParent r2 = r2.getParent()
        L_0x000f:
            boolean r1 = r2 instanceof android.view.View
            if (r1 == 0) goto L_0x0024
            r1 = r2
            android.view.View r1 = (android.view.View) r1
            boolean r1 = isViewSelfVisible(r1)
            if (r1 != 0) goto L_0x001d
            return r0
        L_0x001d:
            android.view.ViewParent r2 = r2.getParent()
            if (r2 != 0) goto L_0x000f
            return r0
        L_0x0024:
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.util.ViewUtil.viewVisibilityInParents(android.view.View):boolean");
    }

    @SuppressLint({"NewApi"})
    public static void invalidateLayerTypeView(View[] viewArr) {
        for (View view : viewArr) {
            if (viewVisibilityInParents(view) && view.isHardwareAccelerated()) {
                checkAndInvalidate(view);
                if (view instanceof ViewGroup) {
                    invalidateViewGroup((ViewGroup) view);
                }
            }
        }
    }

    @SuppressLint({"NewApi"})
    private static void checkAndInvalidate(View view) {
        if (view.getLayerType() != View.LAYER_TYPE_HARDWARE) {
            view.invalidate();
        }
    }

    private static void invalidateViewGroup(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (isViewSelfVisible(childAt)) {
                checkAndInvalidate(childAt);
                if (childAt instanceof ViewGroup) {
                    invalidateViewGroup((ViewGroup) childAt);
                }
            }
        }
    }

    public static int getMainWindowCount(View[] viewArr) {
        WindowHelper.init();
        int i = 0;
        for (View view : viewArr) {
            if (view != null) {
                i += WindowHelper.getWindowPrefix(view).equals(WindowHelper.getMainWindowPrefix()) ? 1 : 0;
            }
        }
        return i;
    }

    public static boolean isWindowNeedTraverse(View view, String str, boolean z) {
        if (view.hashCode() == AppSateManager.getInstance().getCurrentRootWindowsHashCode()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        if (!z) {
            return true;
        }
        return (view.getWindowVisibility() == View.GONE || view.getVisibility() != View.GONE || TextUtils.equals(str, WindowHelper.getMainWindowPrefix()) || view.getWidth() == 0 || view.getHeight() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ViewNode getViewPathAndPosition(View view) {
        int indexOf;
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(view);
        for (ViewParent parent = view.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            arrayList.add((ViewGroup) parent);
        }
        int size = arrayList.size() - 1;
        View view2 = (View) arrayList.get(size);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        String str = null;
        if (!(view2 instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view2;
        for (int i = size - 1; i >= 0; i--) {
            View view3 = (View) arrayList.get(i);
            ViewNode viewNode = getViewNode(view3, viewGroup.indexOfChild(view3));
            if (viewNode != null) {
                if (!TextUtils.isEmpty(viewNode.getViewPath()) && viewNode.getViewPath().contains(HelpFormatter.DEFAULT_OPT_PREFIX) && !TextUtils.isEmpty(str) && (indexOf = sb2.indexOf(HelpFormatter.DEFAULT_OPT_PREFIX)) != -1) {
                    sb2.replace(indexOf, indexOf + 1, String.valueOf(str));
                }
                sb.append(viewNode.getViewOriginalPath());
                sb2.append(viewNode.getViewPath());
                str = viewNode.getViewPosition();
            }
            if (!(view3 instanceof ViewGroup)) {
                break;
            }
            viewGroup = (ViewGroup) view3;
        }
        return new ViewNode(str, sb.toString(), sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getElementSelector(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        do {
            ViewParent parent = view.getParent();
            int childIndex = AopUtil.getChildIndex(parent, view);
            arrayList.add(view.getClass().getCanonicalName() + "[" + childIndex + "]");
            z = parent instanceof ViewGroup;
            if (z) {
                view = (ViewGroup) parent;
                continue;
            }
        } while (z);
        Collections.reverse(arrayList);
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < arrayList.size(); i++) {
            sb.append((String) arrayList.get(i));
            if (i != arrayList.size() - 1) {
                sb.append("/");
            }
        }
        return sb.toString();
    }

    private static int getViewPosition(View view, int i) {
        int childAdapterPositionInRecyclerView;
        if (view.getParent() == null || !(view.getParent() instanceof ViewGroup)) {
            return i;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (instanceOfAndroidXViewPager(viewGroup) || instanceOfSupportViewPager(viewGroup)) {
            return getCurrentItem(viewGroup);
        }
        if (viewGroup instanceof AdapterView) {
            return i + ((AdapterView) viewGroup).getFirstVisiblePosition();
        }
        return (!instanceOfRecyclerView(viewGroup) || (childAdapterPositionInRecyclerView = getChildAdapterPositionInRecyclerView(view, viewGroup)) < 0) ? i : childAdapterPositionInRecyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static ViewNode getViewNode(View r21, int r22) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.util.ViewUtil.getViewNode(android.view.View, int):com.slzhibo.library.analytics.visual.ViewNode");
    }

    public static void clear() {
        SparseArray sparseArray = sViewCache;
        if (sparseArray != null) {
            sparseArray.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isTrackEvent(View view, boolean z) {
        if (view instanceof CheckBox) {
            if (!z) {
                return false;
            }
        } else if (view instanceof RadioButton) {
            if (!z) {
                return false;
            }
        } else if (view instanceof ToggleButton) {
            if (!z) {
                return false;
            }
        } else if ((view instanceof CompoundButton) && !z) {
            return false;
        }
        if (view instanceof RatingBar) {
            return z;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
        if (android.text.TextUtils.isEmpty(r1) != false) goto L_0x0175;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v31, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r1v69 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unknown variable types count: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static ViewNode getViewContentAndType(View r6) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.util.ViewUtil.getViewContentAndType(android.view.View):com.slzhibo.library.analytics.visual.ViewNode");
    }

    private static Object instanceOfTabView(View view) {
        Class<?> cls;
        Class<?> cls2;
        Field field;
        try {
            cls = Class.forName("com.google.android.material.tabs.TabLayout$TabView");
        } catch (Exception unused) {
            cls = null;
        }
        try {
            cls2 = Class.forName("com.google.android.material.tabs.TabLayout$TabView");
        } catch (Exception unused2) {
            cls2 = null;
        }
        if (cls != null) {
            cls2 = cls;
        }
        if (cls2 != null && cls2.isAssignableFrom(view.getClass())) {
            try {
                field = cls2.getDeclaredField("mTab");
            } catch (Exception unused3) {
            }
            if (field == null) {
                try {
                    field = cls2.getDeclaredField("tab");
                } catch (NoSuchFieldException unused5) {
                }
            }
            if (field != null) {
                field.setAccessible(true);
                return field.get(view);
            }
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:10|41|11|(3:48|14|(6:17|37|19|(5:23|24|45|25|(2:28|(2:30|(1:32))(1:33)))|34|35))|18|37|19|(0)|34|35) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:10|(2:41|11)|(3:48|14|(6:17|37|19|(5:23|24|45|25|(2:28|(2:30|(1:32))(1:33)))|34|35))|18|37|19|(0)|34|35) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
        r0 = r0.getDeclaredField("customView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static String getTabLayoutContent(Object r5) {
        /*
            java.lang.String r0 = "com.google.android.material.tabs.TabLayout$Tab"
            r1 = 0
            java.lang.Class r2 = java.lang.Class.forName(r0)     // Catch: Exception -> 0x0008
            goto L_0x0009
        L_0x0008:
            r2 = r1
        L_0x0009:
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: Exception -> 0x000e
            goto L_0x000f
        L_0x000e:
            r0 = r1
        L_0x000f:
            if (r2 == 0) goto L_0x0012
            r0 = r2
        L_0x0012:
            if (r0 == 0) goto L_0x0074
            r2 = 0
            java.lang.String r3 = "getText"
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch: NoSuchMethodException -> 0x001e
            java.lang.reflect.Method r3 = r0.getMethod(r3, r4)     // Catch: NoSuchMethodException -> 0x001e
            goto L_0x001f
        L_0x001e:
            r3 = r1
        L_0x001f:
            if (r3 == 0) goto L_0x0030
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch: IllegalAccessException | InvocationTargetException -> 0x0028
            java.lang.Object r3 = r3.invoke(r5, r4)     // Catch: IllegalAccessException | InvocationTargetException -> 0x0028
            goto L_0x0029
        L_0x0028:
            r3 = r1
        L_0x0029:
            if (r3 == 0) goto L_0x0030
            java.lang.String r3 = r3.toString()
            goto L_0x0031
        L_0x0030:
            r3 = r1
        L_0x0031:
            java.lang.String r4 = "mCustomView"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r4)     // Catch: NoSuchFieldException -> 0x0038, Exception -> 0x0073
            goto L_0x0040
        L_0x0038:
            java.lang.String r4 = "customView"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r4)     // Catch: NoSuchFieldException -> 0x003f, Exception -> 0x0073
            goto L_0x0040
        L_0x003f:
            r0 = r1
        L_0x0040:
            if (r0 == 0) goto L_0x0073
            r4 = 1
            r0.setAccessible(r4)     // Catch: Exception -> 0x0073
            java.lang.Object r5 = r0.get(r5)     // Catch: IllegalAccessException -> 0x004d, Exception -> 0x0073
            android.view.View r5 = (android.view.View) r5     // Catch: IllegalAccessException -> 0x004d, Exception -> 0x0073
            goto L_0x004e
        L_0x004d:
            r5 = r1
        L_0x004e:
            if (r5 == 0) goto L_0x0073
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Exception -> 0x0073
            r0.<init>()     // Catch: Exception -> 0x0073
            boolean r1 = r5 instanceof android.view.ViewGroup     // Catch: Exception -> 0x0073
            if (r1 == 0) goto L_0x006f
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5     // Catch: Exception -> 0x0073
            java.lang.String r3 = com.slzhibo.library.analytics.util.AopUtil.traverseView(r0, r5)     // Catch: Exception -> 0x0073
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch: Exception -> 0x0073
            if (r5 != 0) goto L_0x0073
            int r5 = r3.length()     // Catch: Exception -> 0x0073
            int r5 = r5 - r4
            java.lang.String r3 = r3.substring(r2, r5)     // Catch: Exception -> 0x0073
            goto L_0x0073
        L_0x006f:
            java.lang.String r3 = com.slzhibo.library.analytics.util.AopUtil.getViewText(r5)     // Catch: Exception -> 0x0073
        L_0x0073:
            r1 = r3
        L_0x0074:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.util.ViewUtil.getTabLayoutContent(java.lang.Object):java.lang.String");
    }
}
