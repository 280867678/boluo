package com.slzhibo.library.ui.fragment;

import android.content.Context;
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
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.ui.fragment.HomeAllFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLiveAll;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.e.a0;
import e.t.a.h.f.g.u;
import e.t.a.i.k0.l;
import f.a.m;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeAllFragment extends BaseFragment<a0> implements u {

    /* renamed from: b  reason: collision with root package name */
    public SmartRefreshLayout f3537b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f3538c;

    /* renamed from: d  reason: collision with root package name */
    public HomeLiveAllAdapter f3539d;

    /* renamed from: e  reason: collision with root package name */
    public List<LiveEntity> f3540e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public int f3541f = 6;

    /* renamed from: g  reason: collision with root package name */
    public RVDividerLiveAll f3542g;

    /* renamed from: h  reason: collision with root package name */
    public l f3543h;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HomeAllFragment.this.pageNum = 1;
            HomeAllFragment.this.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        public /* synthetic */ void a() {
            if (HomeAllFragment.this.f3543h != null) {
                HomeAllFragment.this.f3543h.j();
                HomeAllFragment.this.f3543h.i();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
            if (i2 == 0) {
                recyclerView.postDelayed(new Runnable() { // from class: e.t.a.h.c.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.a();
                    }
                }, 300L);
            }
            if (HomeAllFragment.this.isAutoPreLoadingMore(recyclerView)) {
                HomeAllFragment.this.isLoadingMore = true;
                HomeAllFragment.a(HomeAllFragment.this);
                ((a0) HomeAllFragment.this.mPresenter).a(HomeAllFragment.this.mStateView, HomeAllFragment.this.pageNum, false, false, HomeAllFragment.this.bindToLifecycle());
            }
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
            super.onScrolled(recyclerView, i2, i3);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<List<LiveEntity>> {
        public c(Context context, boolean z) {
            super(context, z);
        }

        public void accept(List<LiveEntity> list) {
            HomeAllFragment.this.f3539d.addData((Collection) list);
        }
    }

    public static HomeAllFragment newInstance() {
        Bundle bundle = new Bundle();
        HomeAllFragment homeAllFragment = new HomeAllFragment();
        homeAllFragment.setArguments(bundle);
        return homeAllFragment;
    }

    public final void A() {
        l lVar = this.f3543h;
        if (lVar != null) {
            lVar.q();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_sort;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public String getPageStayTimerType() {
        return getString(R$string.fq_all_list);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.g
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                HomeAllFragment.this.r();
            }
        });
        this.f3537b.setOnRefreshListener(new a());
        this.f3539d.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.i
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                HomeAllFragment.this.a(baseQuickAdapter, view2, i2);
            }
        });
        this.f3539d.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: e.t.a.h.c.h
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                return HomeAllFragment.this.b(baseQuickAdapter, view2, i2);
            }
        });
        this.f3538c.addOnScrollListener(new b());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3537b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f3538c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f3543h = new l(this.mContext);
        q();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isEnablePageStayReport() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isLazyLoad() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        this.pageNum = 1;
        a(false, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        v();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof ListDataUpdateEvent) && ((ListDataUpdateEvent) baseEvent).isAutoRefresh && getUserVisibleHint()) {
            onAutoRefreshData();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onFragmentVisible(boolean z) {
        super.onFragmentVisible(z);
        if (z) {
            t();
        } else {
            w();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        w();
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            t();
        }
    }

    public final void q() {
        this.f3539d = new HomeLiveAllAdapter(this.f3540e);
        this.f3538c.setHasFixedSize(true);
        this.f3538c.setAdapter(this.f3539d);
        this.f3538c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f3539d.bindToRecyclerView(this.f3538c);
        this.f3539d.setEmptyView(new RecyclerEmptyView(this.mContext));
        this.f3543h.a(this.f3538c);
    }

    public /* synthetic */ void r() {
        this.pageNum = 1;
        a(true, true);
    }

    public final void v() {
    }

    public final void w() {
        l lVar = this.f3543h;
        if (lVar != null) {
            lVar.f();
        }
    }

    /* renamed from: x */
    public final void t() {
        l lVar = this.f3543h;
        if (lVar != null) {
            lVar.g();
        }
    }

    public /* synthetic */ boolean b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        l lVar;
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2);
        if (!(liveEntity == null || !liveEntity.isCoverPreview() || (lVar = this.f3543h) == null)) {
            lVar.a(i2 + baseQuickAdapter.getHeaderLayoutCount());
        }
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public a0 createPresenter() {
        return new a0(this.mContext, this);
    }

    public static /* synthetic */ int a(HomeAllFragment homeAllFragment) {
        int i2 = homeAllFragment.pageNum;
        homeAllFragment.pageNum = i2 + 1;
        return i2;
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2);
        if (liveEntity != null) {
            if (liveEntity.isAd) {
                AppUtils.onLiveListClickAdEvent(this.mContext, liveEntity);
            } else if (liveEntity.isToLiveRoomByItemType()) {
                AppUtils.startSLLiveActivity(this.mContext, liveEntity, "1", getString(R$string.fq_all_list));
            }
        }
    }

    @Override // e.t.a.h.f.g.u
    public void a(List<LiveEntity> list, final boolean z, boolean z2, boolean z3) {
        A();
        if (z3) {
            this.f3538c.postDelayed(new Runnable() { // from class: e.t.a.h.c.f
                @Override // java.lang.Runnable
                public final void run() {
                    HomeAllFragment.this.t();
                }
            }, 800L);
            if (this.f3542g == null) {
                this.f3542g = new RVDividerLiveAll(this.mContext, R$color.fq_colorWhite);
            }
            this.f3542g.a(z);
            this.f3542g.a(this.f3541f);
            if (this.f3538c.getItemDecorationCount() > 0) {
                this.f3538c.removeItemDecoration(this.f3542g);
            }
            this.f3538c.addItemDecoration(this.f3542g);
            this.f3539d.setSpanSizeLookup(new BaseQuickAdapter.SpanSizeLookup() { // from class: e.t.a.h.c.j
                @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.SpanSizeLookup
                public final int getSpanSize(GridLayoutManager gridLayoutManager, int i2) {
                    return HomeAllFragment.this.a(z, gridLayoutManager, i2);
                }
            });
            this.f3539d.setNewData(list);
        } else {
            this.isLoadingMore = false;
            m.a(AppUtils.removeDuplicateList(this.f3539d.getData(), list)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new c(this.mContext, false));
        }
        this.isNoMoreData = z2;
        AppUtils.updateRefreshLayoutFinishStatus(this.f3537b, z2, z3);
    }

    public /* synthetic */ int a(boolean z, GridLayoutManager gridLayoutManager, int i2) {
        return (!z || i2 != this.f3541f) ? 1 : 2;
    }

    @Override // e.t.a.h.f.g.u
    public void a(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
            this.f3537b.finishLoadMore();
        }
    }

    public final void a(boolean z, boolean z2) {
        if (z2) {
            SLLiveSDK.getSingleton().onAllLiveListUpdate(bindToLifecycle());
            ((a0) this.mPresenter).b(this.mStateView, this.pageNum, z, true, bindToLifecycle());
            return;
        }
        ((a0) this.mPresenter).a(this.mStateView, this.pageNum, z, false, bindToLifecycle());
    }
}
