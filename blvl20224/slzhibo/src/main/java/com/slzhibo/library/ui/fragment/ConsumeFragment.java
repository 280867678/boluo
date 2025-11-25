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
import com.slzhibo.library.model.ExpenseMenuEntity;
import com.slzhibo.library.model.TotalAccountEntity;
import com.slzhibo.library.ui.activity.mylive.IncomeDetailActivity;
import com.slzhibo.library.ui.adapter.IncomeMenuAdapter;
import com.slzhibo.library.ui.fragment.ConsumeFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.IncomeListHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.t;
import e.t.a.h.f.g.m;
import e.t.a.i.i;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes2.dex */
public class ConsumeFragment extends BaseFragment<t> implements m {

    /* renamed from: b  reason: collision with root package name */
    public SmartRefreshLayout f3532b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f3533c;

    /* renamed from: d  reason: collision with root package name */
    public IncomeListHeadView f3534d;

    /* renamed from: e  reason: collision with root package name */
    public IncomeMenuAdapter f3535e;

    /* renamed from: f  reason: collision with root package name */
    public String f3536f = i.c("yyyy-MM-dd");

    public static ConsumeFragment newInstance() {
        Bundle bundle = new Bundle();
        ConsumeFragment consumeFragment = new ConsumeFragment();
        consumeFragment.setArguments(bundle);
        return consumeFragment;
    }

    public /* synthetic */ void a(Date date) {
        this.f3536f = i.a(date, "yyyy-MM-dd");
        ((t) this.mPresenter).a(this.mStateView, true, this.f3536f);
    }

    public final List<TotalAccountEntity> b(ExpenseMenuEntity expenseMenuEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TotalAccountEntity(1, R$drawable.fq_ic_gift, R$string.fq_gift_expend, expenseMenuEntity.getGiftExpensePrice()));
        arrayList.add(new TotalAccountEntity(2, R$drawable.fq_ic_my_live_guard, R$string.fq_guard_expend, expenseMenuEntity.getGuardExpensePrice()));
        arrayList.add(new TotalAccountEntity(5, R$drawable.fq_icons_nobilityxf, R$string.fq_noble_expend, expenseMenuEntity.getNobilityExpensePrice()));
        arrayList.add(new TotalAccountEntity(3, R$drawable.fq_ic_my_live_car, R$string.fq_car_expend, expenseMenuEntity.getCarExpensePrice()));
        arrayList.add(new TotalAccountEntity(4, R$drawable.fq_ic_props, R$string.fq_props_expend, expenseMenuEntity.getPropsExpense()));
        arrayList.add(new TotalAccountEntity(6, R$drawable.fq_ic_turntable_gift, R$string.fq_turntable_gift, expenseMenuEntity.getLuckyGiftExpensePrice()));
        arrayList.add(new TotalAccountEntity(7, R$drawable.fq_ic_score_gift, R$string.fq_score_gift, expenseMenuEntity.getScoreGiftExpensePrice(), false));
        arrayList.add(new TotalAccountEntity(8, R$drawable.fq_ic_paidlive, R$string.fq_paid_live, expenseMenuEntity.getPaidLiveExpensePrice()));
        arrayList.add(new TotalAccountEntity(9, R$drawable.fq_ic_my_live_hj, R$string.fq_hj_product_buy, expenseMenuEntity.getProductExpensePrice()));
        return arrayList;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_income;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f3534d.setOnDateSelectedListener(new IncomeListHeadView.f() { // from class: e.t.a.h.c.d
            @Override // com.slzhibo.library.ui.view.headview.IncomeListHeadView.f
            public final void a(Date date) {
                ConsumeFragment.this.a(date);
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.c
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                ConsumeFragment.this.r();
            }
        });
        this.f3532b.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.c.a
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                ConsumeFragment.this.a(refreshLayout);
            }
        });
        this.f3535e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.b
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                ConsumeFragment.this.a(baseQuickAdapter, view2, i2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3532b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f3533c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f3534d = (IncomeListHeadView) view.findViewById(R$id.date_query_view);
        this.f3532b.setEnableLoadMore(false);
        this.f3534d.a(-1, true);
        q();
        ((t) this.mPresenter).a(this.mStateView, true, this.f3536f);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    public final void q() {
        this.f3533c.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f3535e = new IncomeMenuAdapter(R$layout.fq_item_list_income_menu);
        this.f3533c.setAdapter(this.f3535e);
        this.f3535e.bindToRecyclerView(this.f3533c);
        this.f3535e.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 37));
    }

    public /* synthetic */ void r() {
        ((t) this.mPresenter).a(this.mStateView, true, this.f3536f);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public t createPresenter() {
        return new t(this.mContext, this);
    }

    public /* synthetic */ void a(RefreshLayout refreshLayout) {
        ((t) this.mPresenter).a(this.mStateView, false, this.f3536f);
        this.f3532b.finishRefresh();
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        TotalAccountEntity totalAccountEntity = (TotalAccountEntity) baseQuickAdapter.getItem(i2);
        if (totalAccountEntity != null) {
            Intent intent = new Intent(this.mContext, IncomeDetailActivity.class);
            intent.putExtra(ConstantUtils.RESULT_ITEM, totalAccountEntity.getType());
            intent.putExtra(ConstantUtils.RESULT_FLAG, true);
            intent.putExtra(ConstantUtils.RESULT_DATE, this.f3536f);
            startActivity(intent);
        }
    }

    @Override // e.t.a.h.f.g.m
    public void a(ExpenseMenuEntity expenseMenuEntity) {
        this.f3534d.setCurrentGold(expenseMenuEntity.getTotalExpensePrice());
        this.f3535e.setNewData(b(expenseMenuEntity));
    }
}
