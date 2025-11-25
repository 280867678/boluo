package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.MessageDetailEntity;
import com.slzhibo.library.model.MyLiveEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.view.iview.IMyLiveView;
import com.slzhibo.library.ui.view.widget.StateView;

public class MyLivePresenter extends BasePresenter<IMyLiveView> {
    public MyLivePresenter(Context context, IMyLiveView iMyLiveView) {
        super(context, iMyLiveView);
    }

    public void initData(StateView stateView, boolean z) {
        addMapSubscription(this.mApiService.getMyLiveInitDataService(new RequestParams().getUserIdParams()), new HttpRxObserver(getContext(), new ResultCallBack<MyLiveEntity>() {
            /* class com.slzhibo.library.ui.presenter.MyLivePresenter.AnonymousClass1 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(MyLiveEntity myLiveEntity) {
                ((IMyLiveView) MyLivePresenter.this.getView()).onDataSuccess(myLiveEntity);
            }
        }, stateView, z));
    }

    public void onAnchorAuth() {
        addMapSubscription(this.mApiService.getAnchorAuthService(new RequestParams().getUserIdParams()), new HttpRxObserver(getContext(), new ResultCallBack<AnchorEntity>() {
            /* class com.slzhibo.library.ui.presenter.MyLivePresenter.AnonymousClass2 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    ((IMyLiveView) MyLivePresenter.this.getView()).onAnchorAuthSuccess(anchorEntity);
                }
            }
        }, true));
    }

    public void getUserGradeData() {
        addMapSubscription(this.mApiService.getUserInfoService(new RequestParams().getUserIdByIdParams()), new HttpRxObserver(getContext(), new ResultCallBack<UserEntity>() {
            /* class com.slzhibo.library.ui.presenter.MyLivePresenter.AnonymousClass3 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(UserEntity userEntity) {
                if (userEntity != null) {
                    ((IMyLiveView) MyLivePresenter.this.getView()).onUserGradeSuccess(userEntity);
                }
            }
        }));
    }

    public void getAnchorGradeData() {
        addMapSubscription(this.mApiService.getAnchorInfoService(new RequestParams().getUserIdByIdParams()), new HttpRxObserver(getContext(), new ResultCallBack<AnchorEntity>() {
            /* class com.slzhibo.library.ui.presenter.MyLivePresenter.AnonymousClass4 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    ((IMyLiveView) MyLivePresenter.this.getView()).onAnchorGradeSuccess(anchorEntity);
                }
            }
        }));
    }

    public void getLiveHelperAppConfig() {
        addMapSubscription(this.mApiService.getStartLiveAppConfigService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<LiveHelperAppConfigEntity>() {
            /* class com.slzhibo.library.ui.presenter.MyLivePresenter.AnonymousClass5 */

            public void onSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
                ((IMyLiveView) MyLivePresenter.this.getView()).onLiveHelperAppConfigSuccess(liveHelperAppConfigEntity);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IMyLiveView) MyLivePresenter.this.getView()).onLiveHelperAppConfigFail();
            }
        }));
    }

    public void getUnReadFlag(boolean z, ResultCallBack<MessageDetailEntity> resultCallBack) {
        if (z) {
            addMapSubscription(this.mApiService.getWinningUnReadService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), resultCallBack));
        } else {
            addMapSubscription(this.mApiService.getSendPrizeUnReadService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), resultCallBack));
        }
    }

    public void onSendLiveShelfInfo(ResultCallBack<HJShopEntity> resultCallBack, boolean z) {
        addMapSubscription(this.mApiService.isOpenShopService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), (ResultCallBack) resultCallBack, false, z));
    }
}
