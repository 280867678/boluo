package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.model.WeekStarRankingEntity;
import com.slzhibo.library.model.event.WeekStarAnchorEvent;
import com.slzhibo.library.ui.adapter.WeekStarRankingAdapter;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.n1;
import e.t.a.h.f.g.f1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class RankingWeekStarFragment extends BaseFragment<n1> implements f1 {

    /* renamed from: b  reason: collision with root package name */
    public SmartRefreshLayout f3624b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f3625c;

    /* renamed from: d  reason: collision with root package name */
    public WeekStarRankingAdapter f3626d;

    /* renamed from: e  reason: collision with root package name */
    public List<WeekStarRankingEntity> f3627e = new ArrayList();

    /* loaded from: classes2.dex */
    public class a implements OnRefreshListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            ((n1) RankingWeekStarFragment.this.mPresenter).a(RankingWeekStarFragment.this.mStateView, false, true);
            RankingWeekStarFragment.this.f3624b.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements StateView.e {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            ((n1) RankingWeekStarFragment.this.mPresenter).a(RankingWeekStarFragment.this.mStateView, true, false);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements WeekStarRankingAdapter.c {
        public c() {
        }

        @Override // com.slzhibo.library.ui.adapter.WeekStarRankingAdapter.c
        public void a() {
            CommonRuleTipsDialog.a(ConstantUtils.APP_PARAM_WEEK_STAR_DESC, RankingWeekStarFragment.this.getString(R$string.fq_week_star_rule_description)).show(RankingWeekStarFragment.this.getChildFragmentManager());
        }

        @Override // com.slzhibo.library.ui.adapter.WeekStarRankingAdapter.c
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            WeekStarAnchorEntity weekStarAnchorEntity = (WeekStarAnchorEntity) baseQuickAdapter.getItem(i2);
            if (weekStarAnchorEntity != null && !TextUtils.isEmpty(weekStarAnchorEntity.liveId)) {
                AppUtils.startSLLiveActivity(RankingWeekStarFragment.this.mContext, AppUtils.formatLiveEntity(AppUtils.formatLiveEntity(weekStarAnchorEntity)), "2", RankingWeekStarFragment.this.getString(R$string.fq_live_enter_source_week_star_ranking));
            }
        }
    }

    public static RankingWeekStarFragment newInstance() {
        Bundle bundle = new Bundle();
        RankingWeekStarFragment rankingWeekStarFragment = new RankingWeekStarFragment();
        rankingWeekStarFragment.setArguments(bundle);
        return rankingWeekStarFragment;
    }

    @Override // e.t.a.h.f.g.f1
    public void a(boolean z) {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_ranking_week_star;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f3624b.setOnRefreshListener(new a());
        this.mStateView.setOnRetryClickListener(new b());
        this.f3626d.setListener(new c());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3624b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f3625c = (RecyclerView) view.findViewById(R$id.recycler_view);
        q();
        ((n1) this.mPresenter).a(this.mStateView, true, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    public final void q() {
        this.f3625c.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f3626d = new WeekStarRankingAdapter(getChildFragmentManager(), this.f3627e);
        this.f3625c.setAdapter(this.f3626d);
        this.f3626d.bindToRecyclerView(this.f3625c);
        this.f3626d.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
    }

    @Override // e.t.a.h.f.g.f1
    public void a(List<WeekStarRankingEntity> list, boolean z) {
        this.f3627e = list;
        this.f3626d.setNewData(this.f3627e);
        if (z) {
            String b2 = this.f3626d.b();
            if (!TextUtils.isEmpty(b2)) {
                h.a.a.c.d().a(new WeekStarAnchorEvent(b2));
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public n1 createPresenter() {
        return new n1(this.mContext, this);
    }
}
