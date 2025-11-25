package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.ui.activity.mylive.AppealHistoryActivity;
import com.slzhibo.library.ui.adapter.AppealHistoryAdapter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.m;
import e.t.a.h.f.g.f;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class AppealHistoryActivity extends BaseActivity<m> implements f {
    public SmartRefreshLayout n;
    public RecyclerView o;
    public AppealHistoryAdapter p;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            AppealHistoryActivity appealHistoryActivity = AppealHistoryActivity.this;
            appealHistoryActivity.f3105h++;
            appealHistoryActivity.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            AppealHistoryActivity appealHistoryActivity = AppealHistoryActivity.this;
            appealHistoryActivity.f3105h = 1;
            appealHistoryActivity.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_awards_history;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.e
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                AppealHistoryActivity.this.i0();
            }
        });
        this.n.setOnRefreshLoadMoreListener(new a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public final void h0() {
        this.o.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.p = new AppealHistoryAdapter(R$layout.fq_item_list_awards_history);
        this.o.setAdapter(this.p);
        this.p.bindToRecyclerView(this.o);
        this.p.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, 55));
        this.p.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.c.d
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                AppealHistoryActivity.this.a(baseQuickAdapter, view, i2);
            }
        });
    }

    public /* synthetic */ void i0() {
        a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_hd_appeal_history);
        this.o = (RecyclerView) findViewById(R$id.recycler_view);
        this.n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        h0();
        a(true, true);
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AppealHistoryEntity appealHistoryEntity = (AppealHistoryEntity) baseQuickAdapter.getItem(i2);
        if (appealHistoryEntity != null) {
            Intent intent = new Intent(this.f3100c, AppealDetailActivity.class);
            intent.putExtra(ConstantUtils.RESULT_ID, appealHistoryEntity.getId());
            intent.putExtra(ConstantUtils.RESULT_FLAG, appealHistoryEntity.getAppealStatus());
            startActivity(intent);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public m z() {
        return new m(this.f3100c, this);
    }

    public final void a(boolean z, boolean z2) {
        ((m) this.f3101d).a(this.f3103f, this.f3105h, z, z2);
    }

    @Override // e.t.a.h.f.g.f
    public void a(List<AppealHistoryEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.p.setNewData(list);
        } else {
            this.p.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.n, z, z2);
    }

    @Override // e.t.a.h.f.g.f
    public void a(boolean z) {
        if (!z) {
            this.n.finishLoadMore();
        }
    }
}
