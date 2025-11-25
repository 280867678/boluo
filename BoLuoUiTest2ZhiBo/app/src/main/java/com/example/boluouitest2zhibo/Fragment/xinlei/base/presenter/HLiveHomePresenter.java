package com.example.boluouitest2zhibo.Fragment.xinlei.base.presenter;



import android.annotation.SuppressLint;
import android.app.Activity;

import com.example.boluouitest2zhibo.Fragment.bus.EventBusHub;
import com.example.boluouitest2zhibo.Fragment.bus.StartupLive;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.LiveManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.base.view.ILiveHomeView;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.BizCallback;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.LiveBizService;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.LiveModelService;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ARouterUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.RouterHub;
import com.jess.arms.integration.EventBusManager;

import com.slzhibo.library.SLLiveSDK;

import org.simple.eventbus.Subscriber;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;

import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;
import timber.log.Timber;

/* loaded from: classes.dex */
public class HLiveHomePresenter {
    private boolean isInitLive = false;
    private ILiveHomeView liveHomeView;
    private Activity mActivity;
    private LiveBizService mLiveBizService;
    private LiveModelService mLiveModelService;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$null$0(Disposable disposable) throws Exception {
    }

    public HLiveHomePresenter(Activity activity, ILiveHomeView iLiveHomeView) {
        this.mActivity = activity;
        this.liveHomeView = iLiveHomeView;
        init();
        EventBusManager.getInstance().register(this);
    }

    private void init() {
        this.mLiveBizService = (LiveBizService) ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_BIZ_SERVICE);
        this.mLiveModelService = (LiveModelService) ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_MODEL_SERVICE);
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return $$Lambda$HLiveHomePresenter$UKSsPqfoeZcBllr9hw7QOAitcA.INSTANCE;
    }

    public void updateLiveConfig() {
        if (LiveManager.getInstance().isEnterOpenLive()) {
            refreshLiveData();
            LiveManager.getInstance().enterLive();
        }
    }

    private void refreshLiveData() {
        LiveManager.getInstance().refreshToken(new BizCallback() { // from class: com.seven.movie.live.mvp.presenter.HLiveHomePresenter.1
            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError() {
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(int i) {
                BizCallback.CC.$default$onError(this, i);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(String str) {
                BizCallback.CC.$default$onError(this, str);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onProgress() {
                BizCallback.CC.$default$onProgress(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onSuccess() {
            }

            @Override
            public void onSuccess(Object o) {
                BizCallback.CC.$default$onSuccess(this, o);
            }

//            @Override // com.seven.movie.commonservice.common.BizCallback
//            public /* synthetic */ void onSuccess(T t) {
//                BizCallback.CC.$default$onSuccess(this, t);
//            }
        });
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.ACCOUNT_CHANGE_TOKEN_ISNOT_USE)
    public void onRefreshData(int i) {
        this.mLiveBizService.clearUserToken();
    }

    @SuppressLint("TimberArgCount")
    @Subscriber(tag = EventBusHub.REFRESH_VIP_BUY_SUCCESS)
    public void onAccountRefresh(boolean z) {
        Timber.Tree tag = Timber.tag("Live");
        tag.i("onAccountRefresh:" + z, new Object[0]);
        SLLiveSDK.getSingleton().onUpdateBalance();
        LiveManager.getInstance().reLogin();
    }

    @Subscriber(tag = StartupLive.EVENT_LIVE_INIT_MESSAGE)
    public void onLiveInit(int i) {
        if (i == 1) {
            this.liveHomeView.showLiveInitLoading();
        } else if (i == 2) {
            this.liveHomeView.hiddenLiveIntLoading();
        }
    }

    public void onDestroy() {
        EventBusManager.getInstance().unregister(this);
    }
}
























final /* synthetic */ class $$Lambda$HLiveHomePresenter$UKSsPqfoeZcBllr9hw7QOAitcA implements ObservableTransformer {
    public static final /* synthetic */ $$Lambda$HLiveHomePresenter$UKSsPqfoeZcBllr9hw7QOAitcA INSTANCE = new $$Lambda$HLiveHomePresenter$UKSsPqfoeZcBllr9hw7QOAitcA();

    private /* synthetic */ $$Lambda$HLiveHomePresenter$UKSsPqfoeZcBllr9hw7QOAitcA() {
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource apply(Observable observable) {
        ObservableSource observeOn;
        observeOn = observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(2, 2)).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe($$Lambda$HLiveHomePresenter$LD_2rTmpMFZ_fqu5RoF8n3Fwo8.INSTANCE).observeOn(AndroidSchedulers.mainThread());
        return observeOn;
    }
}



/* compiled from: lambda */
/* renamed from: com.seven.movie.live.mvp.presenter.-$$Lambda$HLiveHomePresenter$LD_2rTmpMFZ_fq-u5RoF8n3Fwo8  reason: invalid class name */
/* loaded from: classes13.dex */
final /* synthetic */ class $$Lambda$HLiveHomePresenter$LD_2rTmpMFZ_fqu5RoF8n3Fwo8 implements Consumer {
    public static final /* synthetic */ $$Lambda$HLiveHomePresenter$LD_2rTmpMFZ_fqu5RoF8n3Fwo8 INSTANCE = new $$Lambda$HLiveHomePresenter$LD_2rTmpMFZ_fqu5RoF8n3Fwo8();

    private /* synthetic */ $$Lambda$HLiveHomePresenter$LD_2rTmpMFZ_fqu5RoF8n3Fwo8() {
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        try {
            HLiveHomePresenter.lambda$null$0((Disposable) obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
