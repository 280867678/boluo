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
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.HJProductSectionEntity;
import com.slzhibo.library.ui.adapter.HJProductDynamicAdapter;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.z;
import e.t.a.h.f.g.s;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class HJProductDynamicActivity extends BaseActivity<z> implements s {
    public RecyclerView n;
    public SmartRefreshLayout o;
    public HJProductDynamicAdapter p;
    public List<HJProductSectionEntity> q;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductDynamicActivity hJProductDynamicActivity = HJProductDynamicActivity.this;
            hJProductDynamicActivity.f3105h++;
            hJProductDynamicActivity.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductDynamicActivity.this.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements StateView.e {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            HJProductDynamicActivity.this.a(true, true);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements BaseQuickAdapter.OnItemClickListener {
        public c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            HJProductEntity hJProductEntity;
            HJProductSectionEntity hJProductSectionEntity = (HJProductSectionEntity) baseQuickAdapter.getItem(i2);
            if (hJProductSectionEntity != null && !hJProductSectionEntity.isHeader && (hJProductEntity = (HJProductEntity) hJProductSectionEntity.t) != null && !hJProductEntity.isForbiddenFlag()) {
                Intent intent = new Intent(HJProductDynamicActivity.this.f3100c, HJProductBuyDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ID, hJProductEntity.productId);
                HJProductDynamicActivity.this.startActivity(intent);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_hj_product_dynamic;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.o.setOnRefreshLoadMoreListener(new a());
        this.f3103f.setOnRetryClickListener(new b());
        this.p.setOnItemClickListener(new c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public final void h0() {
        this.n.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.p = new HJProductDynamicAdapter(R$layout.fq_item_list_hj_subscribe_dynamic, R$layout.fq_item_list_hj_subscribe_dynamic_section, this.q);
        this.n.setAdapter(this.p);
        this.p.bindToRecyclerView(this.n);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_hj_subscribe_dynamic);
        this.n = (RecyclerView) findViewById(R$id.recycler_view);
        this.o = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.q = new ArrayList();
        h0();
        a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public z z() {
        return new z(this.f3100c, this);
    }

    @Override // e.t.a.h.f.g.s
    public void a(List<HJProductSectionEntity> list, boolean z, boolean z2) {
        this.p.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.o, z, z2);
    }

    @Override // e.t.a.h.f.g.s
    public void a(boolean z) {
        if (!z) {
            this.o.finishLoadMore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z, boolean z2) {
        List data = this.p.getData();
        if (z2) {
            this.f3105h = 1;
            data = new ArrayList();
        }
        ((z) this.f3101d).a(this.f3103f, z, this.f3105h, z2, data);
    }
}
