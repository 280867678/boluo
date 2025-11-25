package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.ui.view.iview.IHouseSettingView;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.List;

public class HouseSettingPresenter extends BasePresenter<IHouseSettingView> {
    public HouseSettingPresenter(Context context, IHouseSettingView iHouseSettingView) {
        super(context, iHouseSettingView);
    }

    public void getDataList(StateView stateView, boolean z, String str, int i, boolean z2, final boolean z3) {
        if (z) {
            getSearchUsersList(stateView, str, z2);
        } else {
            addMapSubscription(this.mApiService.getHouseListService(new RequestParams().getAnchorIdParams(i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<BannedEntity>>() {
                /* class com.slzhibo.library.ui.presenter.HouseSettingPresenter.AnonymousClass1 */

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                }

                public void onSuccess(HttpResultPageModel<BannedEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IHouseSettingView) HouseSettingPresenter.this.getView()).onDataListSuccess(httpResultPageModel.totalRowsCount, httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z3);
                    }
                }
            }, stateView, z2));
        }
    }

    public void getSearchUsersList(StateView stateView, String str, boolean z) {
        addMapSubscription(this.mApiService.getSearchUserListService(new RequestParams().getSearchUsersParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<List<BannedEntity>>() {
            /* class com.slzhibo.library.ui.presenter.HouseSettingPresenter.AnonymousClass2 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(List<BannedEntity> list) {
                ((IHouseSettingView) HouseSettingPresenter.this.getView()).onSearchDataListSuccess(list);
            }
        }, stateView, z));
    }

    public void houseSetting(String str, int i, final int i2, final BannedEntity bannedEntity) {
        addMapSubscription(this.mApiService.getHouseManagerSetService(new RequestParams().getHouseSettingParams(str, i)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.HouseSettingPresenter.AnonymousClass3 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IHouseSettingView) HouseSettingPresenter.this.getView()).onHouseSettingSuccess(i2, bannedEntity);
            }
        }, true));
    }
}
