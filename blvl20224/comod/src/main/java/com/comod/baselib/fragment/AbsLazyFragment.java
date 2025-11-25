package com.comod.baselib.fragment;

import android.view.View;

/* loaded from: classes.dex */
public abstract class AbsLazyFragment extends AbsFragment {

    /* renamed from: b  reason: collision with root package name */
    public boolean f943b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f944c = false;

    /* renamed from: d  reason: collision with root package name */
    public boolean f945d = false;

    @Override // com.comod.baselib.fragment.AbsFragment
    public void a(View view) {
        this.f944c = true;
        initView(view);
        t();
    }

    public abstract void initView(View view);

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    public abstract void onLazyLoad();

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f945d = z;
        t();
    }

    public final void t() {
        if (this.f944c && this.f945d && !this.f943b) {
            onLazyLoad();
            this.f943b = true;
        }
    }
}
