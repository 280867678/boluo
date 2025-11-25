package com.blmvl.blvl.fragment;

import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.WithdrawActivity;
import com.blmvl.blvl.adapter.PromoteIncomeAdapter;
import com.blmvl.blvl.bean.PromoteIncomeInfoBean;
import com.blmvl.blvl.bean.PromoteIncomeListBean;
import com.blmvl.blvl.fragment.PromoteIncomeFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.ConstantUtils;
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
public class PromoteIncomeFragment extends AbsLazyFragment implements d, b, View.OnClickListener {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f821e;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout f822f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f823g;

    /* renamed from: h  reason: collision with root package name */
    public PromoteIncomeAdapter f824h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f825i;
    public CustomTextView j;
    public CustomTextView k;
    public boolean l = false;
    public int m = 1;
    public boolean n = true;
    public MultipleStatusLayout o;
    public PromoteIncomeInfoBean p;
    public TextView q;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            PromoteIncomeFragment.this.v();
            if (PromoteIncomeFragment.this.f824h.getItemCount() == 0) {
                PromoteIncomeFragment.this.o.d();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            PromoteIncomeFragment.this.v();
            if (!TextUtils.isEmpty(str)) {
                m0.c(PromoteIncomeFragment.this.getContext(), str);
            }
            if (PromoteIncomeFragment.this.f824h.getItemCount() == 0) {
                PromoteIncomeFragment.this.o.d();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            PromoteIncomeFragment.this.v();
            if (PromoteIncomeFragment.this.f824h.getItemCount() == 0) {
                PromoteIncomeFragment.this.o.f();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            JSONObject parseObject;
            super.onSuccess(str, str2, z, z2);
            try {
                PromoteIncomeFragment.this.v();
                if (!TextUtils.isEmpty(str) && (parseObject = JSON.parseObject(str)) != null) {
                    String string = parseObject.getString(ConstantUtils.RANK_TYPE_INCOME);
                    if (!TextUtils.isEmpty(string)) {
                        PromoteIncomeFragment.this.p = (PromoteIncomeInfoBean) JSON.parseObject(string, PromoteIncomeInfoBean.class);
                        if (PromoteIncomeFragment.this.p != null) {
                            if (!TextUtils.isEmpty(PromoteIncomeFragment.this.p.getTui_coins())) {
                                PromoteIncomeFragment.this.f825i.setText(String.valueOf(PromoteIncomeFragment.this.p.getTui_coins()));
                            }
                            if (!TextUtils.isEmpty(PromoteIncomeFragment.this.p.getTotal_tui_coins())) {
                                PromoteIncomeFragment.this.j.setText(String.valueOf(PromoteIncomeFragment.this.p.getTotal_tui_coins()));
                            }
                            PromoteIncomeFragment.this.k.setText(String.valueOf(PromoteIncomeFragment.this.p.getToday_tui_coins()));
                        }
                    }
                    String string2 = parseObject.getString(LitePalParser.NODE_LIST);
                    if (!TextUtils.isEmpty(string2)) {
                        List parseArray = JSON.parseArray(string2, PromoteIncomeListBean.class);
                        if (parseArray == null || parseArray.isEmpty()) {
                            PromoteIncomeFragment.this.f822f.d(false);
                            PromoteIncomeFragment.this.f822f.f(true);
                            PromoteIncomeFragment.this.n = false;
                        } else {
                            if (PromoteIncomeFragment.this.m == 1) {
                                PromoteIncomeFragment.this.f824h.refreshAddItems(parseArray);
                            } else {
                                PromoteIncomeFragment.this.f824h.addItems(parseArray);
                            }
                            PromoteIncomeFragment.g(PromoteIncomeFragment.this);
                        }
                    }
                }
                if (PromoteIncomeFragment.this.f824h.getItemCount() == 0) {
                    PromoteIncomeFragment.this.o.c();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (PromoteIncomeFragment.this.f824h.getItemCount() == 0) {
                    PromoteIncomeFragment.this.o.d();
                }
            }
        }
    }

    public static /* synthetic */ int g(PromoteIncomeFragment promoteIncomeFragment) {
        int i2 = promoteIncomeFragment.m;
        promoteIncomeFragment.m = i2 + 1;
        return i2;
    }

    public static PromoteIncomeFragment newInstance() {
        return new PromoteIncomeFragment();
    }

    public final void A() {
        if (!this.l) {
            this.l = true;
            this.m = 1;
            this.f822f.d(true);
            this.f822f.f(false);
            this.n = true;
            w();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        b(view);
        v.a("BL_PROMOTE_INCOME_PAGE");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        PromoteIncomeInfoBean promoteIncomeInfoBean = this.p;
        if (promoteIncomeInfoBean != null) {
            WithdrawActivity.a(getContext(), 2, JSON.toJSONString(promoteIncomeInfoBean));
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        SmartRefreshLayout smartRefreshLayout = this.f822f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.a();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_promote_income;
    }

    public final void v() {
        this.l = false;
        this.f822f.d();
        this.f822f.b();
    }

    public final void w() {
        this.o.a();
        e.c.a.i.d.h(this.m, new a());
    }

    public final void x() {
        if (!this.l && this.n) {
            this.l = true;
            w();
        }
    }

    public final void b(View view) {
        this.f821e = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f822f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
        this.f822f.a(a0.b(getContext()));
        this.f822f.a(a0.a(getContext()));
        this.f822f.a((d) this);
        this.f822f.a((b) this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f821e.setLayoutManager(linearLayoutManager);
        this.f823g = (LinearLayout) view.findViewById(R.id.layout_withdraw);
        this.f823g.setOnClickListener(this);
        this.f824h = new PromoteIncomeAdapter();
        this.f821e.setAdapter(this.f824h);
        this.f825i = (CustomTextView) view.findViewById(R.id.tv_balance);
        this.j = (CustomTextView) view.findViewById(R.id.tv_total_income);
        this.k = (CustomTextView) view.findViewById(R.id.tv_today_income);
        this.o = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
        this.o.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PromoteIncomeFragment.this.c(view2);
            }
        });
        this.q = (TextView) view.findViewById(R.id.tv_income_balance_hint);
        this.q.setText("收入餘額(菠蘿幣)");
    }

    public /* synthetic */ void c(View view) {
        this.f822f.a();
    }

    @Override // e.r.a.a.e.b
    public void a(@NonNull j jVar) {
        x();
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        A();
    }
}
