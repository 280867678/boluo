package com.slzhibo.library;

import android.app.Application;
import android.content.Context;
import android.net.http.HttpResponseCache;
import android.text.TextUtils;

//
//import android.app.Activity;
//import android.app.Application;
//import android.content.Context;
//import android.content.Intent;
//import android.net.http.HttpResponseCache;
//import android.support.p001v4.app.FragmentActivity;
//import android.support.p001v4.app.FragmentManager;
//import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.http.utils.EncryptUtil;
//import com.slzhibo.library.http.utils.RetryWithDelayUtils;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.AppLiveItemEntity;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveStatusEntity;
import com.slzhibo.library.model.SysParamsInfoEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.LogoutEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
//import com.slzhibo.library.model.p017db.ActivityDBEntity;
//import com.slzhibo.library.ui.activity.home.FastAuthLoginActivity;
//import com.slzhibo.library.ui.activity.home.RankingNewActivity;
//import com.slzhibo.library.ui.activity.mylive.MyLiveActivity;
//import com.slzhibo.library.ui.interfaces.OnAppRankingCallback;
//import com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
//import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.litepal.LitePal;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.ResponseBody;
import com.blankj.utilcode.util.SPUtils;
//import com.slzhibo.library.C4783c;
//import com.slzhibo.library.download.GiftDownLoadManager;
//import com.slzhibo.library.download.NobilityDownLoadManager;
//import com.slzhibo.library.download.ResHotLoadManager;
//import com.slzhibo.library.http.StatisticsApiRetrofit;
//import com.slzhibo.library.ui.view.task.TaskBoxUtils;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupSDK;
import com.slzhibo.library.utils.C5970b0;
import com.slzhibo.library.utils.CommonTransferUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.LogEventUtils;
//import com.slzhibo.library.utils.SensorsDataAPIUtils;
import com.slzhibo.library.utils.live.LiveManagerUtils;
//import com.p475x.p476a.p477a.C6112i;
import com.youdao.sdk.app.YouDaoApplication;

import org.greenrobot.eventbus.EventBus;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.Observer;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.android.schedulers.AndroidSchedulers;

public class SLLiveSDK {
    public String ADV_CHANNEL_ID;
    public String ADV_CHANNEL_TYPE;
    public String API_URL;
    public String APP_ID;
    public String APP_KEY;
    public String APP_NAME;
    public String CUSTOMIZE_GAME;
    public String DATA_REPORT_CONFIG_URL;
    public String DATA_REPORT_URL;
    public String GAME_CHANNEL;
    public String IMG_DOWN_URL;
    public String IMG_UP_URL;
    public String YOUDAO_KEY;
    public Application application;
    public boolean isEnableNewYearSkin;
    public SLLiveSDKCallbackListener sdkCallbackListener;

    /* loaded from: classes2.dex */
    public interface LiveSDKLoginCallbackListener {
        void onLoginFailListener(Context context);

        void onLoginSuccessListener(Context context);
    }

    /* loaded from: classes2.dex */
    public interface LiveSDKLogoutCallbackListener {
        void onLogoutFailListener(Context context);

        void onLogoutSuccessListener(Context context);
    }

    /* loaded from: classes2.dex */
    public interface OnAdvChannelCallbackListener {
        void onAdvDataFail(int i, String str);

        void onAdvDataSuccess(Context context, String str);
    }

    /* loaded from: classes2.dex */
    public interface OnCommonCallbackListener {
        void onDataFail(Throwable th, int i);

        void onDataSuccess(Context context, Object obj);
    }

    /* loaded from: classes2.dex */
    public interface OnLiveStatusCallbackListener {
        void onLiveStatusFail(int i, String str);

        void onLiveStatusSuccess(Context context, LiveStatusEntity liveStatusEntity);
    }

    /* loaded from: classes2.dex */
    public interface SLLiveSDKCallbackListener {
        void onAdClickListener(Context context, String str);

        void onAdvChannelHitsListener(Context context, String str, String str2);

        void onAdvChannelListener(Context context, String str, OnAdvChannelCallbackListener onAdvChannelCallbackListener);

        void onAdvChannelLiveNoticeListener(Context context, OnAdvChannelCallbackListener onAdvChannelCallbackListener);

