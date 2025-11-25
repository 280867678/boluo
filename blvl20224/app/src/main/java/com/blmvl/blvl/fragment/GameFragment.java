package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.HelpCenterActivity;
import com.blmvl.blvl.bean.GameBannerDataBean;
import com.blmvl.blvl.bean.GameBean;
import com.blmvl.blvl.bean.GameInfoBean;
import com.blmvl.blvl.bean.GameTipsBean;
import com.blmvl.blvl.event.GetGameInfoEvent;
import com.blmvl.blvl.fragment.GameFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import e.c.a.e.f1;
import e.c.a.e.g0;
import e.c.a.e.l0;
import e.c.a.e.q0;
import e.c.a.f.c0;
import e.c.a.k.b0;
import e.c.a.k.n;
import e.c.a.k.v;
import e.c.a.k.z;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.m;
import h.a.a.c;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class GameFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public String f757e;

    /* renamed from: f  reason: collision with root package name */
    public z f758f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f759g = false;

    /* renamed from: h  reason: collision with root package name */
    public boolean f760h = false;

    /* renamed from: i  reason: collision with root package name */
    public int f761i;
    public LinearLayout j;
    public ImageView k;

    public static GameFragment b(String str, int i2) {
        GameFragment gameFragment = new GameFragment();
        Bundle bundle = new Bundle();
        bundle.putString("data_bean", str);
        bundle.putInt("key_type", i2);
        gameFragment.setArguments(bundle);
        return gameFragment;
    }

    public /* synthetic */ void c(View view) {
        HelpCenterActivity.a(getContext());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        if (getArguments() != null) {
            this.f757e = getArguments().getString("data_bean");
            this.f761i = getArguments().getInt("key_type", 1);
            if (!TextUtils.isEmpty(this.f757e)) {
                b(view);
                if (this.f761i == 2) {
                    this.j.setVisibility(0);
                    this.k.setVisibility(0);
                    this.k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            GameFragment.this.c(view2);
                        }
                    });
                } else {
                    this.j.setVisibility(8);
                    this.k.setVisibility(8);
                }
                this.f758f = new a(getContext(), view);
                v.a("BL_GAME_PAGE");
                c.d().c(this);
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (a0.a(this.f758f)) {
            this.f758f.C();
        }
        c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onGetGameInfoEvent(GetGameInfoEvent getGameInfoEvent) {
        try {
            if (this.f761i == 1 && a0.a(this.f758f) && !this.f760h) {
                this.f758f.E();
                this.f760h = true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (this.f761i == 2 && a0.a(this.f758f) && !this.f760h) {
            this.f758f.E();
            this.f760h = true;
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_game;
    }

    public final void a(List list, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey("tips")) {
                    String string = parseObject.getString("tips");
                    if (!TextUtils.isEmpty(string)) {
                        GameTipsBean gameTipsBean = new GameTipsBean();
                        gameTipsBean.setTips(string);
                        gameTipsBean.setViewRenderType(4);
                        list.add(gameTipsBean);
                    }
                }
                GameBannerDataBean gameBannerDataBean = new GameBannerDataBean();
                gameBannerDataBean.setShowVipIcon(parseObject.getBoolean("vipIcon").booleanValue());
                gameBannerDataBean.setShowMoneyIcon(parseObject.getBoolean("iconIcon").booleanValue());
                gameBannerDataBean.setBalance(parseObject.getString("balance"));
                gameBannerDataBean.setTipsText(parseObject.getString("iconText"));
                gameBannerDataBean.setHasPhone(parseObject.getIntValue("hasPhone"));
                gameBannerDataBean.setActivityUrl(parseObject.getString("active_url"));
                gameBannerDataBean.setViewRenderType(3);
                list.add(gameBannerDataBean);
                if (parseObject.containsKey("hotGame")) {
                    String string2 = parseObject.getString("hotGame");
                    if (!TextUtils.isEmpty(string2)) {
                        List<GameBean> parseArray = JSON.parseArray(string2, GameBean.class);
                        if (e.f.a.d.v.b(parseArray)) {
                            GameInfoBean gameInfoBean = new GameInfoBean();
                            gameInfoBean.setTitle("热门游戏");
                            gameInfoBean.setGameBeanList(parseArray);
                            gameInfoBean.setViewRenderType(1);
                            list.add(gameInfoBean);
                        }
                    }
                }
                String m = b0.D().m();
                if (!TextUtils.isEmpty(m)) {
                    List<GameBean> parseArray2 = JSON.parseArray(m, GameBean.class);
                    if (e.f.a.d.v.b(parseArray2)) {
                        GameInfoBean gameInfoBean2 = new GameInfoBean();
                        gameInfoBean2.setTitle("最近在玩");
                        gameInfoBean2.setGameBeanList(parseArray2);
                        gameInfoBean2.setViewRenderType(2);
                        list.add(gameInfoBean2);
                    }
                }
                if (parseObject.containsKey("moreGame")) {
                    String string3 = parseObject.getString("moreGame");
                    if (!TextUtils.isEmpty(string3)) {
                        List<GameBean> parseArray3 = JSON.parseArray(string3, GameBean.class);
                        if (e.f.a.d.v.b(parseArray3)) {
                            GameInfoBean gameInfoBean3 = new GameInfoBean();
                            gameInfoBean3.setTitle("更多游戏");
                            gameInfoBean3.setGameBeanList(parseArray3);
                            gameInfoBean3.setViewRenderType(2);
                            list.add(gameInfoBean3);
                        }
                    }
                }
                if (parseObject.containsKey("notice")) {
                    String string4 = parseObject.getString("notice");
                    if (!TextUtils.isEmpty(string4)) {
                        a(string4, parseObject.getString("active_url"));
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* loaded from: classes.dex */
    public class a extends z {
        public a(Context context, View view) {
            super(context, view);
        }

        @Override // e.c.a.k.z
        public List a(String str) {
            ArrayList arrayList = new ArrayList();
            try {
                GameFragment.this.a(arrayList, str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return arrayList;
        }

        @Override // e.c.a.k.z
        public d b(int i2) {
            if (i2 == 1) {
                return new q0();
            }
            if (i2 == 2) {
                return new f1();
            }
            if (i2 == 3) {
                return new g0();
            }
            if (i2 == 4) {
                return new l0();
            }
            return new f1();
        }

        @Override // e.c.a.k.z
        public int c() {
            return 0;
        }

        @Override // e.c.a.k.z
        public String p() {
            return "getGameListInfo";
        }

        @Override // e.c.a.k.z
        public boolean s() {
            return true;
        }

        @Override // e.c.a.k.z
        public boolean v() {
            return false;
        }

        @Override // e.c.a.k.z
        public String b() {
            return e.f.a.d.c.a(n.a(GameFragment.this.f757e));
        }
    }

    public final void b(View view) {
        this.j = (LinearLayout) view.findViewById(R.id.layout_title);
        this.k = (ImageView) view.findViewById(R.id.img_float_customer_service);
    }

    public final void a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !this.f759g) {
            m.a(getActivity(), new c0((Context) Objects.requireNonNull(getActivity()), str, str2));
            this.f759g = true;
        }
    }
}
