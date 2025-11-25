package com.slzhibo.library.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LabelMenuEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity;
import com.slzhibo.library.ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.ui.fragment.HomeHotFragment;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.confirm.AnchorAuthDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLive;
import com.slzhibo.library.ui.view.headview.HomeHotHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.b.a.b.m;
import e.t.a.h.e.c0;
import e.t.a.h.f.g.w;
import e.t.a.i.f;
import e.t.a.i.k0.l;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class HomeHotFragment extends BaseFragment<c0> implements w {

    /* renamed from: b  reason: collision with root package name */
    public SmartRefreshLayout f3557b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f3558c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f3559d;

    /* renamed from: e  reason: collision with root package name */
    public HomeHotHeadView f3560e;

    /* renamed from: f  reason: collision with root package name */
    public HomeLiveAllAdapter f3561f;

    /* renamed from: h  reason: collision with root package name */
    public l f3563h;

    /* renamed from: i  reason: collision with root package name */
    public int f3564i;

    /* renamed from: g  reason: collision with root package name */
    public List<LiveEntity> f3562g = new ArrayList();
    public boolean j = false;

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<Object> {
        public a() {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (AppUtils.isLogin(HomeHotFragment.this.mContext)) {
                ((c0) HomeHotFragment.this.mPresenter).k();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        public /* synthetic */ void a() {
            if (HomeHotFragment.this.f3563h != null) {
                HomeHotFragment.this.f3563h.j();
                HomeHotFragment.this.f3563h.i();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
            if (i2 == 0) {
                recyclerView.postDelayed(new Runnable() { // from class: e.t.a.h.c.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.a();
                    }
                }, 500L);
            }
            if (HomeHotFragment.this.isAutoPreLoadingMore(recyclerView)) {
                HomeHotFragment.this.isLoadingMore = true;
                HomeHotFragment.h(HomeHotFragment.this);
                ((c0) HomeHotFragment.this.mPresenter).a(HomeHotFragment.this.mStateView, HomeHotFragment.this.pageNum, false, false, HomeHotFragment.this.bindToLifecycle());
            }
            super.onScrollStateChanged(recyclerView, i2);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
            if (!HomeHotFragment.this.j) {
                if (Math.abs(i3) > HomeHotFragment.this.f3564i) {
                    if (i3 > 0) {
                        HomeHotFragment.this.f3559d.setVisibility(4);
                    } else {
                        HomeHotFragment.this.f3559d.setVisibility(0);
                    }
                }
            }
            super.onScrolled(recyclerView, i2, i3);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<List<LiveEntity>> {
        public c(Context context, boolean z) {
            super(context, z);
        }

        public void accept(List<LiveEntity> list) {
            HomeHotFragment.this.f3561f.addData((Collection) list);
        }
    }

    public static /* synthetic */ int h(HomeHotFragment homeHotFragment) {
        int i2 = homeHotFragment.pageNum;
        homeHotFragment.pageNum = i2 + 1;
        return i2;
    }

    public static HomeHotFragment newInstance(boolean z) {
        Bundle bundle = new Bundle();
        HomeHotFragment homeHotFragment = new HomeHotFragment();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        homeHotFragment.setArguments(bundle);
        return homeHotFragment;
    }

    public final void A() {
        l lVar = this.f3563h;
        if (lVar != null) {
            lVar.q();
        }
    }

    @Override // e.t.a.h.f.g.w
    public void e() {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.j = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_hot;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public String getPageStayTimerType() {
        return getString(R$string.fq_hot_list);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.s
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                HomeHotFragment.this.r();
            }
        });
        this.f3557b.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.c.r
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                HomeHotFragment.this.a(refreshLayout);
            }
        });
        e.t.a.h.f.k.a0.c.a.a(this.f3559d).c(2L, TimeUnit.SECONDS).a((r<? super Object>) new a());
        this.f3561f.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.q
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                HomeHotFragment.this.a(baseQuickAdapter, view2, i2);
            }
        });
        this.f3561f.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: e.t.a.h.c.t
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                return HomeHotFragment.this.b(baseQuickAdapter, view2, i2);
            }
        });
        this.f3558c.addOnScrollListener(new b());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3557b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f3558c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f3559d = (ImageView) view.findViewById(R$id.fab);
        this.f3563h = new l(this.mContext);
        ((c0) this.mPresenter).a(bindToLifecycle());
        this.f3564i = getResources().getDimensionPixelOffset(R$dimen.fq_fab_scroll_threshold);
        q();
        if (this.j) {
            c(true);
            this.f3559d.setVisibility(4);
        }
        this.f3559d.setImageResource(R$drawable.fq_ic_add_live_new);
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

    @Override // e.t.a.h.f.g.w
    public void o(List<BannerEntity> list) {
        HomeHotHeadView homeHotHeadView = this.f3560e;
        if (homeHotHeadView != null) {
            homeHotHeadView.b(list);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        this.pageNum = 1;
        ((c0) this.mPresenter).a(this.mStateView, this.pageNum, false, true, bindToLifecycle());
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        v();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (!(baseEvent instanceof ListDataUpdateEvent)) {
            return;
        }
        if (!((ListDataUpdateEvent) baseEvent).isAutoRefresh) {
            c(true);
        } else if (getUserVisibleHint()) {
            onAutoRefreshData();
        }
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

    @Override // e.t.a.h.f.g.w
    public void p(List<IndexRankEntity> list) {
        HomeHotHeadView homeHotHeadView = this.f3560e;
        if (homeHotHeadView != null) {
            homeHotHeadView.c(list);
        }
    }

    public final void q() {
        ((DefaultItemAnimator) this.f3558c.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f3560e = new HomeHotHeadView(this.mContext);
        this.f3561f = new HomeLiveAllAdapter(this.f3562g);
        this.f3558c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f3558c.setHasFixedSize(true);
        this.f3558c.addItemDecoration(new RVDividerLive(this.mContext, R$color.fq_colorWhite, true, true));
        this.f3558c.setAdapter(this.f3561f);
        this.f3561f.bindToRecyclerView(this.f3558c);
        this.f3561f.addHeaderView(this.f3560e);
        this.f3561f.setEmptyView(R$layout.fq_layout_empty_view_warp, this.f3558c);
        this.f3561f.setHeaderAndEmpty(true);
        f.b(this.f3559d);
        this.f3563h.a(this.f3558c);
    }

    public /* synthetic */ void r() {
        if (!m.a().a(ConstantUtils.LIVE_LABEL_MENU, true)) {
            h.a.a.c.d().a(new LabelMenuEvent());
        } else {
            c(true);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            t();
        } else {
            w();
        }
    }

    public final void v() {
    }

    public final void w() {
        l lVar = this.f3563h;
        if (lVar != null) {
            lVar.f();
        }
    }

    /* renamed from: x */
    public final void t() {
        l lVar = this.f3563h;
        if (lVar != null) {
            lVar.g();
        }
    }

    public /* synthetic */ boolean b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        l lVar;
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2);
        if (!(liveEntity == null || !liveEntity.isCoverPreview() || (lVar = this.f3563h) == null)) {
            lVar.a(i2 + baseQuickAdapter.getHeaderLayoutCount());
        }
        return true;
    }

    public final void c(boolean z) {
        this.pageNum = 1;
        ((c0) this.mPresenter).a(this.mStateView, this.pageNum, z, true, bindToLifecycle());
        ((c0) this.mPresenter).a("1");
        ((c0) this.mPresenter).j();
        CacheUtils.updateCacheVersion();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public c0 createPresenter() {
        return new c0(this.mContext, this);
    }

    public /* synthetic */ void a(RefreshLayout refreshLayout) {
        if (!this.j) {
            this.f3559d.setVisibility(0);
        }
        if (!m.a().a(ConstantUtils.LIVE_LABEL_MENU, true)) {
            h.a.a.c.d().a(new LabelMenuEvent());
            refreshLayout.finishRefresh();
            return;
        }
        refreshLayout.resetNoMoreData();
        ((c0) this.mPresenter).a(bindToLifecycle());
        c(false);
        refreshLayout.finishRefresh();
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2);
        if (liveEntity != null) {
            if (liveEntity.isAd) {
                AppUtils.onLiveListClickAdEvent(this.mContext, liveEntity);
            } else if (liveEntity.isToLiveRoomByItemType()) {
                AppUtils.startSLLiveActivity(this.mContext, liveEntity, "1", getString(R$string.fq_hot_list));
            }
        }
    }

    @Override // e.t.a.h.f.g.w
    public void a(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            int i2 = anchorEntity.isChecked;
            if (i2 == -2) {
                AnchorAuthDialog.newInstance().show(getChildFragmentManager());
            } else if (i2 == -1 || i2 == 0) {
                Intent intent = new Intent(this.mContext, AnchorAuthResultActivity.class);
                intent.putExtra(ConstantUtils.AUTH_TYPE, anchorEntity.isChecked);
                startActivity(intent);
            } else if (i2 == 1) {
                if (anchorEntity.isFrozenFlag()) {
                    WarnDialog.a("FROZEN_TIP").show(getChildFragmentManager());
                } else {
                    ((c0) this.mPresenter).i();
                }
            }
        }
    }

    @Override // e.t.a.h.f.g.w
    public void a(List<LiveEntity> list, boolean z, boolean z2) {
        A();
        if (z2) {
            this.f3558c.postDelayed(new Runnable() { // from class: e.t.a.h.c.u
                @Override // java.lang.Runnable
                public final void run() {
                    HomeHotFragment.this.t();
                }
            }, 800L);
            this.f3561f.setNewData(list);
        } else {
            this.isLoadingMore = false;
            f.a.m.a(AppUtils.removeDuplicateList(this.f3561f.getData(), list)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new c(this.mContext, false));
        }
        this.isNoMoreData = z;
        AppUtils.updateRefreshLayoutFinishStatus(this.f3557b, z, z2);
    }

    @Override // e.t.a.h.f.g.w
    public void a(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
            this.f3557b.finishLoadMore();
        }
    }

    @Override // e.t.a.h.f.g.w
    public void a(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
        if (liveHelperAppConfigEntity == null) {
            showToast(R$string.fq_start_live_helper_error_tips);
        } else if (TextUtils.isEmpty(liveHelperAppConfigEntity.androidPackageName)) {
            showToast(R$string.fq_start_live_helper_error_tips);
        } else {
            AppUtils.toLiveHelperApp(this.mContext, liveHelperAppConfigEntity.androidPackageName, liveHelperAppConfigEntity.startLiveAppDownloadUrl, getChildFragmentManager());
        }
    }
}
