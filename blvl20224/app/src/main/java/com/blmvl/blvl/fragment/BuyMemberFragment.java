package com.blmvl.blvl.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.RechargeResultActivity;
import com.blmvl.blvl.activity.WebViewActivity;
import com.blmvl.blvl.adapter.BuyMemberAdapter;
import com.blmvl.blvl.bean.PayWayBean;
import com.blmvl.blvl.bean.ProductPayBean;
import com.blmvl.blvl.fragment.BuyMemberFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.SpacesItemDecoration;
import e.c.a.f.g0;
import e.c.a.f.j0;
import e.c.a.i.d;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.n;
import e.f.a.d.p0;
import java.util.ArrayList;
import java.util.Objects;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class BuyMemberFragment extends AbsLazyFragment implements BaseListViewAdapter.a<ProductPayBean> {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f727e;

    /* renamed from: f  reason: collision with root package name */
    public ProductPayBean f728f;

    /* renamed from: g  reason: collision with root package name */
    public int f729g;

    /* renamed from: h  reason: collision with root package name */
    public Dialog f730h;

    /* renamed from: i  reason: collision with root package name */
    public ArrayList<ProductPayBean> f731i;
    public BuyMemberAdapter j;
    public PayWayBean k;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ProductPayBean f732a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f733b;

        public a(ProductPayBean productPayBean, String str) {
            this.f732a = productPayBean;
            this.f733b = str;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(BuyMemberFragment.this.f730h);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(BuyMemberFragment.this.f730h);
            if (i2 == 666) {
                BuyMemberFragment.this.v();
            } else if (!TextUtils.isEmpty(str)) {
                m0.c(BuyMemberFragment.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(BuyMemberFragment.this.f730h);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            p.a(BuyMemberFragment.this.f730h);
            v.a("BL_VIP_PM_SUBMIT_ORDER", "vv", this.f732a.getPt(), this.f733b);
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    String string = parseObject.getString("pUrl");
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    if (BuyMemberFragment.this.f729g == 0) {
                        String string2 = parseObject.getString("pay_type");
                        if (!TextUtils.isEmpty(string2)) {
                            if (string2.equals("url") && BuyMemberFragment.this.getContext() != null) {
                                if (BuyMemberFragment.this.getActivity() != null) {
                                    BuyMemberFragment.this.getActivity().finish();
                                }
                                RechargeResultActivity.a(BuyMemberFragment.this.getContext());
                                p0.a(BuyMemberFragment.this.getContext(), string);
                            }
                        } else if (BuyMemberFragment.this.getContext() != null) {
                            p0.a(BuyMemberFragment.this.getContext(), string);
                        }
                    } else if (BuyMemberFragment.this.f729g == 1 && BuyMemberFragment.this.getContext() != null) {
                        if (BuyMemberFragment.this.getActivity() != null) {
                            BuyMemberFragment.this.getActivity().finish();
                        }
                        RechargeResultActivity.a(BuyMemberFragment.this.getContext());
                        WebViewActivity.a(BuyMemberFragment.this.getContext(), string);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements g0.b {
        public b() {
        }

        @Override // e.c.a.f.g0.b
        public void a(String str) {
            BuyMemberFragment buyMemberFragment = BuyMemberFragment.this;
            buyMemberFragment.a(buyMemberFragment.k.getCode(), BuyMemberFragment.this.f728f, str);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        try {
            if (getArguments() != null) {
                this.f729g = getArguments().getInt("key_pay_channel", -1);
                this.f731i = getArguments().getParcelableArrayList("key_pay_list");
                if (this.f731i != null && !this.f731i.isEmpty()) {
                    this.f727e = (RecyclerView) view.findViewById(R.id.recyclerView);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
                    linearLayoutManager.setOrientation(1);
                    this.f727e.setLayoutManager(linearLayoutManager);
                    this.f727e.addItemDecoration(new SpacesItemDecoration(0, n.a((Context) Objects.requireNonNull(getContext()), 15)));
                    this.j = new BuyMemberAdapter();
                    this.f727e.setAdapter(this.j);
                    this.j.refreshAddItems(this.f731i);
                    this.j.setOnItemClickListener(this);
                    this.f730h = p.a(getContext());
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_member_recharge;
    }

    public final void v() {
        p.a(getContext(), new g0(requireContext(), new b()));
    }

    public static BuyMemberFragment a(int i2, ArrayList<ProductPayBean> arrayList) {
        BuyMemberFragment buyMemberFragment = new BuyMemberFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_pay_channel", i2);
        bundle.putParcelableArrayList("key_pay_list", arrayList);
        buyMemberFragment.setArguments(bundle);
        return buyMemberFragment;
    }

    public final void a(String str, ProductPayBean productPayBean, String str2) {
        if (productPayBean != null) {
            p.a(getContext(), this.f730h);
            d.a(productPayBean.getId(), productPayBean.getPt(), str, str2, new a(productPayBean, str));
        }
    }

    public void a(View view, ProductPayBean productPayBean, int i2) {
        try {
            this.f728f = this.f731i.get(i2);
            if (this.f728f == null) {
                m0.c(getContext(), "請先選擇會員類型～");
                return;
            }
            if (this.f728f.getPw() != null && !this.f728f.getPw().isEmpty()) {
                if (getContext() != null) {
                    j0 j0Var = new j0(getContext(), 2, this.f728f);
                    j0Var.a(new j0.a() { // from class: e.c.a.g.b
                        @Override // e.c.a.f.j0.a
                        public final void a(PayWayBean payWayBean) {
                            BuyMemberFragment.this.a(payWayBean);
                        }
                    });
                    p.a(getContext(), j0Var);
                    return;
                }
                return;
            }
            m0.c(getContext(), getResources().getString(R.string.str_pay_all_not_enable));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(PayWayBean payWayBean) {
        if (payWayBean != null) {
            this.k = payWayBean;
            a(payWayBean.getCode(), this.f728f, "");
        }
    }
}
