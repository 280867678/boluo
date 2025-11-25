package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import com.slzhibo.library.ui.view.iview.INobilityOpenRecordView;
import com.slzhibo.library.ui.view.widget.StateView;

/* loaded from: classes10.dex */
public class NobilityOpenRecordPresenter extends BasePresenter<INobilityOpenRecordView> {
    public NobilityOpenRecordPresenter(Context context, INobilityOpenRecordView iNobilityOpenRecordView) {
        super(context, iNobilityOpenRecordView);
    }

    public void getDataList(StateView stateView, int i, boolean z, final boolean z2) {
        addMapSubscription(this.mApiService.getNobilityOpenRecordListService(new RequestParams().getPageListParams(i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<NobilityOpenRecordEntity>>() { // from class: com.slzhibo.library.ui.presenter.NobilityOpenRecordPresenter.1
            public void onSuccess(HttpResultPageModel<NobilityOpenRecordEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((INobilityOpenRecordView) NobilityOpenRecordPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
                ((INobilityOpenRecordView) NobilityOpenRecordPresenter.this.getView()).onDataListFail(z2);
            }
        }, stateView, z));
    }
}
