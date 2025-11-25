package com.slzhibo.library.ui.fragment.ml;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.MLTabDetailEntity;
import com.slzhibo.library.ui.adapter.MLEvaluateAdapter;
import com.slzhibo.library.ui.presenter.MLUserDetailPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IMLUserDetailView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Collection;
import java.util.List;

/* loaded from: classes10.dex */
public class MLUserDetailEvaluationFragment extends BaseFragment<MLUserDetailPresenter> implements IMLUserDetailView {
    private MLEvaluateAdapter adapter;
    private String anchorId;
    private SmartRefreshLayout mSmartRefreshLayout;
    private RecyclerView recyclerView;

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
    }

    static /* synthetic */ int access$008(MLUserDetailEvaluationFragment mLUserDetailEvaluationFragment) {
        int i = mLUserDetailEvaluationFragment.pageNum;
        mLUserDetailEvaluationFragment.pageNum = i + 1;
        return i;
    }

    public static MLUserDetailEvaluationFragment newInstance(String str) {
        Bundle bundle = new Bundle();
        MLUserDetailEvaluationFragment mLUserDetailEvaluationFragment = new MLUserDetailEvaluationFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        mLUserDetailEvaluationFragment.setArguments(bundle);
        return mLUserDetailEvaluationFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public MLUserDetailPresenter createPresenter() {
        return new MLUserDetailPresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.anchorId = bundle.getString(ConstantUtils.RESULT_ID);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R.layout.fq_ml_fragment_user_detail_video;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout.setEnableRefresh(false);
        initAdapter();
        sendDataListRequest(true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() { // from class: com.slzhibo.library.ui.fragment.ml.MLUserDetailEvaluationFragment.1
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                MLUserDetailEvaluationFragment.access$008(MLUserDetailEvaluationFragment.this);
                MLUserDetailEvaluationFragment.this.sendDataListRequest(false);
            }

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                refreshLayout.finishRefresh();
            }
        });
    }

    private void initAdapter() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.adapter = new MLEvaluateAdapter(R.layout.fq_ml_item_list_evaluate);
        this.recyclerView.setAdapter(this.adapter);
        this.adapter.bindToRecyclerView(this.recyclerView);
        this.adapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 100));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendDataListRequest(boolean z) {
        ((MLUserDetailPresenter) this.mPresenter).senDataListRequest(this.anchorId, "comment", this.pageNum, 20, z);
    }

    @Override // com.slzhibo.library.ui.view.iview.IMLUserDetailView
    public void onDataListSuccess(List<MLTabDetailEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.adapter.setNewData(list);
        } else {
            this.adapter.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.slzhibo.library.ui.view.iview.IMLUserDetailView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }
}
