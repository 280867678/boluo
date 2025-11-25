package com.comod.baselib.fragment;



import android.view.View;

public abstract class AbsLazyFragment extends AbsFragment {

    /* renamed from: b */
    public boolean f1519b = false;

    /* renamed from: c */
    public boolean f1520c = false;

    /* renamed from: d */
    public boolean f1521d = false;

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: a */
    public void mo13296a(View view) {
        this.f1520c = true;
        initView(view);
        mo15010t();
    }

    public abstract void initView(View view);

    @Override // android.support.p001v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    public abstract void onLazyLoad();

    @Override // android.support.p001v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.f1521d = z;
        mo15010t();
    }

    /* renamed from: t */
    public final void mo15010t() {
        if (this.f1520c && this.f1521d && !this.f1519b) {
            onLazyLoad();
            this.f1519b = true;
        }
    }
}
