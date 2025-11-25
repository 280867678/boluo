package com.slzhibo.library.ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.LiveAdEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.iview.IHomeAllView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

/* loaded from: classes3.dex */
public class HomeAllPresenter extends BasePresenter<IHomeAllView> {
    public HomeAllPresenter(Context context, IHomeAllView iHomeAllView) {
        super(context, iHomeAllView);
    }

    public void getLiveList(StateView stateView, int i, boolean z, final boolean z2, LifecycleTransformer lifecycleTransformer) {
        this.mApiService.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i)).map(new ServerResultFunction<HttpResultPageModel<LiveAdEntity>>(this) { // from class: com.slzhibo.library.ui.presenter.HomeAllPresenter.2
        }).flatMap($$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE.INSTANCE).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() { // from class: com.slzhibo.library.ui.presenter.HomeAllPresenter.1
            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                if (!HomeAllPresenter.this.isViewNull() && httpResultPageModel != null) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, false, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
                if (!HomeAllPresenter.this.isViewNull()) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListFail(z2);
                }
            }
        }, stateView, z, false));
    }

    public void getLiveListFirst(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            initLiveListFirst(stateView, i, z, z2, lifecycleTransformer);
            return;
        }
        if (stateView != null && z) {
            stateView.showLoading();
        }
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(getContext(), "5", new AnonymousClass3(stateView, i, z, z2, lifecycleTransformer));
        }
    }

    /* renamed from: com.slzhibo.library.ui.presenter.HomeAllPresenter$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass3 implements SLLiveSDK.OnAdvChannelCallbackListener {
        final /* synthetic */ boolean val$isDownRefresh;
        final /* synthetic */ boolean val$isShow;
        final /* synthetic */ LifecycleTransformer val$lifecycleTransformer;
        final /* synthetic */ int val$pageNum;
        final /* synthetic */ StateView val$stateLayout;

        AnonymousClass3(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
            this.val$stateLayout = stateView;
            this.val$pageNum = i;
            this.val$isShow = z;
            this.val$isDownRefresh = z2;
            this.val$lifecycleTransformer = lifecycleTransformer;
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataSuccess(Context context, String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    HomeAllPresenter.this.initLiveListFirst(this.val$stateLayout, this.val$pageNum, this.val$isShow, this.val$isDownRefresh, this.val$lifecycleTransformer);
                    return;
                }
                List list = (List) GsonUtils.fromJson(str, new TypeToken<List<BannerEntity>>(this) { // from class: com.slzhibo.library.ui.presenter.HomeAllPresenter.3.1
                }.getType());
                if (list != null && !list.isEmpty()) {
                    HomeAllPresenter.this.initObservableZip(this.val$stateLayout, this.val$isShow, this.val$isDownRefresh, ((BasePresenter) HomeAllPresenter.this).mApiService.getV03AllListService(new RequestParams().getAdvChannelPageListParams(this.val$pageNum)).map(new ServerResultFunction<HttpResultPageModel<LiveAdEntity>>(this) { // from class: com.slzhibo.library.ui.presenter.HomeAllPresenter.3.2
                    }).flatMap($$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0.INSTANCE).onErrorResumeNext(new HttpResultFunction()), Observable.just(list), this.val$lifecycleTransformer);
                    return;
                }
                HomeAllPresenter.this.initLiveListFirst(this.val$stateLayout, this.val$pageNum, this.val$isShow, this.val$isDownRefresh, this.val$lifecycleTransformer);
            } catch (Exception unused) {
                HomeAllPresenter.this.initLiveListFirst(this.val$stateLayout, this.val$pageNum, this.val$isShow, this.val$isDownRefresh, this.val$lifecycleTransformer);
            }
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataFail(int i, String str) {
            HomeAllPresenter.this.initLiveListFirst(this.val$stateLayout, this.val$pageNum, this.val$isShow, this.val$isDownRefresh, this.val$lifecycleTransformer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initLiveListFirst(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        Observable<List<BannerEntity>> observable;
        Observable<HttpResultPageModel<LiveEntity>> onErrorResumeNext = this.mApiService.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i)).map(new ServerResultFunction<HttpResultPageModel<LiveAdEntity>>(this) { // from class: com.slzhibo.library.ui.presenter.HomeAllPresenter.4
        }).flatMap($$Lambda$HomeAllPresenter$DMPAt0oGQ2woIIbWFpAi5JTmc.INSTANCE).onErrorResumeNext(new HttpResultFunction());
        if (CacheUtils.isBannerListByCacheDisk("5")) {
            observable = Observable.just(CacheUtils.getBannerListByCacheDisk("5"));
        } else {
            observable = this.mApiService.getBannerListService(new RequestParams().getBannerListParams("5")).map(new ServerResultFunction<List<BannerEntity>>(this) { // from class: com.slzhibo.library.ui.presenter.HomeAllPresenter.5
            }).onErrorResumeNext(new HttpResultFunction());
        }
        initObservableZip(stateView, z, z2, onErrorResumeNext, observable, lifecycleTransformer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initObservableZip(StateView stateView, boolean z, final boolean z2, Observable<HttpResultPageModel<LiveEntity>> observable, Observable<List<BannerEntity>> observable2, LifecycleTransformer lifecycleTransformer) {
        Observable.zip(observable, observable2, $$Lambda$HomeAllPresenter$i3y4UUEzegyLlBX0lqRC0zlDsLI.INSTANCE).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() { // from class: com.slzhibo.library.ui.presenter.HomeAllPresenter.6
            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                if (!HomeAllPresenter.this.isViewNull() && httpResultPageModel != null) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isHasBanner, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (!HomeAllPresenter.this.isViewNull()) {
                    ((IHomeAllView) HomeAllPresenter.this.getView()).onDataListFail(z2);
                }
            }
        }, stateView, z, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ HttpResultPageModel lambda$initObservableZip$2(HttpResultPageModel httpResultPageModel, List list) throws Exception {
        if (list == null || list.isEmpty()) {
            httpResultPageModel.isHasBanner = false;
            return httpResultPageModel;
        }
        httpResultPageModel.isHasBanner = false;
        List<T> list2 = httpResultPageModel.dataList;
        if (list2 != 0 && list2.size() >= 6) {
            httpResultPageModel.isHasBanner = true;
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.itemType = 2;
            liveEntity.bannerList = list;
            list2.add(6, liveEntity);
            CacheUtils.saveBannerListByCacheDisk("5", list);
        }
        return httpResultPageModel;
    }
}
