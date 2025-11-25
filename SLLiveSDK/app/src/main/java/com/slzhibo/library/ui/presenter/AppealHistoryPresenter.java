package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.ui.view.iview.IAppealListView;
import com.slzhibo.library.ui.view.widget.StateView;

public class AppealHistoryPresenter extends BasePresenter<IAppealListView> {
    public AppealHistoryPresenter(Context context, IAppealListView iAppealListView) {
        super(context, iAppealListView);
    }

    public void getDataList(StateView stateView, int i, boolean z, final boolean z2) {
        addMapSubscription(this.mApiService.getAppealListService(new RequestParams().getPageListParams(i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<AppealHistoryEntity>>() {
            /* class com.slzhibo.library.ui.presenter.AppealHistoryPresenter.AnonymousClass1 */

            public void onSuccess(HttpResultPageModel<AppealHistoryEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((IAppealListView) AppealHistoryPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IAppealListView) AppealHistoryPresenter.this.getView()).onDataListFail(z2);
            }
        }, stateView, z));
    }
}
