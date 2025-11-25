package com.slzhibo.library.utils.immersionbar;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.support.annotation.ColorInt;
import android.support.annotation.ColorRes;
import android.support.annotation.FloatRange;
import android.support.annotation.IdRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.v4.app.DialogFragment;
import android.support.v4.content.ContextCompat;
import android.support.v4.graphics.ColorUtils;
import android.support.v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.slzhibo.library.R$id;
import e.t.a.i.j0.d;
import e.t.a.i.j0.e;
import e.t.a.i.j0.f;
import e.t.a.i.j0.g;
import e.t.a.i.j0.i;
import e.t.a.i.j0.j;
import e.t.a.i.j0.k;
import e.t.a.i.j0.l;
import e.t.a.i.j0.m;
import e.t.a.i.j0.n;
import e.t.a.i.j0.o;
import e.t.a.i.j0.p;
import java.util.HashMap;
import java.util.Map;

@TargetApi(19)
/* loaded from: classes2.dex */
public final class ImmersionBar implements g {
    public int mActionBarHeight;
    public Activity mActivity;
    public e.t.a.i.j0.a mBarConfig;
    public e.t.a.i.j0.b mBarParams;
    public ViewGroup mContentView;
    public ViewGroup mDecorView;
    public Dialog mDialog;
    public f mFitsKeyboard;
    public int mFitsStatusBarType;
    public Fragment mFragment;
    public boolean mInitialized;
    public boolean mIsActionBarBelowLOLLIPOP;
    public boolean mIsActivity;
    public boolean mIsDialog;
    public boolean mIsDialogFragment;
    public boolean mIsFragment;
    public boolean mKeyboardTempEnable;
    public int mNavigationBarHeight;
    public int mNavigationBarWidth;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    public ImmersionBar mParentBar;
    public android.support.v4.app.Fragment mSupportFragment;
    public Map<String, e.t.a.i.j0.b> mTagMap;
    public Window mWindow;

    /* loaded from: classes2.dex */
    public static class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ViewGroup.LayoutParams f5854b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ View f5855c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ int f5856d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Integer f5857e;

