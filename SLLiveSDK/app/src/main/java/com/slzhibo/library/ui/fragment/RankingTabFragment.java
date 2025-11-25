package com.slzhibo.library.ui.fragment;

import android.content.Context;
import android.os.Bundle;
//import android.support.annotation.Nullable;
//import android.support.v4.content.ContextCompat;
//import android.support.v4.view.ViewPager;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;

import com.blankj.utilcode.util.ConvertUtils;
//import com.slzhibo.library.R$color;
//import com.slzhibo.library.R$dimen;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.RankingTabFragment;
import com.slzhibo.library.ui.presenter.RankingTabPresenter;
import com.slzhibo.library.ui.view.iview.IRankingTabView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.ClipPagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class RankingTabFragment extends BaseFragment<RankingTabPresenter> implements IRankingTabView {
    private CommonNavigator commonNavigator;
    private CommonNavigatorAdapter commonNavigatorAdapter;
    private List<BaseFragment> fragmentList = new ArrayList();
    private List<LabelEntity> labelList = new ArrayList();
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private HomeMenuTagAdapter menuTagAdapter;
    private int rankingType;

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isLazyLoad() {
        return true;
    }

    @Override // com.slzhibo.library.ui.view.iview.IRankingTabView
    public void onRankConfigFail() {
    }

    public static RankingTabFragment newInstance(int i) {
        Bundle bundle = new Bundle();
        RankingTabFragment rankingTabFragment = new RankingTabFragment();
        bundle.putInt(ConstantUtils.RESULT_ID, i);
        rankingTabFragment.setArguments(bundle);
        return rankingTabFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.rankingType = bundle.getInt(ConstantUtils.RESULT_ID, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public RankingTabPresenter createPresenter() {
        return new RankingTabPresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R.layout.fq_fragment_ranking_tab;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.magicIndicator = (MagicIndicator) view.findViewById(R.id.magic_indicator);
        this.mViewPager = (ViewPager) view.findViewById(R.id.view_pager);
        initViewPager();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        ((RankingTabPresenter) this.mPresenter).getRankConfig(this.mStateView);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.slzhibo.library.ui.fragment.RankingTabFragment.1
            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public void onRetryClick() {
                ((RankingTabPresenter) ( RankingTabFragment.this).mPresenter).getRankConfig(( RankingTabFragment.this).mStateView);
            }
        });
    }

    private void initViewPager() {
        this.menuTagAdapter = new HomeMenuTagAdapter(this.fragmentList, this.labelList, getChildFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigatorAdapter = new AnonymousClass2();
        this.commonNavigator.setAdapter(this.commonNavigatorAdapter);
        this.magicIndicator.setNavigator(this.commonNavigator);
        ViewPagerHelper.bind(this.magicIndicator, this.mViewPager);
        this.mViewPager.setAdapter(this.menuTagAdapter);
    }

    @Override
    public void onResultError(int i) {

    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.slzhibo.library.ui.fragment.RankingTabFragment$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 extends CommonNavigatorAdapter {
        AnonymousClass2() {
        }

        @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
        public int getCount() {
            if (RankingTabFragment.this.fragmentList == null) {
                return 0;
            }
            return RankingTabFragment.this.fragmentList.size();
        }

        @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
        public IPagerTitleView getTitleView(Context context, final int i) {
            ClipPagerTitleView clipPagerTitleView = new ClipPagerTitleView(context);
            int dp2px = ConvertUtils.dp2px(27.0f);
            clipPagerTitleView.setPadding(dp2px, 0, dp2px, 0);
            clipPagerTitleView.setText(((LabelEntity) RankingTabFragment.this.labelList.get(i)).name);
            clipPagerTitleView.setTextColor(ContextCompat.getColor(context, R.color.fq_tab_menu_text_color));
            clipPagerTitleView.setClipColor(ContextCompat.getColor(context, R.color.fq_tab_menu_text_select_color));
            clipPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$RankingTabFragment$2$8YiTFUG-Y5OvoqzK8EMuUDDbMGI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RankingTabFragment.AnonymousClass2.this.lambda$getTitleView$0$RankingTabFragment$2(i, view);
                }
            });
            return clipPagerTitleView;
        }

        public /* synthetic */ void lambda$getTitleView$0$RankingTabFragment$2(int i, View view) {
            RankingTabFragment.this.mViewPager.setCurrentItem(i, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
        public IPagerIndicator getIndicator(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            float dimension = context.getResources().getDimension(R.dimen.fq_home_ranking_tab_height);
            linePagerIndicator.setLineHeight(dimension);
            linePagerIndicator.setRoundRadius(dimension / 2.0f);
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(context, R.color.fq_colorWhite)));
            return linePagerIndicator;
        }
    }

    private void initFragmentLabelList(List<LabelEntity> list) {
        List<BaseFragment> list2 = this.fragmentList;
        if (list2 != null) {
            list2.clear();
        }
        List<LabelEntity> list3 = this.labelList;
        if (list3 != null) {
            list3.clear();
        }
        if (list != null && list.size() > 0) {
            for (LabelEntity labelEntity : list) {
                addFragment(RankingFragment.newInstance(this.rankingType, labelEntity.id, labelEntity.isSelected), labelEntity.name);
            }
        }
    }

    private void addFragment(BaseFragment baseFragment, String str) {
        if (this.fragmentList == null) {
            this.fragmentList = new ArrayList();
        }
        if (this.labelList == null) {
            this.labelList = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.fragmentList.add(baseFragment);
            this.labelList.add(new LabelEntity(str));
        }
    }

    private void notifyDataSetChangedViewPager() {
        this.commonNavigatorAdapter.notifyDataSetChanged();
        this.menuTagAdapter.notifyDataSetChanged();
        this.mViewPager.setOffscreenPageLimit(this.fragmentList.size());
        this.mViewPager.setCurrentItem(0, false);
    }

    @Override // com.slzhibo.library.ui.view.iview.IRankingTabView
    public void onRankConfigSuccess(List<LabelEntity> list) {
        initFragmentLabelList(list);
        notifyDataSetChangedViewPager();
    }
}
