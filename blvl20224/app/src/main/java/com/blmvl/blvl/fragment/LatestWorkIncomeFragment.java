package com.blmvl.blvl.fragment;

import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.WorkIncomeAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.fragment.LatestWorkIncomeFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.k.a0;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.r.a.a.a.j;
import e.r.a.a.e.b;
import e.r.a.a.e.d;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class LatestWorkIncomeFragment extends AbsLazyFragment implements d, b {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f788e;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout f789f;

    /* renamed from: g  reason: collision with root package name */
    public WorkIncomeAdapter f790g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f791h = false;

    /* renamed from: i  reason: collision with root package name */
    public int f792i = 1;
    public boolean j = true;
    public MultipleStatusLayout k;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            LatestWorkIncomeFragment.this.v();
            if (LatestWorkIncomeFragment.this.f790g.getItemCount() == 0) {
                LatestWorkIncomeFragment.this.k.d();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            LatestWorkIncomeFragment.this.v();
            if (!TextUtils.isEmpty(str)) {
                m0.c(LatestWorkIncomeFragment.this.getContext(), str);
            }
            if (LatestWorkIncomeFragment.this.f790g.getItemCount() == 0) {
                LatestWorkIncomeFragment.this.k.d();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            LatestWorkIncomeFragment.this.v();
            if (LatestWorkIncomeFragment.this.f790g.getItemCount() == 0) {
                LatestWorkIncomeFragment.this.k.f();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                LatestWorkIncomeFragment.this.v();
                if (!TextUtils.isEmpty(str)) {
                    String string = JSON.parseObject(str).getString(LitePalParser.NODE_LIST);
                    if (!TextUtils.isEmpty(string)) {
                        List parseArray = JSON.parseArray(string, VideoBean.class);
                        if (parseArray == null || parseArray.isEmpty()) {
                            LatestWorkIncomeFragment.this.D();
                        } else {
                            if (LatestWorkIncomeFragment.this.f792i == 1) {
                                LatestWorkIncomeFragment.this.f790g.refreshAddItems(parseArray);
                            } else {
                                LatestWorkIncomeFragment.this.f790g.addItems(parseArray);
                            }
                            LatestWorkIncomeFragment.c(LatestWorkIncomeFragment.this);
                        }
                    } else {
                        LatestWorkIncomeFragment.this.D();
                    }
                } else {
                    LatestWorkIncomeFragment.this.D();
                }
                if (LatestWorkIncomeFragment.this.f790g.getItemCount() == 0) {
                    LatestWorkIncomeFragment.this.k.c();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (LatestWorkIncomeFragment.this.f790g.getItemCount() == 0) {
                    LatestWorkIncomeFragment.this.k.d();
                }
            }
        }
    }

    public static /* synthetic */ int c(LatestWorkIncomeFragment latestWorkIncomeFragment) {
        int i2 = latestWorkIncomeFragment.f792i;
        latestWorkIncomeFragment.f792i = i2 + 1;
        return i2;
    }

    public static LatestWorkIncomeFragment newInstance() {
        return new LatestWorkIncomeFragment();
    }

    public final void A() {
        if (!this.f791h) {
            this.f791h = true;
            this.f792i = 1;
            this.f789f.d(true);
            this.f789f.f(false);
            this.j = true;
            w();
        }
    }

    public final void D() {
        this.f789f.d(false);
        this.f789f.f(true);
        this.j = false;
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        b(view);
        v.a("BL_LATEST_WORK_INCOME_PAGE");
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        e.c.a.i.d.b("getLatestWorkIncomeList");
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        SmartRefreshLayout smartRefreshLayout = this.f789f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.a();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_work_income;
    }

    public final void v() {
        this.f791h = false;
        this.f789f.d();
        this.f789f.b();
    }

    public final void w() {
        this.k.a();
        e.c.a.i.d.g(this.f792i, new a());
    }

    public final void x() {
        if (!this.f791h && this.j) {
            this.f791h = true;
            w();
        }
    }

    @Override // e.r.a.a.e.b
    public void a(@NonNull j jVar) {
        x();
    }

    public final void b(View view) {
        this.f788e = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f789f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
        this.f789f.a(a0.b(getContext()));
        this.f789f.a(a0.a(getContext()));
        this.f789f.a((d) this);
        this.f789f.a((b) this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f788e.setLayoutManager(linearLayoutManager);
        this.f790g = new WorkIncomeAdapter();
        this.f788e.setAdapter(this.f790g);
        this.k = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
        this.k.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LatestWorkIncomeFragment.this.c(view2);
            }
        });
    }

    public /* synthetic */ void c(View view) {
        this.f789f.a();
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        A();
    }
}