        public a(ViewGroup.LayoutParams layoutParams, View view, int i2, Integer num) {
            this.f5854b = layoutParams;
            this.f5855c = view;
            this.f5856d = i2;
            this.f5857e = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5854b.height = (this.f5855c.getHeight() + this.f5856d) - this.f5857e.intValue();
            View view = this.f5855c;
            view.setPadding(view.getPaddingLeft(), (this.f5855c.getPaddingTop() + this.f5856d) - this.f5857e.intValue(), this.f5855c.getPaddingRight(), this.f5855c.getPaddingBottom());
            this.f5855c.setLayoutParams(this.f5854b);
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5858a = new int[BarHide.values().length];

        static {
            try {
                f5858a[BarHide.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5858a[BarHide.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5858a[BarHide.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5858a[BarHide.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ImmersionBar(Activity activity) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsActivity = true;
        this.mActivity = activity;
        initCommonParameter(this.mActivity.getWindow());
    }

    private void adjustDarkModeParams() {
        int i2;
        int i3;
        e.t.a.i.j0.b bVar = this.mBarParams;
        boolean z = true;
        if (bVar.n && (i3 = bVar.f13905b) != 0) {
            statusBarDarkFont(i3 > -4539718, this.mBarParams.p);
        }
        e.t.a.i.j0.b bVar2 = this.mBarParams;
        if (bVar2.o && (i2 = bVar2.f13906c) != 0) {
            if (i2 <= -4539718) {
                z = false;
            }
            navigationBarDarkIcon(z, this.mBarParams.q);
        }
    }

    private void cancelListener() {
        if (this.mActivity != null) {
            f fVar = this.mFitsKeyboard;
            if (fVar != null) {
                fVar.a();
                this.mFitsKeyboard = null;
            }
            e.a().b(this);
            i.a().removeOnNavigationBarListener(this.mBarParams.N);
        }
    }

    public static boolean checkFitsSystemWindows(View view) {
        if (view == null) {
            return false;
        }
        if (view.getFitsSystemWindows()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (((childAt instanceof DrawerLayout) && checkFitsSystemWindows(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void checkInitWithActivity() {
        if (this.mParentBar == null) {
            this.mParentBar = with(this.mActivity);
        }
        ImmersionBar immersionBar = this.mParentBar;
        if (immersionBar != null && !immersionBar.mInitialized) {
            immersionBar.init();
        }
    }

    public static void destroy(@NonNull android.support.v4.app.Fragment fragment) {
        getRetriever().a(fragment, false);
    }

    private void fitsKeyboard() {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (this.mIsFragment) {
            ImmersionBar immersionBar = this.mParentBar;
            if (immersionBar == null) {
                return;
            }
            if (immersionBar.mBarParams.G) {
                if (immersionBar.mFitsKeyboard == null) {
                    immersionBar.mFitsKeyboard = new f(immersionBar);
                }
                ImmersionBar immersionBar2 = this.mParentBar;
                immersionBar2.mFitsKeyboard.a(immersionBar2.mBarParams.H);
                return;
            }
            f fVar = immersionBar.mFitsKeyboard;
            if (fVar != null) {
                fVar.b();
            }
        } else if (this.mBarParams.G) {
            if (this.mFitsKeyboard == null) {
                this.mFitsKeyboard = new f(this);
            }
            this.mFitsKeyboard.a(this.mBarParams.H);
        } else {
            f fVar2 = this.mFitsKeyboard;
            if (fVar2 != null) {
                fVar2.b();
            }
        }
    }

    private void fitsLayoutOverlap() {
        int statusBarHeight = this.mBarParams.C ? getStatusBarHeight(this.mActivity) : 0;
        int i2 = this.mFitsStatusBarType;
        if (i2 == 1) {
            setTitleBar(this.mActivity, statusBarHeight, this.mBarParams.A);
        } else if (i2 == 2) {
            setTitleBarMarginTop(this.mActivity, statusBarHeight, this.mBarParams.A);
        } else if (i2 == 3) {
            setStatusBarView(this.mActivity, statusBarHeight, this.mBarParams.B);
        }
    }

    private void fitsNotchScreen() {
        if (Build.VERSION.SDK_INT >= 28 && !this.mInitialized) {
            WindowManager.LayoutParams attributes = this.mWindow.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            this.mWindow.setAttributes(attributes);
        }
    }

    private void fitsWindows() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19) {
            if (i2 < 21 || k.h()) {
                fitsWindowsBelowLOLLIPOP();
            } else {
                fitsWindowsAboveLOLLIPOP();
            }
            fitsLayoutOverlap();
        }
    }

    private void fitsWindowsAboveLOLLIPOP() {
        updateBarConfig();
        if (checkFitsSystemWindows(this.mDecorView.findViewById(16908290))) {
            setPadding(0, 0, 0, 0);
            return;
        }
        int d2 = (!this.mBarParams.z || this.mFitsStatusBarType != 4) ? 0 : this.mBarConfig.d();
        if (this.mBarParams.F) {
            d2 = this.mBarConfig.d() + this.mActionBarHeight;
        }
        setPadding(0, d2, 0, 0);
    }

    private void fitsWindowsBelowLOLLIPOP() {
        if (this.mBarParams.F) {
            this.mIsActionBarBelowLOLLIPOP = true;
            this.mContentView.post(this);
            return;
        }
        this.mIsActionBarBelowLOLLIPOP = false;
        postFitsWindowsBelowLOLLIPOP();
    }

    private void fitsWindowsEMUI() {
        View findViewById = this.mDecorView.findViewById(d.f13914b);
        e.t.a.i.j0.b bVar = this.mBarParams;
        if (!bVar.I || !bVar.J) {
            e.a().b(this);
            findViewById.setVisibility(8);
        } else if (findViewById != null) {
            e.a().a(this);
            e.a().a(this.mActivity.getApplication());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fitsWindowsKITKAT() {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.mDecorView
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r0 = checkFitsSystemWindows(r0)
            r1 = 0
            if (r0 == 0) goto L_0x0014
            r5.setPadding(r1, r1, r1, r1)
            return
        L_0x0014:
            e.t.a.i.j0.b r0 = r5.mBarParams
            boolean r0 = r0.z
            if (r0 == 0) goto L_0x0026
            int r0 = r5.mFitsStatusBarType
            r2 = 4
            if (r0 != r2) goto L_0x0026
            e.t.a.i.j0.a r0 = r5.mBarConfig
            int r0 = r0.d()
            goto L_0x0027
        L_0x0026:
            r0 = 0
        L_0x0027:
            e.t.a.i.j0.b r2 = r5.mBarParams
            boolean r2 = r2.F
            if (r2 == 0) goto L_0x0036
            e.t.a.i.j0.a r0 = r5.mBarConfig
            int r0 = r0.d()
            int r2 = r5.mActionBarHeight
            int r0 = r0 + r2
        L_0x0036:
            e.t.a.i.j0.a r2 = r5.mBarConfig
            boolean r2 = r2.e()
            if (r2 == 0) goto L_0x0086
            e.t.a.i.j0.b r2 = r5.mBarParams
            boolean r3 = r2.I
            if (r3 == 0) goto L_0x0086
            boolean r3 = r2.J
            if (r3 == 0) goto L_0x0086
            boolean r2 = r2.f13912i
            if (r2 != 0) goto L_0x0064
            e.t.a.i.j0.a r2 = r5.mBarConfig
            boolean r2 = r2.f()
            if (r2 == 0) goto L_0x005d
            e.t.a.i.j0.a r2 = r5.mBarConfig
            int r2 = r2.b()
            r3 = r2
            r2 = 0
            goto L_0x0066
        L_0x005d:
            e.t.a.i.j0.a r2 = r5.mBarConfig
            int r2 = r2.c()
            goto L_0x0065
        L_0x0064:
            r2 = 0
        L_0x0065:
            r3 = 0
        L_0x0066:
            e.t.a.i.j0.b r4 = r5.mBarParams
            boolean r4 = r4.j
            if (r4 == 0) goto L_0x0077
            e.t.a.i.j0.a r4 = r5.mBarConfig
            boolean r4 = r4.f()
            if (r4 == 0) goto L_0x0075
            goto L_0x0087
        L_0x0075:
            r2 = 0
            goto L_0x0088
        L_0x0077:
            e.t.a.i.j0.a r4 = r5.mBarConfig
            boolean r4 = r4.f()
            if (r4 != 0) goto L_0x0088
            e.t.a.i.j0.a r2 = r5.mBarConfig
            int r2 = r2.c()
            goto L_0x0088
        L_0x0086:
            r2 = 0
        L_0x0087:
            r3 = 0
        L_0x0088:
            r5.setPadding(r1, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.immersionbar.ImmersionBar.fitsWindowsKITKAT():void");
    }

    @TargetApi(14)
    public static int getNavigationBarHeight(@NonNull Activity activity) {
        return new e.t.a.i.j0.a(activity).b();
    }

    @TargetApi(14)
    public static int getNavigationBarWidth(@NonNull Activity activity) {
        return new e.t.a.i.j0.a(activity).c();
    }

    public static int getNotchHeight(@NonNull Activity activity) {
        if (hasNotchScreen(activity)) {
            return j.b(activity);
        }
        return 0;
    }

    public static o getRetriever() {
        return o.a();
    }

    @TargetApi(14)
    public static int getStatusBarHeight(@NonNull Activity activity) {
        return new e.t.a.i.j0.a(activity).d();
    }

    @TargetApi(14)
    public static boolean hasNavigationBar(@NonNull Activity activity) {
        return new e.t.a.i.j0.a(activity).e();
    }

    public static boolean hasNotchScreen(@NonNull Activity activity) {
        return j.d(activity);
    }

    private int hideBar(int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            int i3 = b.f5858a[this.mBarParams.k.ordinal()];
            if (i3 == 1) {
                i2 |= 518;
            } else if (i3 == 2) {
                i2 |= 1028;
            } else if (i3 == 3) {
                i2 |= 514;
            } else if (i3 == 4) {
                i2 |= 0;
            }
        }
        return i2 | 4096;
    }

    public static void hideStatusBar(@NonNull Window window) {
        window.setFlags(1024, 1024);
    }

    @RequiresApi(api = 21)
    private int initBarAboveLOLLIPOP(int i2) {
        if (!this.mInitialized) {
            this.mBarParams.f13907d = this.mWindow.getNavigationBarColor();
        }
        int i3 = i2 | 1024;
        e.t.a.i.j0.b bVar = this.mBarParams;
        if (bVar.f13912i && bVar.I) {
            i3 |= 512;
        }
        this.mWindow.clearFlags(67108864);
        if (this.mBarConfig.e()) {
            this.mWindow.clearFlags(134217728);
        }
        this.mWindow.addFlags(Integer.MIN_VALUE);
        e.t.a.i.j0.b bVar2 = this.mBarParams;
        if (bVar2.r) {
            this.mWindow.setStatusBarColor(ColorUtils.blendARGB(bVar2.f13905b, bVar2.s, bVar2.f13908e));
        } else {
            this.mWindow.setStatusBarColor(ColorUtils.blendARGB(bVar2.f13905b, 0, bVar2.f13908e));
        }
        e.t.a.i.j0.b bVar3 = this.mBarParams;
        if (bVar3.I) {
            this.mWindow.setNavigationBarColor(ColorUtils.blendARGB(bVar3.f13906c, bVar3.t, bVar3.f13910g));
        } else {
            this.mWindow.setNavigationBarColor(bVar3.f13907d);
        }
        return i3;
    }

    private void initBarBelowLOLLIPOP() {
        this.mWindow.addFlags(67108864);
        setupStatusBarView();
        if (this.mBarConfig.e() || k.h()) {
            e.t.a.i.j0.b bVar = this.mBarParams;
            if (!bVar.I || !bVar.J) {
                this.mWindow.clearFlags(134217728);
            } else {
                this.mWindow.addFlags(134217728);
            }
            if (this.mNavigationBarHeight == 0) {
                this.mNavigationBarHeight = this.mBarConfig.b();
            }
            if (this.mNavigationBarWidth == 0) {
                this.mNavigationBarWidth = this.mBarConfig.c();
            }
            setupNavBarView();
        }
    }

    private void initCommonParameter(Window window) {
        this.mWindow = window;
        this.mBarParams = new e.t.a.i.j0.b();
        this.mDecorView = (ViewGroup) this.mWindow.getDecorView();
        this.mContentView = (ViewGroup) this.mDecorView.findViewById(16908290);
    }

    public static boolean isEmpty(String str) {
        return str == null || str.trim().length() == 0;
    }

    @TargetApi(14)
    public static boolean isNavigationAtBottom(@NonNull Activity activity) {
        return new e.t.a.i.j0.a(activity).f();
    }

    public static boolean isSupportNavigationIconDark() {
        return k.l() || Build.VERSION.SDK_INT >= 26;
    }

    public static boolean isSupportStatusBarDarkFont() {
        return k.l() || k.j() || Build.VERSION.SDK_INT >= 23;
    }

    private void postFitsWindowsBelowLOLLIPOP() {
        updateBarConfig();
        fitsWindowsKITKAT();
        if (!this.mIsFragment && k.h()) {
            fitsWindowsEMUI();
        }
    }

    public static void setFitsSystemWindows(Activity activity, boolean z) {
        if (activity != null) {
            setFitsSystemWindows(((ViewGroup) activity.findViewById(16908290)).getChildAt(0), z);
        }
    }

    private int setNavigationIconDark(int i2) {
        return (Build.VERSION.SDK_INT < 26 || !this.mBarParams.m) ? i2 : i2 | 16;
    }

    private void setPadding(int i2, int i3, int i4, int i5) {
        ViewGroup viewGroup = this.mContentView;
        if (viewGroup != null) {
            viewGroup.setPadding(i2, i3, i4, i5);
        }
        this.mPaddingLeft = i2;
        this.mPaddingTop = i3;
        this.mPaddingRight = i4;
        this.mPaddingBottom = i5;
    }

    private void setSpecialBarDarkMode() {
        if (k.l()) {
            p.a(this.mWindow, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.mBarParams.l);
            e.t.a.i.j0.b bVar = this.mBarParams;
            if (bVar.I) {
                p.a(this.mWindow, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", bVar.m);
            }
        }
        if (k.j()) {
            e.t.a.i.j0.b bVar2 = this.mBarParams;
            int i2 = bVar2.D;
            if (i2 != 0) {
                p.a(this.mActivity, i2);
            } else {
                p.a(this.mActivity, bVar2.l);
            }
        }
    }

    private int setStatusBarDarkFont(int i2) {
        return (Build.VERSION.SDK_INT < 23 || !this.mBarParams.l) ? i2 : i2 | 8192;
    }

    public static void setStatusBarView(Activity activity, int i2, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i2 < 0) {
                i2 = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.fq_common_immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i2) {
                        view.setTag(R$id.fq_common_immersion_fits_layout_overlap, Integer.valueOf(i2));
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-1, 0);
                        }
                        layoutParams.height = i2;
                        view.setLayoutParams(layoutParams);
                    }
                }
            }
        }
    }

    public static void setTitleBar(Activity activity, int i2, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i2 < 0) {
                i2 = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.fq_common_immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i2) {
                        view.setTag(R$id.fq_common_immersion_fits_layout_overlap, Integer.valueOf(i2));
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-1, -2);
                        }
                        int i3 = layoutParams.height;
                        if (i3 == -2 || i3 == -1) {
                            view.post(new a(layoutParams, view, i2, num));
                        } else {
                            layoutParams.height = i3 + (i2 - num.intValue());
                            view.setPadding(view.getPaddingLeft(), (view.getPaddingTop() + i2) - num.intValue(), view.getPaddingRight(), view.getPaddingBottom());
                            view.setLayoutParams(layoutParams);
                        }
                    }
                }
            }
        }
    }

