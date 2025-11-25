package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.CoinRechargeActivity;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.CoinPayBean;
import com.blmvl.blvl.bean.CoinRechargeMoreBean;
import com.blmvl.blvl.bean.PaySortBean;
import com.blmvl.blvl.fragment.RechargeCoinFragment;
import com.comod.baselib.adapter.AdapterViewPager;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.banner.XBanner;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.ClipPagerTitleView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.c.a.k.i;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.b.a.e.c.a.c;
import e.k.a.g;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class CoinRechargeActivity extends AbsActivity implements View.OnClickListener, d {

    /* renamed from: b  reason: collision with root package name */
    public CustomTextView f216b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f217c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f218d;

    /* renamed from: e  reason: collision with root package name */
    public MagicIndicator f219e;

    /* renamed from: f  reason: collision with root package name */
    public AdapterViewPager f220f;

    /* renamed from: g  reason: collision with root package name */
    public SmartRefreshLayout f221g;

    /* renamed from: h  reason: collision with root package name */
    public List<Fragment> f222h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public List<String> f223i = new ArrayList();
    public CommonPagerAdapter j;
    public XBanner k;
    public FrameLayout l;
    public ImageView m;
    public TextView n;
    public TextView o;

    /* loaded from: classes.dex */
    public class a extends e.f.b.a.e.c.a.a {
        public a() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (CoinRechargeActivity.this.f223i == null) {
                return 0;
            }
            return CoinRechargeActivity.this.f223i.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public float b(Context context, int i2) {
            return 1.0f;
        }

        @Override // e.f.b.a.e.c.a.a
        public e.f.b.a.e.c.a.d a(Context context, final int i2) {
            ClipPagerTitleView clipPagerTitleView = new ClipPagerTitleView(context);
            clipPagerTitleView.setText((String) CoinRechargeActivity.this.f223i.get(i2));
            clipPagerTitleView.setTextColor(CoinRechargeActivity.this.getResources().getColor(R.color.color_9e4eff));
            clipPagerTitleView.setClipColor(CoinRechargeActivity.this.getResources().getColor(R.color.white));
            clipPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(i2, view);
                }
            });
            return clipPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            CoinRechargeActivity.this.f220f.setCurrentItem(i2);
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setLineHeight(context.getResources().getDimension(R.dimen.dimen_30dp));
            linePagerIndicator.setRoundRadius(e.f.b.a.e.b.a(context, 5.0d));
            linePagerIndicator.setColors(Integer.valueOf(CoinRechargeActivity.this.getResources().getColor(R.color.color_9e4eff)));
            return linePagerIndicator;
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            CoinRechargeActivity.this.f221g.d();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            try {
                CoinRechargeActivity.this.f221g.d();
                if (!TextUtils.isEmpty(str)) {
                    m0.c(CoinRechargeActivity.this, str);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            CoinRechargeActivity.this.f221g.d();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            CoinRechargeMoreBean coinRechargeMoreBean;
            try {
                CoinRechargeActivity.this.f221g.d();
                if (!TextUtils.isEmpty(str) && (coinRechargeMoreBean = (CoinRechargeMoreBean) JSON.parseObject(str, CoinRechargeMoreBean.class)) != null) {
                    if (coinRechargeMoreBean.getUser() != null) {
                        CoinRechargeActivity.this.f216b.setText(String.valueOf(coinRechargeMoreBean.getUser().getCoins()));
                    }
                    CoinRechargeActivity.this.a(coinRechargeMoreBean);
                    if (coinRechargeMoreBean.getAds() == null || coinRechargeMoreBean.getAds().isEmpty()) {
                        CoinRechargeActivity.this.k.setVisibility(8);
                        return;
                    }
                    CoinRechargeActivity.this.k.setVisibility(0);
                    i.a(CoinRechargeActivity.this, CoinRechargeActivity.this.k, R.layout.xbanner_item_image, coinRechargeMoreBean.getAds());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        super.B();
        g b2 = g.b(this);
        b2.D();
        b2.c(false);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        try {
            RechargeRecordActivity.a(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdapter(new a());
            this.f219e.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f219e, this.f220f);
            this.f220f.setCurrentItem(0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void Q() {
        e.c.a.i.d.d(new b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_recharge_record) {
            G();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        e.c.a.i.d.b("getCoinRechargeList");
        super.onDestroy();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_coin_recharge;
    }

    public /* synthetic */ void b(View view) {
        CoinDetailActivity.a(this);
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, CoinRechargeActivity.class));
    }

    @Override // e.r.a.a.e.d
    public void b(j jVar) {
        Q();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        try {
            this.o = (TextView) findViewById(R.id.titleView);
            this.o.setText("鑽石充值");
            this.f216b = (CustomTextView) findViewById(R.id.balance);
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_top);
            this.f217c = (TextView) findViewById(R.id.tv_title);
            this.f217c.setText(String.format("%s%s", "鑽石", getString(R.string.str_balance)));
            this.f219e = (MagicIndicator) findViewById(R.id.indicator);
            this.f219e.setBackgroundResource(R.drawable.bg_buy_diamond_indicator);
            this.f220f = (AdapterViewPager) findViewById(R.id.viewPager);
            this.f221g = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
            this.f221g.a(a0.c(this));
            this.f221g.a(this);
            this.f218d = (TextView) findViewById(R.id.tv_recharge_record);
            this.f218d.setOnClickListener(this);
            this.j = new CommonPagerAdapter(getSupportFragmentManager());
            this.f220f.setAdapter(this.j);
            this.k = (XBanner) findViewById(R.id.banner);
            this.k.setVisibility(8);
            i.c(this, this.k);
            this.l = (FrameLayout) findViewById(R.id.layout_diamond);
            this.l.setVisibility(8);
            this.m = (ImageView) findViewById(R.id.btn_back);
            this.m.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CoinRechargeActivity.this.a(view);
                }
            });
            this.n = (TextView) findViewById(R.id.tv_coin_detail);
            this.n.setText("鑽石明細");
            this.n.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CoinRechargeActivity.this.b(view);
                }
            });
            Q();
            v.a("BL_COIN_RECHARGE_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(View view) {
        finish();
    }

    public final void a(CoinRechargeMoreBean coinRechargeMoreBean) {
        RechargeCoinFragment rechargeCoinFragment;
        if (coinRechargeMoreBean != null) {
            try {
                this.l.setVisibility(0);
                if (!this.f222h.isEmpty()) {
                    this.f222h.clear();
                }
                if (!this.f223i.isEmpty()) {
                    this.f223i.clear();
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
                    for (int i2 = 0; i2 < paySortList.size(); i2++) {
                        this.f223i.add(paySortList.get(i2).getValue());
                        if (paySortList.get(i2).getKey().equals("online")) {
                            rechargeCoinFragment = RechargeCoinFragment.a(0, "coin_main", arrayList, desc, "");
                        } else {
                            rechargeCoinFragment = RechargeCoinFragment.a(1, "coin_main", arrayList2, desc, "");
                        }
                        this.f222h.add(rechargeCoinFragment);
                    }
                }
                this.j.a(this.f222h);
                N();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
