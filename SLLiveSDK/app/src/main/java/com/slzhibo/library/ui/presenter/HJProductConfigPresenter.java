package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.ui.view.iview.IHJProductConfigView;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.List;

public class HJProductConfigPresenter extends BasePresenter<IHJProductConfigView> {
    public HJProductConfigPresenter(Context context, IHJProductConfigView iHJProductConfigView) {
        super(context, iHJProductConfigView);
    }

    public void sendDataListRequest(StateView stateView, boolean z, int i, final boolean z2) {
        addMapSubscription(this.mApiService.productConfigListService(new RequestParams().getPageListParams(i, 100)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<HJProductEntity>>() {
            /* class com.slzhibo.library.ui.presenter.HJProductConfigPresenter.AnonymousClass1 */

            public void onSuccess(HttpResultPageModel<HJProductEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((IHJProductConfigView) HJProductConfigPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IHJProductConfigView) HJProductConfigPresenter.this.getView()).onDataListFail(z2);
            }
        }, stateView, z));
    }

    public void sendOperationSingleProduct(final int i, final int i2, final HJProductEntity hJProductEntity, List<String> list) {
        addMapSubscription(this.mApiService.productBatchEditService(new RequestParams().getOperationProductParams(i, list)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.HJProductConfigPresenter.AnonymousClass2 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IHJProductConfigView) HJProductConfigPresenter.this.getView()).onOperationSingleProductSuccess(i, i2, hJProductEntity);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IHJProductConfigView) HJProductConfigPresenter.this.getView()).onOperationSingleProductFail(i);
            }
        }, true));
    }

    public void sendOperationBatchProduct(final int i, List<String> list) {
        addMapSubscription(this.mApiService.productBatchEditService(new RequestParams().getOperationProductParams(i, list)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.HJProductConfigPresenter.AnonymousClass3 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IHJProductConfigView) HJProductConfigPresenter.this.getView()).onOperationBatchProductSuccess(i);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IHJProductConfigView) HJProductConfigPresenter.this.getView()).onOperationBatchProductFail(i);
            }
        }, true));
    }
}
