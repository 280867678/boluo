package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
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
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.ui.adapter.SearchAnchorAdapter;
import com.slzhibo.library.ui.fragment.SearchAnchorFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.e1;
import e.t.a.h.f.g.w0;
import e.t.a.i.h;
import e.t.a.i.o;
import h.a.a.c;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchAnchorFragment extends BaseFragment<e1> implements w0 {

    /* renamed from: b  reason: collision with root package name */
    public SmartRefreshLayout f3648b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f3649c;

    /* renamed from: d  reason: collision with root package name */
    public SearchAnchorAdapter f3650d;

    /* renamed from: e  reason: collision with root package name */
    public String f3651e = "";

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            SearchAnchorFragment.a(SearchAnchorFragment.this);
            ((e1) SearchAnchorFragment.this.mPresenter).a(SearchAnchorFragment.this.mStateView, SearchAnchorFragment.this.f3651e, SearchAnchorFragment.this.pageNum, false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            SearchAnchorFragment.this.pageNum = 1;
            ((e1) SearchAnchorFragment.this.mPresenter).a(SearchAnchorFragment.this.mStateView, SearchAnchorFragment.this.f3651e, SearchAnchorFragment.this.pageNum, false, true);
            refreshLayout.finishRefresh();
        }
    }

    public static /* synthetic */ int a(SearchAnchorFragment searchAnchorFragment) {
        int i2 = searchAnchorFragment.pageNum;
        searchAnchorFragment.pageNum = i2 + 1;
        return i2;
    }

    public static SearchAnchorFragment newInstance() {
        Bundle bundle = new Bundle();
        SearchAnchorFragment searchAnchorFragment = new SearchAnchorFragment();
        searchAnchorFragment.setArguments(bundle);
        return searchAnchorFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_sort;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.a1
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                SearchAnchorFragment.this.r();
            }
        });
        this.f3648b.setOnRefreshLoadMoreListener(new a());
        this.f3650d.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.z0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                SearchAnchorFragment.this.a(baseQuickAdapter, view2, i2);
            }
        });
        this.f3650d.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.c.b1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                SearchAnchorFragment.this.b(baseQuickAdapter, view2, i2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3648b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f3649c = (RecyclerView) view.findViewById(R$id.recycler_view);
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
            this.f3651e = ((SearchEvent) baseEvent).keyword;
            if (!TextUtils.isEmpty(this.f3651e)) {
                this.f3650d.a(this.f3651e);
                this.f3648b.resetNoMoreData();
                this.pageNum = 1;
                ((e1) this.mPresenter).a(this.mStateView, this.f3651e, this.pageNum, true, true);
            }
        }
    }

    @Override // e.t.a.e.b
    public void onResultError(int i2) {
    }

    public final void q() {
        ((DefaultItemAnimator) this.f3649c.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f3649c.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f3649c.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        this.f3650d = new SearchAnchorAdapter(this, R$layout.fq_item_list_search_attention);
        this.f3649c.setAdapter(this.f3650d);
        this.f3650d.bindToRecyclerView(this.f3649c);
        this.f3650d.setEmptyView(new RecyclerEmptyView(this.mContext, 30));
    }

    public /* synthetic */ void r() {
        this.pageNum = 1;
        ((e1) this.mPresenter).a(this.mStateView, this.f3651e, this.pageNum, true, true);
    }

    public /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity;
        if (view.getId() == R$id.tv_attention && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2)) != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.userId)) {
            a(anchorEntity, view);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public e1 createPresenter() {
        return new e1(this.mContext, this);
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2);
        LiveEntity formatLiveEntity = AppUtils.formatLiveEntity(anchorEntity);
        if (anchorEntity != null) {
            o.a(anchorEntity.openId, anchorEntity.appId, anchorEntity.nickname, this.f3651e);
            AppUtils.startSLLiveActivity(this.mContext, formatLiveEntity, "2", getString(R$string.fq_live_enter_source_search));
        }
    }

    @Override // e.t.a.h.f.g.w0
    public void a(List<AnchorEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f3650d.setNewData(list);
        } else {
            this.f3650d.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f3648b, z, z2);
    }

    @Override // e.t.a.h.f.g.w0
    public void a() {
        c.d().b(new AttentionEvent());
    }

    public final void a(AnchorEntity anchorEntity, View view) {
        boolean z = !AppUtils.isAttentionAnchor(anchorEntity.userId) ? 1 : 0;
        showToast(z ? R$string.fq_text_attention_success : R$string.fq_text_attention_cancel_success);
        view.setSelected(z);
        h.a(anchorEntity.userId, z);
        ((e1) this.mPresenter).a(anchorEntity.userId, z ? 1 : 0);
        o.a(anchorEntity.openId, anchorEntity.appId, getString(R$string.fq_home_hot), anchorEntity.expGrade, anchorEntity.nickname, getString(R$string.fq_live_enter_source_search), z, anchorEntity.liveId);
    }
}
