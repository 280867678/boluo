package com.blmvl.blvl.fragment;

import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.WorkIncomeAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.fragment.HottestWorkIncomeFragment;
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
public class HottestWorkIncomeFragment extends AbsLazyFragment implements d, b {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f782e;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout f783f;

    /* renamed from: g  reason: collision with root package name */
    public WorkIncomeAdapter f784g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f785h = false;

    /* renamed from: i  reason: collision with root package name */
    public int f786i = 1;
    public boolean j = true;
    public MultipleStatusLayout k;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            HottestWorkIncomeFragment.this.v();
            if (HottestWorkIncomeFragment.this.f784g.getItemCount() == 0) {
                HottestWorkIncomeFragment.this.k.d();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            HottestWorkIncomeFragment.this.v();
            if (!TextUtils.isEmpty(str)) {
                m0.c(HottestWorkIncomeFragment.this.getContext(), str);
            }
            if (HottestWorkIncomeFragment.this.f784g.getItemCount() == 0) {
                HottestWorkIncomeFragment.this.k.d();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            HottestWorkIncomeFragment.this.v();
            if (HottestWorkIncomeFragment.this.f784g.getItemCount() == 0) {
                HottestWorkIncomeFragment.this.k.f();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                HottestWorkIncomeFragment.this.v();
                if (!TextUtils.isEmpty(str)) {
                    String string = JSON.parseObject(str).getString(LitePalParser.NODE_LIST);
                    if (!TextUtils.isEmpty(string)) {
                        List parseArray = JSON.parseArray(string, VideoBean.class);
                        if (parseArray == null || parseArray.isEmpty()) {
                            HottestWorkIncomeFragment.this.D();
                        } else {
                            if (HottestWorkIncomeFragment.this.f786i == 1) {
                                HottestWorkIncomeFragment.this.f784g.refreshAddItems(parseArray);
                            } else {
                                HottestWorkIncomeFragment.this.f784g.addItems(parseArray);
                            }
                            HottestWorkIncomeFragment.c(HottestWorkIncomeFragment.this);
                        }
                    } else {
                        HottestWorkIncomeFragment.this.D();
                    }
                } else {
                    HottestWorkIncomeFragment.this.D();
                }
                if (HottestWorkIncomeFragment.this.f784g.getItemCount() == 0) {
                    HottestWorkIncomeFragment.this.k.c();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (HottestWorkIncomeFragment.this.f784g.getItemCount() == 0) {
                    HottestWorkIncomeFragment.this.k.d();
                }
            }
        }
    }

    public static /* synthetic */ int c(HottestWorkIncomeFragment hottestWorkIncomeFragment) {
        int i2 = hottestWorkIncomeFragment.f786i;
        hottestWorkIncomeFragment.f786i = i2 + 1;
        return i2;
    }

    public static HottestWorkIncomeFragment newInstance() {
        return new HottestWorkIncomeFragment();
    }

    public final void A() {
        if (!this.f785h) {
            this.f785h = true;
            this.f786i = 1;
            this.f783f.d(true);
            this.f783f.f(false);
            this.j = true;
            w();
        }
    }

    public final void D() {
        this.f783f.d(false);
        this.f783f.f(true);
        this.j = false;
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        b(view);
        v.a("BL_HOTTEST_WORK_INCOME_PAGE");
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        e.c.a.i.d.b("getHotWorkIncomeList");
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        SmartRefreshLayout smartRefreshLayout = this.f783f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.a();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_work_income;
    }

    public final void v() {
        this.f785h = false;
        this.f783f.d();
        this.f783f.b();
    }

    public final void w() {
        this.k.a();
        e.c.a.i.d.f(this.f786i, new a());
    }

    public final void x() {
        if (!this.f785h && this.j) {
            this.f785h = true;
            w();
        }
    }

    @Override // e.r.a.a.e.b
    public void a(@NonNull j jVar) {
        x();
    }

    public final void b(View view) {
        this.f782e = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f783f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
        this.f783f.a(a0.b(getContext()));
        this.f783f.a(a0.a(getContext()));
        this.f783f.a((d) this);
        this.f783f.a((b) this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f782e.setLayoutManager(linearLayoutManager);
        this.f784g = new WorkIncomeAdapter();
        this.f782e.setAdapter(this.f784g);
        this.k = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
        this.k.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HottestWorkIncomeFragment.this.c(view2);
            }
        });
    }

    public /* synthetic */ void c(View view) {
        this.f783f.a();
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        A();
    }
}
