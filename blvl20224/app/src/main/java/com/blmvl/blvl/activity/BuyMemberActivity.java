package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.adapter.MemberWelfareAdapter;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.MemberInfoBean;
import com.blmvl.blvl.bean.PaySortBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.fragment.BuyMemberFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.view.MyViewPager;
import com.comod.baselib.view.banner.XBanner;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.h0;
import e.c.a.k.i;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import e.k.a.g;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class BuyMemberActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public MagicIndicator f206b;

    /* renamed from: c  reason: collision with root package name */
    public MyViewPager f207c;

    /* renamed from: d  reason: collision with root package name */
    public CommonPagerAdapter f208d;

    /* renamed from: e  reason: collision with root package name */
    public List<Fragment> f209e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public List<String> f210f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public RecyclerView f211g;

    /* renamed from: h  reason: collision with root package name */
    public MemberWelfareAdapter f212h;

    /* renamed from: i  reason: collision with root package name */
    public RoundedImageView f213i;
    public TextView j;
    public TextView k;
    public XBanner l;
    public TextView m;
    public ImageView n;

    /* loaded from: classes.dex */
    public class a extends e.f.b.a.e.c.a.a {
        public a() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (BuyMemberActivity.this.f210f == null) {
                return 0;
            }
            return BuyMemberActivity.this.f210f.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            return null;
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, final int i2) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) BuyMemberActivity.this.f210f.get(i2));
            scaleTransitionPagerTitleView.setTextSize(18.0f);
            scaleTransitionPagerTitleView.setNormalColor(BuyMemberActivity.this.getResources().getColor(R.color.color_666));
            scaleTransitionPagerTitleView.setSelectedColor(BuyMemberActivity.this.getResources().getColor(R.color.color_333));
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(i2, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            BuyMemberActivity.this.f207c.setCurrentItem(i2);
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(BuyMemberActivity.this, str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            MemberInfoBean memberInfoBean;
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str) && (memberInfoBean = (MemberInfoBean) JSON.parseObject(str, MemberInfoBean.class)) != null) {
                    if (memberInfoBean.getPrivilege() != null && !memberInfoBean.getPrivilege().isEmpty()) {
                        BuyMemberActivity.this.f212h.refreshAddItems(memberInfoBean.getPrivilege());
                    }
                    BuyMemberActivity.this.a(memberInfoBean);
                    List<AdBannerBean> ads = memberInfoBean.getAds();
                    if (ads != null && !ads.isEmpty()) {
                        i.a(BuyMemberActivity.this, BuyMemberActivity.this.l, R.layout.xbanner_item_normal, ads);
                    }
                    if (memberInfoBean.getUser() != null) {
                        UserBean user = memberInfoBean.getUser();
                        s.b(BuyMemberActivity.this, user.getAvatar_url(), BuyMemberActivity.this.f213i);
                        h0.a(BuyMemberActivity.this.n, user);
                        BuyMemberActivity.this.j.setText(n.a(user.getNickname()));
                        if (user.getIs_vip() == 1) {
                            BuyMemberActivity.this.k.setText(String.format("%s %s", e.f.a.d.i.a(user.getExpired_str()), BuyMemberActivity.this.getString(R.string.str_expire)));
                        } else {
                            BuyMemberActivity.this.k.setText(n.a((int) R.string.str_you_not_member));
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        g b2 = g.b(this);
        b2.D();
        b2.c(false);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        e.c.a.i.d.m(new b());
    }

    public final void N() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdapter(new a());
            this.f206b.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f206b, this.f207c);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void Q() {
        try {
            this.f213i = (RoundedImageView) findViewById(R.id.img_avatar);
            this.j = (TextView) findViewById(R.id.tv_name);
            this.k = (TextView) findViewById(R.id.tv_date);
            this.f211g = (RecyclerView) findViewById(R.id.recyclerView);
            this.f211g.setLayoutManager(new GridLayoutManager(this, 4));
            this.f212h = new MemberWelfareAdapter();
            this.f211g.setAdapter(this.f212h);
            this.f206b = (MagicIndicator) findViewById(R.id.indicator);
            this.f207c = (MyViewPager) findViewById(R.id.viewPager);
            this.f208d = new CommonPagerAdapter(getSupportFragmentManager());
            this.f207c.setAdapter(this.f208d);
            this.l = (XBanner) findViewById(R.id.banner);
            this.l.setVisibility(8);
            i.b(this, this.l);
            this.m = (TextView) findViewById(R.id.tv_recharge_record);
            this.m.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BuyMemberActivity.this.a(view);
                }
            });
            this.n = (ImageView) findViewById(R.id.img_mark);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_buy_member;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        Q();
        G();
        v.a("BL_BUY_MEMBER_PAGE");
    }

    public static void a(Context context) {
        e.f.a.d.s.a(context, BuyMemberActivity.class);
    }

    public /* synthetic */ void a(View view) {
        RechargeRecordActivity.a(this);
    }

    public final void a(MemberInfoBean memberInfoBean) {
        BuyMemberFragment buyMemberFragment;
        try {
            if (!this.f209e.isEmpty()) {
                this.f209e.clear();
            }
            if (!this.f210f.isEmpty()) {
                this.f210f.clear();
            }
            List<PaySortBean> paySortList = AppConfig.getInstance().getPaySortList();
            if (paySortList != null && !paySortList.isEmpty()) {
                for (int i2 = 0; i2 < paySortList.size(); i2++) {
                    this.f210f.add(paySortList.get(i2).getValue());
                    if (paySortList.get(i2).getKey().equals("online")) {
                        buyMemberFragment = BuyMemberFragment.a(0, (ArrayList) memberInfoBean.getList().getOnline());
                    } else {
                        buyMemberFragment = BuyMemberFragment.a(1, (ArrayList) memberInfoBean.getList().getAgent());
                    }
                    this.f209e.add(buyMemberFragment);
                }
            }
            this.f208d.a(this.f209e);
            N();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
