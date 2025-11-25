package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.R.id;
import com.slzhibo.library.R.layout;
import com.slzhibo.library.R.string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.ui.adapter.AppealHistoryAdapter;
import com.slzhibo.library.ui.presenter.AppealHistoryPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IAppealListView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.Collection;
import java.util.List;

public class AppealHistoryActivity extends BaseActivity<AppealHistoryPresenter> implements IAppealListView {
    private AppealHistoryAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public AppealHistoryPresenter createPresenter() {
        return new AppealHistoryPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_awards_history;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_hd_appeal_history);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        initAdapter();
        sendRequest(true, true);
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new AppealHistoryAdapter(R.layout.fq_item_list_awards_history);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 55));
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$AppealHistoryActivity$eYPcC3cSwWBGqR64Ono6Ff9r7Y */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AppealHistoryActivity.this.lambda$initAdapter$0$AppealHistoryActivity(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initAdapter$0$AppealHistoryActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AppealHistoryEntity appealHistoryEntity = (AppealHistoryEntity) baseQuickAdapter.getItem(i);
        if (appealHistoryEntity != null) {
            Intent intent = new Intent(this.mContext, AppealDetailActivity.class);
            intent.putExtra(ConstantUtils.RESULT_ID, appealHistoryEntity.getId());
            intent.putExtra(ConstantUtils.RESULT_FLAG, appealHistoryEntity.getAppealStatus());
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendRequest(boolean z, boolean z2) {
        ((AppealHistoryPresenter) this.mPresenter).getDataList(this.mStateView, this.pageNum, z, z2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$AppealHistoryActivity$ZjrO65cUeO2U5a1hhJcAZsLaLpw */

            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                AppealHistoryActivity.this.lambda$initListener$1$AppealHistoryActivity();
            }
        });
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            /* class com.slzhibo.library.ui.activity.mylive.AppealHistoryActivity.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                AppealHistoryActivity appealHistoryActivity = AppealHistoryActivity.this;
                appealHistoryActivity.pageNum++;
                appealHistoryActivity.sendRequest(false, false);
            }

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                AppealHistoryActivity appealHistoryActivity = AppealHistoryActivity.this;
                appealHistoryActivity.pageNum = 1;
                appealHistoryActivity.sendRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$AppealHistoryActivity() {
        sendRequest(true, true);
    }

    @Override // com.slzhibo.library.ui.view.iview.IAppealListView
    public void onDataListSuccess(List<AppealHistoryEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.mAdapter.setNewData(list);
        } else {
            this.mAdapter.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.slzhibo.library.ui.view.iview.IAppealListView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    @Override
    public void onResultError(int i) {

    }
}
