package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.StringRes;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.IncomeEntity;
import com.slzhibo.library.model.PaidLiveIncomeExpenseEntity;
import com.slzhibo.library.ui.activity.mylive.IncomeDetailActivity;
import com.slzhibo.library.ui.adapter.IncomeDetailAdapter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.IncomeListHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.g0;
import e.t.a.h.f.g.a0;
import e.t.a.i.i;
import java.util.Collection;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
public class IncomeDetailActivity extends BaseActivity<g0> implements a0 {
    public SmartRefreshLayout n;
    public RecyclerView o;
    public IncomeListHeadView p;
    public IncomeDetailAdapter q;
    public int r;
    public boolean s = false;
    public boolean t = true;
    public String u = i.c("yyyy-MM-dd");

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            IncomeDetailActivity incomeDetailActivity = IncomeDetailActivity.this;
            incomeDetailActivity.f3105h++;
            incomeDetailActivity.a(false, false);
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            IncomeDetailActivity incomeDetailActivity = IncomeDetailActivity.this;
            incomeDetailActivity.f3105h = 1;
            incomeDetailActivity.a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements BaseQuickAdapter.OnItemClickListener {
        public b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            IncomeEntity incomeEntity = (IncomeEntity) baseQuickAdapter.getItem(i2);
            if (incomeEntity != null && !IncomeDetailActivity.this.s && IncomeDetailActivity.this.r == 8 && (incomeEntity instanceof PaidLiveIncomeExpenseEntity)) {
                Intent intent = new Intent(IncomeDetailActivity.this.f3100c, UserIncomeDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, (PaidLiveIncomeExpenseEntity) incomeEntity);
                IncomeDetailActivity.this.startActivity(intent);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_income_detail;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.b1
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                IncomeDetailActivity.this.j0();
            }
        });
        this.n.setOnRefreshLoadMoreListener(new a());
        this.p.setOnDateSelectedListener(new IncomeListHeadView.f() { // from class: e.t.a.h.a.c.z0
            @Override // com.slzhibo.library.ui.view.headview.IncomeListHeadView.f
            public final void a(Date date) {
                IncomeDetailActivity.this.a(date);
            }
        });
        this.p.setOnPropsDateSelectedListener(new IncomeListHeadView.g() { // from class: e.t.a.h.a.c.a1
            @Override // com.slzhibo.library.ui.view.headview.IncomeListHeadView.g
            public final void a(Date date, boolean z) {
                IncomeDetailActivity.this.a(date, z);
            }
        });
        this.q.setOnItemClickListener(new b());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @StringRes
    public final int h0() {
        switch (this.r) {
            case 1:
                return this.s ? R$string.fq_gift_expend_detail : R$string.fq_gift_income_detail;
            case 2:
                return this.s ? R$string.fq_guard_expend_detail : R$string.fq_guard_income_detail;
            case 3:
                return this.s ? R$string.fq_car_expend_detail : R$string.fq_my_live_consume_detail;
            case 4:
                return this.s ? R$string.fq_props_expend_detail : R$string.fq_props_income_detail;
            case 5:
                return this.s ? R$string.fq_noble_expend : R$string.fq_noble_income;
            case 6:
                boolean z = this.s;
                return R$string.fq_turntable_gift;
            case 7:
                boolean z2 = this.s;
                return R$string.fq_score_gift;
            case 8:
                boolean z3 = this.s;
                return R$string.fq_paid_live;
            case 9:
                return this.s ? R$string.fq_hj_product_buy : R$string.fq_hj_product_sell;
            default:
                return this.s ? R$string.fq_my_live_consume_detail : R$string.fq_my_live_income_detail;
        }
    }

    public final void i0() {
        this.o.setLayoutManager(new LinearLayoutManager(this.f3100c));
        this.q = new IncomeDetailAdapter(R$layout.fq_item_list_income_detail, this.r, this.s);
        this.o.setAdapter(this.q);
        this.q.bindToRecyclerView(this.o);
        this.q.setEmptyView(new RecyclerIncomeEmptyView(this.f3100c, this.s ? 37 : 32));
        a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.r = getIntent().getIntExtra(ConstantUtils.RESULT_ITEM, 1);
        this.s = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false);
        String stringExtra = getIntent().getStringExtra(ConstantUtils.RESULT_DATE);
        if (!TextUtils.isEmpty(stringExtra)) {
            this.u = stringExtra;
        }
        i(h0());
        this.n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.o = (RecyclerView) findViewById(R$id.recycler_view);
        this.p = (IncomeListHeadView) findViewById(R$id.date_query_view);
        this.p.a(this.r, this.s);
        i0();
        this.p.setSelectDate(this.u);
    }

    public /* synthetic */ void j0() {
        this.f3105h = 1;
        a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public g0 z() {
        return new g0(this.f3100c, this);
    }

    public final void a(boolean z, boolean z2) {
        int i2 = this.r;
        if (i2 == 4) {
            if (this.s) {
                ((g0) this.f3101d).a(this.f3103f, this.f3105h, z, z2, this.u, this.t);
            } else {
                ((g0) this.f3101d).b(this.f3103f, this.f3105h, z, z2, this.u, this.t);
            }
        } else if (this.s) {
            ((g0) this.f3101d).a(this.f3103f, this.f3105h, z, z2, i2, this.u);
        } else {
            ((g0) this.f3101d).b(this.f3103f, this.f3105h, z, z2, i2, this.u);
        }
    }

    public /* synthetic */ void a(Date date) {
        this.f3105h = 1;
        this.u = i.a(date, "yyyy-MM-dd");
        a(false, true);
    }

    public /* synthetic */ void a(Date date, boolean z) {
        this.t = z;
        this.f3105h = 1;
        this.u = i.a(date, "yyyy-MM-dd");
        a(false, true);
    }

    @Override // e.t.a.h.f.g.a0
    public void a(List<? extends IncomeEntity> list, boolean z, boolean z2, String str) {
        this.p.setCurrentGold(str);
        if (z2) {
            this.q.replaceData(list);
        } else {
            this.q.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.n, z, z2);
    }

    @Override // e.t.a.h.f.g.a0
    public void a(boolean z) {
        if (!z) {
            this.n.finishLoadMore();
        }
    }
}
