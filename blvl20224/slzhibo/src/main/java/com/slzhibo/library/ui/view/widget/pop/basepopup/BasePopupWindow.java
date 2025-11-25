package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.util.AndroidRuntimeException;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.PopupWindow;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import e.t.a.h.f.k.y.a.j;
import e.t.a.h.f.k.y.a.l;
import e.t.a.h.f.k.y.c.a;

/* loaded from: classes.dex */
public abstract class BasePopupWindow implements PopupWindow.OnDismissListener, LifecycleObserver {
    public static int k = Color.parseColor("#8f000000");

    /* renamed from: b  reason: collision with root package name */
    public View f5464b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5465c;

    /* renamed from: d  reason: collision with root package name */
    public BasePopupHelper f5466d;

    /* renamed from: e  reason: collision with root package name */
    public Activity f5467e;

    /* renamed from: f  reason: collision with root package name */
    public Object f5468f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5469g;

    /* renamed from: h  reason: collision with root package name */
    public j f5470h;

    /* renamed from: i  reason: collision with root package name */
    public View f5471i;
    public View j;

    /* loaded from: classes2.dex */
    public static final class CalledFromWrongThreadException extends AndroidRuntimeException {
        public CalledFromWrongThreadException(String str) {
            super(str);
        }
    }

    /* loaded from: classes2.dex */
    public enum GravityMode {
        RELATIVE_TO_ANCHOR,
        ALIGN_TO_ANCHOR_SIDE
    }

    /* loaded from: classes2.dex */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            BasePopupWindow.this.onDestroy();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnAttachStateChangeListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f5473b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f5474c;

        /* loaded from: classes2.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                BasePopupWindow.this.b(bVar.f5473b, bVar.f5474c);
            }
        }

        public b(View view, boolean z) {
            this.f5473b = view;
            this.f5474c = z;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            BasePopupWindow.this.f5469g = false;
            view.removeOnAttachStateChangeListener(this);
            view.post(new a());
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        boolean a(KeyEvent keyEvent);
    }

    /* loaded from: classes2.dex */
    public interface d {
        boolean a(View view, View view2, boolean z);
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a(e.t.a.h.f.k.y.b.c cVar);
    }

    /* loaded from: classes2.dex */
    public static abstract class f implements PopupWindow.OnDismissListener {
        public boolean a() {
            return true;
        }

        public void b() {
        }
    }

    /* loaded from: classes2.dex */
    public interface g {
        void a();
    }

    public BasePopupWindow(Context context) {
        this(context, 0, 0);
    }

    public BasePopupWindow a(LifecycleOwner lifecycleOwner) {
        if (b() instanceof LifecycleOwner) {
            ((LifecycleOwner) b()).getLifecycle().removeObserver(this);
        }
        lifecycleOwner.getLifecycle().addObserver(this);
        return this;
    }

    public void a(@NonNull Rect rect, @NonNull Rect rect2) {
    }

    public void a(View view, boolean z) {
    }

    public void a(Object obj, int i2, int i3) {
    }

    public boolean a(KeyEvent keyEvent) {
        return false;
    }

    public Animation b(int i2, int i3) {
        return k();
    }

    public boolean b(MotionEvent motionEvent) {
        return false;
    }

    public Animator c(int i2, int i3) {
        return l();
    }

    public void c(@NonNull View view) {
    }

    public boolean c(MotionEvent motionEvent) {
        return false;
    }

    public Animation d(int i2, int i3) {
        return m();
    }

    public Animator e(int i2, int i3) {
        return n();
    }

    public BasePopupWindow f(int i2) {
        this.f5466d.y = i2;
        return this;
    }

    public BasePopupWindow g(int i2) {
        this.f5466d.z = i2;
        return this;
    }

    public boolean g() {
        return true;
    }

    public BasePopupWindow h(boolean z) {
        this.f5466d.c(z);
        return this;
    }

    public boolean h() {
        return true;
    }

    public View i() {
        return null;
    }

    public BasePopupWindow i(boolean z) {
        this.f5466d.d(z);
        return this;
    }

    public abstract View j();

    public BasePopupWindow j(boolean z) {
        this.f5466d.a(128, z);
        return this;
    }

    public Animation k() {
        return null;
    }

    @Deprecated
    public BasePopupWindow k(boolean z) {
        return i(z);
    }

    public Animator l() {
        return null;
    }

    public BasePopupWindow l(int i2) {
        this.f5466d.w = i2;
        return this;
    }

    public Animation m() {
        return null;
    }

    public BasePopupWindow m(int i2) {
        this.f5466d.x = i2;
        return this;
    }

    public Animator n() {
        return null;
    }

