package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.ui.fragment.SearchLiveFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLive;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.f1;
import e.t.a.h.f.g.x0;
import e.t.a.i.o;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchLiveFragment extends BaseFragment<f1> implements x0 {

    /* renamed from: b  reason: collision with root package name */
    public SmartRefreshLayout f3653b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f3654c;

    /* renamed from: d  reason: collision with root package name */
    public HomeLiveAdapter f3655d;

    /* renamed from: e  reason: collision with root package name */
    public String f3656e = "";

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            SearchLiveFragment.a(SearchLiveFragment.this);
            ((f1) SearchLiveFragment.this.mPresenter).a(SearchLiveFragment.this.mStateView, SearchLiveFragment.this.f3656e, SearchLiveFragment.this.pageNum, false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            SearchLiveFragment.this.pageNum = 1;
            ((f1) SearchLiveFragment.this.mPresenter).a(SearchLiveFragment.this.mStateView, SearchLiveFragment.this.f3656e, SearchLiveFragment.this.pageNum, false, true);
            refreshLayout.finishRefresh();
        }
    }

    public static /* synthetic */ int a(SearchLiveFragment searchLiveFragment) {
        int i2 = searchLiveFragment.pageNum;
        searchLiveFragment.pageNum = i2 + 1;
        return i2;
    }

    public static SearchLiveFragment newInstance() {
        Bundle bundle = new Bundle();
        SearchLiveFragment searchLiveFragment = new SearchLiveFragment();
        searchLiveFragment.setArguments(bundle);
        return searchLiveFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_sort;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.d1
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                SearchLiveFragment.this.r();
            }
        });
        this.f3653b.setOnRefreshLoadMoreListener(new a());
        this.f3655d.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.c1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                SearchLiveFragment.this.a(baseQuickAdapter, view2, i2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3653b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f3654c = (RecyclerView) view.findViewById(R$id.recycler_view);
        q();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof SearchEvent) {
            this.f3656e = ((SearchEvent) baseEvent).keyword;
            this.f3653b.resetNoMoreData();
            this.pageNum = 1;
            ((f1) this.mPresenter).a(this.mStateView, this.f3656e, this.pageNum, true, true);
        }
    }

    public final void q() {
        this.f3655d = new HomeLiveAdapter(this, R$layout.fq_item_list_live_view_new);
        this.f3654c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f3654c.setHasFixedSize(true);
        this.f3654c.addItemDecoration(new RVDividerLive(this.mContext, R$color.fq_colorWhite));
        this.f3654c.setAdapter(this.f3655d);
        this.f3655d.bindToRecyclerView(this.f3654c);
        this.f3655d.setEmptyView(new RecyclerEmptyView(this.mContext, 31));
    }

    public /* synthetic */ void r() {
        this.pageNum = 1;
        ((f1) this.mPresenter).a(this.mStateView, this.f3656e, this.pageNum, true, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public f1 createPresenter() {
        return new f1(this.mContext, this);
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2);
        if (liveEntity != null) {
            liveEntity.chargeType = "";
            o.a(liveEntity.openId, liveEntity.appId, liveEntity.nickname, this.f3656e);
            AppUtils.startSLLiveActivity(this.mContext, liveEntity, "2", getString(R$string.fq_live_enter_source_search));
        }
    }

    @Override // e.t.a.h.f.g.x0
    public void a(List<LiveEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f3655d.setNewData(list);
        } else {
            this.f3655d.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f3653b, z, z2);
    }

    @Override // e.t.a.h.f.g.x0
    public void a(boolean z) {
        if (!z) {
            this.f3653b.finishLoadMore();
        }
    }
}
