package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.view.iview.ICarMallDetailView;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

public class CarMallDetailPresenter extends BasePresenter<ICarMallDetailView> {
    public CarMallDetailPresenter(Context context, ICarMallDetailView iCarMallDetailView) {
        super(context, iCarMallDetailView);
    }

    public void getUserOver() {
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<MyAccountEntity>() {
            /* class com.slzhibo.library.ui.presenter.CarMallDetailPresenter.AnonymousClass2 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<MyAccountEntity>() {
            /* class com.slzhibo.library.ui.presenter.CarMallDetailPresenter.AnonymousClass1 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                CarMallDetailPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void accept(MyAccountEntity myAccountEntity) {
                if (!CarMallDetailPresenter.this.isViewNull()) {
                    if (myAccountEntity == null) {
                        ((ICarMallDetailView) CarMallDetailPresenter.this.getView()).onUserOverFail();
                    } else {
                        ((ICarMallDetailView) CarMallDetailPresenter.this.getView()).onUserOverSuccess(myAccountEntity.getAccountBalance());
                    }
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                if (!CarMallDetailPresenter.this.isViewNull()) {
                    ((ICarMallDetailView) CarMallDetailPresenter.this.getView()).onUserOverFail();
                }
            }
        });
    }

    public void buyCar(String str, final String str2, final String str3) {
        addMapSubscription(this.mApiService.getBuyCarService(new RequestParams().getBuyCarParams(str, str2, str3)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.CarMallDetailPresenter.AnonymousClass3 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                if (obj != null) {
                    ((ICarMallDetailView) CarMallDetailPresenter.this.getView()).onBuyCarSuccess(str2, str3);
                }
            }
        }, true));
    }
}
