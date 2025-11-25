package com.slzhibo.library;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.http.HttpResponseCache;
//import android.support.v4.app.FragmentActivity;
//import android.support.v4.app.FragmentManager;
import android.text.TextUtils;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.Utils;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.download.NobilityDownLoadManager;
import com.slzhibo.library.download.ResHotLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.StatisticsApiRetrofit;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.http.utils.RetryWithDelayUtils;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.AppLiveItemEntity;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveStatusEntity;
import com.slzhibo.library.model.SysParamsInfoEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.db.ActivityDBEntity;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.LogoutEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.ui.activity.home.FastAuthLoginActivity;
import com.slzhibo.library.ui.activity.home.RankingNewActivity;
import com.slzhibo.library.ui.activity.mylive.MyLiveActivity;
import com.slzhibo.library.ui.interfaces.OnAppRankingCallback;
import com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog;
import com.slzhibo.library.ui.view.task.TaskBoxUtils;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupSDK;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.CommonTransferUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SensorsDataAPIUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.litepal.LitePal;
import com.slzhibo.library.utils.live.LiveManagerUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsListener;
import com.youdao.sdk.app.YouDaoApplication;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;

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
    private final String YOUDAO_KEY;
    private Application application;
    public boolean isEnableNewYearSkin;
    public SLLiveSDKCallbackListener sdkCallbackListener;

    public interface LiveSDKLoginCallbackListener {
        void onLoginFailListener(Context context);

        void onLoginSuccessListener(Context context);
    }

    public interface LiveSDKLogoutCallbackListener {
        void onLogoutFailListener(Context context);

        void onLogoutSuccessListener(Context context);
    }

    public interface OnAdvChannelCallbackListener {
        void onAdvDataFail(int i, String str);

        void onAdvDataSuccess(Context context, String str);
    }

    public interface OnCommonCallbackListener {
        void onDataFail(Throwable th, int i);

        void onDataSuccess(Context context, Object obj);
    }

    public interface OnLiveStatusCallbackListener {
        void onLiveStatusFail(int i, String str);

        void onLiveStatusSuccess(Context context, LiveStatusEntity liveStatusEntity);
    }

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

    static /* synthetic */ void lambda$new$0(Throwable th) throws Exception {
    }

    private SLLiveSDK() {
        this.YOUDAO_KEY = "1fdd2bb053fdb5bf";
        this.sdkCallbackListener = null;
        this.API_URL = "";
        this.IMG_UP_URL = "";
        this.IMG_DOWN_URL = "";
        this.APP_KEY = "";
        this.APP_ID = "";
        this.APP_NAME = "";
        this.ADV_CHANNEL_TYPE = "";
        this.ADV_CHANNEL_ID = "";
        this.GAME_CHANNEL = "";
        this.CUSTOMIZE_GAME = "";
        this.DATA_REPORT_URL = "";
        this.DATA_REPORT_CONFIG_URL = "";
        this.isEnableNewYearSkin = false;
        RxJavaPlugins.setErrorHandler($$Lambda$SLLiveSDK$y3IoTNyGznM5nzFRrM0RJKA5rI.INSTANCE);
    }

    /* access modifiers changed from: private */
    public static class SingletonHolder {
        private static final SLLiveSDK INSTANCE = new SLLiveSDK();

        private SingletonHolder() {
        }
    }

    public static SLLiveSDK getSingleton() {
        return SingletonHolder.INSTANCE;
    }

    public void initSDK(Application application2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, boolean z3, String str9, String str10, String str11, SLLiveSDKCallbackListener sLLiveSDKCallbackListener) {
        this.application = application2;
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
        CommonTransferUtils.getSingleton().formatSignEncryptKey(z);
        BasePopupSDK.getInstance().init(application2);
        Utils.init(application2);
        YouDaoApplication.init(application2, this.YOUDAO_KEY);
        LitePal.initialize(application2);
        initHttpCacheDir(application2);
        UserInfoManager.getInstance().setAppId(str);
        SysConfigInfoManager.getInstance().setEnableVisitorPermission(z2);
        SysConfigInfoManager.getInstance().setEnableExchangeProportion(z3);
        SPUtils.getInstance().put(ConstantUtils.SHOW_MOBIE_TIP, false);
        CacheUtils.cleanCacheDisk(ConstantUtils.GENERAL_TURNTABLE_KEY, ConstantUtils.LUXURY_TURNTABLE_KEY);
        initSDKSendRequestData();
        initQbSdkWebView();
    }

    public void updateServerUrl(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            this.API_URL = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            this.IMG_UP_URL = str2;
        }
        if (!TextUtils.isEmpty(str3)) {
            this.IMG_DOWN_URL = str3;
        }
    }

    public void updateDataReportUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.DATA_REPORT_URL = str;
            this.DATA_REPORT_CONFIG_URL = str;
        }
    }

    public void updateAdvChannelField(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.ADV_CHANNEL_ID = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            this.ADV_CHANNEL_TYPE = str2;
        }
    }

    public void updateGameChannelField(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.GAME_CHANNEL = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            this.CUSTOMIZE_GAME = str2;
        }
    }

    public void updateAppId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.APP_ID = str;
            UserInfoManager.getInstance().setAppId(str);
        }
    }

    public void setApiKey(String str, String str2, String str3, String str4) {
        CommonTransferUtils.getSingleton().setApiKey(str, str2, str3, str4);
    }

    public void initAnim() {
        GiftDownLoadManager.getInstance().updateAnimOnlineRes();
        NobilityDownLoadManager.getInstance().updateAnimOnlineAllRes();
    }

    public Application getApplication() {
        return this.application;
    }

    public boolean isLiveAdvChannel() {
        return TextUtils.isEmpty(this.ADV_CHANNEL_TYPE) || TextUtils.equals(this.ADV_CHANNEL_TYPE, "1");
    }

    public boolean isLiveGameChannel() {
        return TextUtils.isEmpty(this.CUSTOMIZE_GAME) || TextUtils.equals(this.CUSTOMIZE_GAME, "1");
    }

    public void toLiveActivity(Context context, String str) {
        LiveEntity liveEntity = new LiveEntity();
        liveEntity.liveId = str;
        AppUtils.startSLLiveActivity(context, liveEntity, "2", context.getString(R.string.fq_live_enter_source_home_page));
    }

    public void toMyLiveActivity(Context context) {
        if (AppUtils.isConsumptionPermissionUser(context)) {
            context.startActivity(new Intent(context, MyLiveActivity.class));
        }
    }

    public void initSysConfig() {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getSysParamsInfoService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<SysParamsInfoEntity>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass3 */
            }).onErrorResumeNext(new HttpResultFunction<SysParamsInfoEntity>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass2 */
            }).retryWhen(new RetryWithDelayUtils(3, 3)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<SysParamsInfoEntity>(false) {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass1 */

                public void accept(SysParamsInfoEntity sysParamsInfoEntity) {
                    if (sysParamsInfoEntity != null) {
                        SysConfigInfoManager.getInstance().setEnableTranslationLevel(sysParamsInfoEntity.enableTranslationLevel);
                        SysConfigInfoManager.getInstance().setEntryNoticeLevelThreshold(sysParamsInfoEntity.entryNoticeLevelThreshold);
                        SysConfigInfoManager.getInstance().setGradeSet10CharacterLimit(sysParamsInfoEntity.gradeSet10CharacterLimit);
                        SysConfigInfoManager.getInstance().setGiftTrumpetPlayPeriod(sysParamsInfoEntity.giftTrumpetPlayPeriod);
                        SysConfigInfoManager.getInstance().setOnlineCountSynInterval(sysParamsInfoEntity.onlineCountSynInterval);
                        SysConfigInfoManager.getInstance().setNobilityTypeThresholdForHasPreventBanned(sysParamsInfoEntity.nobilityTypeThresholdForHasPreventBanned);
                        SysConfigInfoManager.getInstance().setLiveRankConfig(sysParamsInfoEntity.liveRankConfig);
                        SysConfigInfoManager.getInstance().setSocketHeartBeatInterval(NumberUtils.string2long(sysParamsInfoEntity.socketHeartBeatInterval));
                        SysConfigInfoManager.getInstance().setOnlineUserLevelFilter(sysParamsInfoEntity.liveOnlineUserListLevelFilter);
                        SysConfigInfoManager.getInstance().setOnlineUserListSize(sysParamsInfoEntity.liveInitOnlineUserListSize);
                        SysConfigInfoManager.getInstance().setEnableTurntableUpdateTip(sysParamsInfoEntity.isEnableTurntableUpdateTip());
                        SysConfigInfoManager.getInstance().setEnableReport(sysParamsInfoEntity.isEnableReport());
                        SysConfigInfoManager.getInstance().setEnableSticker(sysParamsInfoEntity.isEnableSticker());
                        SysConfigInfoManager.getInstance().setEnableNobility(sysParamsInfoEntity.isEnableNobility());
                        SysConfigInfoManager.getInstance().setEnableTurntable(sysParamsInfoEntity.isEnableTurntable());
                        SysConfigInfoManager.getInstance().setEnableAnchorHomepage(sysParamsInfoEntity.isEnableAnchorHomepage());
                        SysConfigInfoManager.getInstance().setEnableUserHomepage(sysParamsInfoEntity.isEnableUserHomepage());
                        SysConfigInfoManager.getInstance().setEnableGuard(sysParamsInfoEntity.isEnableGuard());
                        SysConfigInfoManager.getInstance().setEnableVisitorLive(sysParamsInfoEntity.isEnableVisitorLive());
                        SysConfigInfoManager.getInstance().setEnableScore(sysParamsInfoEntity.isEnableScore());
                        SysConfigInfoManager.getInstance().setEnableWeekStar(sysParamsInfoEntity.isEnableWeekStar());
                        SysConfigInfoManager.getInstance().setEnableVideoStreamEncode(sysParamsInfoEntity.isEnableVideoStreamEncode());
                        SysConfigInfoManager.getInstance().setEnableGiftWall(sysParamsInfoEntity.isEnableGiftWall());
                        SysConfigInfoManager.getInstance().setEnableAchievement(sysParamsInfoEntity.isEnableAchievement());
                        SysConfigInfoManager.getInstance().setEnableComponents(sysParamsInfoEntity.isEnableComponents());
                        SysConfigInfoManager.getInstance().setEnableTranslation(sysParamsInfoEntity.isEnableTranslation());
                        SysConfigInfoManager.getInstance().setEnablePrivateMsg(sysParamsInfoEntity.isEnablePrivateMsg());
                        SysConfigInfoManager.getInstance().setEnableFeeTag(sysParamsInfoEntity.isEnableFeeTag());
                        SysConfigInfoManager.getInstance().setEnableLiveHelperJump(sysParamsInfoEntity.isEnableLiveHelperJump());
                        SysConfigInfoManager.getInstance().setWatermarkConfig(sysParamsInfoEntity.watermarkConfig);
                        SysConfigInfoManager.getInstance().setEnableLogEventReport(sysParamsInfoEntity.isEnableLogEventReport());
                        SysConfigInfoManager.getInstance().setEnableQMInteract(sysParamsInfoEntity.isEnableIntimate());
                        SysConfigInfoManager.getInstance().setEnableYYLink(sysParamsInfoEntity.isEnableVideoRoom());
                        SysConfigInfoManager.getInstance().setEnableBluetooth(sysParamsInfoEntity.isEnableBluetooth());
                        SensorsDataAPIUtils.initSensorsDataAPI(SLLiveSDK.this.application);
                        ResHotLoadManager.getInstance().dealResLoad(sysParamsInfoEntity);
                    }
                }

                @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(int i, String str) {
                    super.onError(i, str);
                }
            });
        }
    }

    public void loadUserInfo(UserEntity userEntity) {
        UserInfoManager.getInstance().loadUserInfo(userEntity);
    }

    public boolean isUserLogin() {
        return UserInfoManager.getInstance().isLogin();
    }

    public void loginSDK(Context context) {
        loginSDK(context, null);
    }

    public void loginSDK(final Context context, final LiveSDKLoginCallbackListener liveSDKLoginCallbackListener) {
        if (context != null && AppUtils.isApiService()) {
            LogEventUtils.uploadLoginButtonClick();
            ApiRetrofit.getInstance().getApiService().getSdkLoginService(new RequestParams().getSDKLoginParams()).map(new ServerResultFunction<UserEntity>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass6 */
            }).onErrorResumeNext(new HttpResultFunction<UserEntity>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass5 */
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(context, new ResultCallBack<UserEntity>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass4 */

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
                        LogEventUtils.uploadLoginSuccess(userEntity.getUserId(), true);
                        if (userEntity.isNewUserBoolean()) {
                            LogEventUtils.uploadRegisterSuccess(userEntity.getUserId(), AppUtils.isVisitor() ? "2" : "1", 1);
                        }
                        DBUtils.saveAllAttentionAnchor(userEntity.getFollowTargetIds());
                        DBUtils.saveAllShieldUser(userEntity.getShieldTargetIds());
                        if (!UserInfoManager.getInstance().isVisitorUser()) {
                            EventBus.getDefault().post(new LoginEvent());
                        }
                        LiveSDKLoginCallbackListener liveSDKLoginCallbackListener = liveSDKLoginCallbackListener;
                        if (liveSDKLoginCallbackListener != null) {
                            liveSDKLoginCallbackListener.onLoginSuccessListener(context);
                        }
                    }
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                    UserInfoManager.getInstance().setToken(null);
                    UserInfoManager.getInstance().setUserId(null);
                    UserInfoManager.getInstance().setNobilityType(-1);
                    LiveSDKLoginCallbackListener liveSDKLoginCallbackListener = liveSDKLoginCallbackListener;
                    if (liveSDKLoginCallbackListener != null) {
                        liveSDKLoginCallbackListener.onLoginFailListener(context);
                    }
                }
            }));
        }
    }

    public void exitSDK(Context context) {
        exitSDK(context, null);
    }

    public void exitSDK(final Context context, final LiveSDKLogoutCallbackListener liveSDKLogoutCallbackListener) {
        if (context != null && AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getExitSDKService(new RequestParams().getExitSDKParams()).map(new ServerResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass9 */
            }).onErrorResumeNext(new HttpResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass8 */
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(context, new ResultCallBack<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass7 */

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                    EventBus.getDefault().post(new LogoutEvent());
                    UserInfoManager.getInstance().clearLoginInfo();
                    TaskBoxUtils.getInstance().clear();
                    LiveSDKLogoutCallbackListener liveSDKLogoutCallbackListener = liveSDKLogoutCallbackListener;
                    if (liveSDKLogoutCallbackListener != null) {
                        liveSDKLogoutCallbackListener.onLogoutSuccessListener(context);
                    }
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                    LiveSDKLogoutCallbackListener liveSDKLogoutCallbackListener = liveSDKLogoutCallbackListener;
                    if (liveSDKLogoutCallbackListener != null) {
                        liveSDKLogoutCallbackListener.onLogoutFailListener(context);
                    }
                }
            }));
        }
    }

    public void onUpdateUserAvatar(Context context, final String str) {
        if (context != null && AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getUpdateUserInfoService(new RequestParams().getUpdateAvatarParams(str)).map(new ServerResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass12 */
            }).onErrorResumeNext(new HttpResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass11 */
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new HttpRxObserver(context, new ResultCallBack<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass10 */

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                    UserInfoManager.getInstance().setAvatar(str);
                }
            }));
        }
    }

    public void onUpdateUserNickName(Context context, final String str) {
        if (context != null && AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getUpdateUserInfoService(new RequestParams().getUpdateNicknameParams(str)).map(new ServerResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass15 */
            }).onErrorResumeNext(new HttpResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass14 */
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new HttpRxObserver(context, new ResultCallBack<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass13 */

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                    UserInfoManager.getInstance().setNickname(str);
                }
            }));
        }
    }

    public void onUpdateUserSex(Context context, final String str) {
        if (context != null && AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getUpdateUserInfoService(new RequestParams().getUpdateSexParams(str)).map(new ServerResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass18 */
            }).onErrorResumeNext(new HttpResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass17 */
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new HttpRxObserver(context, new ResultCallBack<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass16 */

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                    UserInfoManager.getInstance().setSex(str);
                }
            }));
        }
    }

    public void onUpdateUserRisk(Context context, final String str) {
        if (context != null && AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getUpdateUserInfoService(new RequestParams().getUpdateIsRiskParams(str)).map(new ServerResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass21 */
            }).onErrorResumeNext(new HttpResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass20 */
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new HttpRxObserver(context, new ResultCallBack<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass19 */

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                    UserInfoManager.getInstance().setRisk(str);
                }
            }));
        }
    }

    public void onAnchorLiveStatus(final Context context, String str, final OnLiveStatusCallbackListener onLiveStatusCallbackListener) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getLiveStatusService(new RequestParams().getLiveStatusParams(UserInfoManager.getInstance().getAppId(), str)).map(new ServerResultFunction<LiveStatusEntity>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass24 */
            }).onErrorResumeNext(new HttpResultFunction<LiveStatusEntity>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass23 */
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(context, new ResultCallBack<LiveStatusEntity>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass22 */

                public void onSuccess(LiveStatusEntity liveStatusEntity) {
                    OnLiveStatusCallbackListener onLiveStatusCallbackListener = onLiveStatusCallbackListener;
                    if (onLiveStatusCallbackListener != null) {
                        onLiveStatusCallbackListener.onLiveStatusSuccess(context, liveStatusEntity);
                    }
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                    OnLiveStatusCallbackListener onLiveStatusCallbackListener = onLiveStatusCallbackListener;
                    if (onLiveStatusCallbackListener != null) {
                        onLiveStatusCallbackListener.onLiveStatusFail(i, str);
                    }
                }
            }));
        }
    }

    public void onUpdateBalance() {
        EventBus.getDefault().post(new UpdateBalanceEvent());
    }

    public void clearUserTokenInfo() {
        UserInfoManager.getInstance().clearTokenInfo();
    }

    public void onAppLiveListCallback(int i, int i2, final ResultCallBack<String> resultCallBack) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getLiveOpenListService(new RequestParams().getLiveOpenListParams(i, 1, i2)).map(new ServerResultFunction<HttpResultPageModel<LiveEntity>>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass27 */
            }).flatMap(new Function<HttpResultPageModel<LiveEntity>, ObservableSource<String>>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass26 */

                public ObservableSource<String> apply(HttpResultPageModel<LiveEntity> httpResultPageModel) throws Exception {
                    return Observable.just(SLLiveSDK.this.formatAppLiveListJson(httpResultPageModel));
                }
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<String>(false) {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass25 */

                public void accept(String str) {
                    if (resultCallBack != null) {
                        SLLiveSDK.this.onAllLiveListUpdate(null);
                        if (TextUtils.isEmpty(str)) {
                            resultCallBack.onSuccess("");
                        } else {
                            resultCallBack.onSuccess(str);
                        }
                    }
                }

                @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(int i, String str) {
                    super.onError(i, str);
                    ResultCallBack resultCallBack = resultCallBack;
                    if (resultCallBack != null) {
                        resultCallBack.onError(i, str);
                    }
                }
            });
        }
    }

    public void onAppRankingCallback(final OnAppRankingCallback onAppRankingCallback) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getIndexRankService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<IndexRankEntity>>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass30 */
            }).onErrorResumeNext(new HttpResultFunction<List<IndexRankEntity>>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass29 */
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<IndexRankEntity>>(false) {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass28 */

                public void accept(List<IndexRankEntity> list) {
                    if (list != null) {
                        List<String> arrayList = new ArrayList<>();
                        List<String> arrayList2 = new ArrayList<>();
                        if (list.isEmpty()) {
                            OnAppRankingCallback onAppRankingCallback = onAppRankingCallback;
                            if (onAppRankingCallback != null) {
                                onAppRankingCallback.onAppRankingSuccess(arrayList, arrayList2);
                                return;
                            }
                            return;
                        }
                        for (IndexRankEntity indexRankEntity : list) {
                            if (TextUtils.equals(indexRankEntity.getType(), ConstantUtils.RANK_TYPE_INCOME)) {
                                arrayList = indexRankEntity.getAvatars();
                            }
                            if (TextUtils.equals(indexRankEntity.getType(), ConstantUtils.RANK_TYPE_EXPENSE)) {
                                arrayList2 = indexRankEntity.getAvatars();
                            }
                        }
                        OnAppRankingCallback onAppRankingCallback2 = onAppRankingCallback;
                        if (onAppRankingCallback2 != null) {
                            onAppRankingCallback2.onAppRankingSuccess(arrayList, arrayList2);
                        }
                    }
                }

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(Throwable th) {
                    super.onError(th);
                    OnAppRankingCallback onAppRankingCallback = onAppRankingCallback;
                    if (onAppRankingCallback != null) {
                        onAppRankingCallback.onAppRankingFail();
                    }
                }
            });
        }
    }

    public void toRankingActivity(Context context, int i) {
        if (i <= 1 && i >= 0) {
            Intent intent = new Intent(context, RankingNewActivity.class);
            intent.putExtra(ConstantUtils.RESULT_FLAG, i);
            if (AppUtils.isEnableWeekStar()) {
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(ConstantUtils.RANK_TYPE_WEEKSTAR);
                intent.putStringArrayListExtra(ConstantUtils.RESULT_ITEM, arrayList);
            }
            context.startActivity(intent);
        }
    }

    public void statisticsReport(String str) {
        if (StatisticsApiRetrofit.getInstance().isApiService()) {
            HashMap hashMap = new HashMap();
            hashMap.put("eventId", str);
            StatisticsApiRetrofit.getInstance().getApiService().statisticsReportService(hashMap).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<ResponseBody>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass31 */

                public void accept(ResponseBody responseBody) {
                }
            });
        }
    }

    public void clickBannerReport(Context context, String str) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getClickAdService(new RequestParams().getClickAdParams(str)).map(new ServerResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass34 */
            }).onErrorResumeNext(new HttpResultFunction<Object>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass33 */
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<Object>(false) {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass32 */

                @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                public void accept(Object obj) {
                }
            });
        }
    }

    public void onAllLiveListUpdate(LifecycleTransformer lifecycleTransformer) {
        onAllLiveListUpdate(lifecycleTransformer, null);
    }

    public void onAllLiveListUpdate(LifecycleTransformer lifecycleTransformer, ResultCallBack<List<LiveEntity>> resultCallBack) {
        if (AppUtils.isApiService()) {
            Observable<R> observeOn = ApiRetrofit.getInstance().getApiService().getAllListService(new RequestParams().getPageListParams(1, 40)).map(new ServerResultFunction<HttpResultPageModel<LiveEntity>>() {
                /* class com.slzhibo.library.SLLiveSDK.AnonymousClass35 */
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(Schedulers.io());
            if (lifecycleTransformer != null) {
                observeOn.compose(lifecycleTransformer);
            }
            observeOn.subscribe(new Consumer() {
                /* class com.slzhibo.library.$$Lambda$SLLiveSDK$7JKbLN19axhP3xm80OinL4IY_2k */

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SLLiveSDK.lambda$onAllLiveListUpdate$1(ResultCallBack.this, (HttpResultPageModel) obj);
                }
            });
        }
    }

    static /* synthetic */ void lambda$onAllLiveListUpdate$1(ResultCallBack resultCallBack, HttpResultPageModel httpResultPageModel) throws Exception {
        if (httpResultPageModel != null) {
            LiveManagerUtils.getInstance().setLiveList(httpResultPageModel.dataList);
            if (resultCallBack != null) {
                resultCallBack.onSuccess(httpResultPageModel.dataList);
            }
        }
    }

    public void loadOperationActivityDialog(Context context) {
        if (context != null && (context instanceof FragmentActivity)) {
            final FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            ArrayList<ActivityListEntity> operateActivityListByType = CacheUtils.getOperateActivityListByType(false);
            if (operateActivityListByType != null) {
                Observable.just(operateActivityListByType).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<ArrayList<ActivityListEntity>>() {
                    /* class com.slzhibo.library.SLLiveSDK.AnonymousClass36 */

                    public void accept(ArrayList<ActivityListEntity> arrayList) throws Exception {
                        if (arrayList != null && !arrayList.isEmpty()) {
                            Iterator<ActivityListEntity> it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                ActivityListEntity next = it2.next();
                                if (next.isCorrectLink()) {
                                    ActivityDBEntity activityItemInfoById = DBUtils.getActivityItemInfoById(next.id);
                                    DBUtils.saveOrUpdateActivityItemInfo(next);
                                    if (activityItemInfoById == null) {
                                        GiftBagWebViewDialog.newInstance(next).show(supportFragmentManager);
                                    } else if (activityItemInfoById.isShowActivityDialog()) {
                                        GiftBagWebViewDialog.newInstance(next).show(supportFragmentManager);
                                    }
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    public void toFastAuthLoginActivity(Context context) {
        if (context instanceof Activity) {
            Intent intent = ((Activity) context).getIntent();
            String stringExtra = intent.getStringExtra(ConstantUtils.LOGIN_ACCESS_TOKEN);
            String stringExtra2 = intent.getStringExtra(ConstantUtils.LOGIN_TYPE_LOGO);
            Intent intent2 = new Intent(context, FastAuthLoginActivity.class);
            intent2.putExtra(ConstantUtils.LOGIN_ACCESS_TOKEN, stringExtra);
            intent2.putExtra(ConstantUtils.LOGIN_TYPE_LOGO, stringExtra2);
            context.startActivity(intent2);
        }
    }

    private String getAuthStr(byte[] bArr) {
        if (bArr != null && bArr.length >= 1) {
            try {
                return StringUtils.compress(EncryptUtil.DESEncrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", StringUtils.toHexString(bArr)));
            } catch (Exception unused) {
            }
        }
        return "";
    }

    private void initHttpCacheDir(Application application2) {
        try {
            HttpResponseCache.install(new File(application2.getCacheDir(), "http"), 134217728);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private String formatAppLiveListJson(HttpResultPageModel<LiveEntity> httpResultPageModel) {
        List<T> list;
        if (httpResultPageModel == null || (list = httpResultPageModel.dataList) == null || list.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (T t : list) {
            AppLiveItemEntity appLiveItemEntity = new AppLiveItemEntity();
            appLiveItemEntity.appId = t.appId;
            appLiveItemEntity.openId = t.openId;
            appLiveItemEntity.userId = t.userId;
            appLiveItemEntity.liveId = t.liveId;
            appLiveItemEntity.nickname = t.nickname;
            appLiveItemEntity.avatar = t.avatar;
            appLiveItemEntity.sex = t.sex;
            appLiveItemEntity.liveCoverUrl = t.liveCoverUrl;
            appLiveItemEntity.tag = t.tag;
            appLiveItemEntity.topic = t.topic;
            appLiveItemEntity.popularity = t.popularity;
            appLiveItemEntity.liveStatus = t.liveStatus;
            appLiveItemEntity.markerUrl = t.markerUrl;
            appLiveItemEntity.leftPendantUrl = t.pendantUrl;
            appLiveItemEntity.rightPendantUrl = t.getCoverIdentityUrl();
            arrayList.add(appLiveItemEntity);
        }
        return GsonUtils.toJson(arrayList);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initQbSdkWebView() {
        Observable.just(true).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() {
            /* class com.slzhibo.library.$$Lambda$SLLiveSDK$Qqv6EVQx7g0XgyKmrDymeCR4ZLc */

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                SLLiveSDK.this.lambda$initQbSdkWebView$2$SLLiveSDK((Boolean) obj);
            }
        });
    }

    public /* synthetic */ void lambda$initQbSdkWebView$2$SLLiveSDK(Boolean bool) throws Exception {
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
}
