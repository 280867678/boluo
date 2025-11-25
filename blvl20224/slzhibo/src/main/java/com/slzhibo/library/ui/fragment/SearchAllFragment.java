package com.slzhibo.library.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.ui.fragment.SearchAllFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLive;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.headview.SearchAllHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.d1;
import e.t.a.h.f.g.v0;
import e.t.a.i.o;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchAllFragment extends BaseFragment<d1> implements v0 {

    /* renamed from: b  reason: collision with root package name */
    public SmartRefreshLayout f3640b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f3641c;

    /* renamed from: d  reason: collision with root package name */
    public RecyclerEmptyView f3642d;

    /* renamed from: e  reason: collision with root package name */
    public HomeLiveAdapter f3643e;

    /* renamed from: f  reason: collision with root package name */
    public SearchAllHeadView f3644f;

    /* renamed from: g  reason: collision with root package name */
    public String f3645g = "";

    /* renamed from: h  reason: collision with root package name */
    public a f3646h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3647i;
    public SearchEvent j;

    /* loaded from: classes2.dex */
    public interface a {
        void e(int i2);
    }

    public static SearchAllFragment newInstance() {
        Bundle bundle = new Bundle();
        SearchAllFragment searchAllFragment = new SearchAllFragment();
        searchAllFragment.setArguments(bundle);
        return searchAllFragment;
    }

    @Override // e.t.a.h.f.g.v0
    public void R() {
        this.pageNum = 1;
        ((d1) this.mPresenter).a(this.mStateView, this.f3645g, this.pageNum, true, true);
    }

    public /* synthetic */ void a(View view) {
        a aVar = this.f3646h;
        if (aVar != null) {
            aVar.e(1);
        }
    }

    public /* synthetic */ void b(View view) {
        a aVar = this.f3646h;
        if (aVar != null) {
            aVar.e(2);
        }
    }

    @Override // e.t.a.h.f.g.v0
    public void d(List<LiveEntity> list, boolean z, boolean z2) {
        boolean z3 = true;
        if (z2) {
            this.f3643e.setNewData(list);
            this.f3644f.setHideLiveBg(list.size() == 0);
        } else {
            this.f3643e.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f3640b, z, z2);
        int i2 = 4;
        this.f3642d.setVisibility((this.f3644f.c() || !(list == null || list.size() == 0)) ? 4 : 0);
        RecyclerView recyclerView = this.f3641c;
        if (this.f3644f.c() || (list != null && list.size() > 0)) {
            i2 = 0;
        }
        recyclerView.setVisibility(i2);
        if (!this.f3647i && list.size() <= 0) {
            z3 = false;
        }
        SearchEvent searchEvent = this.j;
        o.a(z3, searchEvent.isHistory, searchEvent.isRecommend, this.f3645g);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_search_all;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.x0
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                SearchAllFragment.this.r();
            }
        });
        this.f3640b.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.c.w0
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                SearchAllFragment.this.a(refreshLayout);
            }
        }).setOnLoadMoreListener(new OnLoadMoreListener() { // from class: e.t.a.h.c.t0
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                SearchAllFragment.this.b(refreshLayout);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3640b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f3641c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f3642d = (RecyclerEmptyView) view.findViewById(R$id.empty_view);
        this.f3640b.setEnableRefresh(false);
        this.f3640b.setEnableLoadMore(false);
        q();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.v0
    public void k(List<AnchorEntity> list) {
        if (list != null) {
            this.f3644f.a(list, this.f3645g);
            boolean z = false;
            this.f3644f.setHideAnchorBg(list.size() == 0);
            if (list.size() > 0) {
                z = true;
            }
            this.f3647i = z;
            this.pageNum = 1;
            ((d1) this.mPresenter).a(this.mStateView, this.f3645g, this.pageNum, true, true);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof a) {
            this.f3646h = (a) context;
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof SearchEvent) {
            this.j = (SearchEvent) baseEvent;
            this.f3645g = this.j.keyword;
            StateView stateView = this.mStateView;
            if (stateView != null) {
                stateView.c();
            }
            ((d1) this.mPresenter).a(this.f3645g);
        }
    }

    @Override // e.t.a.e.b
    public void onResultError(int i2) {
    }

    public final void q() {
        ((DefaultItemAnimator) this.f3641c.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f3644f = new SearchAllHeadView(this.mContext);
        this.f3643e = new HomeLiveAdapter(this, R$layout.fq_item_list_live_view_new);
        this.f3641c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f3641c.setHasFixedSize(true);
        this.f3641c.addItemDecoration(new RVDividerLive(this.mContext, R$color.fq_colorWhite, true, true));
        this.f3641c.setAdapter(this.f3643e);
        this.f3643e.bindToRecyclerView(this.f3641c);
        this.f3643e.addHeaderView(this.f3644f);
        this.f3643e.setHeaderAndEmpty(true);
        this.f3644f.findViewById(R$id.tv_anchor_all).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchAllFragment.this.a(view);
            }
        });
        this.f3644f.findViewById(R$id.tv_live_all).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchAllFragment.this.b(view);
            }
        });
        this.f3643e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.y0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                SearchAllFragment.this.a(baseQuickAdapter, view, i2);
            }
        });
        this.f3644f.setAnchorItemClickListener(new SearchAllHeadView.b() { // from class: e.t.a.h.c.v0
            @Override // com.slzhibo.library.ui.view.headview.SearchAllHeadView.b
            public final void a(AnchorEntity anchorEntity, int i2) {
                SearchAllFragment.this.a(anchorEntity, i2);
            }
        });
    }

    public /* synthetic */ void r() {
        if (!TextUtils.isEmpty(this.f3645g)) {
            ((d1) this.mPresenter).a(this.f3645g);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public d1 createPresenter() {
        return new d1(this.mContext, this);
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2);
        if (liveEntity != null) {
            liveEntity.chargeType = "";
            o.a(liveEntity.openId, liveEntity.appId, liveEntity.nickname, this.f3645g);
            AppUtils.startSLLiveActivity(this.mContext, liveEntity, "2", getString(R$string.fq_live_enter_source_search));
        }
    }

    public /* synthetic */ void b(RefreshLayout refreshLayout) {
        this.pageNum++;
        ((d1) this.mPresenter).a(this.mStateView, this.f3645g, this.pageNum, false, false);
        this.f3640b.finishLoadMore();
    }

    public /* synthetic */ void a(AnchorEntity anchorEntity, int i2) {
        if (anchorEntity != null) {
            o.a(anchorEntity.openId, anchorEntity.appId, anchorEntity.nickname, this.f3645g);
            AppUtils.startSLLiveActivity(this.mContext, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R$string.fq_live_enter_source_search));
        }
    }

    public /* synthetic */ void a(RefreshLayout refreshLayout) {
        this.f3640b.finishRefresh();
    }
}
