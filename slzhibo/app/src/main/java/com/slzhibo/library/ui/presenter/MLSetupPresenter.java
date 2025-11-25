package com.slzhibo.library.ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.model.MLSettingInfoEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.view.iview.IMLSetupView;
import com.slzhibo.library.utils.AppUtils;
import io.reactivex.disposables.Disposable;
import java.io.File;

/* loaded from: classes10.dex */
public class MLSetupPresenter extends BasePresenter<IMLSetupView> {
    public MLSetupPresenter(Context context, IMLSetupView iMLSetupView) {
        super(context, iMLSetupView);
    }

    public void sendDataDetailRequest() {
        addMapSubscription(this.mApiService.getMLSettingInfoService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBackImpl<MLSettingInfoEntity>() { // from class: com.slzhibo.library.ui.presenter.MLSetupPresenter.1
            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                MLSetupPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void onSuccess(MLSettingInfoEntity mLSettingInfoEntity) {
                if (mLSettingInfoEntity != null) {
                    ((IMLSetupView) MLSetupPresenter.this.getView()).onDataDetailSuccess(mLSettingInfoEntity);
                }
            }
        }));
    }

    public void sendUpdateSettingInfoRequest(String str, final String str2, final String str3, String str4, final String str5) {
        boolean isEmpty = TextUtils.isEmpty(str);
        if (!TextUtils.isEmpty(str5)) {
            isEmpty = false;
        }
        addMapSubscription(this.mApiService.getMLUpdateSettingInfoService(new RequestParams().getMLSettingParams(str, str2, str3, str4, str5)), new HttpRxObserver(getContext(), new ResultCallBackImpl<Object>() { // from class: com.slzhibo.library.ui.presenter.MLSetupPresenter.2
            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str6) {
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                MLSetupPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str5)) {
                    ((IMLSetupView) MLSetupPresenter.this.getView()).onUpdateSettingInfoSuccess();
                }
            }
        }, isEmpty));
    }

    public void sendAddSettingInfoRequest(String str, String str2, String str3, String str4) {
        addMapSubscription(this.mApiService.getMLAddSettingInfoService(new RequestParams().getMLAddSettingParams(str, str2, str3, str4)), new HttpRxObserver(getContext(), new ResultCallBackImpl<Object>() { // from class: com.slzhibo.library.ui.presenter.MLSetupPresenter.3
            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str5) {
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                MLSetupPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IMLSetupView) MLSetupPresenter.this.getView()).onSubmitAuthSuccess();
            }
        }, true));
    }

    public void sendUploadAvatarImgRequest(File file) {
        addMapSubscription(this.mApiService.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(file)), new HttpRxObserver(getContext(), new ResultCallBackImpl<UploadFileEntity>() { // from class: com.slzhibo.library.ui.presenter.MLSetupPresenter.4
            @Override // com.slzhibo.library.http.ResultCallBackImpl
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                MLSetupPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void onSuccess(UploadFileEntity uploadFileEntity) {
                if (uploadFileEntity != null) {
                    ((IMLSetupView) MLSetupPresenter.this.getView()).onUploadAvatarImgSuccess(uploadFileEntity);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IMLSetupView) MLSetupPresenter.this.getView()).onUploadAvatarImgFail();
            }
        }, true));
    }

    public void sendMLAuthStatusRequest() {
        if (isApiService()) {
            addMapSubscription(this.mApiService.getMLAuthStatusService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<MLSettingInfoEntity>() { // from class: com.slzhibo.library.ui.presenter.MLSetupPresenter.5
                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                }

                public void onSuccess(MLSettingInfoEntity mLSettingInfoEntity) {
                    if (mLSettingInfoEntity != null) {
                        ((IMLSetupView) MLSetupPresenter.this.getView()).onMLAuthStatusSuccess(mLSettingInfoEntity);
                    }
                }
            }));
        }
    }

    public void sendDeleteRejectStatusRequest() {
        if (isApiService()) {
            addMapSubscription(this.mApiService.getMLDeleteRejectStatusService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<Object>() { // from class: com.slzhibo.library.ui.presenter.MLSetupPresenter.6
                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                }
            }));
        }
    }
}
