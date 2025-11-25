package com.slzhibo.library.ui.activity.shelf;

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
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.adapter.HJProductBuyAdapter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.x;
import e.t.a.h.f.g.q;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class HJProductBuyActivity extends BaseActivity<x> implements q {
    public SmartRefreshLayout n;
    public RecyclerView o;
    public HJProductBuyAdapter p;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductBuyActivity hJProductBuyActivity = HJProductBuyActivity.this;
            hJProductBuyActivity.f3105h++;
            hJProductBuyActivity.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductBuyActivity.this.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements StateView.e {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            HJProductBuyActivity.this.a(true, true);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements BaseQuickAdapter.OnItemClickListener {
        public c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i2);
            if (hJProductEntity != null && !hJProductEntity.isForbiddenFlag()) {
                if (hJProductEntity.isUpdateFlag()) {
                    ((x) HJProductBuyActivity.this.f3101d).a(hJProductEntity, i2);
                }
                Intent intent = new Intent(HJProductBuyActivity.this.f3100c, HJProductBuyDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ID, hJProductEntity.productId);
                HJProductBuyActivity.this.startActivity(intent);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements BaseQuickAdapter.OnItemChildClickListener {
        public d() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i2);
            if (hJProductEntity != null) {
                if (hJProductEntity.isUpdateFlag()) {
                    ((x) HJProductBuyActivity.this.f3101d).a(hJProductEntity, i2);
                }
                LiveEntity liveEntity = new LiveEntity();
                liveEntity.liveId = hJProductEntity.shopLiveId;
                AppUtils.startSLLiveActivity(HJProductBuyActivity.this.f3100c, liveEntity, "2", HJProductBuyActivity.this.getString(R$string.fq_hot_list));
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_hj_product_buy;
    }

    @Override // e.t.a.h.f.g.q
    public void F() {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.n.setOnRefreshLoadMoreListener(new a());
        this.f3103f.setOnRetryClickListener(new b());
        this.p.setOnItemClickListener(new c());
        this.p.setOnItemChildClickListener(new d());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.q
    public void a(HJProductEntity hJProductEntity) {
    }

    @Override // e.t.a.h.f.g.q
    public void a(List<HJProductDetailEntity> list, boolean z, boolean z2, int i2) {
    }

    @Override // e.t.a.h.f.g.q
    public void e(boolean z) {
    }

    public final void h0() {
        this.o.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.p = new HJProductBuyAdapter(R$layout.fq_item_list_hj_product_buy);
        this.o.setAdapter(this.p);
        this.p.bindToRecyclerView(this.o);
        this.p.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, 66));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_hj_buy_product_title);
        this.o = (RecyclerView) findViewById(R$id.recycler_view);
        this.n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        h0();
        a(true, true);
    }

    @Override // e.t.a.e.b
    public void onResultError(int i2) {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public x z() {
        return new x(this.f3100c, this);
    }

    public final void a(boolean z, boolean z2) {
        if (z2) {
            this.f3105h = 1;
        }
        ((x) this.f3101d).a(this.f3103f, z, this.f3105h, z2);
    }

    @Override // e.t.a.h.f.g.q
    public void a(List<HJProductEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.p.setNewData(list);
        } else {
            this.p.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.n, z, z2);
    }

    @Override // e.t.a.h.f.g.q
    public void a(boolean z) {
        if (!z) {
            this.n.finishLoadMore();
        }
    }

    @Override // e.t.a.h.f.g.q
    public void a(HJProductEntity hJProductEntity, int i2) {
        hJProductEntity.setUpdateFlag(false);
        this.p.setData(i2, hJProductEntity);
    }
}
