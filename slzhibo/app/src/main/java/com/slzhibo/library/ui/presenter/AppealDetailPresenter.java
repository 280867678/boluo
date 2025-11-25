package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AppealInfoEntity;
import com.slzhibo.library.ui.view.iview.IAppealInfoView;
import com.slzhibo.library.ui.view.widget.StateView;

/* loaded from: classes10.dex */
public class AppealDetailPresenter extends BasePresenter<IAppealInfoView> {
    public AppealDetailPresenter(Context context, IAppealInfoView iAppealInfoView) {
        super(context, iAppealInfoView);
    }

    public void getAppealInfo(StateView stateView, String str, boolean z) {
        addMapSubscription(this.mApiService.getAppealInfoService(new RequestParams().getAppealInfoParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<AppealInfoEntity>() { // from class: com.slzhibo.library.ui.presenter.AppealDetailPresenter.1
            public void onSuccess(AppealInfoEntity appealInfoEntity) {
                ((IAppealInfoView) AppealDetailPresenter.this.getView()).onGetAppealInfoSuccess(appealInfoEntity);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str2) {
                ((IAppealInfoView) AppealDetailPresenter.this.getView()).onGetAppealInfoFailure(i, str2);
            }
        }, stateView, z));
    }

    public void cancelAppeal(String str) {
        addMapSubscription(this.mApiService.cancelAppealInfoService(new RequestParams().getAppealInfoParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() { // from class: com.slzhibo.library.ui.presenter.AppealDetailPresenter.2
            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IAppealInfoView) AppealDetailPresenter.this.getView()).onCancelAppealSuccess();
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str2) {
                ((IAppealInfoView) AppealDetailPresenter.this.getView()).onCancelAppealFailure();
            }
        }));
    }
}
