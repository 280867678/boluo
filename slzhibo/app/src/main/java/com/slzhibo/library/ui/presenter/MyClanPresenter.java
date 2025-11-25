package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.MyClanEntity;
import com.slzhibo.library.ui.view.iview.IMyClanView;
import com.slzhibo.library.ui.view.widget.StateView;

/* loaded from: classes10.dex */
public class MyClanPresenter extends BasePresenter<IMyClanView> {
    public MyClanPresenter(Context context, IMyClanView iMyClanView) {
        super(context, iMyClanView);
    }

    public void getDataList(StateView stateView, int i, int i2, boolean z, final boolean z2) {
        addMapSubscription(this.mApiService.getMyClanListService(new RequestParams().getMyClanListParams(i, i2)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<MyClanEntity>>() { // from class: com.slzhibo.library.ui.presenter.MyClanPresenter.1
            public void onSuccess(HttpResultPageModel<MyClanEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((IMyClanView) MyClanPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i3, String str) {
                ((IMyClanView) MyClanPresenter.this.getView()).onDataListFail(z2);
            }
        }, stateView, z));
    }
}
