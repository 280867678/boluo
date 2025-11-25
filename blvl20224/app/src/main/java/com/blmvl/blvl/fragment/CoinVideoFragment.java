package com.blmvl.blvl.fragment;

import android.content.Context;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.CoinVideoDataInfo;
import com.blmvl.blvl.bean.CoinVideoTabBean;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.MyViewPager;
import com.comod.baselib.view.banner.XBanner;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import e.c.a.k.i;
import e.c.a.k.m;
import e.f.a.d.m0;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class CoinVideoFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public XBanner f736e;

    /* renamed from: f  reason: collision with root package name */
    public MagicIndicator f737f;

    /* renamed from: g  reason: collision with root package name */
    public MyViewPager f738g;

    /* renamed from: h  reason: collision with root package name */
    public List<String> f739h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public List<Fragment> f740i = new ArrayList();
    public int j;
    public CommonPagerAdapter k;
    public AppBarLayout l;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(CoinVideoFragment.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                CoinVideoDataInfo coinVideoDataInfo = (CoinVideoDataInfo) JSON.parseObject(str, CoinVideoDataInfo.class);
                List<AdBannerBean> ads = coinVideoDataInfo.getAds();
                if (ads == null || ads.isEmpty()) {
                    CoinVideoFragment.this.f736e.setVisibility(8);
                } else {
                    CoinVideoFragment.this.f736e.setVisibility(0);
                    i.a(CoinVideoFragment.this.getContext(), CoinVideoFragment.this.f736e, R.layout.xbanner_item_image, ads);
                }
                List<CoinVideoTabBean> tab = coinVideoDataInfo.getTab();
                if (tab != null && !tab.isEmpty()) {
                    CoinVideoFragment.this.f737f.setVisibility(0);
                    CoinVideoFragment.this.b(tab);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.f.b.a.e.c.a.a {
        public b() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (CoinVideoFragment.this.f739h == null) {
                return 0;
            }
            return CoinVideoFragment.this.f739h.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, int i2) {
            return m.a(context, i2, CoinVideoFragment.this.f739h, CoinVideoFragment.this.f738g, 16, CoinVideoFragment.this.getContext().getResources().getColor(R.color.color_999), CoinVideoFragment.this.getContext().getResources().getColor(R.color.color_1a));
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            return m.a(context, CoinVideoFragment.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    public static CoinVideoFragment newInstance() {
        return new CoinVideoFragment();
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        b(view);
        this.k = new CommonPagerAdapter(getChildFragmentManager());
        this.f738g.setAdapter(this.k);
        this.f738g.setOffscreenPageLimit(3);
        h.a.a.c.d().c(this);
        v();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangePositionEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() >= 100) {
                this.l.setExpanded(false, true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        h.a.a.c.d().d(this);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_coin_video;
    }

    public final void v() {
        e.c.a.i.d.e(new a());
    }

    public final void w() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new b());
            this.f737f.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f737f, this.f738g);
            this.f738g.setCurrentItem(this.j);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(List<CoinVideoTabBean> list) {
        try {
            if (!this.f740i.isEmpty()) {
                this.f740i.clear();
            }
            if (!this.f739h.isEmpty()) {
                this.f739h.clear();
            }
            for (int i2 = 0; i2 < list.size(); i2++) {
                CoinVideoTabBean coinVideoTabBean = list.get(i2);
                this.f739h.add(coinVideoTabBean.getName());
                if (coinVideoTabBean.isCurrent()) {
                    this.j = i2;
                }
                this.f740i.add(CoinVideoListFragment.a(coinVideoTabBean, i2 + 100));
            }
            this.k.a(this.f740i);
            w();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(View view) {
        this.f736e = (XBanner) view.findViewById(R.id.banner);
        i.a(getContext(), this.f736e);
        this.f736e.setVisibility(8);
        this.f737f = (MagicIndicator) view.findViewById(R.id.indicator);
        this.f738g = (MyViewPager) view.findViewById(R.id.viewPager);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) view.findViewById(R.id.collapsingToolbarLayout);
        this.l = (AppBarLayout) view.findViewById(R.id.appBarLayout);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view.findViewById(R.id.coordinatorLayout);
    }
}
