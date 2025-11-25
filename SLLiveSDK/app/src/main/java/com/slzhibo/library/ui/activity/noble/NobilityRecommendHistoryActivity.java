package com.slzhibo.library.ui.activity.noble;

import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.v7.widget.DefaultItemAnimator;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R$string;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import com.slzhibo.library.ui.adapter.NobilityRecommendHistoryAdapter;
import com.slzhibo.library.ui.presenter.NobilityRecommendHistoryPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerNobilityOpenRecord;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.NobilityPrivilegeFooterView;
import com.slzhibo.library.ui.view.iview.INobilityRecommendHistoryView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import java.util.Collection;
import java.util.List;

public class NobilityRecommendHistoryActivity extends BaseActivity<NobilityRecommendHistoryPresenter> implements INobilityRecommendHistoryView {
    private NobilityRecommendHistoryAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public NobilityRecommendHistoryPresenter createPresenter() {
        return new NobilityRecommendHistoryPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_nobility_recommend_history;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_noble_recommend_history);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        initAdapter();
        ((NobilityRecommendHistoryPresenter) this.mPresenter).getDataList(this.mStateView, this.pageNum, true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.ui.activity.noble.$$Lambda$NobilityRecommendHistoryActivity$mEy38pFYjPtvgPYgh4rhz0Ni21U */

            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                NobilityRecommendHistoryActivity.this.lambda$initListener$0$NobilityRecommendHistoryActivity();
            }
        });
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            /* class com.slzhibo.library.ui.activity.noble.NobilityRecommendHistoryActivity.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                NobilityRecommendHistoryActivity nobilityRecommendHistoryActivity = NobilityRecommendHistoryActivity.this;
                nobilityRecommendHistoryActivity.pageNum++;
                ((NobilityRecommendHistoryPresenter) ( nobilityRecommendHistoryActivity).mPresenter).getDataList(( NobilityRecommendHistoryActivity.this).mStateView, NobilityRecommendHistoryActivity.this.pageNum, false, false);
            }

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                NobilityRecommendHistoryActivity nobilityRecommendHistoryActivity = NobilityRecommendHistoryActivity.this;
                nobilityRecommendHistoryActivity.pageNum = 1;
                ((NobilityRecommendHistoryPresenter) ( nobilityRecommendHistoryActivity).mPresenter).getDataList(( NobilityRecommendHistoryActivity.this).mStateView, NobilityRecommendHistoryActivity.this.pageNum, false, true);
                refreshLayout.finishRefresh();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$NobilityRecommendHistoryActivity() {
        this.pageNum = 1;
        ((NobilityRecommendHistoryPresenter) this.mPresenter).getDataList(this.mStateView, this.pageNum, true, true);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerNobilityOpenRecord(this.mContext, 17170445));
        this.mAdapter = new NobilityRecommendHistoryAdapter(R.layout.fq_item_list_nobility_recommend_history);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext));
        this.mAdapter.addFooterView(new NobilityPrivilegeFooterView(this.mContext));
    }

    @Override // com.slzhibo.library.ui.view.iview.INobilityRecommendHistoryView
    public void onDataListSuccess(List<NobilityRecommendHistoryEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.mAdapter.setNewData(list);
        } else {
            this.mAdapter.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.slzhibo.library.ui.view.iview.INobilityRecommendHistoryView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    @Override
    public void onResultError(int i) {
        
    }
}
