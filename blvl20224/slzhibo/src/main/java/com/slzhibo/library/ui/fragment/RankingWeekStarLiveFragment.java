package com.slzhibo.library.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.view.View;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.RankingWeekStarLiveFragment;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.d.m;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.a.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class RankingWeekStarLiveFragment extends BaseFragment {

    /* renamed from: b  reason: collision with root package name */
    public MagicIndicator f3631b;

    /* renamed from: c  reason: collision with root package name */
    public ViewPager f3632c;

    /* renamed from: d  reason: collision with root package name */
    public CommonNavigator f3633d;

    /* renamed from: g  reason: collision with root package name */
    public e.t.a.h.f.k.u.e.c.a.a f3636g;

    /* renamed from: h  reason: collision with root package name */
    public HomeMenuTagAdapter f3637h;

    /* renamed from: i  reason: collision with root package name */
    public AnchorEntity f3638i;
    public String j;

    /* renamed from: e  reason: collision with root package name */
    public List<BaseFragment> f3634e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public List<LabelEntity> f3635f = new ArrayList();
    public m k = null;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.f.k.u.e.c.a.a {
        public a() {
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public int a() {
            if (RankingWeekStarLiveFragment.this.f3634e == null) {
                return 0;
            }
            return RankingWeekStarLiveFragment.this.f3634e.size();
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public d a(Context context, final int i2) {
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setText(((LabelEntity) RankingWeekStarLiveFragment.this.f3635f.get(i2)).name);
            simplePagerTitleView.setTextSize(16.0f);
            simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
            simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, RankingWeekStarLiveFragment.this.f3634e.size() == 1 ? R$color.fq_colorTextTitlePrimary : R$color.fq_tab_menu_text_select_color));
            simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.r0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(i2, view);
                }
            });
            return simplePagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            RankingWeekStarLiveFragment.this.f3632c.setCurrentItem(i2, false);
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public c a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            int i2 = 0;
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(RankingWeekStarLiveFragment.this.mContext, R$color.fq_tab_menu_text_select_color)));
            linePagerIndicator.setLineHeight(e.b.a.b.d.a(2.0f));
            linePagerIndicator.setLineWidth(e.b.a.b.d.a(18.0f));
            linePagerIndicator.setRoundRadius(e.b.a.b.d.a(3.0f));
            linePagerIndicator.setMode(2);
            if (RankingWeekStarLiveFragment.this.f3634e.size() <= 1) {
                i2 = 4;
            }
            linePagerIndicator.setVisibility(i2);
            return linePagerIndicator;
        }
    }

    public final void addFragment(BaseFragment baseFragment, String str) {
        if (this.f3634e == null) {
            this.f3634e = new ArrayList();
        }
        if (this.f3635f == null) {
            this.f3635f = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.f3634e.add(baseFragment);
            this.f3635f.add(new LabelEntity(str));
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public e.t.a.e.a createPresenter() {
        return null;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.j = bundle.getString(ConstantUtils.RESULT_ID);
        this.f3638i = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_ranking_week_star_live;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3631b = (MagicIndicator) view.findViewById(R$id.magic_indicator);
        this.f3632c = (ViewPager) view.findViewById(R$id.view_pager);
        initViewPager();
        q();
        notifyDataSetChangedViewPager();
    }

    public final void initViewPager() {
        this.f3637h = new HomeMenuTagAdapter(this.f3634e, this.f3635f, getChildFragmentManager());
        this.f3633d = new CommonNavigator(this.mContext);
        this.f3633d.setAdjustMode(true);
        this.f3636g = new a();
        this.f3633d.setAdapter(this.f3636g);
        this.f3631b.setNavigator(this.f3633d);
        e.t.a.h.f.k.u.c.a(this.f3631b, this.f3632c);
        this.f3632c.setAdapter(this.f3637h);
    }

    public final void notifyDataSetChangedViewPager() {
        this.f3636g.b();
        this.f3637h.notifyDataSetChanged();
        this.f3632c.setOffscreenPageLimit(this.f3634e.size());
        this.f3632c.setCurrentItem(0, false);
    }

    public final void q() {
        String[] stringArray = getResources().getStringArray(R$array.fq_week_star_live_tab);
        addFragment(RankingWeekStarAnchorFragment.a(this.f3638i, this.j, false, this.k), stringArray[0]);
        addFragment(RankingWeekStarAnchorFragment.a(this.f3638i, this.j, true, this.k), stringArray[1]);
    }

    public static RankingWeekStarLiveFragment a(AnchorEntity anchorEntity, String str, m mVar) {
        Bundle bundle = new Bundle();
        RankingWeekStarLiveFragment rankingWeekStarLiveFragment = new RankingWeekStarLiveFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        rankingWeekStarLiveFragment.setArguments(bundle);
        rankingWeekStarLiveFragment.a(mVar);
        return rankingWeekStarLiveFragment;
    }

    public void a(m mVar) {
        this.k = mVar;
    }
}
