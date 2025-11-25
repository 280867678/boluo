package com.slzhibo.library.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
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
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.LogoutEvent;
import com.slzhibo.library.ui.activity.shelf.HJProductBuyDetailActivity;
import com.slzhibo.library.ui.activity.shelf.HJProductDynamicActivity;
import com.slzhibo.library.ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.ui.adapter.RecommendAdapter;
import com.slzhibo.library.ui.fragment.HomeAttentionFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLiveAll;
import com.slzhibo.library.ui.view.divider.RVDividerRecommendGrid;
import com.slzhibo.library.ui.view.emptyview.AttentionEmptyView;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.headview.RecommendHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.b0;
import e.t.a.h.f.g.v;
import e.t.a.i.h;
import e.t.a.i.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeAttentionFragment extends BaseFragment<b0> implements v {

    /* renamed from: b  reason: collision with root package name */
    public SmartRefreshLayout f3547b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f3548c;

    /* renamed from: d  reason: collision with root package name */
    public RecyclerView f3549d;

    /* renamed from: e  reason: collision with root package name */
    public HomeLiveAllAdapter f3550e;

    /* renamed from: g  reason: collision with root package name */
    public RecommendAdapter f3552g;

    /* renamed from: h  reason: collision with root package name */
    public AttentionEmptyView f3553h;
    public RVDividerLiveAll j;

    /* renamed from: f  reason: collision with root package name */
    public List<LiveEntity> f3551f = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public boolean f3554i = false;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HomeAttentionFragment.a(HomeAttentionFragment.this);
            HomeAttentionFragment.this.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HomeAttentionFragment.this.pageNum = 1;
            HomeAttentionFragment.this.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements BaseQuickAdapter.OnItemChildClickListener {
        public b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2);
            if (liveEntity != null) {
                List<BannerEntity> list = liveEntity.bannerList;
                int id = view.getId();
                if (id == R$id.tv_dynamic_more) {
                    HomeAttentionFragment.this.startActivity(HJProductDynamicActivity.class);
                } else if (id == R$id.tv_dynamic_content) {
                    HomeAttentionFragment.this.a(list, 0);
                } else if (id == R$id.tv_dynamic_content_2) {
                    HomeAttentionFragment.this.a(list, 1);
                }
            }
        }
    }

    public static /* synthetic */ int a(HomeAttentionFragment homeAttentionFragment) {
        int i2 = homeAttentionFragment.pageNum;
        homeAttentionFragment.pageNum = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int a(boolean z, int i2, GridLayoutManager gridLayoutManager, int i3) {
        return (!z || i3 != i2) ? 1 : 2;
    }

    public static HomeAttentionFragment newInstance() {
        Bundle bundle = new Bundle();
        HomeAttentionFragment homeAttentionFragment = new HomeAttentionFragment();
        homeAttentionFragment.setArguments(bundle);
        return homeAttentionFragment;
    }

    @Override // e.t.a.h.f.g.v
    public void C() {
        this.f3548c.setVisibility(4);
        this.f3549d.setVisibility(0);
    }

    @Override // e.t.a.h.f.g.v
    public void a() {
    }

    public /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity;
        if (view.getId() == R$id.tv_attention && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2)) != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.anchor_id)) {
            boolean z = !view.isSelected() ? 1 : 0;
            view.setSelected(z);
            showToast(z ? R$string.fq_text_attention_success : R$string.fq_text_attention_cancel_success);
            ((b0) this.mPresenter).a(anchorEntity.anchor_id, z ? 1 : 0);
            o.a(anchorEntity.openId, anchorEntity.appId, getString(R$string.fq_home_attention), anchorEntity.expGrade, anchorEntity.nickname, getString(R$string.fq_attention_list), z, anchorEntity.liveId);
            h.a(anchorEntity.anchor_id, z);
        }
    }

    public /* synthetic */ void c(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2);
        if (anchorEntity != null) {
            AppUtils.startSLLiveActivity(this.mContext, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R$string.fq_live_enter_source_attention_hot));
        }
    }

    @Override // e.t.a.h.f.g.v
    public void f(boolean z) {
        if (!z) {
            this.f3547b.finishLoadMore();
        }
        ((b0) this.mPresenter).a(this.mStateView, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f3554i = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_attention;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public String getPageStayTimerType() {
        return getString(R$string.fq_attention_list);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.n
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                HomeAttentionFragment.this.t();
            }
        });
        this.f3547b.setOnRefreshLoadMoreListener(new a());
        this.f3550e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.k
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                HomeAttentionFragment.this.a(baseQuickAdapter, view2, i2);
            }
        });
        this.f3550e.setOnItemChildClickListener(new b());
        this.f3552g.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.c.o
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                HomeAttentionFragment.this.b(baseQuickAdapter, view2, i2);
            }
        });
        this.f3552g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.m
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                HomeAttentionFragment.this.c(baseQuickAdapter, view2, i2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3547b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f3548c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f3549d = (RecyclerView) view.findViewById(R$id.recycler_view_recommend);
        q();
        r();
        if (this.f3554i) {
            a(true, true);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isEnablePageStayReport() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThread(BaseEvent baseEvent) {
        if (baseEvent instanceof ListDataUpdateEvent) {
            if (!((ListDataUpdateEvent) baseEvent).isAutoRefresh) {
                a(true, true);
            } else if (getUserVisibleHint()) {
                a(true, true);
            }
        } else if (baseEvent instanceof AttentionEvent) {
            this.pageNum = 1;
            ((b0) this.mPresenter).a(this.mStateView, this.pageNum, true, true, bindToLifecycle());
        } else if (baseEvent instanceof LoginEvent) {
            this.pageNum = 1;
            ((b0) this.mPresenter).a(this.mStateView, this.pageNum, true, true, bindToLifecycle());
        } else if (baseEvent instanceof LogoutEvent) {
            this.f3548c.setVisibility(4);
            this.f3549d.setVisibility(0);
            this.f3547b.setEnableLoadMore(false);
            this.pageNum = 1;
            ((b0) this.mPresenter).a(this.mStateView, true);
        }
    }

    public final void q() {
        this.f3550e = new HomeLiveAllAdapter(this.f3551f);
        this.f3548c.setHasFixedSize(true);
        this.f3548c.setAdapter(this.f3550e);
        this.f3548c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f3550e.bindToRecyclerView(this.f3548c);
        this.f3550e.setEmptyView(new RecyclerEmptyView(this.mContext));
    }

    public final void r() {
        this.f3553h = new AttentionEmptyView(this.mContext);
        this.f3549d.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.f3549d.addItemDecoration(new RVDividerRecommendGrid(this.mContext, R$color.fq_colorWhite));
        this.f3552g = new RecommendAdapter(R$layout.fq_item_list_recommend);
        this.f3549d.setAdapter(this.f3552g);
        this.f3552g.bindToRecyclerView(this.f3549d);
        this.f3552g.setEmptyView(this.f3553h);
        this.f3552g.addHeaderView(new RecommendHeadView(this.mContext));
    }

    public /* synthetic */ void t() {
        this.pageNum = 1;
        a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public b0 createPresenter() {
        return new b0(this.mContext, this);
    }

    @Override // e.t.a.h.f.g.v
    public void c(List<AnchorEntity> list) {
        this.f3548c.setVisibility(4);
        boolean z = false;
        this.f3549d.setVisibility(0);
        this.f3547b.setEnableLoadMore(false);
        if (list != null) {
            if (list.size() > 0) {
                z = true;
            }
            this.f3553h.a(!z);
            this.f3552g.setNewData(list);
        }
    }

    public static HomeAttentionFragment newInstance(boolean z) {
        Bundle bundle = new Bundle();
        HomeAttentionFragment homeAttentionFragment = new HomeAttentionFragment();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        homeAttentionFragment.setArguments(bundle);
        return homeAttentionFragment;
    }

    public final void a(boolean z, boolean z2) {
        if (AppUtils.isConsumptionPermissionUser()) {
            ((b0) this.mPresenter).a(this.mStateView, this.pageNum, z, z2, bindToLifecycle());
        } else {
            ((b0) this.mPresenter).a(this.mStateView, z);
        }
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2);
        if (liveEntity != null && liveEntity.isToLiveRoomByItemType()) {
            AppUtils.startSLLiveActivity(this.mContext, liveEntity, "2", getString(R$string.fq_attention_list));
        }
    }

    @Override // e.t.a.h.f.g.v
    public void a(List<LiveEntity> list, final boolean z, boolean z2, boolean z3, final int i2) {
        if (list == null || list.size() == 0) {
            this.f3548c.setVisibility(4);
            this.f3549d.setVisibility(0);
            ((b0) this.mPresenter).a(this.mStateView, false);
            return;
        }
        this.f3548c.setVisibility(0);
        this.f3549d.setVisibility(4);
        this.f3547b.setEnableLoadMore(true);
        if (z3) {
            if (this.j == null) {
                this.j = new RVDividerLiveAll(this.mContext, R$color.fq_colorWhite);
            }
            this.j.a(z);
            this.j.a(i2);
            if (this.f3548c.getItemDecorationCount() > 0) {
                this.f3548c.removeItemDecoration(this.j);
            }
            this.f3548c.addItemDecoration(this.j);
            this.f3550e.setSpanSizeLookup(new BaseQuickAdapter.SpanSizeLookup() { // from class: e.t.a.h.c.l
                @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.SpanSizeLookup
                public final int getSpanSize(GridLayoutManager gridLayoutManager, int i3) {
                    return HomeAttentionFragment.a(z, i2, gridLayoutManager, i3);
                }
            });
            this.f3550e.setNewData(list);
        } else {
            this.f3550e.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f3547b, z2, z3);
    }

    public final void a(List<BannerEntity> list, int i2) {
        String str;
        if (list != null && !list.isEmpty()) {
            if (i2 == 0) {
                str = list.get(0).id;
            } else {
                str = (i2 != 1 || list.size() < 2) ? "" : list.get(1).id;
            }
            if (!TextUtils.isEmpty(str)) {
                Intent intent = new Intent(this.mContext, HJProductBuyDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ID, str);
                startActivity(intent);
            }
        }
    }
}
