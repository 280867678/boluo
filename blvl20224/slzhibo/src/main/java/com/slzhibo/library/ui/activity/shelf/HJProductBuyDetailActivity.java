package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.ui.activity.home.VodPlayerActivity;
import com.slzhibo.library.ui.adapter.HJProductDetailAdapter;
import com.slzhibo.library.ui.view.dialog.HJProductBuyDialog;
import com.slzhibo.library.ui.view.divider.RVDividerProductDetail;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.HJProductDetailHeadView;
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
public class HJProductBuyDetailActivity extends BaseActivity<x> implements q {
    public SmartRefreshLayout n;
    public RecyclerView o;
    public HJProductDetailAdapter p;
    public HJProductDetailHeadView q;
    public HJProductBuyDialog r;
    public String s;
    public String u;
    public boolean t = true;
    public boolean v = false;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductBuyDetailActivity hJProductBuyDetailActivity = HJProductBuyDetailActivity.this;
            hJProductBuyDetailActivity.f3105h++;
            hJProductBuyDetailActivity.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductBuyDetailActivity.this.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements StateView.e {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            HJProductBuyDetailActivity.this.a(true, true);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements BaseQuickAdapter.OnItemClickListener {
        public c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            HJProductDetailEntity hJProductDetailEntity = (HJProductDetailEntity) baseQuickAdapter.getItem(i2);
            if (hJProductDetailEntity != null) {
                if (!HJProductBuyDetailActivity.this.v) {
                    HJProductBuyDetailActivity.this.i0();
                    return;
                }
                Intent intent = new Intent(HJProductBuyDetailActivity.this.f3100c, VodPlayerActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, hJProductDetailEntity);
                HJProductBuyDetailActivity.this.startActivity(intent);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductBuyDetailActivity.this.i0();
        }
    }

    /* loaded from: classes2.dex */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductBuyDetailActivity hJProductBuyDetailActivity = HJProductBuyDetailActivity.this;
            hJProductBuyDetailActivity.t = !hJProductBuyDetailActivity.t;
            HJProductBuyDetailActivity.this.q.setSortTypeText(HJProductBuyDetailActivity.this.t);
            HJProductBuyDetailActivity.this.b(false, true);
        }
    }

    /* loaded from: classes2.dex */
    public class f extends e.t.a.h.d.q.f {
        public f() {
        }

        @Override // e.t.a.h.d.q.f, e.t.a.h.d.d
        public void a() {
            super.a();
            ((x) HJProductBuyDetailActivity.this.f3101d).a(HJProductBuyDetailActivity.this.s, HJProductBuyDetailActivity.this.u);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_hj_product_buy;
    }

    @Override // e.t.a.h.f.g.q
    public void F() {
        j(R$string.fq_hj_buy_success_tips);
        this.v = true;
        this.q.a(true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.n.setOnRefreshLoadMoreListener(new a());
        this.f3103f.setOnRetryClickListener(new b());
        this.p.setOnItemClickListener(new c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.q
    public void a(HJProductEntity hJProductEntity, int i2) {
    }

    @Override // e.t.a.h.f.g.q
    public void a(List<HJProductEntity> list, boolean z, boolean z2) {
    }

    @Override // e.t.a.h.f.g.q
    public void a(boolean z) {
    }

    public final void h0() {
        this.q = new HJProductDetailHeadView(this.f3100c);
        this.p = new HJProductDetailAdapter(R$layout.fq_item_list_hj_live_product_content);
        this.o.setLayoutManager(new GridLayoutManager(this.f3100c, 2));
        this.o.setHasFixedSize(true);
        this.o.addItemDecoration(new RVDividerProductDetail(this.f3100c, R$color.fq_colorBgPrimary_2));
        this.o.setAdapter(this.p);
        this.p.bindToRecyclerView(this.o);
        this.p.addHeaderView(this.q);
        this.p.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, 65));
        this.p.setHeaderAndEmpty(true);
        this.q.setSubscribeClickListener(new d());
        this.q.setSortTypeClickListener(new e());
    }

    public final void i0() {
        f fVar = new f();
        if (this.r == null) {
            this.r = HJProductBuyDialog.b(fVar);
            this.r.show(getSupportFragmentManager());
            return;
        }
        this.r.setArguments(new Bundle());
        this.r.a((e.t.a.h.d.d) fVar);
        this.r.show(getSupportFragmentManager());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.s = getIntent().getStringExtra(ConstantUtils.RESULT_ID);
        i(R$string.fq_hj_buy_product_detial_title);
        this.o = (RecyclerView) findViewById(R$id.recycler_view);
        this.n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        h0();
        a(true, true);
    }

    @Override // e.t.a.e.b
    public void onResultError(int i2) {
        if (i2 == 210084) {
            finish();
        }
    }

    @Override // e.t.a.h.f.g.q
    public void e(boolean z) {
        if (!z) {
            this.n.finishLoadMore();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public x z() {
        return new x(this.f3100c, this);
    }

    public final void b(boolean z, boolean z2) {
        ((x) this.f3101d).a(this.f3103f, z, this.f3105h, z2, this.s, this.t ? "1" : "2");
    }

    public final void a(boolean z, boolean z2) {
        if (z2) {
            this.f3105h = 1;
            ((x) this.f3101d).a(this.s);
            return;
        }
        b(z, false);
    }

    @Override // e.t.a.h.f.g.q
    public void a(HJProductEntity hJProductEntity) {
        this.u = hJProductEntity.getPurchasedPrice();
        this.v = hJProductEntity.isProductPurchasedFlag();
        this.q.a(hJProductEntity, hJProductEntity.isProductPurchasedFlag());
        b(false, true);
    }

    @Override // e.t.a.h.f.g.q
    public void a(List<HJProductDetailEntity> list, boolean z, boolean z2, int i2) {
        if (z2) {
            this.q.a(i2);
            this.p.setNewData(list);
        } else {
            this.p.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.n, z, z2);
    }
}
