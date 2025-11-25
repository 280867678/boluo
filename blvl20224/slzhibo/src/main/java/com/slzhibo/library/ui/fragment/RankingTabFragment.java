package com.slzhibo.library.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.RankingTabFragment;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.ClipPagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.e.z0;
import e.t.a.h.f.g.q0;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.a.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class RankingTabFragment extends BaseFragment<z0> implements q0 {

    /* renamed from: b  reason: collision with root package name */
    public MagicIndicator f3605b;

    /* renamed from: c  reason: collision with root package name */
    public ViewPager f3606c;

    /* renamed from: d  reason: collision with root package name */
    public CommonNavigator f3607d;

    /* renamed from: e  reason: collision with root package name */
    public List<BaseFragment> f3608e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public List<LabelEntity> f3609f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public e.t.a.h.f.k.u.e.c.a.a f3610g;

    /* renamed from: h  reason: collision with root package name */
    public HomeMenuTagAdapter f3611h;

    /* renamed from: i  reason: collision with root package name */
    public int f3612i;

    /* loaded from: classes2.dex */
    public class a implements StateView.e {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            ((z0) RankingTabFragment.this.mPresenter).a(RankingTabFragment.this.mStateView);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends e.t.a.h.f.k.u.e.c.a.a {
        public b() {
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public int a() {
            if (RankingTabFragment.this.f3608e == null) {
                return 0;
            }
            return RankingTabFragment.this.f3608e.size();
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public d a(Context context, final int i2) {
            ClipPagerTitleView clipPagerTitleView = new ClipPagerTitleView(context);
            int a2 = e.b.a.b.d.a(27.0f);
            clipPagerTitleView.setPadding(a2, 0, a2, 0);
            clipPagerTitleView.setText(((LabelEntity) RankingTabFragment.this.f3609f.get(i2)).name);
            clipPagerTitleView.setTextColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
            clipPagerTitleView.setClipColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_select_color));
            clipPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.this.a(i2, view);
                }
            });
            return clipPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            RankingTabFragment.this.f3606c.setCurrentItem(i2, false);
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public c a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            float dimension = context.getResources().getDimension(R$dimen.fq_home_ranking_tab_height);
            linePagerIndicator.setLineHeight(dimension);
            linePagerIndicator.setRoundRadius(dimension / 2.0f);
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(context, R$color.fq_colorWhite)));
            return linePagerIndicator;
        }
    }

    public final void addFragment(BaseFragment baseFragment, String str) {
        if (this.f3608e == null) {
            this.f3608e = new ArrayList();
        }
        if (this.f3609f == null) {
            this.f3609f = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.f3608e.add(baseFragment);
            this.f3609f.add(new LabelEntity(str));
        }
    }

    @Override // e.t.a.h.f.g.q0
    public void d() {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f3612i = bundle.getInt(ConstantUtils.RESULT_ID, 4);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_ranking_tab;
    }

    public final void initFragmentLabelList(List<LabelEntity> list) {
        List<BaseFragment> list2 = this.f3608e;
        if (list2 != null) {
            list2.clear();
        }
        List<LabelEntity> list3 = this.f3609f;
        if (list3 != null) {
            list3.clear();
        }
        if (list != null && list.size() > 0) {
            for (LabelEntity labelEntity : list) {
                addFragment(RankingFragment.a(this.f3612i, labelEntity.id, labelEntity.isSelected), labelEntity.name);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new a());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3605b = (MagicIndicator) view.findViewById(R$id.magic_indicator);
        this.f3606c = (ViewPager) view.findViewById(R$id.view_pager);
        initViewPager();
    }

    public final void initViewPager() {
        this.f3611h = new HomeMenuTagAdapter(this.f3608e, this.f3609f, getChildFragmentManager());
        this.f3607d = new CommonNavigator(this.mContext);
        this.f3610g = new b();
        this.f3607d.setAdapter(this.f3610g);
        this.f3605b.setNavigator(this.f3607d);
        e.t.a.h.f.k.u.c.a(this.f3605b, this.f3606c);
        this.f3606c.setAdapter(this.f3611h);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isLazyLoad() {
        return true;
    }

    public final void notifyDataSetChangedViewPager() {
        this.f3610g.b();
        this.f3611h.notifyDataSetChanged();
        this.f3606c.setOffscreenPageLimit(this.f3608e.size());
        this.f3606c.setCurrentItem(0, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        ((z0) this.mPresenter).a(this.mStateView);
    }

    public static RankingTabFragment a(int i2) {
        Bundle bundle = new Bundle();
        RankingTabFragment rankingTabFragment = new RankingTabFragment();
        bundle.putInt(ConstantUtils.RESULT_ID, i2);
        rankingTabFragment.setArguments(bundle);
        return rankingTabFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public z0 createPresenter() {
        return new z0(this.mContext, this);
    }

    @Override // e.t.a.h.f.g.q0
    public void a(List<LabelEntity> list) {
        initFragmentLabelList(list);
        notifyDataSetChangedViewPager();
    }
}
