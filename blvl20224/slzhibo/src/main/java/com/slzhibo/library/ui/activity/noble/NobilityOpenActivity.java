package com.slzhibo.library.ui.activity.noble;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.ui.activity.noble.NobilityOpenActivity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.NobilityOpenFragment;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.e.q0;
import e.t.a.h.f.g.l0;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.a.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class NobilityOpenActivity extends BaseActivity<q0> implements l0 {
    public MagicIndicator n;
    public ViewPager o;
    public CommonNavigator p;
    public e.t.a.h.f.k.u.e.c.a.a s;
    public HomeMenuTagAdapter t;
    public List<BaseFragment> q = new ArrayList();
    public List<LabelEntity> r = new ArrayList();
    public AnchorEntity u = null;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.f.k.u.e.c.a.a {
        public a() {
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public int a() {
            if (NobilityOpenActivity.this.q == null) {
                return 0;
            }
            return NobilityOpenActivity.this.q.size();
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public d a(Context context, final int i2) {
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setText(((LabelEntity) NobilityOpenActivity.this.r.get(i2)).name);
            simplePagerTitleView.setTextSize(14.0f);
            simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_nobility_tab_normal));
            simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, NobilityOpenActivity.this.q.size() == 1 ? R$color.fq_nobility_tab_normal : R$color.fq_nobility_tab_selected));
            simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(i2, view);
                }
            });
            return simplePagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            NobilityOpenActivity.this.o.setCurrentItem(i2, false);
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public c a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            int i2 = 0;
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(NobilityOpenActivity.this.f3100c, R$color.fq_nobility_tab_selected)));
            linePagerIndicator.setLineHeight(e.b.a.b.d.a(2.0f));
            linePagerIndicator.setLineWidth(e.b.a.b.d.a(30.0f));
            linePagerIndicator.setRoundRadius(e.b.a.b.d.a(3.0f));
            linePagerIndicator.setMode(2);
            if (NobilityOpenActivity.this.q.size() <= 1) {
                i2 = 4;
            }
            linePagerIndicator.setVisibility(i2);
            return linePagerIndicator;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_nobility_open;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void C() {
        super.C();
        this.f3102e.statusBarDarkFont(false).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.d.b
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                NobilityOpenActivity.this.i0();
            }
        });
    }

    @Override // e.t.a.h.f.g.l0
    public void O() {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public final void h0() {
        this.t = new HomeMenuTagAdapter(this.q, this.r, getSupportFragmentManager());
        this.p = new CommonNavigator(this.f3100c);
        this.p.setAdjustMode(true);
        this.s = new a();
        this.p.setAdapter(this.s);
        this.n.setNavigator(this.p);
        e.t.a.h.f.k.u.c.a(this.n, this.o);
        this.o.setAdapter(this.t);
    }

    public /* synthetic */ void i0() {
        ((q0) this.f3101d).a(this.f3103f);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.u = (AnchorEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        a(R$drawable.fq_ic_title_back_white, getString(R$string.fq_nobility));
        this.n = (MagicIndicator) findViewById(R$id.magic_indicator);
        this.o = (ViewPager) findViewById(R$id.view_pager);
        h0();
        ((q0) this.f3101d).a(this.f3103f);
    }

    @Override // e.t.a.h.f.g.l0
    public void j(List<NobilityEntity> list) {
        try {
            c(list);
            j0();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void j0() {
        this.s.b();
        this.t.notifyDataSetChanged();
        this.o.setOffscreenPageLimit(this.q.size());
        this.o.setCurrentItem(0, false);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof NobilityOpenEvent) && ((NobilityOpenEvent) baseEvent).isOpenSuccess) {
            finish();
        }
    }

    public final void a(BaseFragment baseFragment, String str) {
        if (this.q == null) {
            this.q = new ArrayList();
        }
        if (this.r == null) {
            this.r = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.q.add(baseFragment);
            this.r.add(new LabelEntity(str));
        }
    }

    public final void c(List<NobilityEntity> list) {
        List<BaseFragment> list2 = this.q;
        if (list2 != null) {
            list2.clear();
        }
        List<LabelEntity> list3 = this.r;
        if (list3 != null) {
            list3.clear();
        }
        for (NobilityEntity nobilityEntity : list) {
            AnchorEntity anchorEntity = this.u;
            if (anchorEntity != null) {
                nobilityEntity.anchorInfoItem = anchorEntity;
            }
            a(NobilityOpenFragment.a(nobilityEntity), nobilityEntity.name);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public q0 z() {
        return new q0(this.f3100c, this);
    }
}
