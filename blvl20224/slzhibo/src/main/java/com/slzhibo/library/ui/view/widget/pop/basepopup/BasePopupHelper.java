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
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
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
import com.alibaba.fastjson.asm.Label;
import com.slzhibo.library.R$id;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import e.t.a.h.f.k.y.a.a;
import e.t.a.h.f.k.y.a.j;
import e.t.a.h.f.k.y.c.a;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public final class BasePopupHelper implements a.c, e.t.a.h.f.k.y.a.b, e.t.a.h.f.k.y.a.f {
    public static final int f0 = R$id.base_popup_content_root;
    public static int g0;
    public e.t.a.h.f.k.y.b.c E;
    public View H;
    public EditText I;
    public a.c J;
    public a.c K;
    public BasePopupWindow.c L;
    public ViewGroup.MarginLayoutParams N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public View T;
    public f U;
    public ViewTreeObserver.OnGlobalLayoutListener V;
    public g W;
    public View X;
    public int a0;

    /* renamed from: b  reason: collision with root package name */
    public BasePopupWindow f5443b;
    public int c0;

    /* renamed from: h  reason: collision with root package name */
    public Animation f5449h;

    /* renamed from: i  reason: collision with root package name */
    public Animator f5450i;
    public Animation j;
    public Animator k;
    public long n;
    public long o;
    public int p;
    public BasePopupWindow.f q;
    public BasePopupWindow.d r;
    public BasePopupWindow.g s;
    public BasePopupWindow.GravityMode t;
    public BasePopupWindow.GravityMode u;
    public int w;
    public int x;
    public int y;
    public int z;

    /* renamed from: d  reason: collision with root package name */
    public Animation f5445d = new a(this, 0.0f, 1.0f);

    /* renamed from: e  reason: collision with root package name */
    public Animation f5446e = new b(this, 1.0f, 0.0f);

    /* renamed from: f  reason: collision with root package name */
    public int f5447f = f0;

    /* renamed from: g  reason: collision with root package name */
    public int f5448g = 151912637;
    public int v = 0;
    public int A = 0;
    public int B = 0;
    public int C = 0;
    public Drawable F = new ColorDrawable(BasePopupWindow.k);
    public int G = 48;
    public int M = 16;
    public int b0 = 805306368;
    public int d0 = Label.FORWARD_REFERENCE_TYPE_SHORT;
    public Runnable e0 = new e();
    public Rect D = new Rect();
    public Rect Y = new Rect();
    public Rect Z = new Rect();

    /* renamed from: c  reason: collision with root package name */
    public WeakHashMap<Object, a.AbstractC0158a> f5444c = new WeakHashMap<>();
    public Animation l = this.f5445d;
    public Animation m = this.f5446e;

    /* loaded from: classes2.dex */
    public enum ShowMode {
        RELATIVE_TO_ANCHOR,
        SCREEN,
        POSITION
    }

    /* loaded from: classes2.dex */
    public class a extends AlphaAnimation {
        public a(BasePopupHelper basePopupHelper, float f2, float f3) {
            super(f2, f3);
            setFillAfter(true);
            setInterpolator(new DecelerateInterpolator());
            setDuration(Resources.getSystem().getInteger(17694720));
        }
    }

    /* loaded from: classes2.dex */
    public class b extends AlphaAnimation {
        public b(BasePopupHelper basePopupHelper, float f2, float f3) {
            super(f2, f3);
            setFillAfter(true);
            setInterpolator(new DecelerateInterpolator());
            setDuration(Resources.getSystem().getInteger(17694720));
        }
    }

    /* loaded from: classes2.dex */
    public class c implements ViewTreeObserver.OnGlobalLayoutListener {
        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            BasePopupHelper.this.f5443b.j.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            BasePopupHelper basePopupHelper = BasePopupHelper.this;
            basePopupHelper.f(basePopupHelper.f5443b.j.getWidth(), BasePopupHelper.this.f5443b.j.getHeight());
        }
    }

    /* loaded from: classes2.dex */
    public class d implements a.c {
        public d() {
        }

        @Override // e.t.a.h.f.k.y.c.a.c
        public void a(Rect rect, boolean z) {
            BasePopupHelper.this.a(rect, z);
            if (!BasePopupHelper.this.f5443b.e()) {
                e.t.a.h.f.k.y.c.b.b(BasePopupHelper.this.f5443b.b().getWindow().getDecorView(), BasePopupHelper.this.V);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupHelper basePopupHelper = BasePopupHelper.this;
            basePopupHelper.f5448g &= -8388609;
            BasePopupWindow basePopupWindow = basePopupHelper.f5443b;
            if (basePopupWindow != null) {
                basePopupWindow.q();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public View f5454a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f5455b;

        public f(View view, boolean z) {
            this.f5454a = view;
            this.f5455b = z;
        }
    }

    /* loaded from: classes2.dex */
    public class g implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: b  reason: collision with root package name */
        public View f5456b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f5457c;

        /* renamed from: d  reason: collision with root package name */
        public float f5458d;

        /* renamed from: e  reason: collision with root package name */
        public float f5459e;

        /* renamed from: f  reason: collision with root package name */
        public int f5460f;

        /* renamed from: g  reason: collision with root package name */
        public int f5461g;

        /* renamed from: h  reason: collision with root package name */
        public int f5462h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f5463i;
        public boolean j;
        public Rect k = new Rect();
        public Rect l = new Rect();

        public g(View view) {
            this.f5456b = view;
        }

        public void b() {
            View view = this.f5456b;
            if (view != null && this.f5457c) {
                try {
                    view.getViewTreeObserver().removeOnPreDrawListener(this);
                } catch (Exception unused) {
                }
                this.f5457c = false;
            }
        }

        public void c() {
            View view = this.f5456b;
            if (view != null) {
                float x = view.getX();
                float y = this.f5456b.getY();
                int width = this.f5456b.getWidth();
                int height = this.f5456b.getHeight();
                int visibility = this.f5456b.getVisibility();
                boolean isShown = this.f5456b.isShown();
                this.j = !(x == this.f5458d && y == this.f5459e && width == this.f5460f && height == this.f5461g && visibility == this.f5462h) && this.f5457c;
                if (!this.j) {
                    this.f5456b.getGlobalVisibleRect(this.l);
                    if (!this.l.equals(this.k)) {
                        this.k.set(this.l);
                        if (!a(this.f5456b, this.f5463i, isShown)) {
                            this.j = true;
                        }
                    }
                }
                this.f5458d = x;
                this.f5459e = y;
                this.f5460f = width;
                this.f5461g = height;
                this.f5462h = visibility;
                this.f5463i = isShown;
            }
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (this.f5456b == null) {
                return true;
            }
            c();
            if (this.j) {
                BasePopupHelper.this.b(this.f5456b, false);
            }
            return true;
        }

        public void a() {
            View view = this.f5456b;
            if (view != null && !this.f5457c) {
                view.getGlobalVisibleRect(this.k);
                c();
                this.f5456b.getViewTreeObserver().addOnPreDrawListener(this);
                this.f5457c = true;
            }
        }

        public final boolean a(View view, boolean z, boolean z2) {
            if (!z || z2) {
                if (!z && z2 && !BasePopupHelper.this.f5443b.e()) {
                    BasePopupHelper.this.f5443b.b(view, false);
                    return true;
                }
            } else if (BasePopupHelper.this.f5443b.e()) {
                BasePopupHelper.this.b(false);
                return true;
            }
            return false;
        }
    }

    public BasePopupHelper(BasePopupWindow basePopupWindow) {
        ShowMode showMode = ShowMode.SCREEN;
        BasePopupWindow.GravityMode gravityMode = BasePopupWindow.GravityMode.RELATIVE_TO_ANCHOR;
        this.t = gravityMode;
        this.u = gravityMode;
        this.f5443b = basePopupWindow;
    }

    public boolean A() {
        return (this.f5448g & 4) != 0;
    }

    public boolean B() {
        return (this.f5448g & 16) != 0;
    }

    public boolean C() {
        return (this.f5448g & 4096) != 0;
    }

    public boolean D() {
        return (this.f5448g & 1) != 0;
    }

    public boolean E() {
        return (this.f5448g & 2) != 0;
    }

    public boolean F() {
        return (this.f5448g & 32) != 0;
    }

    public boolean G() {
        return (this.f5448g & 8) != 0;
    }

    public boolean H() {
        return (this.f5448g & 128) != 0;
    }

    public boolean I() {
        return (this.f5448g & 16777216) != 0;
    }

    public boolean J() {
        return (this.f5448g & 512) != 0;
    }

    public void K() {
        BasePopupWindow basePopupWindow = this.f5443b;
        if (basePopupWindow != null) {
            basePopupWindow.p();
        }
        BasePopupWindow.g gVar = this.s;
        if (gVar != null) {
            gVar.a();
        }
    }

    public boolean L() {
        return this.f5443b.f();
    }

    public void M() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 21 || i2 == 22) {
            g0--;
            g0 = Math.max(0, g0);
        }
        if (z()) {
            e.t.a.h.f.k.y.c.a.a(this.f5443b.b());
        }
        g gVar = this.W;
        if (gVar != null) {
            gVar.b();
        }
    }

    public boolean N() {
        return this.f5443b.o();
    }

    public void O() {
        Q();
        if ((this.f5448g & 4194304) == 0) {
            if (this.f5449h == null || this.f5450i == null) {
                this.f5443b.j.getViewTreeObserver().addOnGlobalLayoutListener(new c());
            } else {
                f(this.f5443b.j.getWidth(), this.f5443b.j.getHeight());
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 21 || i2 == 22) {
                g0++;
            }
        }
    }

    public void P() {
        f fVar = this.U;
        if (fVar != null) {
            View view = fVar.f5454a;
            if (view == null) {
                view = null;
            }
            a(view, this.U.f5455b);
        }
    }

    public final void Q() {
        if (this.V == null) {
            this.V = e.t.a.h.f.k.y.c.a.a(this.f5443b.b(), new d());
        }
        e.t.a.h.f.k.y.c.b.a(this.f5443b.b().getWindow().getDecorView(), this.V);
        View view = this.X;
        if (view != null) {
            if (this.W == null) {
                this.W = new g(view);
            }
            if (!this.W.f5457c) {
                this.W.a();
            }
        }
    }

    public void R() {
        e.t.a.h.f.k.y.c.b.a(this.Y, this.f5443b.b());
    }

    public BasePopupHelper a(ShowMode showMode) {
        return this;
    }

    public void a(Object obj, a.AbstractC0158a aVar) {
        this.f5444c.put(obj, aVar);
    }

    public Animator b(int i2, int i3) {
        if (this.k == null) {
            this.k = this.f5443b.c(i2, i3);
            Animator animator = this.k;
            if (animator != null) {
                this.o = e.t.a.h.f.k.y.c.c.a(animator, 0L);
                a(this.E);
            }
        }
        return this.k;
    }

    public Animation c(int i2, int i3) {
        if (this.f5449h == null) {
            this.f5449h = this.f5443b.d(i2, i3);
            Animation animation = this.f5449h;
            if (animation != null) {
                this.n = e.t.a.h.f.k.y.c.c.a(animation, 0L);
                a(this.E);
            }
        }
        return this.f5449h;
    }

    public Animator d(int i2, int i3) {
        if (this.f5450i == null) {
            this.f5450i = this.f5443b.e(i2, i3);
            Animator animator = this.f5450i;
            if (animator != null) {
                this.n = e.t.a.h.f.k.y.c.c.a(animator, 0L);
                a(this.E);
            }
        }
        return this.f5450i;
    }

    public void e(int i2, int i3) {
        if (a(i2, i3) == null) {
            b(i2, i3);
        }
        Animation animation = this.j;
        if (animation != null) {
            animation.cancel();
            this.f5443b.j.startAnimation(this.j);
            BasePopupWindow.f fVar = this.q;
            if (fVar != null) {
                fVar.b();
            }
            a(8388608, true);
            return;
        }
        Animator animator = this.k;
        if (animator != null) {
            animator.setTarget(this.f5443b.d());
            this.k.cancel();
            this.k.start();
            BasePopupWindow.f fVar2 = this.q;
            if (fVar2 != null) {
                fVar2.b();
            }
            a(8388608, true);
        }
    }

    public void f(int i2, int i3) {
        if (c(i2, i3) == null) {
            d(i2, i3);
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        a(obtain);
        Animation animation = this.f5449h;
        if (animation != null) {
            animation.cancel();
            this.f5443b.j.startAnimation(this.f5449h);
            return;
        }
        Animator animator = this.f5450i;
        if (animator != null) {
            animator.setTarget(this.f5443b.d());
            this.f5450i.cancel();
            this.f5450i.start();
        }
    }

    public int g() {
        a(this.Z);
        Rect rect = this.Z;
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

    @NonNull
    public ViewGroup.MarginLayoutParams h() {
        if (this.N == null) {
            int i2 = this.A;
            if (i2 == 0) {
                i2 = -1;
            }
            int i3 = this.B;
            if (i3 == 0) {
                i3 = -2;
            }
            this.N = new ViewGroup.MarginLayoutParams(i2, i3);
        }
        if (this.N.width > 0) {
            if (this.Q > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = this.N;
                marginLayoutParams.width = Math.max(marginLayoutParams.width, this.Q);
            }
            if (this.O > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = this.N;
                marginLayoutParams2.width = Math.min(marginLayoutParams2.width, this.O);
            }
        }
        if (this.N.height > 0) {
            if (this.R > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = this.N;
                marginLayoutParams3.height = Math.max(marginLayoutParams3.height, this.R);
            }
            if (this.P > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = this.N;
                marginLayoutParams4.height = Math.min(marginLayoutParams4.height, this.P);
            }
        }
        return this.N;
    }

    public int i() {
        return this.P;
    }

    public int j() {
        return this.O;
    }

    public int k() {
        return this.R;
    }

    public int l() {
        return this.Q;
    }

    public int m() {
        return e.t.a.h.f.k.y.c.b.a(this.Y);
    }

    public int n() {
        return Math.min(this.Y.width(), this.Y.height());
    }

    public int o() {
        return this.w;
    }

    public int p() {
        return this.x;
    }

    public Drawable q() {
        return this.F;
    }

    public int r() {
        return Gravity.getAbsoluteGravity(this.v, this.C);
    }

    public int s() {
        return g0;
    }

    public int t() {
        return this.M;
    }

    public boolean u() {
        if (!J()) {
            return false;
        }
        f fVar = this.U;
        return (fVar == null || !fVar.f5455b) && (this.f5448g & 67108864) != 0;
    }

    public boolean v() {
        if (!J()) {
            return false;
        }
        f fVar = this.U;
        return (fVar == null || !fVar.f5455b) && (this.f5448g & 33554432) != 0;
    }

    public boolean w() {
        return (this.f5448g & 2048) != 0;
    }

    public boolean x() {
        e.t.a.h.f.k.y.b.c cVar = this.E;
        return cVar != null && cVar.g();
    }

    public boolean y() {
        return (this.f5448g & 256) != 0;
    }

    public boolean z() {
        return (this.f5448g & 1024) != 0;
    }

    public void a(Object obj) {
        this.f5444c.remove(obj);
    }

    public void a(Message message) {
        if (message != null && message.what >= 0) {
            for (Map.Entry<Object, a.AbstractC0158a> entry : this.f5444c.entrySet()) {
                if (entry.getValue() != null) {
                    entry.getValue().a(message);
                }
            }
        }
    }

    public View a(Context context, int i2) {
        try {
            View inflate = LayoutInflater.from(context).inflate(i2, (ViewGroup) new FrameLayout(context), false);
            ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
            if (layoutParams != null) {
                a(layoutParams);
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    this.N = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
                } else {
                    this.N = new ViewGroup.MarginLayoutParams(layoutParams);
                }
                if (!(this.A == 0 || this.N.width == this.A)) {
                    this.N.width = this.A;
                }
                if (!(this.B == 0 || this.N.height == this.B)) {
                    this.N.height = this.B;
                }
            }
            return inflate;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public BasePopupHelper b(int i2) {
        if (!F()) {
            this.c0 = i2;
        } else {
            this.d0 = i2;
            this.c0 = i2;
        }
        return this;
    }

    public BasePopupHelper c(int i2) {
        if (!G()) {
            this.a0 = i2;
        } else {
            this.b0 = i2;
            this.a0 = i2;
        }
        return this;
    }

    public BasePopupHelper d(int i2) {
        if (i2 != 0) {
            h().height = i2;
        }
        return this;
    }

    public Rect d() {
        return this.D;
    }

    public BasePopupHelper d(boolean z) {
        if (!z && e.t.a.h.f.k.y.c.b.a(this.f5443b.b())) {
            Log.e("BasePopupWindow", "setOverlayStatusbar: 全屏Activity下没有StatusBar，此处不能设置为false");
            z = true;
        }
        a(8, z);
        if (!z) {
            this.a0 = this.b0;
            this.b0 = 0;
        } else {
            this.b0 = this.a0;
        }
        return this;
    }

    public BasePopupHelper b(View view) {
        if (view == null) {
            g gVar = this.W;
            if (gVar != null) {
                gVar.b();
                this.W = null;
            }
            this.X = null;
            return this;
        }
        this.X = view;
        return this;
    }

    public BasePopupHelper c(boolean z) {
        a(32, z);
        if (!z) {
            this.c0 = this.d0;
            this.d0 = 0;
        } else {
            this.d0 = this.c0;
        }
        return this;
    }

    public BasePopupHelper f(boolean z) {
        a(512, z);
        return this;
    }

    public int c() {
        if (w() && this.G == 0) {
            this.G = 48;
        }
        return this.G;
    }

    public e.t.a.h.f.k.y.b.c f() {
        return this.E;
    }

    public boolean b(MotionEvent motionEvent) {
        return this.f5443b.b(motionEvent);
    }

    public void b(boolean z) {
        BasePopupWindow basePopupWindow = this.f5443b;
        if (basePopupWindow != null && basePopupWindow.a(this.q) && this.f5443b.j != null) {
            if (!z || (this.f5448g & 8388608) == 0) {
                Message a2 = e.t.a.h.f.k.y.a.a.a(2);
                if (z) {
                    e(this.f5443b.j.getWidth(), this.f5443b.j.getHeight());
                    a2.arg1 = 1;
                    this.f5443b.j.removeCallbacks(this.e0);
                    this.f5443b.j.postDelayed(this.e0, Math.max(this.o, 0L));
                } else {
                    a2.arg1 = 0;
                    this.f5443b.q();
                }
                e.t.a.h.f.k.y.a.e.b(this.f5443b);
                a(a2);
            }
        }
    }

    public BasePopupHelper e(int i2) {
        if (i2 != 0) {
            h().width = i2;
        }
        return this;
    }

    public BasePopupHelper c(View view) {
        if (view == null) {
            return this;
        }
        if (view.getId() == -1) {
            view.setId(f0);
        }
        this.f5447f = view.getId();
        return this;
    }

    public BasePopupHelper e(boolean z) {
        a(2048, z);
        if (!z) {
            a(0);
        }
        return this;
    }

    public void a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null && this.v == 0) {
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                this.v = ((LinearLayout.LayoutParams) layoutParams).gravity;
            } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                this.v = ((FrameLayout.LayoutParams) layoutParams).gravity;
            }
        }
    }

    public View e() {
        return this.H;
    }

    public boolean c(MotionEvent motionEvent) {
        return this.f5443b.c(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    @android.support.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static View c(Object r2) {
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
            boolean r0 = r2 instanceof android.support.v4.app.DialogFragment
            if (r0 == 0) goto L_0x0028
            android.support.v4.app.DialogFragment r2 = (android.support.v4.app.DialogFragment) r2
            android.app.Dialog r0 = r2.getDialog()
            if (r0 != 0) goto L_0x001f
            android.view.View r2 = r2.getView()
            goto L_0x0032
        L_0x001f:
            android.app.Dialog r2 = r2.getDialog()
            android.view.Window r2 = r2.getWindow()
            goto L_0x000b
        L_0x0028:
            boolean r0 = r2 instanceof android.support.v4.app.Fragment
            if (r0 == 0) goto L_0x0034
            android.support.v4.app.Fragment r2 = (android.support.v4.app.Fragment) r2
            android.view.View r2 = r2.getView()
        L_0x0032:
            r0 = r1
            goto L_0x004c
        L_0x0034:
            boolean r0 = r2 instanceof android.content.Context
            if (r0 == 0) goto L_0x004a
            android.content.Context r2 = (android.content.Context) r2
            android.app.Activity r2 = e.t.a.h.f.k.y.c.c.a(r2)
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
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupHelper.c(java.lang.Object):android.view.View");
    }

    public Animation a(int i2, int i3) {
        if (this.j == null) {
            this.j = this.f5443b.b(i2, i3);
            Animation animation = this.j;
            if (animation != null) {
                this.o = e.t.a.h.f.k.y.c.c.a(animation, 0L);
                a(this.E);
            }
        }
        return this.j;
    }

    public void a(e.t.a.h.f.k.y.b.c cVar) {
        this.E = cVar;
        if (cVar != null) {
            if (cVar.b() <= 0) {
                long j = this.n;
                if (j > 0) {
                    cVar.a(j);
                }
            }
            if (cVar.c() <= 0) {
                long j2 = this.o;
                if (j2 > 0) {
                    cVar.b(j2);
                }
            }
        }
    }

    public void b() {
        Animation animation = this.j;
        if (animation != null) {
            animation.cancel();
        }
        Animator animator = this.k;
        if (animator != null) {
            animator.cancel();
        }
        BasePopupWindow basePopupWindow = this.f5443b;
        if (basePopupWindow != null) {
            e.t.a.h.f.k.y.c.a.a(basePopupWindow.b());
        }
        Runnable runnable = this.e0;
        if (runnable != null) {
            runnable.run();
        }
    }

    public BasePopupHelper a(BasePopupWindow.GravityMode gravityMode, int i2) {
        a(gravityMode, gravityMode);
        this.v = i2;
        return this;
    }

    public void b(View view, boolean z) {
        if (this.f5443b.e() && this.f5443b.f5471i != null) {
            a(view, z);
            this.f5443b.f5470h.update();
        }
    }

    public BasePopupHelper a(BasePopupWindow.GravityMode gravityMode, BasePopupWindow.GravityMode gravityMode2) {
        this.t = gravityMode;
        this.u = gravityMode2;
        return this;
    }

    @Nullable
    public static Activity b(Object obj) {
        return a(obj, true);
    }

    public BasePopupHelper a(View view) {
        if (view == null) {
            return this;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.D.set(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
        return this;
    }

    public void a(Rect rect) {
        if (rect != null) {
            if (Build.VERSION.SDK_INT < 28) {
                rect.setEmpty();
                return;
            }
            try {
                DisplayCutout displayCutout = this.f5443b.b().getWindow().getDecorView().getRootWindowInsets().getDisplayCutout();
                if (displayCutout == null) {
                    rect.setEmpty();
                } else {
                    rect.set(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                }
            } catch (Exception e2) {
                PopupLog.a(e2);
            }
        }
    }

    public BasePopupHelper a(Drawable drawable) {
        this.F = drawable;
        return this;
    }

    public BasePopupHelper a(int i2) {
        this.G = i2;
        return this;
    }

    public void a(View view, boolean z) {
        f fVar = this.U;
        if (fVar == null) {
            this.U = new f(view, z);
        } else {
            fVar.f5454a = view;
            fVar.f5455b = z;
        }
        if (z) {
            a(ShowMode.POSITION);
        } else {
            a(view == null ? ShowMode.SCREEN : ShowMode.RELATIVE_TO_ANCHOR);
        }
        a(view);
        a();
    }

    public final void a() {
        j jVar;
        BasePopupWindow basePopupWindow = this.f5443b;
        if (basePopupWindow != null && (jVar = basePopupWindow.f5470h) != null) {
            jVar.setSoftInputMode(this.M);
            this.f5443b.f5470h.setAnimationStyle(this.p);
            this.f5443b.f5470h.setTouchable((this.f5448g & 134217728) != 0);
        }
    }

    public void a(int i2, boolean z) {
        if (!z) {
            this.f5448g = (i2 ^ (-1)) & this.f5448g;
            return;
        }
        this.f5448g |= i2;
        if (i2 == 256) {
            this.f5448g |= 512;
        }
    }

    public boolean a(KeyEvent keyEvent) {
        BasePopupWindow.c cVar = this.L;
        if (cVar == null || !cVar.a(keyEvent)) {
            return this.f5443b.a(keyEvent);
        }
        return true;
    }

    public void a(@NonNull Rect rect, @NonNull Rect rect2) {
        BasePopupWindow basePopupWindow = this.f5443b;
        if (basePopupWindow != null) {
            basePopupWindow.a(rect, rect2);
        }
    }

    @Override // e.t.a.h.f.k.y.c.a.c
    public void a(Rect rect, boolean z) {
        a.c cVar = this.J;
        if (cVar != null) {
            cVar.a(rect, z);
        }
        a.c cVar2 = this.K;
        if (cVar2 != null) {
            cVar2.a(rect, z);
        }
    }

    public void a(MotionEvent motionEvent) {
        BasePopupWindow basePopupWindow = this.f5443b;
        if (basePopupWindow != null) {
            basePopupWindow.a(motionEvent);
        }
    }

    @Nullable
    public static Activity a(Object obj, boolean z) {
        Activity activity;
        if (obj instanceof Context) {
            activity = e.t.a.h.f.k.y.c.c.a((Context) obj);
        } else if (obj instanceof Fragment) {
            activity = ((Fragment) obj).getActivity();
        } else {
            activity = obj instanceof Dialog ? e.t.a.h.f.k.y.c.c.a(((Dialog) obj).getContext()) : null;
        }
        return (activity != null || !z) ? activity : e.t.a.h.f.k.y.a.c.d().a();
    }

    public void a(boolean z) {
        View view;
        BasePopupWindow basePopupWindow = this.f5443b;
        if (!(basePopupWindow == null || (view = basePopupWindow.j) == null)) {
            view.removeCallbacks(this.e0);
        }
        WeakHashMap<Object, a.AbstractC0158a> weakHashMap = this.f5444c;
        if (weakHashMap != null) {
            weakHashMap.clear();
        }
        Animation animation = this.f5449h;
        if (animation != null) {
            animation.cancel();
            this.f5449h.setAnimationListener(null);
        }
        Animation animation2 = this.j;
        if (animation2 != null) {
            animation2.cancel();
            this.j.setAnimationListener(null);
        }
        Animator animator = this.f5450i;
        if (animator != null) {
            animator.cancel();
            this.f5450i.removeAllListeners();
        }
        Animator animator2 = this.k;
        if (animator2 != null) {
            animator2.cancel();
            this.k.removeAllListeners();
        }
        e.t.a.h.f.k.y.b.c cVar = this.E;
        if (cVar != null) {
            cVar.a();
        }
        f fVar = this.U;
        if (fVar != null) {
            fVar.f5454a = null;
        }
        if (this.V != null) {
            e.t.a.h.f.k.y.c.b.b(this.f5443b.b().getWindow().getDecorView(), this.V);
        }
        g gVar = this.W;
        if (gVar != null) {
            gVar.b();
        }
        this.e0 = null;
        this.f5449h = null;
        this.j = null;
        this.f5450i = null;
        this.k = null;
        this.f5444c = null;
        this.f5443b = null;
        this.s = null;
        this.q = null;
        this.r = null;
        this.E = null;
        this.F = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.U = null;
        this.W = null;
        this.X = null;
        this.V = null;
        this.K = null;
        this.L = null;
        this.T = null;
    }
}
