package com.example.boluouitest2zhibo.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.alibaba.fastjson.JSON;
import com.example.boluouitest2zhibo.Fragment.RechargeCoinFragment;
import com.example.boluouitest2zhibo.R;
import com.example.boluouitest2zhibo.TitleView.ClipPagerTitleView;
import com.example.boluouitest2zhibo.TitleView.LinePagerIndicator;
import com.example.boluouitest2zhibo.TitleView.UIUtil;
import com.example.boluouitest2zhibo.ToastUtil.ToastUtil;
import com.example.boluouitest2zhibo.ViewPager.AdapterViewPager.AdapterViewPager;
import com.example.boluouitest2zhibo.ViewPager.CommonNavigator;
import com.example.boluouitest2zhibo.ViewPager.CommonNavigatorAdapter;
import com.example.boluouitest2zhibo.ViewPager.CommonPagerAdapter;
import com.example.boluouitest2zhibo.ViewPager.IPagerIndicator.IPagerIndicator;
import com.example.boluouitest2zhibo.ViewPager.IPagerTitleView.IPagerTitleView;
import com.example.boluouitest2zhibo.ViewPager.ViewPagerHelper;
import com.example.boluouitest2zhibo.ViewPager.magicindicator.MagicIndicator;
import com.example.boluouitest2zhibo.XBanner.XBanner;
import com.example.boluouitest2zhibo.bean.AppConfig;
import com.example.boluouitest2zhibo.bean.CoinPayBean;
import com.example.boluouitest2zhibo.bean.CoinRechargeMoreBean;
import com.example.boluouitest2zhibo.bean.PaySortBean;
import com.example.boluouitest2zhibo.comod.baselib.view.CustomTextView;
import com.example.boluouitest2zhibo.httpUtil.HttpCallback;
import com.example.boluouitest2zhibo.httpUtil.HttpUtil;

import com.example.boluouitest2zhibo.util.CustomAdBannerUtil;
import com.example.boluouitest2zhibo.util.SmartRefreshLayoutUtil;

import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;

import java.util.ArrayList;
import java.util.List;

public class CoinRechargeActivity extends AbsActivity implements View.OnClickListener, OnRefreshListener {



    /* renamed from: b */
    public CustomTextView f395b;

    /* renamed from: c */
    public TextView f396c;

    /* renamed from: d */
    public TextView f397d;

    /* renamed from: e */
    public MagicIndicator f398e;

    /* renamed from: f */
    public AdapterViewPager f399f;

    /* renamed from: g */
    public SmartRefreshLayout f400g;

    /* renamed from: h */
    public List<Fragment> f401h = new ArrayList();

    /* renamed from: i */
    public List<String> f402i = new ArrayList();

    /* renamed from: j */
    public CommonPagerAdapter f403j;

    /* renamed from: k */
    public XBanner f404k;

    /* renamed from: l */
    public FrameLayout f405l;

    /* renamed from: m */
    public ImageView f406m;

    /* renamed from: n */
    public TextView f407n;

    /* renamed from: o */
    public TextView f408o;



    /* renamed from: com.blmvl.blvl.activity.CoinRechargeActivity$a */
    /* loaded from: classes.dex */
    public class C0598a extends CommonNavigatorAdapter {
        public C0598a() {
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public int mo8987a() {
            if (CoinRechargeActivity.this.f402i == null) {
                return 0;
            }
            return CoinRechargeActivity.this.f402i.size();
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: b */
        public float mo8982b(Context context, int i) {
            return 1.0f;
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerTitleView mo8985a(Context context, final int i) {
            ClipPagerTitleView clipPagerTitleView = new ClipPagerTitleView(context);
            clipPagerTitleView.setText((String) CoinRechargeActivity.this.f402i.get(i));
            clipPagerTitleView.setTextColor(CoinRechargeActivity.this.getResources().getColor(R.color.color_9e4eff));
            clipPagerTitleView.setClipColor(CoinRechargeActivity.this.getResources().getColor(R.color.white));
            clipPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CoinRechargeActivity.C0598a.this.m21230a(i, view);
                }
            });
            return clipPagerTitleView;
        }

