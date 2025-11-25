package com.slzhibo.library.ui.presenter;

import android.annotation.SuppressLint;
import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.model.HJProductPreUploadEntity;
import com.slzhibo.library.ui.view.iview.IProductContentView;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.UriUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;

public class ProductContentPresenter extends BasePresenter<IProductContentView> {
    private CompositeDisposable compositeDisposable;

    public ProductContentPresenter(Context context, IProductContentView iProductContentView) {
        super(context, iProductContentView);
        if (this.compositeDisposable == null) {
            this.compositeDisposable = new CompositeDisposable();
        }
    }

    public void clearCompositeDisposable() {
        CompositeDisposable compositeDisposable2 = this.compositeDisposable;
        if (compositeDisposable2 != null) {
            compositeDisposable2.clear();
        }
    }

    public void compositeDisposableAdd(Disposable disposable) {
        CompositeDisposable compositeDisposable2 = this.compositeDisposable;
        if (compositeDisposable2 != null) {
            compositeDisposable2.add(disposable);
        }
    }

    public void getProductKey() {
        this.mApiService.productKeyService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<HJProductKeyEntity>() {
            /* class com.slzhibo.library.ui.presenter.ProductContentPresenter.AnonymousClass2 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<HJProductKeyEntity>(getContext(), false) {
            /* class com.slzhibo.library.ui.presenter.ProductContentPresenter.AnonymousClass1 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                ProductContentPresenter.this.compositeDisposableAdd(disposable);
            }

            public void accept(HJProductKeyEntity hJProductKeyEntity) {
                ((IProductContentView) ProductContentPresenter.this.getView()).onProductKeySuccess(hJProductKeyEntity);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                ((IProductContentView) ProductContentPresenter.this.getView()).onProductKeyFail();
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public void preUpload(HJProductContentEntity hJProductContentEntity) {
        Observable.just(hJProductContentEntity).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new Consumer<HJProductContentEntity>() { // from class: com.slzhibo.library.ui.presenter.ProductContentPresenter.3
            public void accept(final HJProductContentEntity hJProductContentEntity2) throws IOException {
                final File uri2File = UriUtils.uri2File(hJProductContentEntity2.getUri());
                ( ProductContentPresenter.this).mApiService.productPreUploadService(new RequestParams().getProductPreUploadParam(uri2File.getName(), FileUtils.getFileMD5ToString(uri2File))).map(new ServerResultFunction<HJProductPreUploadEntity>() { // from class: com.slzhibo.library.ui.presenter.ProductContentPresenter.3.2
                }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<HJProductPreUploadEntity>(ProductContentPresenter.this.getContext(), false) { // from class: com.slzhibo.library.ui.presenter.ProductContentPresenter.3.1
                    @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
                    public void onSubscribe(Disposable disposable) {
                        super.onSubscribe(disposable);
                        ProductContentPresenter.this.compositeDisposableAdd(disposable);
                    }

                    public void accept(HJProductPreUploadEntity hJProductPreUploadEntity) {
                        HJProductContentEntity hJProductContentEntity3 = hJProductContentEntity2;
                        hJProductContentEntity3.objectKey = hJProductPreUploadEntity.objectKey;
                        hJProductContentEntity3.bucket = hJProductPreUploadEntity.bucket;
                        hJProductContentEntity3.uploadId = hJProductPreUploadEntity.uploadId;
                        hJProductContentEntity3.onLineStatus = hJProductPreUploadEntity.uploadStatus;
                        ((IProductContentView) ProductContentPresenter.this.getView()).onPreUploadSuccess(hJProductContentEntity2, uri2File);
                    }

                    @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                    public void onError(int i, String str) {
                        ((IProductContentView) ProductContentPresenter.this.getView()).onPreUploadFail(hJProductContentEntity2);
                    }
                });
            }
        });
    }

    public void uploadComplete(final HJProductContentEntity hJProductContentEntity) {
        this.mApiService.productUploadCompleteService(new RequestParams().getProductUploadCompleteParam(hJProductContentEntity.uploadId, String.valueOf(hJProductContentEntity.duration / 1000), String.valueOf(hJProductContentEntity.fileSize))).map(new ServerResultFunction<Object>() { // from class: com.slzhibo.library.ui.presenter.ProductContentPresenter.5
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) { // from class: com.slzhibo.library.ui.presenter.ProductContentPresenter.4
            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                ProductContentPresenter.this.compositeDisposableAdd(disposable);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                HJProductContentEntity hJProductContentEntity2 = hJProductContentEntity;
                hJProductContentEntity2.isUploadComplete = true;
                hJProductContentEntity2.uploadStatus = 9;
                ((IProductContentView) ProductContentPresenter.this.getView()).onUploadComplete(hJProductContentEntity);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                HJProductContentEntity hJProductContentEntity2 = hJProductContentEntity;
                hJProductContentEntity2.isUploadComplete = false;
                hJProductContentEntity2.uploadStatus = 10;
                ((IProductContentView) ProductContentPresenter.this.getView()).onUploadCompleteFail(hJProductContentEntity);
            }
        });
    }

    public void getOnLineProductList(int i, String str, final boolean z) {
        addMapSubscription(this.mApiService.getOnLineProductListService(new RequestParams().getOnLineProductListParams(i, str)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<HJProductContentEntity>>() {
            /* class com.slzhibo.library.ui.presenter.ProductContentPresenter.AnonymousClass6 */

            public void onSuccess(HttpResultPageModel<HJProductContentEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((IProductContentView) ProductContentPresenter.this.getView()).onLineListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IProductContentView) ProductContentPresenter.this.getView()).onLineListFail();
            }
        }));
    }
}