        void onAppCommonCallbackListener(Context context, int i, OnCommonCallbackListener onCommonCallbackListener);

        boolean onEnterLivePermissionListener(Context context, int i);

        void onGiftRechargeListener(Context context);

        void onIncomeWithdrawalListener(Context context);

        void onLiveGameJSListener(Context context, String str);

        void onLoginListener(Context context);

        void onScoreListener(Context context);

        void onUserHomepageListener(Context context, UserEntity userEntity);

        void onUserOfflineListener(Context context);
    }

    /* loaded from: classes2.dex */
    public static class SingletonHolder {
        public static final SLLiveSDK INSTANCE = new SLLiveSDK();
    }
//NumberUtils
    public static SLLiveSDK getSingleton() {
        return SingletonHolder.INSTANCE;
    }
    //NumberUtils
    public Application getApplication() {
        return this.application;
    }


//HttpUtil
    public void loginSDK(final Context context, final LiveSDKLoginCallbackListener liveSDKLoginCallbackListener) {
        if (context != null && AppUtils.isApiService()) {
            LogEventUtils.m1159d();
            ApiRetrofit.getInstance().getApiService().getSdkLoginService(new RequestParams().getSDKLoginParams()).map(new ServerResultFunction<UserEntity>() { // from class: com.slzhibo.library.SLLiveSDK.6
            }).onErrorResumeNext(new HttpResultFunction<UserEntity>() { // from class: com.slzhibo.library.SLLiveSDK.5
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Observer) new HttpRxObserver(context, new ResultCallBack<UserEntity>() { // from class: com.slzhibo.library.SLLiveSDK.4
                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                    UserInfoManager.getInstance().setToken(null);
                    UserInfoManager.getInstance().setUserId(null);
                    UserInfoManager.getInstance().setNobilityType(-1);
                    LiveSDKLoginCallbackListener liveSDKLoginCallbackListener2 = liveSDKLoginCallbackListener;
                    if (liveSDKLoginCallbackListener2 != null) {
                        liveSDKLoginCallbackListener2.onLoginFailListener(context);
                    }
                }

                public void onSuccess(UserEntity userEntity) {
                    if (userEntity != null) {
                        UserInfoManager.getInstance().setToken(userEntity.getToken());
                        UserInfoManager.getInstance().setUserId(userEntity.getUserId());
                        UserInfoManager.getInstance().setNobilityType(userEntity.getNobilityType());
                        UserInfoManager.getInstance().setEnterHide(userEntity.isLiveEnterHideBoolean());
                        UserInfoManager.getInstance().setInBanGroup(userEntity.isInBanGroup());
                        UserInfoManager.getInstance().setSuperAdmin(userEntity.isSuperAdmin());
                        UserInfoManager.getInstance().setVisitorUser(userEntity.isVisitorUser());
                        UserInfoManager.getInstance().setEnterLivePermission(userEntity.isEnterLivePermissionBoolean());
                        LogEventUtils.m1162b(userEntity.getUserId(), true);
                        if (userEntity.isNewUserBoolean()) {
                            LogEventUtils.m1173a(userEntity.getUserId(), AppUtils.isVisitor() ? "2" : "1", 1);
                        }
                        DBUtils.m1536c(userEntity.getFollowTargetIds());
                        DBUtils.m1532d(userEntity.getShieldTargetIds());
                        if (!UserInfoManager.getInstance().isVisitorUser()) {
//                            EventBus.m309d().m320a(new LoginEvent());
                            EventBus.getDefault().post(new LoginEvent());
                        }
                        LiveSDKLoginCallbackListener liveSDKLoginCallbackListener2 = liveSDKLoginCallbackListener;
                        if (liveSDKLoginCallbackListener2 != null) {
                            liveSDKLoginCallbackListener2.onLoginSuccessListener(context);
                        }
                    }
                }
            }));
        }
    }



    public void initSDK(Application application, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, boolean z3, String str9, String str10, String str11, SLLiveSDKCallbackListener sLLiveSDKCallbackListener) {
        this.application = application;
        this.sdkCallbackListener = sLLiveSDKCallbackListener;
        this.APP_ID = str;
        this.APP_KEY = str2;
        this.APP_NAME = str3;
        this.API_URL = str4;
        this.IMG_UP_URL = str5;
        this.IMG_DOWN_URL = str6;
        this.ADV_CHANNEL_ID = str7;
        this.ADV_CHANNEL_TYPE = str8;
        this.GAME_CHANNEL = str9;
        this.CUSTOMIZE_GAME = str10;
        updateDataReportUrl(str11);
        CommonTransferUtils.m1583a().m1581a(z);
//        BasePopupSDK.m1815d().m1820a(application);
        BasePopupSDK.getInstance().init(application);
//        Utils.m21324a(application);
        Utils.init(application);
//        C6112i.m798a(application, this.YOUDAO_KEY);
        YouDaoApplication.init(application, this.YOUDAO_KEY);
        LitePal.initialize(application);
        initHttpCacheDir(application);
        UserInfoManager.getInstance().setAppId(str);
        SysConfigInfoManager.getInstance().setEnableVisitorPermission(z2);
        SysConfigInfoManager.getInstance().setEnableExchangeProportion(z3);
//        SPUtils.m10252a().m10238b(ConstantUtils.SHOW_MOBIE_TIP, false);
        SPUtils.getInstance().put(ConstantUtils.SHOW_MOBIE_TIP, false);
        CacheUtils.cleanCacheDisk(ConstantUtils.GENERAL_TURNTABLE_KEY, ConstantUtils.LUXURY_TURNTABLE_KEY);
        initSDKSendRequestData();
        initQbSdkWebView();
    }

    public void updateDataReportUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.DATA_REPORT_URL = str;
            this.DATA_REPORT_CONFIG_URL = str;
        }
    }
    private void initHttpCacheDir(Application application2) {
        try {
            HttpResponseCache.install(new File(application2.getCacheDir(), "http"), 134217728);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void initSDKSendRequestData() {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().searchActivityListByAppIdService(new RequestParams().getAppIdParams()).map(new ServerResultFunction<ArrayList<ActivityListEntity>>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass41 */
            }).onErrorResumeNext(new HttpResultFunction<ArrayList<ActivityListEntity>>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass40 */
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<ArrayList<ActivityListEntity>>(false) {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass39 */

                public void accept(ArrayList<ActivityListEntity> arrayList) {
                    if (arrayList != null) {
                        CacheUtils.saveOperateActivityList(arrayList);
                    }
                }

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(Throwable th) {
                    super.onError(th);
                    CacheUtils.saveOperateActivityList(null);
                }
            });
        }
    }


    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initQbSdkWebView() {
        Observable.just(true).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() {
            /* class com.slzhibo.library.$$Lambda$SLLiveSDK$Qqv6EVQx7g0XgyKmrDymeCR4ZLc */

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                SLLiveSDK.this.initQbSdkWebView((Boolean) obj);
            }
        });
    }


    public /* synthetic */ void initQbSdkWebView(Boolean bool) throws Exception {
        QbSdk.setDownloadWithoutWifi(true);
        QbSdk.initX5Environment(this.application, new QbSdk.PreInitCallback() {
            /* class com.slzhibo.library.SLLiveSDK.AnonymousClass37 */

            @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
            public void onCoreInitFinished() {
            }

            @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
            public void onViewInitFinished(boolean z) {
                if (!z) {
                    SLLiveSDK.this.initQbSdkWebView();
                }
            }
        });
        QbSdk.setTbsListener(new TbsListener() {
            /* class com.slzhibo.library.SLLiveSDK.AnonymousClass38 */

            @Override // com.tencent.smtt.sdk.TbsListener
            public void onDownloadFinish(int i) {
            }

            @Override // com.tencent.smtt.sdk.TbsListener
            public void onDownloadProgress(int i) {
            }

            @Override // com.tencent.smtt.sdk.TbsListener
            public void onInstallFinish(int i) {
            }
        });
    }





    public boolean isLiveAdvChannel() {
        return TextUtils.isEmpty(this.ADV_CHANNEL_TYPE) || TextUtils.equals(this.ADV_CHANNEL_TYPE, "1");
    }



}
