package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.blmvl.blvl.fragment.AbsLazyListFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.list.BaseListViewAdapter.c;
import com.comod.baselib.util.SpacesItemDecoration;
import com.comod.baselib.view.MultipleStatusLayout;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.PostRequest;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.f.a.d.m0;
import e.r.a.a.a.f;
import e.r.a.a.a.g;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public abstract class AbsLazyListFragment<T extends BaseListViewAdapter.c> extends AbsLazyFragment implements d, e.r.a.a.e.b {

    /* renamed from: h  reason: collision with root package name */
    public RecyclerView f721h;

    /* renamed from: i  reason: collision with root package name */
    public SmartRefreshLayout f722i;
    public MultipleStatusLayout j;
    public BaseListViewAdapter<T> k;
    public int l;
    public RecyclerView.LayoutManager m;

    /* renamed from: e  reason: collision with root package name */
    public boolean f718e = false;

    /* renamed from: f  reason: collision with root package name */
    public int f719f = 1;

    /* renamed from: g  reason: collision with root package name */
    public boolean f720g = true;
    public final e.c.a.i.a n = new c();

    /* loaded from: classes.dex */
    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i2) {
            super.onScrollStateChanged(recyclerView, i2);
            AbsLazyListFragment.this.a(recyclerView, i2);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i2, int i3) {
            super.onScrolled(recyclerView, i2, i3);
            try {
                if (AbsLazyListFragment.this.J() && AbsLazyListFragment.this.O()) {
                    int i4 = 0;
                    if ((AbsLazyListFragment.this.m instanceof GridLayoutManager) || (AbsLazyListFragment.this.m instanceof LinearLayoutManager)) {
                        if (AbsLazyListFragment.this.m instanceof GridLayoutManager) {
                            i4 = ((GridLayoutManager) AbsLazyListFragment.this.D()).findLastVisibleItemPosition();
                        } else {
                            i4 = ((LinearLayoutManager) AbsLazyListFragment.this.D()).findLastVisibleItemPosition();
                        }
                    }
                    if (AbsLazyListFragment.this.k.getItemCount() - i4 < 6) {
                        AbsLazyListFragment.this.T();
                    }
                }
                AbsLazyListFragment.this.a(recyclerView, i2, i3);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends BaseListViewAdapter<T> {
        public b() {
        }

        @Override // com.comod.baselib.list.BaseListViewAdapter
        public e.f.a.b.d<T> createVHDelegate(int i2) {
            return AbsLazyListFragment.this.b(i2);
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {
        public c() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            AbsLazyListFragment.this.X();
            AbsLazyListFragment.this.Z();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            AbsLazyListFragment.this.X();
            AbsLazyListFragment.this.Z();
            if (!TextUtils.isEmpty(str)) {
                m0.c(AbsLazyListFragment.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            AbsLazyListFragment.this.X();
            AbsLazyListFragment.this.a0();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            AbsLazyListFragment.this.X();
            try {
                List<T> a2 = AbsLazyListFragment.this.a(str);
                if (AbsLazyListFragment.this.f719f == 1) {
                    AbsLazyListFragment.this.k.clear();
                }
                if (a2 != null && !a2.isEmpty()) {
                    AbsLazyListFragment.this.k.addItems(a2);
                    if (AbsLazyListFragment.this.f719f > 1) {
                        AbsLazyListFragment.this.b(a2);
                    }
                    if (AbsLazyListFragment.this.J()) {
                        AbsLazyListFragment.this.f719f++;
                    }
                } else if (AbsLazyListFragment.this.J()) {
                    AbsLazyListFragment.this.f722i.d(false);
                    AbsLazyListFragment.this.f722i.g();
                    AbsLazyListFragment.this.f720g = false;
                }
                AbsLazyListFragment.this.Y();
            } catch (Exception e2) {
                e2.printStackTrace();
                AbsLazyListFragment.this.Z();
            }
        }
    }

    public RecyclerView.LayoutManager A() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        return linearLayoutManager;
    }

    public RecyclerView.LayoutManager D() {
        return this.m;
    }

    public BaseListViewAdapter<T> E() {
        return new b();
    }

    public f F() {
        return a0.a(getContext());
    }

    public g H() {
        return a0.b(getContext());
    }

    public abstract String I();

    public boolean J() {
        return true;
    }

    public boolean L() {
        return true;
    }

    public boolean O() {
        return true;
    }

    public void P() {
        this.j.a();
        if (L()) {
            ((PostRequest) e.c.a.i.b.b().b(w(), I()).params(a(this.f719f))).execute(this.n);
        } else {
            ((GetRequest) e.c.a.i.b.b().a(w(), I()).params(a(this.f719f))).execute(this.n);
        }
    }

    public void T() {
        if (!this.f718e && this.f720g) {
            this.f718e = true;
            P();
        }
    }

    public void W() {
        if (!this.f718e) {
            this.f718e = true;
            this.f719f = 1;
            if (J()) {
                this.f722i.d(true);
                this.f722i.g();
                this.f720g = true;
            }
            P();
        }
    }

    public void X() {
        try {
            this.f718e = false;
            this.f722i.d();
            if (J()) {
                this.f722i.b();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void Y() {
        try {
            if (this.k != null && this.k.getItemCount() == 0) {
                this.j.c();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void Z() {
        try {
            if (this.k != null && this.k.getItemCount() == 0) {
                this.j.d();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public abstract List<T> a(String str);

    public void a(Bundle bundle) {
    }

    public void a(RecyclerView recyclerView, int i2) {
    }

    public void a(RecyclerView recyclerView, int i2, int i3) {
    }

    public void a(HttpParams httpParams) {
    }

    public void a0() {
        try {
            if (this.k != null && this.k.getItemCount() == 0) {
                this.j.f();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public e.f.a.b.d<T> b(int i2) {
        return null;
    }

    public /* synthetic */ void b(View view) {
        v();
    }

    public void b(List<T> list) {
    }

    public void c(View view) {
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        try {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.l = arguments.getInt("key_load_method", 1);
                a(arguments);
                this.f721h = (RecyclerView) view.findViewById(R.id.recyclerView);
                this.f722i = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
                this.f722i.a(H());
                this.f722i.a((d) this);
                if (J()) {
                    this.f722i.a(F());
                    this.f722i.a((e.r.a.a.e.b) this);
                }
                this.m = A();
                this.f721h.setLayoutManager(this.m);
                this.f721h.addItemDecoration(x());
                this.k = E();
                this.f721h.setAdapter(this.k);
                this.f721h.addOnScrollListener(new a());
                this.j = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
                this.j.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AbsLazyListFragment.this.b(view2);
                    }
                });
                c(view);
                if (this.l == 2) {
                    v();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        e.c.a.i.d.b(I());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (this.l == 1) {
            v();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_abs_recyclerview;
    }

    public final void v() {
        try {
            if (this.f722i != null) {
                this.f722i.a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public abstract String w();

    public RecyclerView.ItemDecoration x() {
        return new SpacesItemDecoration(0, 0);
    }

    @Override // e.r.a.a.e.b
    public void a(@NonNull j jVar) {
        T();
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        W();
    }

    public HttpParams a(int i2) {
        HttpParams a2 = e.c.a.i.d.a();
        if (J()) {
            a2.put("page", i2, new boolean[0]);
        }
        a(a2);
        e.c.a.i.d.a(a2);
        return a2;
    }
}
