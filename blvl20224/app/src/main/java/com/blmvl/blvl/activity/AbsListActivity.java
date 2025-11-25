package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.blmvl.blvl.activity.AbsListActivity;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.list.BaseListViewAdapter.c;
import com.comod.baselib.util.SpacesItemDecoration;
import com.comod.baselib.view.MultipleStatusLayout;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.PostRequest;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.r.a.a.a.f;
import e.r.a.a.a.g;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public abstract class AbsListActivity<T extends BaseListViewAdapter.c> extends AbsActivity implements d, e.r.a.a.e.b {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f184e;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout f185f;

    /* renamed from: g  reason: collision with root package name */
    public MultipleStatusLayout f186g;

    /* renamed from: h  reason: collision with root package name */
    public BaseListViewAdapter<T> f187h;

    /* renamed from: i  reason: collision with root package name */
    public RecyclerView.LayoutManager f188i;

    /* renamed from: b  reason: collision with root package name */
    public boolean f181b = false;

    /* renamed from: c  reason: collision with root package name */
    public int f182c = 1;

    /* renamed from: d  reason: collision with root package name */
    public boolean f183d = true;
    public final e.c.a.i.a j = new c();

    /* loaded from: classes.dex */
    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i2) {
            super.onScrollStateChanged(recyclerView, i2);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i2, int i3) {
            super.onScrolled(recyclerView, i2, i3);
            try {
                if (AbsListActivity.this.f0()) {
                    int i4 = 0;
                    if ((AbsListActivity.this.f188i instanceof GridLayoutManager) || (AbsListActivity.this.f188i instanceof LinearLayoutManager)) {
                        if (AbsListActivity.this.f188i instanceof GridLayoutManager) {
                            i4 = ((GridLayoutManager) AbsListActivity.this.U()).findLastVisibleItemPosition();
                        } else {
                            i4 = ((LinearLayoutManager) AbsListActivity.this.U()).findLastVisibleItemPosition();
                        }
                    }
                    if (AbsListActivity.this.f187h.getItemCount() - i4 < 6) {
                        AbsListActivity.this.h0();
                    }
                }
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
            return AbsListActivity.this.m(i2);
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {
        public c() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            AbsListActivity.this.j0();
            AbsListActivity.this.l0();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            AbsListActivity.this.j0();
            AbsListActivity.this.l0();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            AbsListActivity.this.j0();
            AbsListActivity.this.m0();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            AbsListActivity.this.j0();
            try {
                List<T> h2 = AbsListActivity.this.h(str);
                if (h2 == null || h2.isEmpty()) {
                    AbsListActivity.this.f185f.d(false);
                    AbsListActivity.this.f185f.g();
                    AbsListActivity.this.f183d = false;
                } else {
                    if (AbsListActivity.this.f182c == 1) {
                        AbsListActivity.this.f187h.refreshAddItems(h2);
                    } else if (AbsListActivity.this.d0()) {
                        AbsListActivity.this.f187h.addItemsNotifyAll(h2);
                    } else {
                        AbsListActivity.this.f187h.addItems(h2);
                    }
                    AbsListActivity.this.f182c++;
                }
                AbsListActivity.this.k0();
            } catch (Exception e2) {
                e2.printStackTrace();
                AbsListActivity.this.l0();
            }
        }
    }

    public final void G() {
        try {
            if (this.f185f != null) {
                this.f185f.a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public abstract String N();

    public RecyclerView.ItemDecoration Q() {
        return new SpacesItemDecoration(0, 0);
    }

    public RecyclerView.LayoutManager R() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        return linearLayoutManager;
    }

    public RecyclerView.LayoutManager U() {
        return this.f188i;
    }

    public final BaseListViewAdapter<T> V() {
        return new b();
    }

    public void a(HttpParams httpParams) {
    }

    public f a0() {
        return a0.a(this);
    }

    public g b0() {
        return a0.b(this);
    }

    public abstract String c0();

    public boolean d0() {
        return false;
    }

    public boolean e0() {
        return true;
    }

    public boolean f0() {
        return true;
    }

    public void g0() {
        this.f186g.a();
        if (e0()) {
            ((PostRequest) e.c.a.i.b.b().b(N(), c0()).params(l(this.f182c))).execute(this.j);
        } else {
            ((GetRequest) e.c.a.i.b.b().a(N(), c0()).params(l(this.f182c))).execute(this.j);
        }
    }

    public abstract List<T> h(String str);

    public final void h0() {
        if (!this.f181b && this.f183d) {
            this.f181b = true;
            g0();
        }
    }

    public void i0() {
        if (!this.f181b) {
            this.f181b = true;
            this.f182c = 1;
            this.f185f.d(true);
            this.f185f.g();
            this.f183d = true;
            g0();
        }
    }

    public void j0() {
        try {
            this.f181b = false;
            this.f185f.d();
            this.f185f.b();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void k0() {
        try {
            if (this.f187h != null && this.f187h.getItemCount() == 0) {
                this.f186g.c();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public HttpParams l(int i2) {
        HttpParams a2 = e.c.a.i.d.a();
        a2.put("page", i2, new boolean[0]);
        a(a2);
        e.c.a.i.d.a(a2);
        return a2;
    }

    public void l0() {
        try {
            if (this.f187h != null && this.f187h.getItemCount() == 0) {
                this.f186g.d();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public abstract e.f.a.b.d<T> m(int i2);

    public void m0() {
        try {
            if (this.f187h != null && this.f187h.getItemCount() == 0) {
                this.f186g.f();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e.c.a.i.d.b(c0());
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_abs_title_recyclerview;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        try {
            this.f184e = (RecyclerView) findViewById(R.id.recyclerView);
            this.f185f = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
            this.f185f.a(b0());
            this.f185f.a(a0());
            this.f185f.a((d) this);
            this.f185f.a((e.r.a.a.e.b) this);
            this.f188i = R();
            this.f184e.setLayoutManager(this.f188i);
            this.f184e.addItemDecoration(Q());
            this.f187h = V();
            this.f184e.setAdapter(this.f187h);
            this.f184e.addOnScrollListener(new a());
            this.f186g = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
            this.f186g.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.c.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbsListActivity.this.a(view);
                }
            });
            G();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        i0();
    }

    public /* synthetic */ void a(View view) {
        G();
    }

    @Override // e.r.a.a.e.b
    public void a(@NonNull j jVar) {
        h0();
    }
}
