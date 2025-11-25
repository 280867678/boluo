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
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.ui.fragment.HomeSortFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLive;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.e.e0;
import e.t.a.h.f.g.x;
import e.t.a.i.k0.l;
import f.a.m;
import f.a.q;
import f.a.r;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeSortFragment extends BaseFragment<e0> implements x {

    /* renamed from: b  reason: collision with root package name */
    public SmartRefreshLayout f3568b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f3569c;

    /* renamed from: d  reason: collision with root package name */
    public HomeLiveAdapter f3570d;

    /* renamed from: e  reason: collision with root package name */
    public String f3571e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3572f = false;

    /* renamed from: g  reason: collision with root package name */
    public int f3573g;

    /* renamed from: h  reason: collision with root package name */
    public l f3574h;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HomeSortFragment.this.pageNum = 1;
            HomeSortFragment.this.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        public /* synthetic */ void a() {
            if (HomeSortFragment.this.f3574h != null) {
                HomeSortFragment.this.f3574h.j();
                HomeSortFragment.this.f3574h.i();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
            if (i2 == 0) {
                recyclerView.postDelayed(new Runnable() { // from class: e.t.a.h.c.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.a();
                    }
                }, 300L);
            }
            if (HomeSortFragment.this.isAutoPreLoadingMore(recyclerView)) {
                HomeSortFragment.this.isLoadingMore = true;
                HomeSortFragment.a(HomeSortFragment.this);
                HomeSortFragment.this.a(false, false);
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
            HomeSortFragment.this.f3570d.addData((Collection) list);
        }
    }

    public final void A() {
        l lVar;
        if (!this.f3572f && (lVar = this.f3574h) != null) {
            lVar.q();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f3571e = bundle.getString(ConstantUtils.TAB_TAG_ID);
        boolean z = true;
        this.f3573g = bundle.getInt(ConstantUtils.RESULT_FLAG, 1);
        if (this.f3573g != 2) {
            z = false;
        }
        this.f3572f = z;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_sort;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public String getPageStayTimerType() {
        return this.f3571e;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.y
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                HomeSortFragment.this.r();
            }
        });
        this.f3568b.setOnRefreshListener(new a());
        this.f3570d.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.x
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                HomeSortFragment.this.a(baseQuickAdapter, view2, i2);
            }
        });
        this.f3570d.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: e.t.a.h.c.z
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                return HomeSortFragment.this.b(baseQuickAdapter, view2, i2);
            }
        });
        this.f3569c.addOnScrollListener(new b());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3568b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f3569c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f3574h = new l(this.mContext);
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
        this.f3570d = new HomeLiveAdapter(this, R$layout.fq_item_list_live_view_new);
        this.f3569c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f3569c.setHasFixedSize(true);
        this.f3569c.addItemDecoration(new RVDividerLive(this.mContext, R$color.fq_colorWhite));
        this.f3569c.setAdapter(this.f3570d);
        this.f3570d.bindToRecyclerView(this.f3569c);
        this.f3570d.setEmptyView(new RecyclerEmptyView(this.mContext));
        this.f3574h.a(this.f3569c);
    }

    public /* synthetic */ void r() {
        this.pageNum = 1;
        a(true, true);
    }

    public final void v() {
        if (this.f3572f) {
        }
    }

    public final void w() {
        l lVar;
        if (!this.f3572f && (lVar = this.f3574h) != null) {
            lVar.f();
        }
    }

    /* renamed from: x */
    public final void t() {
        l lVar;
        if (!this.f3572f && (lVar = this.f3574h) != null) {
            lVar.g();
        }
    }

    public /* synthetic */ boolean b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        l lVar;
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2);
        if (!(liveEntity == null || !liveEntity.isCoverPreview() || (lVar = this.f3574h) == null)) {
            lVar.a(i2 + baseQuickAdapter.getHeaderLayoutCount());
        }
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public e0 createPresenter() {
        return new e0(this.mContext, this);
    }

    public static /* synthetic */ int a(HomeSortFragment homeSortFragment) {
        int i2 = homeSortFragment.pageNum;
        homeSortFragment.pageNum = i2 + 1;
        return i2;
    }

    public static HomeSortFragment a(String str) {
        Bundle bundle = new Bundle();
        HomeSortFragment homeSortFragment = new HomeSortFragment();
        bundle.putString(ConstantUtils.TAB_TAG_ID, str);
        bundle.putInt(ConstantUtils.RESULT_FLAG, 1);
        homeSortFragment.setArguments(bundle);
        return homeSortFragment;
    }

    public static HomeSortFragment a(int i2) {
        Bundle bundle = new Bundle();
        HomeSortFragment homeSortFragment = new HomeSortFragment();
        bundle.putInt(ConstantUtils.RESULT_FLAG, i2);
        homeSortFragment.setArguments(bundle);
        return homeSortFragment;
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i2);
        if (liveEntity != null) {
            AppUtils.startSLLiveActivity(this.mContext, liveEntity, "1", getString(R$string.fq_other_list));
        }
    }

    @Override // e.t.a.h.f.g.x
    public void a(List<LiveEntity> list, boolean z, boolean z2) {
        A();
        if (z2) {
            this.f3569c.postDelayed(new Runnable() { // from class: e.t.a.h.c.w
                @Override // java.lang.Runnable
                public final void run() {
                    HomeSortFragment.this.t();
                }
            }, 800L);
            this.f3570d.setNewData(list);
        } else {
            this.isLoadingMore = false;
            m.a(AppUtils.removeDuplicateList(this.f3570d.getData(), list)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new c(this.mContext, false));
        }
        this.isNoMoreData = z;
        AppUtils.updateRefreshLayoutFinishStatus(this.f3568b, z, z2);
    }

    @Override // e.t.a.h.f.g.x
    public void a(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
        }
    }

    public final void a(boolean z, boolean z2) {
        int i2 = this.f3573g;
        if (i2 == 1) {
            ((e0) this.mPresenter).a(this.mStateView, this.f3571e, this.pageNum, z, z2);
        } else if (i2 == 2) {
            ((e0) this.mPresenter).b(this.mStateView, this.pageNum, z, z2);
        } else if (i2 == 3) {
            ((e0) this.mPresenter).a(this.mStateView, this.pageNum, z, z2);
        }
    }
}
