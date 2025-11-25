package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.PKRankingAdapter;
import com.slzhibo.library.ui.interfaces.OnUserCardCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.headview.PKRankHeadView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class PKRankDialog extends BaseBottomDialogFragment {
    private String liveId;
    private OnUserCardCallback onUserCardCallback;
    private PKRankHeadView pkRankHeadView;
    private PKRankingAdapter pkRankingAdapter;
    private RecyclerView recyclerViewRanking;
    private TextView tvLoading;
    private TextView tvLoadingFail;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.6d;
    }

    public static PKRankDialog newInstance(String str, OnUserCardCallback onUserCardCallback2) {
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        PKRankDialog pKRankDialog = new PKRankDialog();
        pKRankDialog.setArguments(bundle);
        pKRankDialog.setOnUserCardCallback(onUserCardCallback2);
        return pKRankDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_pk_rank;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.tvLoading = (TextView) view.findViewById(R.id.tv_loading);
        this.tvLoadingFail = (TextView) view.findViewById(R.id.tv_loading_fail);
        this.recyclerViewRanking = (RecyclerView) view.findViewById(R.id.recycler_view_ranking);
        initRankAdapter();
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.pkRankHeadView.setOnUserCardCallback(this.onUserCardCallback);
        this.pkRankingAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.PKRankDialog.AnonymousClass1 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
                if (anchorEntity != null && PKRankDialog.this.onUserCardCallback != null) {
                    PKRankDialog.this.onUserCardCallback.onAnchorItemClickListener(anchorEntity);
                }
            }
        });
        this.tvLoadingFail.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.PKRankDialog.AnonymousClass2 */

            public void onClick(View view) {
                PKRankDialog.this.sendRequest();
            }
        });
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        sendRequest();
    }

    private void initRankAdapter() {
        this.pkRankHeadView = new PKRankHeadView(this.mContext);
        this.pkRankingAdapter = new PKRankingAdapter(R.layout.fq_item_list_pk_rank);
        this.recyclerViewRanking.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerViewRanking.setAdapter(this.pkRankingAdapter);
        this.pkRankingAdapter.bindToRecyclerView(this.recyclerViewRanking);
        this.pkRankingAdapter.addHeaderView(this.pkRankHeadView);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendRequest() {
        ApiRetrofit.getInstance().getApiService().getPKRankListService(new RequestParams().getLiveId(this.liveId)).map(new ServerResultFunction<List<AnchorEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.PKRankDialog.AnonymousClass4 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<AnchorEntity>>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.PKRankDialog.AnonymousClass3 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                PKRankDialog.this.tvLoading.setVisibility(View.VISIBLE);
                PKRankDialog.this.tvLoadingFail.setVisibility(View.INVISIBLE);
                PKRankDialog.this.recyclerViewRanking.setVisibility(View.INVISIBLE);
            }

            public void accept(List<AnchorEntity> list) {
                PKRankDialog.this.tvLoading.setVisibility(View.INVISIBLE);
                PKRankDialog.this.tvLoadingFail.setVisibility(View.INVISIBLE);
                PKRankDialog.this.recyclerViewRanking.setVisibility(View.VISIBLE);
                PKRankDialog.this.pkRankHeadView.initData(list);
                if (list.size() > 3) {
                    PKRankDialog.this.pkRankingAdapter.setNewData(list.subList(3, list.size()));
                } else {
                    PKRankDialog.this.pkRankingAdapter.setNewData(PKRankDialog.this.getEmptyAnchorList());
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                PKRankDialog.this.tvLoading.setVisibility(View.INVISIBLE);
                PKRankDialog.this.tvLoadingFail.setVisibility(View.VISIBLE);
                PKRankDialog.this.recyclerViewRanking.setVisibility(View.INVISIBLE);
            }
        });
    }

    public void setOnUserCardCallback(OnUserCardCallback onUserCardCallback2) {
        this.onUserCardCallback = onUserCardCallback2;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private List<AnchorEntity> getEmptyAnchorList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        return arrayList;
    }
}
