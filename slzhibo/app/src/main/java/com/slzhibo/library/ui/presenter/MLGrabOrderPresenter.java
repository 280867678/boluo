package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MLGrabOrderEntity;
import com.slzhibo.library.ui.view.iview.IMLGrabOrderView;
import com.slzhibo.library.ui.view.widget.StateView;

/* loaded from: classes10.dex */
public class MLGrabOrderPresenter extends BasePresenter<IMLGrabOrderView> {
    public MLGrabOrderPresenter(Context context, IMLGrabOrderView iMLGrabOrderView) {
        super(context, iMLGrabOrderView);
    }

    public void sendDataListRequest(StateView stateView, boolean z) {
        addMapSubscription(this.mApiService.getMLGrabOrderListService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<MLGrabOrderEntity>() { // from class: com.slzhibo.library.ui.presenter.MLGrabOrderPresenter.1
            public void onSuccess(MLGrabOrderEntity mLGrabOrderEntity) {
                ((IMLGrabOrderView) MLGrabOrderPresenter.this.getView()).onDataListSuccess(mLGrabOrderEntity);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IMLGrabOrderView) MLGrabOrderPresenter.this.getView()).onDataListFail();
            }
        }, stateView, z));
    }
}
