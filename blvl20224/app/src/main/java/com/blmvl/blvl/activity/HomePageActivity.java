package com.blmvl.blvl.activity;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PersonalSearchEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.event.UserInfoChangeEvent;
import com.blmvl.blvl.fragment.PersonalVideoCollectListFragment;
import com.blmvl.blvl.fragment.PersonalVideoListFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.h0;
import e.c.a.k.m;
import e.c.a.k.v;
import e.f.a.d.e0;
import e.f.a.d.f;
import e.f.a.d.m0;
import e.f.a.d.n;
import e.f.a.d.s;
import e.f.a.d.z;
import e.f.b.a.e.c.a.d;
import e.k.a.g;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class HomePageActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public RoundedImageView f313b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f314c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f315d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f316e;

    /* renamed from: f  reason: collision with root package name */
    public LinearLayout f317f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f318g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f319h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f320i;
    public ImageView j;
    public TextView k;
    public LinearLayout l;
    public CustomTextView m;
    public CustomTextView n;
    public CustomTextView o;
    public TextView p;
    public Toolbar q;
    public CollapsingToolbarLayout r;
    public MagicIndicator s;
    public AppBarLayout t;
    public MyViewPager u;
    public int v;
    public int w = 0;
    public int x = 0;
    public List<String> y = null;
    public UserBean z;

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
                m0.c(HomePageActivity.this, str);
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
                HomePageActivity.this.z = (UserBean) JSON.parseObject(str, UserBean.class);
                HomePageActivity.this.a(HomePageActivity.this.z);
                boolean z3 = HomePageActivity.this.v == AppUser.getInstance().getUser().getUid();
                HomePageActivity.this.b(z3, HomePageActivity.this.z.getIs_attention());
                HomePageActivity.this.f(z3);
                HomePageActivity.this.N();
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
            if (HomePageActivity.this.y == null) {
                return 0;
            }
            return HomePageActivity.this.y.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, int i2) {
            return m.a(context, i2, HomePageActivity.this.y, HomePageActivity.this.u, 16, HomePageActivity.this.getResources().getColor(R.color.color_999), HomePageActivity.this.getResources().getColor(R.color.color_1a));
        }

        @Override // e.f.b.a.e.c.a.a
        public e.f.b.a.e.c.a.c a(Context context) {
            return m.a(context, HomePageActivity.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.c.a.h.a<Integer> {
        public c() {
        }

        public void a(Integer num) {
            HomePageActivity.this.l(num.intValue());
            int fans_count = HomePageActivity.this.z.getFans_count();
            int max = num.intValue() == 1 ? fans_count + 1 : Math.max(fans_count - 1, 0);
            HomePageActivity.this.z.setFans_count(max);
            HomePageActivity.this.m.setText(z.a(max, 2));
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
        e.c.a.i.d.i(this.v, new a());
    }

    public final void N() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdjustMode(false);
            commonNavigator.setAdapter(new b());
            this.s.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.s, this.u);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void Q() {
        this.f313b = (RoundedImageView) findViewById(R.id.img_avatar);
        this.f314c = (TextView) findViewById(R.id.tv_name);
        this.f315d = (ImageView) findViewById(R.id.img_vip);
        this.f315d.setVisibility(8);
        this.f316e = (TextView) findViewById(R.id.tv_video_maker_level);
        this.f317f = (LinearLayout) findViewById(R.id.layout_video_maker_level);
        this.f318g = (LinearLayout) findViewById(R.id.layout_mark);
        this.f318g.setVisibility(8);
        this.f319h = (CustomTextView) findViewById(R.id.tv_uid);
        this.f320i = (TextView) findViewById(R.id.tv_edit_info);
        this.j = (ImageView) findViewById(R.id.img_add);
        this.k = (TextView) findViewById(R.id.tv_follow);
        this.l = (LinearLayout) findViewById(R.id.btn_follow);
        this.l.setOnClickListener(this);
        this.f320i.setVisibility(8);
        this.l.setVisibility(8);
        this.m = (CustomTextView) findViewById(R.id.tv_fans_num);
        this.m.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomePageActivity.this.a(view);
            }
        });
        this.n = (CustomTextView) findViewById(R.id.tv_follow_num);
        this.n.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomePageActivity.this.b(view);
            }
        });
        this.o = (CustomTextView) findViewById(R.id.tv_like_num);
        this.p = (TextView) findViewById(R.id.tv_sign);
        this.q = (Toolbar) findViewById(R.id.toolbar);
        this.r = (CollapsingToolbarLayout) findViewById(R.id.collapsingToolbarLayout);
        this.s = (MagicIndicator) findViewById(R.id.indicator);
        this.t = (AppBarLayout) findViewById(R.id.appBarLayout);
        this.u = (MyViewPager) findViewById(R.id.viewPager);
        findViewById(R.id.line1);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.q.getLayoutParams();
        layoutParams.height = e0.d(this) + n.a(this, 44);
        this.q.setPadding(0, e0.d(this), n.a(this, 70), 0);
        this.q.setLayoutParams(layoutParams);
        setSupportActionBar(this.q);
        this.q.setNavigationOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomePageActivity.this.c(view);
            }
        });
        this.r = (CollapsingToolbarLayout) findViewById(R.id.collapsingToolbarLayout);
        this.r.setExpandedTitleTextAppearance(R.style.ExpandedTitleTextAppearance);
        this.r.setCollapsedTitleTextAppearance(R.style.CollapsedTitleTextAppearance);
        this.t = (AppBarLayout) findViewById(R.id.appBarLayout);
        this.t.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: e.c.a.c.y
            @Override // android.support.design.widget.AppBarLayout.OnOffsetChangedListener, android.support.design.widget.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i2) {
                HomePageActivity.this.a(appBarLayout, i2);
            }
        });
        G();
    }

    public final void l(int i2) {
        if (i2 == 1) {
            this.l.setVisibility(0);
            this.l.setSelected(true);
            this.j.setVisibility(8);
            this.k.setText(getString(R.string.following));
            this.k.setTextColor(getResources().getColor(R.color.white));
            return;
        }
        this.l.setVisibility(0);
        this.l.setSelected(false);
        this.j.setVisibility(0);
        this.k.setText(getString(R.string.follow));
        this.k.setTextColor(getResources().getColor(R.color.black));
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangePositionEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 13 || positionChangeEvent.getFrom() == 14) {
                this.t.setExpanded(false, true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e.c.a.i.d.a(this.v, new c());
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        h.a.a.c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (this.v == followEvent.getToUid()) {
                b(this.v == AppUser.getInstance().getUser().getUid(), followEvent.getIsAttention());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onPersonalSearchEvent(PersonalSearchEvent personalSearchEvent) {
        try {
            if (this.t != null) {
                this.t.setExpanded(false, true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onUserInfoChangeEvent(UserInfoChangeEvent userInfoChangeEvent) {
        try {
            a(AppUser.getInstance().getUser());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_home_page;
    }

    public /* synthetic */ void c(View view) {
        finish();
    }

    public /* synthetic */ void d(View view) {
        EditProfileActivity.a(this);
    }

    public final void f(boolean z) {
        ArrayList arrayList = new ArrayList();
        this.y = new ArrayList();
        arrayList.add(PersonalVideoListFragment.a(1, this.v));
        this.y.add(e.c.a.k.n.a((int) R.string.str_video));
        arrayList.add(PersonalVideoCollectListFragment.a(1, this.v));
        this.y.add(e.c.a.k.n.a((int) R.string.str_set));
        this.u.setAdapter(new CommonPagerAdapter(getSupportFragmentManager(), arrayList));
    }

    public /* synthetic */ void b(View view) {
        FollowActivity.a(this, this.v);
    }

    public final void b(boolean z, int i2) {
        if (z) {
            this.f320i.setVisibility(0);
            this.l.setVisibility(8);
            this.f320i.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.b0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomePageActivity.this.d(view);
                }
            });
            return;
        }
        this.f320i.setVisibility(8);
        l(i2);
    }

    public static void a(Context context, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("uid", i2);
        s.a(context, HomePageActivity.class, bundle);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        try {
            this.v = getIntent().getIntExtra("uid", -1);
            if (this.v != -1) {
                Q();
                h.a.a.c.d().c(this);
                v.a("BL_HOME_PAGE");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(View view) {
        FansActivity.a(this, this.v);
    }

    public /* synthetic */ void a(AppBarLayout appBarLayout, int i2) {
        this.q.setNavigationIcon(R.mipmap.ic_back_black);
        this.q.setBackgroundColor(f.a(this, R.color.transparent));
        if (i2 == 0) {
            this.q.setNavigationIcon(R.mipmap.ic_back_white);
            g b2 = g.b(this);
            b2.D();
            b2.c(false);
            b2.c(R.color.white);
            b2.w();
        } else if (Math.abs(i2) >= appBarLayout.getTotalScrollRange()) {
            g b3 = g.b(this);
            b3.D();
            b3.b(true, 0.2f);
            b3.c(R.color.white);
            b3.w();
        }
        this.w = Math.abs(i2);
        this.x = appBarLayout.getTotalScrollRange();
        int i3 = (int) (((this.w * 1.0f) / this.x) * 255.0f);
        if (i3 >= 255) {
            i3 = 255;
        }
        this.q.setBackgroundColor(Color.argb(i3, 255, 255, 255));
        this.r.setCollapsedTitleTextColor(Color.argb(i3, 0, 0, 0));
    }

    public final void a(UserBean userBean) {
        if (userBean != null) {
            try {
                h0.a(this.f318g, this.f315d, this.f317f, this.f316e, userBean);
                this.f314c.setText(userBean.getNickname());
                e.c.a.k.s.b(this, userBean.getAvatar_url(), this.f313b);
                this.f319h.setText(String.format("ID：%s", String.valueOf(userBean.getUid())));
                this.m.setText(z.a(userBean.getFans_count(), 2));
                this.n.setText(z.a(userBean.getFollowed_count(), 2));
                this.o.setText(z.a(userBean.getFabulous_count(), 2));
                this.p.setText(e.c.a.k.n.b(userBean.getPerson_signnatrue()));
                this.r.setTitle(userBean.getNickname());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
