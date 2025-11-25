package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MyCarEntity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.activity.mylive.MyCarActivity;
import com.slzhibo.library.ui.adapter.MyCarAdapter;
import com.slzhibo.library.ui.view.divider.RVDividerCarMall;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.a.c.k1;
import e.t.a.h.e.k0;
import e.t.a.h.f.g.e0;
import java.util.List;

/* loaded from: classes2.dex */
public class MyCarActivity extends BaseActivity<k0> implements e0 {
    public RecyclerView n;
    public SmartRefreshLayout o;
    public MyCarAdapter p;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            MyCarActivity myCarActivity = MyCarActivity.this;
            myCarActivity.f3105h++;
            ((k0) myCarActivity.f3101d).a(MyCarActivity.this.f3103f, MyCarActivity.this.f3105h, false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            MyCarActivity myCarActivity = MyCarActivity.this;
            myCarActivity.f3105h = 1;
            ((k0) myCarActivity.f3101d).a(MyCarActivity.this.f3103f, MyCarActivity.this.f3105h, false, true);
            refreshLayout.finishRefresh();
        }
    }

    public static /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_car_my;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.j1
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                MyCarActivity.this.i0();
            }
        });
        this.o.setOnRefreshLoadMoreListener(new a());
        this.p.setOnItemClickListener(k1.f12116a);
        this.p.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.c.i1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                MyCarActivity.this.a(baseQuickAdapter, view, i2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public final void h0() {
        ((DefaultItemAnimator) this.n.getItemAnimator()).setSupportsChangeAnimations(false);
        this.n.setLayoutManager(new GridLayoutManager(this.f3100c, 2));
        this.n.addItemDecoration(new RVDividerCarMall(this.f3100c, 17170445));
        this.p = new MyCarAdapter(R$layout.fq_item_list_car_mall);
        this.n.setAdapter(this.p);
        this.p.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, 41));
        this.p.bindToRecyclerView(this.n);
    }

    public /* synthetic */ void i0() {
        this.f3105h = 1;
        ((k0) this.f3101d).a(this.f3103f, this.f3105h, true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.n = (RecyclerView) findViewById(R$id.recycler_view);
        this.o = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        a(getString(R$string.fq_my_live_my_garage), R$drawable.fq_ic_my_live_car_help, new View.OnClickListener() { // from class: e.t.a.h.a.c.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyCarActivity.this.a(view);
            }
        });
        h0();
        ((k0) this.f3101d).a(this.f3103f, this.f3105h, true, true);
    }

    @Override // e.t.a.h.f.g.e0
    public void w() {
    }

    public /* synthetic */ void a(View view) {
        Intent intent = new Intent(this.f3100c, WebViewActivity.class);
        intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
        intent.putExtra("url", ConstantUtils.APP_PARAM_CAR_DESC);
        intent.putExtra("title", this.f3100c.getString(R$string.fq_car_desc));
        this.f3100c.startActivity(intent);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public k0 z() {
        return new k0(this.f3100c, this);
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        MyCarEntity myCarEntity = (MyCarEntity) baseQuickAdapter.getItem(i2);
        if (view.getId() == R$id.tv_money && myCarEntity != null) {
            myCarEntity.isUsed = myCarEntity.isEquipage() ? "0" : "1";
            baseQuickAdapter.setData(i2, myCarEntity);
            j(myCarEntity.isEquipage() ? R$string.fq_car_equipage_success_tips : R$string.fq_car_equipage_cancel_tips);
            ((k0) this.f3101d).a(myCarEntity);
        }
    }

    @Override // e.t.a.h.f.g.e0
    public void a(List<MyCarEntity> list, boolean z, boolean z2) {
        this.p.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.o, z, z2);
    }

    @Override // e.t.a.h.f.g.e0
    public void a(boolean z) {
        if (!z) {
            this.o.finishLoadMore();
        }
    }

    @Override // e.t.a.h.f.g.e0
    public void a(MyCarEntity myCarEntity) {
        ((k0) this.f3101d).a(this.f3103f, this.f3105h, false, true);
    }
}