    public static void setTitleBarMarginTop(Activity activity, int i2, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 19 && activity != null) {
            if (i2 < 0) {
                i2 = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    Integer num = (Integer) view.getTag(R$id.fq_common_immersion_fits_layout_overlap);
                    if (num == null) {
                        num = 0;
                    }
                    if (num.intValue() != i2) {
                        view.setTag(R$id.fq_common_immersion_fits_layout_overlap, Integer.valueOf(i2));
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, (marginLayoutParams.topMargin + i2) - num.intValue(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                        view.setLayoutParams(marginLayoutParams);
                    }
                }
            }
        }
    }

    private void setupNavBarView() {
        FrameLayout.LayoutParams layoutParams;
        View findViewById = this.mDecorView.findViewById(d.f13914b);
        if (findViewById == null) {
            findViewById = new View(this.mActivity);
            findViewById.setId(d.f13914b);
            this.mDecorView.addView(findViewById);
        }
        if (this.mBarConfig.f()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.mBarConfig.b());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.mBarConfig.c(), -1);
            layoutParams.gravity = 8388613;
        }
        findViewById.setLayoutParams(layoutParams);
        e.t.a.i.j0.b bVar = this.mBarParams;
        findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f13906c, bVar.t, bVar.f13910g));
        e.t.a.i.j0.b bVar2 = this.mBarParams;
        if (!bVar2.I || !bVar2.J || bVar2.j) {
            findViewById.setVisibility(8);
        } else {
            findViewById.setVisibility(0);
        }
    }

    private void setupStatusBarView() {
        View findViewById = this.mDecorView.findViewById(d.f13913a);
        if (findViewById == null) {
            findViewById = new View(this.mActivity);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.mBarConfig.d());
            layoutParams.gravity = 48;
            findViewById.setLayoutParams(layoutParams);
            findViewById.setVisibility(0);
            findViewById.setId(d.f13913a);
            this.mDecorView.addView(findViewById);
        }
        e.t.a.i.j0.b bVar = this.mBarParams;
        if (bVar.r) {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f13905b, bVar.s, bVar.f13908e));
        } else {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(bVar.f13905b, 0, bVar.f13908e));
        }
    }

    public static void showStatusBar(@NonNull Window window) {
        window.clearFlags(1024);
    }

    private void transformView() {
        if (this.mBarParams.u.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.mBarParams.u.entrySet()) {
                View key = entry.getKey();
                Integer valueOf = Integer.valueOf(this.mBarParams.f13905b);
                Integer valueOf2 = Integer.valueOf(this.mBarParams.s);
                for (Map.Entry<Integer, Integer> entry2 : entry.getValue().entrySet()) {
                    valueOf = entry2.getKey();
                    valueOf2 = entry2.getValue();
                }
                if (key != null) {
                    if (Math.abs(this.mBarParams.v - 0.0f) == 0.0f) {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.mBarParams.f13908e));
                    } else {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.mBarParams.v));
                    }
                }
            }
        }
    }

    private void updateBarConfig() {
        this.mBarConfig = new e.t.a.i.j0.a(this.mActivity);
        if (!this.mInitialized || this.mIsActionBarBelowLOLLIPOP) {
            this.mActionBarHeight = this.mBarConfig.a();
        }
    }

    private void updateBarParams() {
        adjustDarkModeParams();
        if (Build.VERSION.SDK_INT >= 19) {
            updateBarConfig();
            ImmersionBar immersionBar = this.mParentBar;
            if (immersionBar != null) {
                if (this.mIsFragment) {
                    immersionBar.mBarParams = this.mBarParams;
                }
                if (this.mIsDialog) {
                    ImmersionBar immersionBar2 = this.mParentBar;
                    if (immersionBar2.mKeyboardTempEnable) {
                        immersionBar2.mBarParams.G = false;
                    }
                }
            }
        }
    }

    public static ImmersionBar with(@NonNull Activity activity) {
        return getRetriever().a(activity);
    }

    public ImmersionBar addTag(String str) {
        if (!isEmpty(str)) {
            this.mTagMap.put(str, this.mBarParams.clone());
            return this;
        }
        throw new IllegalArgumentException("tag不能为空");
    }

    public ImmersionBar addViewSupportTransformColor(View view) {
        return addViewSupportTransformColorInt(view, this.mBarParams.s);
    }

    public ImmersionBar addViewSupportTransformColorInt(View view, @ColorInt int i2) {
        if (view != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(Integer.valueOf(this.mBarParams.f13905b), Integer.valueOf(i2));
            this.mBarParams.u.put(view, hashMap);
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    public ImmersionBar applySystemFits(boolean z) {
        this.mBarParams.C = !z;
        setFitsSystemWindows(this.mActivity, z);
        return this;
    }

    public ImmersionBar autoDarkModeEnable(boolean z) {
        return autoDarkModeEnable(z, 0.2f);
    }

    public ImmersionBar autoNavigationBarDarkModeEnable(boolean z) {
        return autoNavigationBarDarkModeEnable(z, 0.2f);
    }

    public ImmersionBar autoStatusBarDarkModeEnable(boolean z) {
        return autoStatusBarDarkModeEnable(z, 0.2f);
    }

    public ImmersionBar barAlpha(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13908e = f2;
        bVar.f13909f = f2;
        bVar.f13910g = f2;
        bVar.f13911h = f2;
        return this;
    }

    public ImmersionBar barColor(@ColorRes int i2) {
        return barColorInt(ContextCompat.getColor(this.mActivity, i2));
    }

    public ImmersionBar barColorInt(@ColorInt int i2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13905b = i2;
        bVar.f13906c = i2;
        return this;
    }

    public ImmersionBar barColorTransform(@ColorRes int i2) {
        return barColorTransformInt(ContextCompat.getColor(this.mActivity, i2));
    }

    public ImmersionBar barColorTransformInt(@ColorInt int i2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.s = i2;
        bVar.t = i2;
        return this;
    }

    public ImmersionBar barEnable(boolean z) {
        this.mBarParams.L = z;
        return this;
    }

    public ImmersionBar fitsLayoutOverlapEnable(boolean z) {
        this.mBarParams.C = z;
        return this;
    }

    public ImmersionBar fitsSystemWindows(boolean z) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.z = z;
        if (!bVar.z) {
            this.mFitsStatusBarType = 0;
        } else if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 4;
        }
        return this;
    }

    public ImmersionBar fitsSystemWindowsInt(boolean z, @ColorInt int i2) {
        return fitsSystemWindowsInt(z, i2, -16777216, 0.0f);
    }

    public ImmersionBar flymeOSStatusBarFontColor(@ColorRes int i2) {
        this.mBarParams.D = ContextCompat.getColor(this.mActivity, i2);
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.E = bVar.D;
        return this;
    }

    public ImmersionBar flymeOSStatusBarFontColorInt(@ColorInt int i2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.D = i2;
        bVar.E = bVar.D;
        return this;
    }

    public ImmersionBar fullScreen(boolean z) {
        this.mBarParams.f13912i = z;
        return this;
    }

    public int getActionBarHeight() {
        return this.mActionBarHeight;
    }

    public Activity getActivity() {
        return this.mActivity;
    }

    public e.t.a.i.j0.a getBarConfig() {
        if (this.mBarConfig == null) {
            this.mBarConfig = new e.t.a.i.j0.a(this.mActivity);
        }
        return this.mBarConfig;
    }

    public e.t.a.i.j0.b getBarParams() {
        return this.mBarParams;
    }

    public Fragment getFragment() {
        return this.mFragment;
    }

    public int getPaddingBottom() {
        return this.mPaddingBottom;
    }

    public int getPaddingLeft() {
        return this.mPaddingLeft;
    }

    public int getPaddingRight() {
        return this.mPaddingRight;
    }

    public int getPaddingTop() {
        return this.mPaddingTop;
    }

    public android.support.v4.app.Fragment getSupportFragment() {
        return this.mSupportFragment;
    }

    public ImmersionBar getTag(String str) {
        if (!isEmpty(str)) {
            e.t.a.i.j0.b bVar = this.mTagMap.get(str);
            if (bVar != null) {
                this.mBarParams = bVar.clone();
            }
            return this;
        }
        throw new IllegalArgumentException("tag不能为空");
    }

    public Window getWindow() {
        return this.mWindow;
    }

    public void init() {
        if (Build.VERSION.SDK_INT >= 19 && this.mBarParams.L) {
            updateBarParams();
            setBar();
            fitsWindows();
            fitsKeyboard();
            transformView();
            this.mInitialized = true;
        }
    }

    public boolean initialized() {
        return this.mInitialized;
    }

    public boolean isDialogFragment() {
        return this.mIsDialogFragment;
    }

    public boolean isFragment() {
        return this.mIsFragment;
    }

    public ImmersionBar keyboardEnable(boolean z) {
        return keyboardEnable(z, this.mBarParams.H);
    }

    public ImmersionBar keyboardMode(int i2) {
        this.mBarParams.H = i2;
        return this;
    }

    public ImmersionBar navigationBarAlpha(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13910g = f2;
        bVar.f13911h = f2;
        return this;
    }

    public ImmersionBar navigationBarColor(@ColorRes int i2) {
        return navigationBarColorInt(ContextCompat.getColor(this.mActivity, i2));
    }

    public ImmersionBar navigationBarColorInt(@ColorInt int i2) {
        this.mBarParams.f13906c = i2;
        return this;
    }

    public ImmersionBar navigationBarColorTransform(@ColorRes int i2) {
        return navigationBarColorTransformInt(ContextCompat.getColor(this.mActivity, i2));
    }

    public ImmersionBar navigationBarColorTransformInt(@ColorInt int i2) {
        this.mBarParams.t = i2;
        return this;
    }

    public ImmersionBar navigationBarDarkIcon(boolean z) {
        return navigationBarDarkIcon(z, 0.2f);
    }

    public ImmersionBar navigationBarEnable(boolean z) {
        this.mBarParams.I = z;
        return this;
    }

    public ImmersionBar navigationBarWithEMUI3Enable(boolean z) {
        if (k.h()) {
            e.t.a.i.j0.b bVar = this.mBarParams;
            bVar.K = z;
            bVar.J = z;
        }
        return this;
    }

    public ImmersionBar navigationBarWithKitkatEnable(boolean z) {
        this.mBarParams.J = z;
        return this;
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (!k.h() && Build.VERSION.SDK_INT != 19) {
            fitsWindows();
        } else if (!this.mInitialized || this.mIsFragment || !this.mBarParams.J) {
            fitsWindows();
        } else {
            init();
        }
    }

    public void onDestroy() {
        ImmersionBar immersionBar;
        cancelListener();
        if (this.mIsDialog && (immersionBar = this.mParentBar) != null) {
            e.t.a.i.j0.b bVar = immersionBar.mBarParams;
            bVar.G = immersionBar.mKeyboardTempEnable;
            if (bVar.k != BarHide.FLAG_SHOW_BAR) {
                immersionBar.setBar();
            }
        }
        this.mInitialized = false;
    }

    @Override // e.t.a.i.j0.n
    public void onNavigationBarChange(boolean z) {
        View findViewById = this.mDecorView.findViewById(d.f13914b);
        if (findViewById != null) {
            this.mBarConfig = new e.t.a.i.j0.a(this.mActivity);
            int paddingBottom = this.mContentView.getPaddingBottom();
            int paddingRight = this.mContentView.getPaddingRight();
            if (!z) {
                findViewById.setVisibility(8);
            } else {
                findViewById.setVisibility(0);
                if (!checkFitsSystemWindows(this.mDecorView.findViewById(16908290))) {
                    if (this.mNavigationBarHeight == 0) {
                        this.mNavigationBarHeight = this.mBarConfig.b();
                    }
                    if (this.mNavigationBarWidth == 0) {
                        this.mNavigationBarWidth = this.mBarConfig.c();
                    }
                    if (!this.mBarParams.j) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                        if (this.mBarConfig.f()) {
                            layoutParams.gravity = 80;
                            paddingBottom = this.mNavigationBarHeight;
                            layoutParams.height = paddingBottom;
                            if (this.mBarParams.f13912i) {
                                paddingBottom = 0;
                            }
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = 8388613;
                            paddingRight = this.mNavigationBarWidth;
                            layoutParams.width = paddingRight;
                            if (this.mBarParams.f13912i) {
                                paddingRight = 0;
                            }
                            paddingBottom = 0;
                        }
                        findViewById.setLayoutParams(layoutParams);
                    }
                    setPadding(0, this.mContentView.getPaddingTop(), paddingRight, paddingBottom);
                }
            }
            paddingBottom = 0;
            paddingRight = 0;
            setPadding(0, this.mContentView.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    public void onResume() {
        if (!this.mIsFragment && this.mInitialized && this.mBarParams != null) {
            if (k.h() && this.mBarParams.K) {
                init();
            } else if (this.mBarParams.k != BarHide.FLAG_SHOW_BAR) {
                setBar();
            }
        }
    }

    public ImmersionBar removeSupportAllView() {
        if (this.mBarParams.u.size() != 0) {
            this.mBarParams.u.clear();
        }
        return this;
    }

    public ImmersionBar removeSupportView(View view) {
        if (view != null) {
            Map<Integer, Integer> map = this.mBarParams.u.get(view);
            if (!(map == null || map.size() == 0)) {
                this.mBarParams.u.remove(view);
            }
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    public ImmersionBar reset() {
        this.mBarParams = new e.t.a.i.j0.b();
        this.mFitsStatusBarType = 0;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        postFitsWindowsBelowLOLLIPOP();
    }

    public void setBar() {
        int i2 = 256;
        if (Build.VERSION.SDK_INT < 21 || k.h()) {
            initBarBelowLOLLIPOP();
        } else {
            fitsNotchScreen();
            i2 = setNavigationIconDark(setStatusBarDarkFont(initBarAboveLOLLIPOP(256)));
        }
        this.mDecorView.setSystemUiVisibility(hideBar(i2));
        setSpecialBarDarkMode();
        if (this.mBarParams.N != null) {
            i.a().a(this.mActivity.getApplication());
        }
    }

    public ImmersionBar setOnBarListener(l lVar) {
        if (lVar != null) {
            e.t.a.i.j0.b bVar = this.mBarParams;
            if (bVar.O == null) {
                bVar.O = lVar;
            }
        } else {
            e.t.a.i.j0.b bVar2 = this.mBarParams;
            if (bVar2.O != null) {
                bVar2.O = null;
            }
        }
        return this;
    }

    public ImmersionBar setOnKeyboardListener(@Nullable m mVar) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        if (bVar.M == null) {
            bVar.M = mVar;
        }
        return this;
    }

    public ImmersionBar setOnNavigationBarListener(n nVar) {
        if (nVar != null) {
            e.t.a.i.j0.b bVar = this.mBarParams;
            if (bVar.N == null) {
                bVar.N = nVar;
                i.a().addOnNavigationBarListener(this.mBarParams.N);
            }
        } else if (this.mBarParams.N != null) {
            i.a().removeOnNavigationBarListener(this.mBarParams.N);
            this.mBarParams.N = null;
        }
        return this;
    }

    public ImmersionBar statusBarAlpha(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13908e = f2;
        bVar.f13909f = f2;
        return this;
    }

    public ImmersionBar statusBarColor(@ColorRes int i2) {
        return statusBarColorInt(ContextCompat.getColor(this.mActivity, i2));
    }

    public ImmersionBar statusBarColorInt(@ColorInt int i2) {
        this.mBarParams.f13905b = i2;
        return this;
    }

    public ImmersionBar statusBarColorTransform(@ColorRes int i2) {
        return statusBarColorTransformInt(ContextCompat.getColor(this.mActivity, i2));
    }

    public ImmersionBar statusBarColorTransformEnable(boolean z) {
        this.mBarParams.r = z;
        return this;
    }

    public ImmersionBar statusBarColorTransformInt(@ColorInt int i2) {
        this.mBarParams.s = i2;
        return this;
    }

    public ImmersionBar statusBarDarkFont(boolean z) {
        return statusBarDarkFont(z, 0.2f);
    }

    public ImmersionBar statusBarView(View view) {
        if (view == null) {
            return this;
        }
        this.mBarParams.B = view;
        if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 3;
        }
        return this;
    }

    public ImmersionBar supportActionBar(boolean z) {
        this.mBarParams.F = z;
        return this;
    }

    public ImmersionBar titleBar(View view) {
        return view == null ? this : titleBar(view, true);
    }

    public ImmersionBar titleBarMarginTop(@IdRes int i2) {
        android.support.v4.app.Fragment fragment = this.mSupportFragment;
        if (fragment != null && fragment.getView() != null) {
            return titleBarMarginTop(this.mSupportFragment.getView().findViewById(i2));
        }
        Fragment fragment2 = this.mFragment;
        if (fragment2 == null || fragment2.getView() == null) {
            return titleBarMarginTop(this.mActivity.findViewById(i2));
        }
        return titleBarMarginTop(this.mFragment.getView().findViewById(i2));
    }

    public ImmersionBar transparentBar() {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13905b = 0;
        bVar.f13906c = 0;
        bVar.f13912i = true;
        return this;
    }

    public ImmersionBar transparentNavigationBar() {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13906c = 0;
        bVar.f13912i = true;
        return this;
    }

    public ImmersionBar transparentStatusBar() {
        this.mBarParams.f13905b = 0;
        return this;
    }

    public ImmersionBar viewAlpha(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.mBarParams.v = f2;
        return this;
    }

    public static void destroy(@NonNull android.support.v4.app.Fragment fragment, boolean z) {
        getRetriever().a(fragment, z);
    }

    @TargetApi(14)
    public static int getActionBarHeight(@NonNull Activity activity) {
        return new e.t.a.i.j0.a(activity).a();
    }

    public static boolean hasNotchScreen(@NonNull android.support.v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNotchScreen(fragment.getActivity());
    }

    public static void setFitsSystemWindows(Activity activity) {
        setFitsSystemWindows(activity, true);
    }

    public static ImmersionBar with(@NonNull android.support.v4.app.Fragment fragment) {
        return getRetriever().b(fragment, false);
    }

    public ImmersionBar addViewSupportTransformColor(View view, @ColorRes int i2) {
        return addViewSupportTransformColorInt(view, ContextCompat.getColor(this.mActivity, i2));
    }

    public ImmersionBar autoDarkModeEnable(boolean z, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.n = z;
        bVar.p = f2;
        bVar.o = z;
        bVar.q = f2;
        return this;
    }

    public ImmersionBar autoNavigationBarDarkModeEnable(boolean z, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.o = z;
        bVar.q = f2;
        return this;
    }

    public ImmersionBar autoStatusBarDarkModeEnable(boolean z, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.n = z;
        bVar.p = f2;
        return this;
    }

    public ImmersionBar barColor(@ColorRes int i2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return barColorInt(ContextCompat.getColor(this.mActivity, i2), i2);
    }

    public ImmersionBar barColorTransform(String str) {
        return barColorTransformInt(Color.parseColor(str));
    }

    public ImmersionBar fitsSystemWindowsInt(boolean z, @ColorInt int i2, @ColorInt int i3, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.z = z;
        bVar.w = i2;
        bVar.x = i3;
        bVar.y = f2;
        if (!bVar.z) {
            this.mFitsStatusBarType = 0;
        } else if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 4;
        }
        ViewGroup viewGroup = this.mContentView;
        e.t.a.i.j0.b bVar2 = this.mBarParams;
        viewGroup.setBackgroundColor(ColorUtils.blendARGB(bVar2.w, bVar2.x, bVar2.y));
        return this;
    }

    public ImmersionBar keyboardEnable(boolean z, int i2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.G = z;
        bVar.H = i2;
        this.mKeyboardTempEnable = z;
        return this;
    }

    public ImmersionBar navigationBarColor(@ColorRes int i2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return navigationBarColorInt(ContextCompat.getColor(this.mActivity, i2), f2);
    }

    public ImmersionBar navigationBarColorInt(@ColorInt int i2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13906c = i2;
        bVar.f13910g = f2;
        return this;
    }

    public ImmersionBar navigationBarColorTransform(String str) {
        return navigationBarColorTransformInt(Color.parseColor(str));
    }

    public ImmersionBar navigationBarDarkIcon(boolean z, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.mBarParams.m = z;
        if (!z || isSupportNavigationIconDark()) {
            e.t.a.i.j0.b bVar = this.mBarParams;
            bVar.f13910g = bVar.f13911h;
        } else {
            this.mBarParams.f13910g = f2;
        }
        return this;
    }

    public ImmersionBar statusBarColor(@ColorRes int i2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return statusBarColorInt(ContextCompat.getColor(this.mActivity, i2), f2);
    }

    public ImmersionBar statusBarColorInt(@ColorInt int i2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13905b = i2;
        bVar.f13908e = f2;
        return this;
    }

    public ImmersionBar statusBarColorTransform(String str) {
        return statusBarColorTransformInt(Color.parseColor(str));
    }

    public ImmersionBar statusBarDarkFont(boolean z, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.mBarParams.l = z;
        if (!z || isSupportStatusBarDarkFont()) {
            e.t.a.i.j0.b bVar = this.mBarParams;
            bVar.D = bVar.E;
            bVar.f13908e = bVar.f13909f;
        } else {
            this.mBarParams.f13908e = f2;
        }
        return this;
    }

    public ImmersionBar titleBar(View view, boolean z) {
        if (view == null) {
            return this;
        }
        if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 1;
        }
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.A = view;
        bVar.r = z;
        return this;
    }

    public static void destroy(@NonNull Activity activity, @NonNull Dialog dialog) {
        getRetriever().a(activity, dialog);
    }

    @TargetApi(14)
    public static int getNavigationBarHeight(@NonNull android.support.v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getNavigationBarWidth(@NonNull android.support.v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarWidth(fragment.getActivity());
    }

    public static int getNotchHeight(@NonNull android.support.v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNotchHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getStatusBarHeight(@NonNull android.support.v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getStatusBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean hasNavigationBar(@NonNull android.support.v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNavigationBar(fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean isNavigationAtBottom(@NonNull android.support.v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return isNavigationAtBottom(fragment.getActivity());
    }

    public static void setFitsSystemWindows(android.support.v4.app.Fragment fragment, boolean z) {
        if (fragment != null) {
            setFitsSystemWindows(fragment.getActivity(), z);
        }
    }

    public static ImmersionBar with(@NonNull android.support.v4.app.Fragment fragment, boolean z) {
        return getRetriever().b(fragment, z);
    }

    public ImmersionBar addViewSupportTransformColor(View view, @ColorRes int i2, @ColorRes int i3) {
        return addViewSupportTransformColorInt(view, ContextCompat.getColor(this.mActivity, i2), ContextCompat.getColor(this.mActivity, i3));
    }

    public ImmersionBar barColor(@ColorRes int i2, @ColorRes int i3, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return barColorInt(ContextCompat.getColor(this.mActivity, i2), ContextCompat.getColor(this.mActivity, i3), f2);
    }

    public ImmersionBar barColorInt(@ColorInt int i2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13905b = i2;
        bVar.f13906c = i2;
        bVar.f13908e = f2;
        bVar.f13910g = f2;
        return this;
    }

    public ImmersionBar flymeOSStatusBarFontColor(String str) {
        this.mBarParams.D = Color.parseColor(str);
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.E = bVar.D;
        return this;
    }

    public ImmersionBar hideBar(BarHide barHide) {
        this.mBarParams.k = barHide;
        if (Build.VERSION.SDK_INT == 19 || k.h()) {
            e.t.a.i.j0.b bVar = this.mBarParams;
            BarHide barHide2 = bVar.k;
            bVar.j = barHide2 == BarHide.FLAG_HIDE_NAVIGATION_BAR || barHide2 == BarHide.FLAG_HIDE_BAR;
        }
        return this;
    }

    public ImmersionBar navigationBarColor(@ColorRes int i2, @ColorRes int i3, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return navigationBarColorInt(ContextCompat.getColor(this.mActivity, i2), ContextCompat.getColor(this.mActivity, i3), f2);
    }

    public ImmersionBar statusBarColor(@ColorRes int i2, @ColorRes int i3, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return statusBarColorInt(ContextCompat.getColor(this.mActivity, i2), ContextCompat.getColor(this.mActivity, i3), f2);
    }

    @TargetApi(14)
    public static int getActionBarHeight(@NonNull android.support.v4.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getActionBarHeight(fragment.getActivity());
    }

    public static boolean hasNotchScreen(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNotchScreen(fragment.getActivity());
    }

    public static void setFitsSystemWindows(android.support.v4.app.Fragment fragment) {
        if (fragment != null) {
            setFitsSystemWindows(fragment.getActivity());
        }
    }

    public static ImmersionBar with(@NonNull Fragment fragment) {
        return getRetriever().a(fragment, false);
    }

    public ImmersionBar navigationBarColorInt(@ColorInt int i2, @ColorInt int i3, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13906c = i2;
        bVar.t = i3;
        bVar.f13910g = f2;
        return this;
    }

    public ImmersionBar statusBarColorInt(@ColorInt int i2, @ColorInt int i3, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13905b = i2;
        bVar.s = i3;
        bVar.f13908e = f2;
        return this;
    }

    public ImmersionBar statusBarView(@IdRes int i2) {
        return statusBarView(this.mActivity.findViewById(i2));
    }

    @TargetApi(14)
    public static int getNavigationBarHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getNavigationBarWidth(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNavigationBarWidth(fragment.getActivity());
    }

    public static int getNotchHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getNotchHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static int getStatusBarHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getStatusBarHeight(fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean hasNavigationBar(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return hasNavigationBar(fragment.getActivity());
    }

    @TargetApi(14)
    public static boolean isNavigationAtBottom(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return false;
        }
        return isNavigationAtBottom(fragment.getActivity());
    }

    public static void setFitsSystemWindows(Fragment fragment, boolean z) {
        if (fragment != null) {
            setFitsSystemWindows(fragment.getActivity(), z);
        }
    }

    public static ImmersionBar with(@NonNull Fragment fragment, boolean z) {
        return getRetriever().a(fragment, z);
    }

    public ImmersionBar addViewSupportTransformColorInt(View view, @ColorInt int i2, @ColorInt int i3) {
        if (view != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(Integer.valueOf(i2), Integer.valueOf(i3));
            this.mBarParams.u.put(view, hashMap);
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    public ImmersionBar statusBarView(@IdRes int i2, View view) {
        return statusBarView(view.findViewById(i2));
    }

    @TargetApi(14)
    public static int getActionBarHeight(@NonNull Fragment fragment) {
        if (fragment.getActivity() == null) {
            return 0;
        }
        return getActionBarHeight(fragment.getActivity());
    }

    public static boolean hasNotchScreen(@NonNull View view) {
        return j.c(view);
    }

    public static void setFitsSystemWindows(Fragment fragment) {
        if (fragment != null) {
            setFitsSystemWindows(fragment.getActivity());
        }
    }

    public static ImmersionBar with(@NonNull DialogFragment dialogFragment) {
        return getRetriever().b((android.support.v4.app.Fragment) dialogFragment, false);
    }

    public ImmersionBar barColor(String str) {
        return barColorInt(Color.parseColor(str));
    }

    public ImmersionBar fitsSystemWindows(boolean z, @ColorRes int i2) {
        return fitsSystemWindowsInt(z, ContextCompat.getColor(this.mActivity, i2));
    }

    public ImmersionBar navigationBarColor(String str) {
        return navigationBarColorInt(Color.parseColor(str));
    }

    public ImmersionBar statusBarColor(String str) {
        return statusBarColorInt(Color.parseColor(str));
    }

    public ImmersionBar titleBar(@IdRes int i2) {
        return titleBar(i2, true);
    }

    public ImmersionBar titleBarMarginTop(@IdRes int i2, View view) {
        return titleBarMarginTop(view.findViewById(i2));
    }

    public static void setFitsSystemWindows(View view, boolean z) {
        if (view != null) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup instanceof DrawerLayout) {
                    setFitsSystemWindows(viewGroup.getChildAt(0), z);
                    return;
                }
                viewGroup.setFitsSystemWindows(z);
                viewGroup.setClipToPadding(true);
                return;
            }
            view.setFitsSystemWindows(z);
        }
    }

    public static ImmersionBar with(@NonNull android.app.DialogFragment dialogFragment) {
        return getRetriever().a((Fragment) dialogFragment, false);
    }

    public ImmersionBar addViewSupportTransformColor(View view, String str) {
        return addViewSupportTransformColorInt(view, Color.parseColor(str));
    }

    public ImmersionBar barColor(String str, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return barColorInt(Color.parseColor(str), f2);
    }

    public ImmersionBar barColorInt(@ColorInt int i2, @ColorInt int i3, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        e.t.a.i.j0.b bVar = this.mBarParams;
        bVar.f13905b = i2;
        bVar.f13906c = i2;
        bVar.s = i3;
        bVar.t = i3;
        bVar.f13908e = f2;
        bVar.f13910g = f2;
        return this;
    }

    public ImmersionBar fitsSystemWindows(boolean z, @ColorRes int i2, @ColorRes int i3, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return fitsSystemWindowsInt(z, ContextCompat.getColor(this.mActivity, i2), ContextCompat.getColor(this.mActivity, i3), f2);
    }

    public ImmersionBar navigationBarColor(String str, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return navigationBarColorInt(Color.parseColor(str), f2);
    }

    public ImmersionBar statusBarColor(String str, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return statusBarColorInt(Color.parseColor(str), f2);
    }

    public ImmersionBar titleBar(@IdRes int i2, boolean z) {
        android.support.v4.app.Fragment fragment = this.mSupportFragment;
        if (fragment != null && fragment.getView() != null) {
            return titleBar(this.mSupportFragment.getView().findViewById(i2), z);
        }
        Fragment fragment2 = this.mFragment;
        if (fragment2 == null || fragment2.getView() == null) {
            return titleBar(this.mActivity.findViewById(i2), z);
        }
        return titleBar(this.mFragment.getView().findViewById(i2), z);
    }

    public ImmersionBar titleBarMarginTop(View view) {
        if (view == null) {
            return this;
        }
        if (this.mFitsStatusBarType == 0) {
            this.mFitsStatusBarType = 2;
        }
        this.mBarParams.A = view;
        return this;
    }

    public static ImmersionBar with(@NonNull Activity activity, @NonNull Dialog dialog) {
        return getRetriever().b(activity, dialog);
    }

    public ImmersionBar addViewSupportTransformColor(View view, String str, String str2) {
        return addViewSupportTransformColorInt(view, Color.parseColor(str), Color.parseColor(str2));
    }

    public ImmersionBar barColor(String str, String str2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return barColorInt(Color.parseColor(str), Color.parseColor(str2), f2);
    }

    public ImmersionBar navigationBarColor(String str, String str2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return navigationBarColorInt(Color.parseColor(str), Color.parseColor(str2), f2);
    }

    public ImmersionBar statusBarColor(String str, String str2, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        return statusBarColorInt(Color.parseColor(str), Color.parseColor(str2), f2);
    }

    public static void setStatusBarView(Activity activity, View... viewArr) {
        setStatusBarView(activity, getStatusBarHeight(activity), viewArr);
    }

    public static void setStatusBarView(android.support.v4.app.Fragment fragment, int i2, View... viewArr) {
        if (fragment != null) {
            setStatusBarView(fragment.getActivity(), i2, viewArr);
        }
    }

    public ImmersionBar titleBar(@IdRes int i2, View view) {
        return titleBar(view.findViewById(i2), true);
    }

    public static void setStatusBarView(android.support.v4.app.Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setStatusBarView(fragment.getActivity(), viewArr);
        }
    }

    public ImmersionBar titleBar(@IdRes int i2, View view, boolean z) {
        return titleBar(view.findViewById(i2), z);
    }

    public static void setStatusBarView(Fragment fragment, int i2, View... viewArr) {
        if (fragment != null) {
            setStatusBarView(fragment.getActivity(), i2, viewArr);
        }
    }

    public static void setTitleBarMarginTop(Activity activity, View... viewArr) {
        setTitleBarMarginTop(activity, getStatusBarHeight(activity), viewArr);
    }

    public static void setStatusBarView(Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setStatusBarView(fragment.getActivity(), viewArr);
        }
    }

    public static void setTitleBarMarginTop(android.support.v4.app.Fragment fragment, int i2, View... viewArr) {
        if (fragment != null) {
            setTitleBarMarginTop(fragment.getActivity(), i2, viewArr);
        }
    }

    public static void setTitleBar(Activity activity, View... viewArr) {
        setTitleBar(activity, getStatusBarHeight(activity), viewArr);
    }

    public static void setTitleBarMarginTop(android.support.v4.app.Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setTitleBarMarginTop(fragment.getActivity(), viewArr);
        }
    }

    public static void setTitleBar(android.support.v4.app.Fragment fragment, int i2, View... viewArr) {
        if (fragment != null) {
            setTitleBar(fragment.getActivity(), i2, viewArr);
        }
    }

    public static void setTitleBarMarginTop(Fragment fragment, int i2, View... viewArr) {
        if (fragment != null) {
            setTitleBarMarginTop(fragment.getActivity(), i2, viewArr);
        }
    }

    public static void setTitleBar(android.support.v4.app.Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setTitleBar(fragment.getActivity(), viewArr);
        }
    }

    public static void setTitleBarMarginTop(Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setTitleBarMarginTop(fragment.getActivity(), viewArr);
        }
    }

    public ImmersionBar(android.support.v4.app.Fragment fragment) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsFragment = true;
        this.mActivity = fragment.getActivity();
        this.mSupportFragment = fragment;
        checkInitWithActivity();
        initCommonParameter(this.mActivity.getWindow());
    }

    public static void setTitleBar(Fragment fragment, int i2, View... viewArr) {
        if (fragment != null) {
            setTitleBar(fragment.getActivity(), i2, viewArr);
        }
    }

    public static void setTitleBar(Fragment fragment, View... viewArr) {
        if (fragment != null) {
            setTitleBar(fragment.getActivity(), viewArr);
        }
    }

    public ImmersionBar(Fragment fragment) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsFragment = true;
        this.mActivity = fragment.getActivity();
        this.mFragment = fragment;
        checkInitWithActivity();
        initCommonParameter(this.mActivity.getWindow());
    }

    public ImmersionBar(DialogFragment dialogFragment) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsDialog = true;
        this.mIsDialogFragment = true;
        this.mActivity = dialogFragment.getActivity();
        this.mSupportFragment = dialogFragment;
        this.mDialog = dialogFragment.getDialog();
        checkInitWithActivity();
        initCommonParameter(this.mDialog.getWindow());
    }

    public ImmersionBar(android.app.DialogFragment dialogFragment) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsDialog = true;
        this.mIsDialogFragment = true;
        this.mActivity = dialogFragment.getActivity();
        this.mFragment = dialogFragment;
        this.mDialog = dialogFragment.getDialog();
        checkInitWithActivity();
        initCommonParameter(this.mDialog.getWindow());
    }

    public ImmersionBar(Activity activity, Dialog dialog) {
        this.mIsActivity = false;
        this.mIsFragment = false;
        this.mIsDialogFragment = false;
        this.mIsDialog = false;
        this.mNavigationBarHeight = 0;
        this.mNavigationBarWidth = 0;
        this.mActionBarHeight = 0;
        this.mFitsKeyboard = null;
        this.mTagMap = new HashMap();
        this.mFitsStatusBarType = 0;
        this.mInitialized = false;
        this.mIsActionBarBelowLOLLIPOP = false;
        this.mKeyboardTempEnable = false;
        this.mPaddingLeft = 0;
        this.mPaddingTop = 0;
        this.mPaddingRight = 0;
        this.mPaddingBottom = 0;
        this.mIsDialog = true;
        this.mActivity = activity;
        this.mDialog = dialog;
        checkInitWithActivity();
        initCommonParameter(this.mDialog.getWindow());
    }
}