    public BasePopupWindow n(int i2) {
        this.f5466d.b(i2);
        return this;
    }

    public BasePopupWindow o(int i2) {
        this.f5466d.c(i2);
        return this;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.f5465c = true;
        a("onDestroy");
        this.f5466d.b();
        j jVar = this.f5470h;
        if (jVar != null) {
            jVar.a(true);
        }
        BasePopupHelper basePopupHelper = this.f5466d;
        if (basePopupHelper != null) {
            basePopupHelper.a(true);
        }
        this.f5468f = null;
        this.f5464b = null;
        this.f5470h = null;
        this.j = null;
        this.f5471i = null;
        this.f5467e = null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        f fVar = this.f5466d.q;
        if (fVar != null) {
            fVar.onDismiss();
        }
    }

    public BasePopupWindow p(int i2) {
        this.f5466d.p = i2;
        return this;
    }

    public void p() {
    }

    public BasePopupWindow q(int i2) {
        this.f5466d.v = i2;
        return this;
    }

    public BasePopupWindow r(int i2) {
        this.f5466d.e(i2);
        return this;
    }

    public BasePopupWindow(Context context, int i2, int i3) {
        this(context, i2, i3, 0);
    }

    public void b(View view, boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("CalledFromWrongThreadException");
        } else if (!e() && this.f5471i != null) {
            if (this.f5465c) {
                a(new IllegalAccessException("IllegalAccessException"));
                return;
            }
            View c2 = c();
            if (c2 == null) {
                a(new NullPointerException());
            } else if (c2.getWindowToken() == null) {
                a(new IllegalStateException("IllegalStateException"));
                a(c2, view, z);
            } else if (h()) {
                this.f5466d.a(view, z);
                try {
                    if (e()) {
                        a(new IllegalStateException("IllegalStateException"));
                        return;
                    }
                    this.f5466d.O();
                    this.f5470h.showAtLocation(c2, 0, 0, 0);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    q();
                    a(e2);
                }
            }
        }
    }

    @Nullable
    public final View c() {
        this.f5464b = BasePopupHelper.c(this.f5468f);
        return this.f5464b;
    }

    public void d(View view) {
        if (a(view)) {
            if (view != null) {
                this.f5466d.f(true);
            }
            b(view, false);
        }
    }

    public boolean e() {
        j jVar = this.f5470h;
        if (jVar == null) {
            return false;
        }
        return jVar.isShowing();
    }

    public BasePopupWindow f(boolean z) {
        this.f5466d.a(1, z);
        return this;
    }

    public BasePopupWindow g(boolean z) {
        this.f5466d.a(2, z);
        return this;
    }

    public BasePopupWindow h(int i2) {
        this.f5466d.P = i2;
        return this;
    }

    public BasePopupWindow i(int i2) {
        this.f5466d.O = i2;
        return this;
    }

    public BasePopupWindow j(int i2) {
        this.f5466d.R = i2;
        return this;
    }

    public BasePopupWindow k(int i2) {
        this.f5466d.Q = i2;
        return this;
    }

    public boolean o() {
        if (!this.f5466d.D()) {
            return !this.f5466d.E();
        }
        a();
        return true;
    }

    public void q() {
        try {
            try {
                this.f5470h.d();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } finally {
            this.f5466d.M();
        }
    }

    public BasePopupWindow(Fragment fragment) {
        this(fragment, 0, 0);
    }

    public BasePopupWindow e(boolean z) {
        this.f5466d.a(16, z);
        return this;
    }

    public boolean f() {
        if (!this.f5466d.A()) {
            return false;
        }
        a();
        return true;
    }

    public BasePopupWindow(Fragment fragment, int i2, int i3) {
        this(fragment, i2, i3, 0);
    }

    public final void a(Activity activity) {
        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new a());
    }

    public BasePopupWindow c(boolean z) {
        this.f5466d.a(256, z);
        return this;
    }

    public BasePopupWindow e(int i2) {
        this.f5466d.d(i2);
        return this;
    }

    public BasePopupWindow(Dialog dialog, int i2, int i3) {
        this(dialog, i2, i3, 0);
    }

    public BasePopupWindow c(int i2) {
        this.f5466d.a(i2);
        return this;
    }

    public BasePopupWindow d(boolean z) {
        this.f5466d.a(4, z);
        return this;
    }

    public BasePopupWindow(Object obj, int i2, int i3, int i4) {
        this.f5468f = obj;
        Activity b2 = BasePopupHelper.b(obj);
        if (b2 != null) {
            if (b2 instanceof LifecycleOwner) {
                a((LifecycleOwner) b2);
            } else {
                a(b2);
            }
            a(obj, i2, i3);
            this.f5467e = b2;
            this.f5466d = new BasePopupHelper(this);
            a(i2, i3);
            return;
        }
        throw new NullPointerException();
    }

    public BasePopupWindow d(int i2) {
        if (i2 == 0) {
            return a((Drawable) null);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return a(b().getDrawable(i2));
        }
        return a(b().getResources().getDrawable(i2));
    }

    public void a(int i2, int i3) {
        this.f5471i = j();
        this.f5466d.c(this.f5471i);
        this.j = i();
        if (this.j == null) {
            this.j = this.f5471i;
        }
        r(i2);
        e(i3);
        this.f5470h = new j(new j.a(b(), this.f5466d));
        this.f5470h.setContentView(this.f5471i);
        this.f5470h.setOnDismissListener(this);
        p(0);
        View view = this.f5471i;
        if (view != null) {
            c(view);
        }
    }

    public View d() {
        return this.j;
    }

    public final boolean a(@Nullable f fVar) {
        boolean g2 = g();
        return fVar != null ? g2 && fVar.a() : g2;
    }

    public <T extends View> T b(int i2) {
        View view = this.f5471i;
        if (view == null || i2 == 0) {
            return null;
        }
        return (T) view.findViewById(i2);
    }

    public void a(Exception exc) {
        PopupLog.b("BasePopupWindow", "onShowError: ", exc);
        a(exc.getMessage());
    }

    public BasePopupWindow b(f fVar) {
        this.f5466d.q = fVar;
        return this;
    }

    public Activity b() {
        return this.f5467e;
    }

    public void a(MotionEvent motionEvent) {
        if (this.f5466d.E()) {
            l b2 = this.f5470h.b();
            if (b2 == null) {
                View view = this.f5464b;
                if (view != null) {
                    view.getRootView().dispatchTouchEvent(motionEvent);
                } else {
                    this.f5467e.getWindow().getDecorView().getRootView().dispatchTouchEvent(motionEvent);
                }
            } else {
                b2.a(motionEvent);
            }
        }
    }

    public BasePopupWindow b(boolean z) {
        this.f5466d.e(z);
        return this;
    }

    public BasePopupWindow b(View view) {
        this.f5466d.b(view);
        return this;
    }

    public final void a(@NonNull View view, @Nullable View view2, boolean z) {
        if (!this.f5469g) {
            this.f5469g = true;
            view.addOnAttachStateChangeListener(new b(view2, z));
        }
    }

    public View a(int i2) {
        return this.f5466d.a(b(), i2);
    }

    public BasePopupWindow a(Drawable drawable) {
        this.f5466d.a(drawable);
        return this;
    }

    public BasePopupWindow a(boolean z, e eVar) {
        Activity b2 = b();
        if (b2 == null) {
            a("无法配置默认模糊脚本，因为context不是activity");
            return this;
        }
        e.t.a.h.f.k.y.b.c cVar = null;
        if (z) {
            cVar = new e.t.a.h.f.k.y.b.c();
            cVar.a(true);
            cVar.a(-1L);
            cVar.b(-1L);
            if (eVar != null) {
                eVar.a(cVar);
            }
            View c2 = c();
            if (!(c2 instanceof ViewGroup) || c2.getId() != 16908290) {
                cVar.a(c2);
            } else {
                cVar.a(((ViewGroup) b2.getWindow().getDecorView()).getChildAt(0));
                cVar.a(true);
            }
        }
        return a(cVar);
    }

    public BasePopupWindow a(e.t.a.h.f.k.y.b.c cVar) {
        this.f5466d.a(cVar);
        return this;
    }

    public BasePopupWindow a(GravityMode gravityMode, int i2) {
        this.f5466d.a(gravityMode, i2);
        return this;
    }

    public BasePopupWindow a(a.c cVar) {
        this.f5466d.K = cVar;
        return this;
    }

    public BasePopupWindow a(c cVar) {
        this.f5466d.L = cVar;
        return this;
    }

    public void a() {
        a(true);
    }

    public void a(boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWrongThreadException("CalledFromWrongThreadException");
        } else if (e() && this.f5471i != null) {
            this.f5466d.b(z);
        }
    }

    public final boolean a(View view) {
        BasePopupHelper basePopupHelper = this.f5466d;
        d dVar = basePopupHelper.r;
        boolean z = true;
        if (dVar == null) {
            return true;
        }
        View view2 = this.f5471i;
        if (basePopupHelper.f5449h == null && basePopupHelper.f5450i == null) {
            z = false;
        }
        return dVar.a(view2, view, z);
    }

    public void a(String str) {
        PopupLog.a("BasePopupWindow", str);
    }
}
