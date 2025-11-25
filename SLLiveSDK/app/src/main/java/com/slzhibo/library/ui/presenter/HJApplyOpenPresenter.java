package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.ui.view.iview.IHJApplyOpenView;
import com.slzhibo.library.ui.view.widget.StateView;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;

public class HJApplyOpenPresenter extends BasePresenter<IHJApplyOpenView> {
    public HJApplyOpenPresenter(Context context, IHJApplyOpenView iHJApplyOpenView) {
        super(context, iHJApplyOpenView);
    }

    public void sendShopAuthInfoRequest(StateView stateView, boolean z) {
        Observable.zip(this.mApiService.shopAuthInfoService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<HJShopEntity>() {
            /* class com.slzhibo.library.ui.presenter.HJApplyOpenPresenter.AnonymousClass1 */
        }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.shopApplyRecordService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<HJShopEntity>() {
            /* class com.slzhibo.library.ui.presenter.HJApplyOpenPresenter.AnonymousClass2 */
        }).onErrorResumeNext(new HttpResultFunction()), new BiFunction<HJShopEntity, HJShopEntity, HJShopEntity>() {
            /* class com.slzhibo.library.ui.presenter.HJApplyOpenPresenter.AnonymousClass3 */

            public HJShopEntity apply(HJShopEntity hJShopEntity, HJShopEntity hJShopEntity2) throws Exception {
                if (hJShopEntity == null || hJShopEntity2 == null) {
                    return new HJShopEntity();
                }
                hJShopEntity.id = hJShopEntity2.id;
                hJShopEntity.status = hJShopEntity2.status;
                return hJShopEntity;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), new ResultCallBackImpl<HJShopEntity>() {
            /* class com.slzhibo.library.ui.presenter.HJApplyOpenPresenter.AnonymousClass4 */

            @Override // com.slzhibo.library.http.ResultCallBackImpl
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                HJApplyOpenPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void onSuccess(HJShopEntity hJShopEntity) {
                if (!HJApplyOpenPresenter.this.isViewNull() && hJShopEntity != null && !HJApplyOpenPresenter.this.isViewNull()) {
                    ((IHJApplyOpenView) HJApplyOpenPresenter.this.getView()).onShopAuthInfoSuccess(hJShopEntity);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (!HJApplyOpenPresenter.this.isViewNull()) {
                    ((IHJApplyOpenView) HJApplyOpenPresenter.this.getView()).onShopAuthInfoFail();
                }
            }
        }, stateView, z));
    }

    public void sendApplyOpenShopRequest() {
        addMapSubscription(this.mApiService.openShopApplyService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.HJApplyOpenPresenter.AnonymousClass5 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IHJApplyOpenView) HJApplyOpenPresenter.this.getView()).onApplyOpenSuccess();
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IHJApplyOpenView) HJApplyOpenPresenter.this.getView()).onApplyOpenFail();
            }
        }, true));
    }
}
