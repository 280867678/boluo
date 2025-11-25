package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.ui.view.iview.INobilityOpenOrderView;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.Collections;
import java.util.List;

public class NobilityOpenOrderPresenter extends BasePresenter<INobilityOpenOrderView> {
    public NobilityOpenOrderPresenter(Context context, INobilityOpenOrderView iNobilityOpenOrderView) {
        super(context, iNobilityOpenOrderView);
    }

    public void getInitData(StateView stateView, boolean z) {
        addMapSubscription(this.mApiService.getNobilityListService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<List<NobilityEntity>>() {
            /* class com.slzhibo.library.ui.presenter.NobilityOpenOrderPresenter.AnonymousClass1 */

            public void onSuccess(List<NobilityEntity> list) {
                if (list != null) {
                    Collections.reverse(list);
                    ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onNobilityListSuccess(list);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onNobilityListFail();
            }
        }, stateView, z));
    }

    public void getUserOver() {
        addMapSubscription(this.mApiService.getQueryBalanceService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<MyAccountEntity>() {
            /* class com.slzhibo.library.ui.presenter.NobilityOpenOrderPresenter.AnonymousClass2 */

            public void onSuccess(MyAccountEntity myAccountEntity) {
                if (myAccountEntity == null) {
                    ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onUserOverFail();
                } else {
                    ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onUserOverSuccess(myAccountEntity);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onUserOverFail();
            }
        }));
    }

    public void getNobilityBuy(String str, String str2, String str3, String str4) {
        addMapSubscription(this.mApiService.getNobilityBuyService(new RequestParams().getNobilityBuyParams(str, str2, str3, str4)), new HttpRxObserver(getContext(), new ResultCallBack<MyAccountEntity>() {
            /* class com.slzhibo.library.ui.presenter.NobilityOpenOrderPresenter.AnonymousClass3 */

            public void onSuccess(MyAccountEntity myAccountEntity) {
                if (myAccountEntity != null) {
                    ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onBuySuccess(myAccountEntity.getAccountBalance());
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onBuyFail(i);
            }
        }, true));
    }
}
