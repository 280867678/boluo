package com.slzhibo.library.ui.activity.noble;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import com.slzhibo.library.ui.activity.noble.NobilityOpenRecordActivity;
import com.slzhibo.library.ui.adapter.NobilityOpenRecordAdapter;
import com.slzhibo.library.ui.view.divider.RVDividerNobilityOpenRecord;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.NobilityPrivilegeFooterView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.h.e.r0;
import e.t.a.h.f.g.k0;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class NobilityOpenRecordActivity extends BaseActivity<r0> implements k0 {
    public RecyclerView n;
    public SmartRefreshLayout o;
    public NobilityOpenRecordAdapter p;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            NobilityOpenRecordActivity nobilityOpenRecordActivity = NobilityOpenRecordActivity.this;
            nobilityOpenRecordActivity.f3105h++;
            ((r0) nobilityOpenRecordActivity.f3101d).a(NobilityOpenRecordActivity.this.f3103f, NobilityOpenRecordActivity.this.f3105h, false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            NobilityOpenRecordActivity nobilityOpenRecordActivity = NobilityOpenRecordActivity.this;
            nobilityOpenRecordActivity.f3105h = 1;
            ((r0) nobilityOpenRecordActivity.f3101d).a(NobilityOpenRecordActivity.this.f3103f, NobilityOpenRecordActivity.this.f3105h, false, true);
            refreshLayout.finishRefresh();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_nobility_open_record;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.d.f
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                NobilityOpenRecordActivity.this.i0();
            }
        });
        this.o.setOnRefreshLoadMoreListener(new a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public boolean R() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void U() {
        super.U();
        this.f3105h = 1;
        ((r0) this.f3101d).a(this.f3103f, this.f3105h, false, true);
    }

    public final void h0() {
        ((DefaultItemAnimator) this.n.getItemAnimator()).setSupportsChangeAnimations(false);
        this.n.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.n.addItemDecoration(new RVDividerNobilityOpenRecord(this.f3100c, 17170445));
        this.p = new NobilityOpenRecordAdapter(R$layout.fq_item_list_nobility_open_record);
        this.n.setAdapter(this.p);
        this.p.bindToRecyclerView(this.n);
        this.p.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c));
        this.p.addFooterView(new NobilityPrivilegeFooterView(this.f3100c));
    }

    public /* synthetic */ void i0() {
        this.f3105h = 1;
        ((r0) this.f3101d).a(this.f3103f, this.f3105h, true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_nobility_open_record);
        this.n = (RecyclerView) findViewById(R$id.recycler_view);
        this.o = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        h0();
        ((r0) this.f3101d).a(this.f3103f, this.f3105h, true, true);
    }

    @Override // e.t.a.h.f.g.k0
    public void a(List<NobilityOpenRecordEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.p.setNewData(list);
        } else {
            this.p.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.o, z, z2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public r0 z() {
        return new r0(this.f3100c, this);
    }

    @Override // e.t.a.h.f.g.k0
    public void a(boolean z) {
        if (!z) {
            this.o.finishLoadMore();
        }
    }
}