        /* renamed from: a */
        public /* synthetic */ void m21230a(int i, View view) {
            CoinRechargeActivity.this.f399f.setCurrentItem(i);
        }

        @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.CommonNavigatorAdapter
        /* renamed from: a */
        public IPagerIndicator mo8986a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setLineHeight(context.getResources().getDimension(R.dimen.dimen_30dp));
            linePagerIndicator.setRoundRadius(UIUtil.m8988a(context, 5.0d));
            linePagerIndicator.setColors(Integer.valueOf(CoinRechargeActivity.this.getResources().getColor(R.color.color_9e4eff)));
            return linePagerIndicator;
        }
    }

    /* renamed from: com.blmvl.blvl.activity.CoinRechargeActivity$b */
    /* loaded from: classes.dex */
    public class C0599b extends HttpCallback {
        public C0599b() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            CoinRechargeActivity.this.f400g.finishRefresh();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            try {
                CoinRechargeActivity.this.f400g.finishRefresh();
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.m9102c(CoinRechargeActivity.this, str);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            CoinRechargeActivity.this.f400g.finishRefresh();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            CoinRechargeMoreBean coinRechargeMoreBean;
            try {
                CoinRechargeActivity.this.f400g.finishRefresh();
                if (!TextUtils.isEmpty(str) && (coinRechargeMoreBean = (CoinRechargeMoreBean) JSON.parseObject(str, CoinRechargeMoreBean.class)) != null) {
                    if (coinRechargeMoreBean.getUser() != null) {
                        CoinRechargeActivity.this.f395b.setText(String.valueOf(coinRechargeMoreBean.getUser().getCoins()));
                    }
                    CoinRechargeActivity.this.m21236a(coinRechargeMoreBean);
                    if (coinRechargeMoreBean.getAds() == null || coinRechargeMoreBean.getAds().isEmpty()) {
                        CoinRechargeActivity.this.f404k.setVisibility(View.GONE);
                        return;
                    }
                    CoinRechargeActivity.this.f404k.setVisibility(View.VISIBLE);
                    CustomAdBannerUtil.m9489a(CoinRechargeActivity.this, CoinRechargeActivity.this.f404k, R.layout.xbanner_item_image, coinRechargeMoreBean.getAds());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        super.mo20620B();
//        ImmersionBar b = ImmersionBar.m5078b(this);
//        b.m5105D();
//        b.m5070c(false);
//        b.m5072c(R.color.white);
//        b.m5045w();
    }

    /* renamed from: G */
    public final void m21243G() {
        try {
//            RechargeRecordActivity.m20960a(this);
            Toast.makeText(this, "CoinRechargeActivity:::RechargeRecordActivity.m20960a(this); 216", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public final void m21242N() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdapter(new C0598a());
            this.f398e.setNavigator(commonNavigator);
            ViewPagerHelper.m8992a(this.f398e, this.f399f);
            this.f399f.setCurrentItem(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: Q */
    public final void m21241Q() {
        HttpUtil.m9707d(new C0599b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_recharge_record) {
            m21243G();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        HttpUtil.m9735b("getCoinRechargeList");
        super.onDestroy();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_coin_recharge;
    }

    /* renamed from: b */
    public /* synthetic */ void m21235b(View view) {
//        CoinDetailActivity.m21244a(this);
        Toast.makeText(this, "CoinRechargeActivity:::CoinDetailActivity.m21244a(this);262", Toast.LENGTH_SHORT).show();
    }

    /* renamed from: a */
    public static void m21240a(Context context) {
        context.startActivity(new Intent(context, CoinRechargeActivity.class));
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void onRefresh(RefreshLayout jVar) {
        m21241Q();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        try {
            this.f408o = (TextView) findViewById(R.id.titleView);
            this.f408o.setText("鑽石充值");
            this.f395b = (CustomTextView) findViewById(R.id.balance);
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_top);
            this.f396c = (TextView) findViewById(R.id.tv_title);
            this.f396c.setText(String.format("%s%s", "鑽石", getString(R.string.str_balance)));
            this.f398e = (MagicIndicator) findViewById(R.id.indicator);
            this.f398e.setBackgroundResource(R.drawable.bg_buy_diamond_indicator);
            this.f399f = (AdapterViewPager) findViewById(R.id.viewPager);
            this.f400g = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
            this.f400g.setRefreshHeader(SmartRefreshLayoutUtil.m9578c(this));
            this.f400g.setOnRefreshListener(this);
            this.f397d = (TextView) findViewById(R.id.tv_recharge_record);
            this.f397d.setOnClickListener(this);
            this.f403j = new CommonPagerAdapter(getSupportFragmentManager());
            this.f399f.setAdapter(this.f403j);
            this.f404k = (XBanner) findViewById(R.id.banner);
            this.f404k.setVisibility(View.GONE);
            CustomAdBannerUtil.m9485c(this, this.f404k);
            this.f405l = (FrameLayout) findViewById(R.id.layout_diamond);
            this.f405l.setVisibility(View.GONE);
            this.f406m = (ImageView) findViewById(R.id.btn_back);
            this.f406m.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CoinRechargeActivity.this.m21239a(view);
                }
            });
            this.f407n = (TextView) findViewById(R.id.tv_coin_detail);
            this.f407n.setText("鑽石明細");
            this.f407n.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CoinRechargeActivity.this.m21235b(view);
                }
            });
            m21241Q();
//            LogUtil.m9410a("BL_COIN_RECHARGE_PAGE");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m21239a(View view) {
        finish();
    }

    /* renamed from: a */
    public final void m21236a(CoinRechargeMoreBean coinRechargeMoreBean) {
        RechargeCoinFragment rechargeCoinFragment;
        if (coinRechargeMoreBean != null) {
            try {
                this.f405l.setVisibility(View.VISIBLE);
                if (!this.f401h.isEmpty()) {
                    this.f401h.clear();
                }
                if (!this.f402i.isEmpty()) {
                    this.f402i.clear();
                }
                ArrayList arrayList = new ArrayList();
                List<CoinPayBean> online = coinRechargeMoreBean.getList().getOnline();
                if (online != null && !online.isEmpty()) {
                    for (CoinPayBean coinPayBean : online) {
                        coinPayBean.setViewRenderType(1);
                    }
                    arrayList.addAll(online);
                }
                ArrayList arrayList2 = new ArrayList();
                List<CoinPayBean> agent = coinRechargeMoreBean.getList().getAgent();
                if (agent != null && !agent.isEmpty()) {
                    for (CoinPayBean coinPayBean2 : agent) {
                        coinPayBean2.setViewRenderType(1);
                    }
                    arrayList2.addAll(agent);
                }
                List<PaySortBean> paySortList = AppConfig.getInstance().getPaySortList();
                String desc = coinRechargeMoreBean.getDesc();
                if (paySortList != null && !paySortList.isEmpty()) {
                    for (int i = 0; i < paySortList.size(); i++) {
                        this.f402i.add(paySortList.get(i).getValue());
                        if (paySortList.get(i).getKey().equals("online")) {
                            rechargeCoinFragment = RechargeCoinFragment.m20339a(0, "coin_main", arrayList, desc, "");
                        } else {
                            rechargeCoinFragment = RechargeCoinFragment.m20339a(1, "coin_main", arrayList2, desc, "");
                        }
                        this.f401h.add(rechargeCoinFragment);
                    }
                }
                this.f403j.m20160a(this.f401h);
                m21242N();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }



}
