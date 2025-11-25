package com.blmvl.blvl.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.RechargeResultActivity;
import com.blmvl.blvl.activity.WebViewActivity;
import com.blmvl.blvl.adapter.RechargeCoinAdapter;
import com.blmvl.blvl.bean.CoinPayBean;
import com.blmvl.blvl.bean.PayWayBean;
import com.blmvl.blvl.bean.RechargeCoinHintBean;
import com.blmvl.blvl.event.PayJumpEvent;
import com.blmvl.blvl.fragment.RechargeCoinFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.GridSpacingItemDecoration;
import e.c.a.f.g0;
import e.c.a.f.j0;
import e.c.a.i.d;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.n;
import e.f.a.d.p0;
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class RechargeCoinFragment extends AbsLazyFragment implements BaseListViewAdapter.a {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f827e;

    /* renamed from: f  reason: collision with root package name */
    public RechargeCoinAdapter f828f;

    /* renamed from: g  reason: collision with root package name */
    public int f829g;

    /* renamed from: h  reason: collision with root package name */
    public String f830h;

    /* renamed from: i  reason: collision with root package name */
    public Dialog f831i;
    public ArrayList<CoinPayBean> j;
    public CoinPayBean k;
    public String l;
    public PayWayBean m;

    /* loaded from: classes.dex */
    public class a extends GridLayoutManager.SpanSizeLookup {
        public a() {
        }

        @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i2) {
            return RechargeCoinFragment.this.f828f.getItemViewType(i2) == 1 ? 1 : 3;
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CoinPayBean f833a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f834b;

        public b(CoinPayBean coinPayBean, String str) {
            this.f833a = coinPayBean;
            this.f834b = str;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(RechargeCoinFragment.this.f831i);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(RechargeCoinFragment.this.f831i);
            if (i2 == 666) {
                RechargeCoinFragment.this.v();
            } else if (!TextUtils.isEmpty(str)) {
                m0.c(RechargeCoinFragment.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(RechargeCoinFragment.this.f831i);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                p.a(RechargeCoinFragment.this.f831i);
                v.a("BL_COIN_PM_SUBMIT_ORDER", RechargeCoinFragment.this.f830h, this.f833a.getPt(), this.f834b);
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    String string = parseObject.getString("pUrl");
                    if (RechargeCoinFragment.this.f829g == 0) {
                        String string2 = parseObject.getString("pay_type");
                        if (!TextUtils.isEmpty(string2)) {
                            if (string2.equals("url") && RechargeCoinFragment.this.getContext() != null) {
                                if (!RechargeCoinFragment.this.f830h.equals("coin_video")) {
                                    if (RechargeCoinFragment.this.getActivity() != null) {
                                        RechargeCoinFragment.this.getActivity().finish();
                                    }
                                    RechargeResultActivity.a(RechargeCoinFragment.this.getContext());
                                } else if (!TextUtils.isEmpty(RechargeCoinFragment.this.l)) {
                                    h.a.a.c.d().a(new PayJumpEvent(RechargeCoinFragment.this.l));
                                }
                                p0.a(RechargeCoinFragment.this.getContext(), string);
                            }
                        } else if (RechargeCoinFragment.this.getContext() != null) {
                            p0.a(RechargeCoinFragment.this.getContext(), string);
                            if (RechargeCoinFragment.this.f830h.equals("coin_video") && !TextUtils.isEmpty(RechargeCoinFragment.this.l)) {
                                h.a.a.c.d().a(new PayJumpEvent(RechargeCoinFragment.this.l));
                            }
                        }
                    } else if (RechargeCoinFragment.this.f829g == 1 && RechargeCoinFragment.this.getContext() != null) {
                        if (!RechargeCoinFragment.this.f830h.equals("coin_video")) {
                            if (RechargeCoinFragment.this.getActivity() != null) {
                                RechargeCoinFragment.this.getActivity().finish();
                            }
                            RechargeResultActivity.a(RechargeCoinFragment.this.getContext());
                        } else if (!TextUtils.isEmpty(RechargeCoinFragment.this.l)) {
                            h.a.a.c.d().a(new PayJumpEvent(RechargeCoinFragment.this.l));
                        }
                        WebViewActivity.a(RechargeCoinFragment.this.getContext(), string);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements g0.b {
        public c() {
        }

        @Override // e.c.a.f.g0.b
        public void a(String str) {
            RechargeCoinFragment rechargeCoinFragment = RechargeCoinFragment.this;
            rechargeCoinFragment.a(rechargeCoinFragment.m.getCode(), RechargeCoinFragment.this.k, str);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        try {
            if (getArguments() != null) {
                this.f829g = getArguments().getInt("key_pay_channel", -1);
                this.f830h = getArguments().getString("key_pay_from", "");
                this.j = getArguments().getParcelableArrayList("key_pay_list");
                this.l = getArguments().getString("key_video_id");
                String string = getArguments().getString("key_desc");
                this.f831i = p.a(getContext());
                this.f827e = (RecyclerView) view.findViewById(R.id.recyclerView);
                this.f827e.setHasFixedSize(true);
                GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
                this.f827e.setLayoutManager(gridLayoutManager);
                this.f827e.addItemDecoration(new GridSpacingItemDecoration(3, n.a(getContext(), 10), true, true, true));
                this.f828f = new RechargeCoinAdapter();
                this.f828f.setOnItemClickListener(this);
                this.f827e.setAdapter(this.f828f);
                gridLayoutManager.setSpanSizeLookup(new a());
                if (this.j != null && !this.j.isEmpty()) {
                    this.f828f.refreshAddItems(this.j);
                    if (!TextUtils.isEmpty(string)) {
                        RechargeCoinHintBean rechargeCoinHintBean = new RechargeCoinHintBean();
                        rechargeCoinHintBean.setViewRenderType(2);
                        rechargeCoinHintBean.setContent(string);
                        this.f828f.addItem(rechargeCoinHintBean);
                    }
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
        return R.layout.fragment_coin_recharge;
    }

    public final void v() {
        p.a(getContext(), new g0(requireContext(), new c()));
    }

    public static RechargeCoinFragment a(int i2, String str, ArrayList<CoinPayBean> arrayList, String str2, String str3) {
        RechargeCoinFragment rechargeCoinFragment = new RechargeCoinFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_pay_channel", i2);
        bundle.putString("key_pay_from", str);
        bundle.putParcelableArrayList("key_pay_list", arrayList);
        bundle.putString("key_desc", str2);
        bundle.putString("key_video_id", str3);
        rechargeCoinFragment.setArguments(bundle);
        return rechargeCoinFragment;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter.a
    public void a(View view, Object obj, int i2) {
        try {
            if (obj instanceof CoinPayBean) {
                this.k = (CoinPayBean) obj;
                if (this.k.getPw().isEmpty()) {
                    m0.c(getContext(), getResources().getString(R.string.str_pay_all_not_enable));
                } else if (getContext() != null) {
                    j0 j0Var = new j0(getContext(), 1, this.k);
                    j0Var.a(new j0.a() { // from class: e.c.a.g.u
                        @Override // e.c.a.f.j0.a
                        public final void a(PayWayBean payWayBean) {
                            RechargeCoinFragment.this.a(payWayBean);
                        }
                    });
                    p.a(getContext(), j0Var);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(PayWayBean payWayBean) {
        if (payWayBean != null) {
            this.m = payWayBean;
            a(payWayBean.getCode(), this.k, "");
        }
    }

    public final void a(String str, CoinPayBean coinPayBean, String str2) {
        try {
            p.a(getContext(), this.f831i);
            d.a(coinPayBean.getId(), coinPayBean.getPt(), str, str2, new b(coinPayBean, str));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
