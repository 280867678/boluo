package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.view.iview.IUserGradeView;
import com.slzhibo.library.ui.view.widget.StateView;

public class UserGradePresenter extends BasePresenter<IUserGradeView> {
    public UserGradePresenter(Context context, IUserGradeView iUserGradeView) {
        super(context, iUserGradeView);
    }

    public void getData(StateView stateView, boolean z) {
        addMapSubscription(this.mApiService.getUserInfoService(new RequestParams().getUserIdByIdParams()), new HttpRxObserver(getContext(), new ResultCallBack<UserEntity>() {
            /* class com.slzhibo.library.ui.presenter.UserGradePresenter.AnonymousClass1 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(UserEntity userEntity) {
                if (userEntity != null) {
                    ((IUserGradeView) UserGradePresenter.this.getView()).onDataSuccess(userEntity);
                }
            }
        }, stateView, z));
    }
}
