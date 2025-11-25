package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.view.iview.IHJProductBuyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;

public class HJProductBuyPresenter extends BasePresenter<IHJProductBuyView> {
    public HJProductBuyPresenter(Context context, IHJProductBuyView iHJProductBuyView) {
        super(context, iHJProductBuyView);
    }

    public void sendDataListRequest(StateView stateView, boolean z, int i, final boolean z2) {
        addMapSubscription(this.mApiService.userProductPurchasedListService(new RequestParams().getPageListParams(i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<HJProductEntity>>() {
            /* class com.slzhibo.library.ui.presenter.HJProductBuyPresenter.AnonymousClass1 */

            public void onSuccess(HttpResultPageModel<HJProductEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((IHJProductBuyView) HJProductBuyPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IHJProductBuyView) HJProductBuyPresenter.this.getView()).onDataListFail(z2);
            }
        }, stateView, z));
    }

    public void sendDetailListRequest(StateView stateView, boolean z, int i, final boolean z2, String str, String str2) {
        addMapSubscription(this.mApiService.userProductDetailListService(new RequestParams().getProductDetailListParams(str, str2, i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<HJProductDetailEntity>>() {
            /* class com.slzhibo.library.ui.presenter.HJProductBuyPresenter.AnonymousClass2 */

            public void onSuccess(HttpResultPageModel<HJProductDetailEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((IHJProductBuyView) HJProductBuyPresenter.this.getView()).onDetailListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2, httpResultPageModel.totalRowsCount);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IHJProductBuyView) HJProductBuyPresenter.this.getView()).onDetailListFail(z2);
            }
        }, stateView, z));
    }

    public void sendDetailRequest(String str) {
        addMapSubscription(this.mApiService.productInfoService(new RequestParams().getProductIdParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<HJProductEntity>() {
            /* class com.slzhibo.library.ui.presenter.HJProductBuyPresenter.AnonymousClass3 */

            public void onSuccess(HJProductEntity hJProductEntity) {
                if (hJProductEntity != null) {
                    ((IHJProductBuyView) HJProductBuyPresenter.this.getView()).onDataDetailSuccess(hJProductEntity);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IHJProductBuyView) HJProductBuyPresenter.this.getView()).onResultError(i);
            }
        }));
    }

    public void sendProductBuyRequest(String str, String str2) {
        addMapSubscription(this.mApiService.userProductBuyService(new RequestParams().getBuyProductParams(str, str2)), new HttpRxObserver(getContext(), new ResultCallBack<MyAccountEntity>() {
            /* class com.slzhibo.library.ui.presenter.HJProductBuyPresenter.AnonymousClass4 */

            public void onSuccess(MyAccountEntity myAccountEntity) {
                ((IHJProductBuyView) HJProductBuyPresenter.this.getView()).onProductBuySuccess();
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (AppUtils.isBalanceNotEnoughToRecharge(HJProductBuyPresenter.this.getContext(), i)) {
                }
            }
        }, true));
    }

    public void sendRemoveIsUpdateStatusRequest(final HJProductEntity hJProductEntity, final int i) {
        addMapSubscription(this.mApiService.removeIsUpdateStatusService(new RequestParams().getProductIdParams(hJProductEntity.productId)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.HJProductBuyPresenter.AnonymousClass5 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IHJProductBuyView) HJProductBuyPresenter.this.getView()).onUpdateFlagStatusSuccess(hJProductEntity, i);
            }
        }, false));
    }
}
