package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.ui.view.iview.IRecommendSearchView;

public class NobleRecommendPresenter extends BasePresenter<IRecommendSearchView> {
    public NobleRecommendPresenter(Context context, IRecommendSearchView iRecommendSearchView) {
        super(context, iRecommendSearchView);
    }

    public void searchAnchor(String str) {
        addMapSubscription(this.mApiService.searchLive(new RequestParams().getLiveId(str)), new HttpRxObserver(getContext(), new ResultCallBack<AnchorEntity>() {
            /* class com.slzhibo.library.ui.presenter.NobleRecommendPresenter.AnonymousClass1 */

            public void onSuccess(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    ((IRecommendSearchView) NobleRecommendPresenter.this.getView()).onDataSuccess(anchorEntity);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IRecommendSearchView) NobleRecommendPresenter.this.getView()).onDataFail();
            }
        }, true));
    }

    public void recommend(String str, String str2) {
        addMapSubscription(this.mApiService.recommend(new RequestParams().getRecommendParams(str, str2)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.NobleRecommendPresenter.AnonymousClass2 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IRecommendSearchView) NobleRecommendPresenter.this.getView()).onRecommendSuccess();
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IRecommendSearchView) NobleRecommendPresenter.this.getView()).onRecommendFail(i, str);
            }
        }, true));
    }

    public void getRecommendCount() {
        addMapSubscription(this.mApiService.getMyNobilityService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<MyNobilityEntity>() {
            /* class com.slzhibo.library.ui.presenter.NobleRecommendPresenter.AnonymousClass3 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(MyNobilityEntity myNobilityEntity) {
                if (myNobilityEntity != null) {
                    ((IRecommendSearchView) NobleRecommendPresenter.this.getView()).onRecommendCount(myNobilityEntity);
                }
            }
        }));
    }
}
