package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.model.MLAnchorEntity;
import com.slzhibo.library.model.MLCallAnchorEntity;
import com.slzhibo.library.model.MLEndDetailEntity;
import com.slzhibo.library.ui.view.iview.IMLEvaluateView;
import com.slzhibo.library.utils.AppUtils;
import io.reactivex.disposables.Disposable;
import java.util.List;

/* loaded from: classes10.dex */
public class MLEvaluatePresenter extends BasePresenter<IMLEvaluateView> {
    public MLEvaluatePresenter(Context context, IMLEvaluateView iMLEvaluateView) {
        super(context, iMLEvaluateView);
    }

    public void sendDataDetailRequest(String str) {
        addMapSubscription(this.mApiService.getMLFinishedDetailService(new RequestParams().getMLFinishedDetailParams(str)), new HttpRxObserver(getContext(), new ResultCallBackImpl<MLEndDetailEntity>() { // from class: com.slzhibo.library.ui.presenter.MLEvaluatePresenter.1
            @Override // com.slzhibo.library.http.ResultCallBackImpl
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                MLEvaluatePresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void onSuccess(MLEndDetailEntity mLEndDetailEntity) {
                if (mLEndDetailEntity != null) {
                    ((IMLEvaluateView) MLEvaluatePresenter.this.getView()).onDataDetailSuccess(mLEndDetailEntity);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str2) {
                ((IMLEvaluateView) MLEvaluatePresenter.this.getView()).onDataDetailFail();
            }
        }));
    }

    public void sendSubmitRequest(String str, String str2, List<String> list, String str3) {
        addMapSubscription(this.mApiService.submitEvaluateService(new RequestParams().getSubmitEvaluateParams(str, str2, list, str3)), new HttpRxObserver(getContext(), new ResultCallBackImpl<Object>() { // from class: com.slzhibo.library.ui.presenter.MLEvaluatePresenter.2
            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str4) {
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                MLEvaluatePresenter.this.baseCompositeDisposableAdd(disposable);
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IMLEvaluateView) MLEvaluatePresenter.this.getView()).onSubmitSuccess();
            }
        }, true));
    }

    public void sendRecommendAnchorRequest(String str) {
        addMapSubscription(this.mApiService.getMLRecommendAnchorListService(new RequestParams().getMLRecommendAnchorParams(str)), new HttpRxObserver(getContext(), new ResultCallBackImpl<List<MLAnchorEntity>>() { // from class: com.slzhibo.library.ui.presenter.MLEvaluatePresenter.3
            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str2) {
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                MLEvaluatePresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void onSuccess(List<MLAnchorEntity> list) {
                ((IMLEvaluateView) MLEvaluatePresenter.this.getView()).onRecommendAnchorDataListSuccess(list);
            }
        }));
    }

    public void sendCallAnchorRequest(MLAnchorEntity mLAnchorEntity) {
        addMapSubscription(this.mApiService.getMLCallAnchorService(new RequestParams().getUserCardInfoParams(mLAnchorEntity.anchorId)), new HttpRxObserver(getContext(), new ResultCallBack<MLCallAnchorEntity>() { // from class: com.slzhibo.library.ui.presenter.MLEvaluatePresenter.4
            public void onSuccess(MLCallAnchorEntity mLCallAnchorEntity) {
                ((IMLEvaluateView) MLEvaluatePresenter.this.getView()).onCallAnchorSuccess(mLCallAnchorEntity);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (!AppUtils.isBalanceNotEnoughToRecharge(MLEvaluatePresenter.this.getContext(), i)) {
                    ((IMLEvaluateView) MLEvaluatePresenter.this.getView()).onCallAnchorFail(i);
                }
            }
        }, true));
    }
}
