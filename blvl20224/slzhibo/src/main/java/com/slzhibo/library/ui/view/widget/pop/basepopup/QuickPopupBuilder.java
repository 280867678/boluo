package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.app.Activity;
import android.app.Dialog;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.view.View;
import com.slzhibo.library.ui.view.widget.pop.widget.QuickPopup;
import e.t.a.h.f.k.y.a.k;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class QuickPopupBuilder implements LifecycleObserver {

    /* renamed from: c  reason: collision with root package name */
    public WeakReference<Object> f5478c;

    /* renamed from: d  reason: collision with root package name */
    public int f5479d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f5480e = 0;

    /* renamed from: b  reason: collision with root package name */
    public k f5477b = k.A();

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
            QuickPopupBuilder.this.onDestroy();
        }
    }

    public QuickPopupBuilder(Object obj) {
        this.f5478c = new WeakReference<>(obj);
        Activity a2 = BasePopupHelper.a(obj, false);
        if (a2 instanceof LifecycleOwner) {
            ((LifecycleOwner) a2).getLifecycle().addObserver(this);
        } else if (a2 != null) {
            a2.getWindow().getDecorView().addOnAttachStateChangeListener(new a());
        }
    }

    public static QuickPopupBuilder a(Fragment fragment) {
        return new QuickPopupBuilder(fragment);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.f5478c = null;
    }

    public QuickPopupBuilder a(int i2) {
        this.f5477b.a(i2);
        return this;
    }

    public QuickPopupBuilder a(k kVar) {
        if (kVar == null) {
            return this;
        }
        k kVar2 = this.f5477b;
        if (kVar != kVar2) {
            kVar.a(kVar2.f13773b);
        }
        this.f5477b = kVar;
        return this;
    }

    public QuickPopup a() {
        WeakReference<Object> weakReference = this.f5478c;
        Object obj = weakReference == null ? null : weakReference.get();
        if (obj instanceof Context) {
            return new QuickPopup((Context) obj, this.f5479d, this.f5480e, this.f5477b);
        }
        if (obj instanceof Fragment) {
            return new QuickPopup((Fragment) obj, this.f5479d, this.f5480e, this.f5477b);
        }
        if (obj instanceof Dialog) {
            return new QuickPopup((Dialog) obj, this.f5479d, this.f5480e, this.f5477b);
        }
        throw new NullPointerException("宿主已经被销毁");
    }

    public QuickPopup a(View view) {
        QuickPopup a2 = a();
        a2.d(view);
        return a2;
    }
}
