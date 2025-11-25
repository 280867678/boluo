package com.slzhibo.library.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.IncomeMenuEntity;
import com.slzhibo.library.model.TotalAccountEntity;
import com.slzhibo.library.ui.activity.mylive.IncomeDetailActivity;
import com.slzhibo.library.ui.adapter.IncomeMenuAdapter;
import com.slzhibo.library.ui.fragment.IncomeFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.IncomeListHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.h0;
import e.t.a.h.f.g.b0;
import e.t.a.i.i;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
public class IncomeFragment extends BaseFragment<h0> implements b0 {

    /* renamed from: b  reason: collision with root package name */
    public SmartRefreshLayout f3578b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f3579c;

    /* renamed from: d  reason: collision with root package name */
    public IncomeListHeadView f3580d;

    /* renamed from: e  reason: collision with root package name */
    public IncomeMenuAdapter f3581e;

    /* renamed from: f  reason: collision with root package name */
    public String f3582f = i.c("yyyy-MM-dd");

    public static IncomeFragment newInstance() {
        Bundle bundle = new Bundle();
        IncomeFragment incomeFragment = new IncomeFragment();
        incomeFragment.setArguments(bundle);
        return incomeFragment;
    }

    public /* synthetic */ void a(Date date) {
        this.f3582f = i.a(date, "yyyy-MM-dd");
        ((h0) this.mPresenter).a(this.mStateView, true, this.f3582f);
    }

    public final List<TotalAccountEntity> b(IncomeMenuEntity incomeMenuEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TotalAccountEntity(1, R$drawable.fq_ic_gift, R$string.fq_gift_income, incomeMenuEntity.getGiftIncomePrice()));
        arrayList.add(new TotalAccountEntity(2, R$drawable.fq_ic_my_live_guard, R$string.fq_guard_income, incomeMenuEntity.getGuardIncomePrice()));
        arrayList.add(new TotalAccountEntity(5, R$drawable.fq_icons_nobilityxf, R$string.fq_noble_income, incomeMenuEntity.getNobilityIncomePrice()));
        arrayList.add(new TotalAccountEntity(4, R$drawable.fq_ic_props, R$string.fq_props_income, incomeMenuEntity.getPropsIncome()));
        arrayList.add(new TotalAccountEntity(6, R$drawable.fq_ic_turntable_gift, R$string.fq_turntable_gift, incomeMenuEntity.getLuckyGiftIncomePrice()));
        arrayList.add(new TotalAccountEntity(7, R$drawable.fq_ic_score_gift, R$string.fq_score_gift, incomeMenuEntity.getScoreGiftIncomePrice(), false));
        arrayList.add(new TotalAccountEntity(8, R$drawable.fq_ic_paidlive, R$string.fq_paid_live, incomeMenuEntity.getPaidLiveIncomePrice()));
        arrayList.add(new TotalAccountEntity(9, R$drawable.fq_ic_my_live_hj, R$string.fq_hj_product_sell, incomeMenuEntity.getProductIncomePrice()));
        return arrayList;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_income;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f3580d.setOnDateSelectedListener(new IncomeListHeadView.f() { // from class: e.t.a.h.c.a0
            @Override // com.slzhibo.library.ui.view.headview.IncomeListHeadView.f
            public final void a(Date date) {
                IncomeFragment.this.a(date);
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.c0
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                IncomeFragment.this.r();
            }
        });
        this.f3578b.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.c.d0
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                IncomeFragment.this.a(refreshLayout);
            }
        });
        this.f3581e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.b0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                IncomeFragment.this.a(baseQuickAdapter, view2, i2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3578b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f3579c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f3580d = (IncomeListHeadView) view.findViewById(R$id.date_query_view);
        this.f3578b.setEnableLoadMore(false);
        this.f3580d.a(-1, false);
        q();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    public final void q() {
        this.f3579c.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f3581e = new IncomeMenuAdapter(R$layout.fq_item_list_income_menu);
        this.f3579c.setAdapter(this.f3581e);
        this.f3581e.bindToRecyclerView(this.f3579c);
        this.f3581e.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 32));
        ((h0) this.mPresenter).a(this.mStateView, true, this.f3582f);
    }

    public /* synthetic */ void r() {
        ((h0) this.mPresenter).a(this.mStateView, true, this.f3582f);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public h0 createPresenter() {
        return new h0(this.mContext, this);
    }

    public /* synthetic */ void a(RefreshLayout refreshLayout) {
        ((h0) this.mPresenter).a(this.mStateView, false, this.f3582f);
        this.f3578b.finishRefresh();
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        TotalAccountEntity totalAccountEntity = (TotalAccountEntity) baseQuickAdapter.getItem(i2);
        if (totalAccountEntity != null) {
            Intent intent = new Intent(this.mContext, IncomeDetailActivity.class);
            intent.putExtra(ConstantUtils.RESULT_ITEM, totalAccountEntity.getType());
            intent.putExtra(ConstantUtils.RESULT_FLAG, false);
            intent.putExtra(ConstantUtils.RESULT_DATE, this.f3582f);
            startActivity(intent);
        }
    }

    @Override // e.t.a.h.f.g.b0
    public void a(IncomeMenuEntity incomeMenuEntity) {
        this.f3580d.setCurrentGold(incomeMenuEntity.getTotalIncomePrice());
        this.f3581e.setNewData(b(incomeMenuEntity));
    }
}
