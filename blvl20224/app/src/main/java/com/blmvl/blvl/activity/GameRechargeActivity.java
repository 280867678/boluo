package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.GameRechargeActivity;
import com.blmvl.blvl.adapter.GameHintAdapter;
import com.blmvl.blvl.bean.GameHintBean;
import com.blmvl.blvl.bean.GameProductBean;
import com.blmvl.blvl.bean.GameProductInfoBean;
import com.blmvl.blvl.fragment.GameRechargeProductFragment;
import com.comod.baselib.util.SpacesItemDecoration;
import com.comod.baselib.view.CustomTextView;
import e.c.a.f.d0;
import e.c.a.f.y;
import e.c.a.k.m;
import e.f.a.d.a0;
import e.f.a.d.g;
import e.f.a.d.n;
import e.f.a.d.q0;
import e.f.a.d.s;
import e.f.a.d.v;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class GameRechargeActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f279b;

    /* renamed from: c  reason: collision with root package name */
    public GameHintAdapter f280c;

    /* renamed from: d  reason: collision with root package name */
    public FrameLayout f281d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f282e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f283f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f284g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f285h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f286i;
    public CustomTextView j;
    public ImageView k;
    public CustomTextView l;
    public ImageView m;
    public GameProductInfoBean n;
    public LinearLayout o;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f287a;

        public a(boolean z) {
            this.f287a = z;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            GameRechargeActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            GameRechargeActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            GameRechargeActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                GameRechargeActivity.this.f281d.setVisibility(8);
                if (!TextUtils.isEmpty(str)) {
                    GameRechargeActivity.this.n = (GameProductInfoBean) JSON.parseObject(str, GameProductInfoBean.class);
                    if (a0.a(GameRechargeActivity.this.n)) {
                        GameRechargeActivity.this.b(GameRechargeActivity.this.n);
                        if (this.f287a) {
                            GameRechargeActivity.this.a(GameRechargeActivity.this.n);
                        }
                        GameRechargeActivity.this.c(GameRechargeActivity.this.n);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends g {
        public b(Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
            super(context, activity, list, list2, list3, fragmentManager);
        }

        @Override // e.f.a.d.g
        public d a(Context context, int i2, ViewPager viewPager, List<String> list, List<Integer> list2) {
            return m.a(context, i2, list, viewPager, 16, GameRechargeActivity.this.getResources().getColor(R.color.color_333), GameRechargeActivity.this.getResources().getColor(R.color.color_1a));
        }

        @Override // e.f.a.d.g
        public c c(Context context) {
            return m.a(context);
        }
    }

    public final void G() {
        this.f279b = (RecyclerView) findViewById(R.id.hintRecyclerView);
        this.f279b.setNestedScrollingEnabled(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f279b.setLayoutManager(linearLayoutManager);
        this.f279b.addItemDecoration(new SpacesItemDecoration(n.a(this, 12)));
        this.f280c = new GameHintAdapter();
        this.f279b.setAdapter(this.f280c);
        this.f281d = (FrameLayout) findViewById(R.id.layout_loading);
        this.f282e = (TextView) findViewById(R.id.tv_hint);
        this.f283f = (TextView) findViewById(R.id.tv_recharge_record);
        this.f283f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameRechargeActivity.this.a(view);
            }
        });
        this.f284g = (ImageView) findViewById(R.id.img_float_customer_service);
        this.f284g.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameRechargeActivity.this.b(view);
            }
        });
        this.f285h = (CustomTextView) findViewById(R.id.tv_balance);
        this.f286i = (ImageView) findViewById(R.id.img_game_balance_transfer);
        this.f286i.setOnClickListener(this);
        this.j = (CustomTextView) findViewById(R.id.tv_app_balance);
        this.k = (ImageView) findViewById(R.id.img_app_balance_transfer);
        this.k.setOnClickListener(this);
        this.l = (CustomTextView) findViewById(R.id.tv_agent_balance);
        this.m = (ImageView) findViewById(R.id.img_agent_balance_transfer);
        this.m.setOnClickListener(this);
        this.o = (LinearLayout) findViewById(R.id.layout_agent_balance);
    }

    public /* synthetic */ void N() {
        f(false);
    }

    public /* synthetic */ void Q() {
        f(false);
    }

    public /* synthetic */ void R() {
        f(false);
    }

    public final void f(boolean z) {
        e.c.a.i.d.i(new a(z));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_game_balance_transfer) {
            d0 d0Var = new d0(this, "from_game_balance");
            d0Var.a(new d0.c() { // from class: e.c.a.c.u
                @Override // e.c.a.f.d0.c
                public final void a() {
                    GameRechargeActivity.this.N();
                }
            });
            d0Var.show();
        } else if (view.getId() == R.id.img_app_balance_transfer) {
            d0 d0Var2 = new d0(this, "from_coin_balance");
            d0Var2.a(new d0.c() { // from class: e.c.a.c.t
                @Override // e.c.a.f.d0.c
                public final void a() {
                    GameRechargeActivity.this.Q();
                }
            });
            d0Var2.show();
        } else if (view.getId() == R.id.img_agent_balance_transfer && a0.a(this.n) && !TextUtils.isEmpty(this.n.getInvite_money())) {
            if (Double.parseDouble(this.n.getInvite_money()) >= 1.0d) {
                d0 d0Var3 = new d0(this, "from_agent_balance");
                d0Var3.a(new d0.c() { // from class: e.c.a.c.r
                    @Override // e.c.a.f.d0.c
                    public final void a() {
                        GameRechargeActivity.this.R();
                    }
                });
                d0Var3.show();
                return;
            }
            new y(this, q0.a(this.n.getPop_text(), "复制推广码、推广APP、用户充值即可获得分成收益")).show();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_game_recharge;
    }

    public final void c(GameProductInfoBean gameProductInfoBean) {
        if (v.b(gameProductInfoBean.getQuestions())) {
            this.f282e.setVisibility(0);
            this.f279b.setVisibility(0);
            List<String> questions = gameProductInfoBean.getQuestions();
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < questions.size(); i2++) {
                GameHintBean gameHintBean = new GameHintBean();
                gameHintBean.setTips(questions.get(i2));
                arrayList.add(gameHintBean);
            }
            this.f280c.refreshAddItems(arrayList);
            return;
        }
        this.f282e.setVisibility(8);
        this.f279b.setVisibility(8);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_recharge));
        G();
        f(true);
    }

    public final void b(GameProductInfoBean gameProductInfoBean) {
        this.f285h.setText(e.c.a.k.n.a(gameProductInfoBean.getBalance()));
        this.j.setText(e.c.a.k.n.a(gameProductInfoBean.getCoins()));
        if (!TextUtils.isEmpty(gameProductInfoBean.getInvite_money())) {
            this.l.setText(e.c.a.k.n.a(gameProductInfoBean.getInvite_money()));
        } else {
            this.o.setVisibility(8);
        }
        if (gameProductInfoBean.isGame_balance_can_trans()) {
            this.f286i.setVisibility(0);
        } else {
            this.f286i.setVisibility(8);
        }
        if (gameProductInfoBean.isApp_coins_can_trans()) {
            this.k.setVisibility(0);
        } else {
            this.k.setVisibility(8);
        }
        if (gameProductInfoBean.isApp_invite_money_can_trans()) {
            this.m.setVisibility(0);
        } else {
            this.m.setVisibility(8);
        }
        if (gameProductInfoBean.isShow_invite_money()) {
            this.o.setVisibility(0);
        } else {
            this.o.setVisibility(8);
        }
    }

    public final void a(GameProductInfoBean gameProductInfoBean) {
        if (v.b(gameProductInfoBean.getProduct()) || v.b(gameProductInfoBean.getProduct_agent())) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (v.b(gameProductInfoBean.getProduct())) {
                arrayList.add(getResources().getString(R.string.str_online_recharge));
                arrayList2.add(GameRechargeProductFragment.a((ArrayList) gameProductInfoBean.getProduct()));
            }
            if (v.b(gameProductInfoBean.getProduct_agent())) {
                arrayList.add(getResources().getString(R.string.str_agent_recharge));
                List<GameProductBean> product_agent = gameProductInfoBean.getProduct_agent();
                for (GameProductBean gameProductBean : product_agent) {
                    gameProductBean.setType("agent");
                }
                arrayList2.add(GameRechargeProductFragment.a((ArrayList) product_agent));
            }
            new b(this, this, arrayList, arrayList2, null, getSupportFragmentManager());
        }
    }

    public /* synthetic */ void a(View view) {
        s.a(this, GameRechargeRecordActivity.class);
    }

    public /* synthetic */ void b(View view) {
        HelpCenterActivity.a(this);
    }
}
