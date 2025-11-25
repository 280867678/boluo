package com.blmvl.blvl.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.Window;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.CoinPayBean;
import com.blmvl.blvl.bean.CoinRechargeMoreBean;
import com.blmvl.blvl.bean.PaySortBean;
import com.blmvl.blvl.event.PayJumpEvent;
import com.blmvl.blvl.fragment.RechargeCoinFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsDialogFragment;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import e.c.a.k.m;
import e.f.a.d.m0;
import e.f.a.d.n;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class RechargeCoinDialogFragment extends AbsDialogFragment {

    /* renamed from: c  reason: collision with root package name */
    public MagicIndicator f695c;

    /* renamed from: d  reason: collision with root package name */
    public ViewPager f696d;

    /* renamed from: e  reason: collision with root package name */
    public List<Fragment> f697e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public List<String> f698f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public CommonPagerAdapter f699g;

    /* renamed from: h  reason: collision with root package name */
    public String f700h;

    /* loaded from: classes.dex */
    public class a extends e.f.b.a.e.c.a.a {
        public a() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (RechargeCoinDialogFragment.this.f698f == null) {
                return 0;
            }
            return RechargeCoinDialogFragment.this.f698f.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public float b(Context context, int i2) {
            return 1.0f;
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, int i2) {
            return m.a(context, i2, RechargeCoinDialogFragment.this.f698f, RechargeCoinDialogFragment.this.f696d, 16, RechargeCoinDialogFragment.this.getContext().getResources().getColor(R.color.color_999), RechargeCoinDialogFragment.this.getContext().getResources().getColor(R.color.color_1a));
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            return m.a(context, RechargeCoinDialogFragment.this.getResources().getColor(R.color.color_fcd935));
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
            try {
                if (!TextUtils.isEmpty(str)) {
                    m0.c(RechargeCoinDialogFragment.this.getContext(), str);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            CoinRechargeMoreBean coinRechargeMoreBean;
            try {
                if (!TextUtils.isEmpty(str) && (coinRechargeMoreBean = (CoinRechargeMoreBean) JSON.parseObject(str, CoinRechargeMoreBean.class)) != null) {
                    RechargeCoinDialogFragment.this.a(coinRechargeMoreBean);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsDialogFragment
    public int getLayoutId() {
        return R.layout.dialog_coin_recharge;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        try {
            if (!t()) {
                this.f700h = getTag();
                r();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        h.a.a.c.d().c(this);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        h.a.a.c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onPayJumpEvent(PayJumpEvent payJumpEvent) {
        try {
            dismiss();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void q() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new a());
            this.f695c.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f695c, this.f696d);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void r() {
        this.f695c = (MagicIndicator) this.f942b.findViewById(R.id.indicator);
        this.f696d = (ViewPager) this.f942b.findViewById(R.id.viewPager);
        this.f699g = new CommonPagerAdapter(getChildFragmentManager());
        this.f696d.setAdapter(this.f699g);
        v();
    }

    public final boolean t() {
        if (getDialog() == null || getDialog().getWindow() == null) {
            return true;
        }
        Window window = getDialog().getWindow();
        window.setWindowAnimations(R.style.anim_slide_bottom_in_out);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, n.a((Context) Objects.requireNonNull(getContext()), 350));
        window.setGravity(80);
        window.setDimAmount(0.0f);
        return false;
    }

    public final void v() {
        e.c.a.i.d.d(new b());
    }

    public final void a(CoinRechargeMoreBean coinRechargeMoreBean) {
        RechargeCoinFragment rechargeCoinFragment;
        if (coinRechargeMoreBean != null) {
            try {
                if (!this.f697e.isEmpty()) {
                    this.f697e.clear();
                }
                if (!this.f698f.isEmpty()) {
                    this.f698f.clear();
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
                        this.f698f.add(paySortList.get(i2).getValue());
                        if (paySortList.get(i2).getKey().equals("online")) {
                            rechargeCoinFragment = RechargeCoinFragment.a(0, "coin_video", arrayList, desc, this.f700h);
                        } else {
                            rechargeCoinFragment = RechargeCoinFragment.a(1, "coin_video", arrayList2, desc, this.f700h);
                        }
                        this.f697e.add(rechargeCoinFragment);
                    }
                }
                this.f699g.a(this.f697e);
                q();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
