package com.slzhibo.library;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.http.HttpResponseCache;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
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
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.litepal.LitePal;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsListener;
import e.t.a.f.n;
import e.t.a.f.o;
import e.t.a.h.f.k.y.a.c;
import e.t.a.i.b0;
import e.t.a.i.g;
import e.t.a.i.h;
import e.t.a.i.k0.k;
import e.t.a.i.x;
import e.x.a.a.i;
import f.a.a0.e;
import f.a.f0.b;
import f.a.m;
import f.a.p;
import f.a.q;
import f.a.r;
import f.a.x.c.a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.ResponseBody;

/* loaded from: classes2.dex */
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
        void onAdvDataFail(int i2, String str);

        void onAdvDataSuccess(Context context, String str);
    }

    /* loaded from: classes2.dex */
    public interface OnCommonCallbackListener {
        void onDataFail(Throwable th, int i2);

        void onDataSuccess(Context context, Object obj);
    }

    /* loaded from: classes2.dex */
    public interface OnLiveStatusCallbackListener {
        void onLiveStatusFail(int i2, String str);

        void onLiveStatusSuccess(Context context, LiveStatusEntity liveStatusEntity);
    }

    /* loaded from: classes2.dex */
    public interface SLLiveSDKCallbackListener {
        void onAdClickListener(Context context, String str);

        void onAdvChannelHitsListener(Context context, String str, String str2);

        void onAdvChannelListener(Context context, String str, OnAdvChannelCallbackListener onAdvChannelCallbackListener);

        void onAdvChannelLiveNoticeListener(Context context, OnAdvChannelCallbackListener onAdvChannelCallbackListener);

        void onAppCommonCallbackListener(Context context, int i2, OnCommonCallbackListener onCommonCallbackListener);

        boolean onEnterLivePermissionListener(Context context, int i2);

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

    public static /* synthetic */ void a(ResultCallBack resultCallBack, HttpResultPageModel httpResultPageModel) throws Exception {
        if (httpResultPageModel != null) {
            k.d().a(httpResultPageModel.dataList);
            if (resultCallBack != null) {
                resultCallBack.onSuccess(httpResultPageModel.dataList);
            }
        }
    }

    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatAppLiveListJson(HttpResultPageModel<LiveEntity> httpResultPageModel) {
        List<LiveEntity> list;
        if (httpResultPageModel == null || (list = httpResultPageModel.dataList) == null || list.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (LiveEntity liveEntity : list) {
            AppLiveItemEntity appLiveItemEntity = new AppLiveItemEntity();
            appLiveItemEntity.appId = liveEntity.appId;
            appLiveItemEntity.openId = liveEntity.openId;
            appLiveItemEntity.userId = liveEntity.userId;
            appLiveItemEntity.liveId = liveEntity.liveId;
            appLiveItemEntity.nickname = liveEntity.nickname;
            appLiveItemEntity.avatar = liveEntity.avatar;
            appLiveItemEntity.sex = liveEntity.sex;
            appLiveItemEntity.liveCoverUrl = liveEntity.liveCoverUrl;
            appLiveItemEntity.tag = liveEntity.tag;
            appLiveItemEntity.topic = liveEntity.topic;
            appLiveItemEntity.popularity = liveEntity.popularity;
            appLiveItemEntity.liveStatus = liveEntity.liveStatus;
            appLiveItemEntity.markerUrl = liveEntity.markerUrl;
            appLiveItemEntity.leftPendantUrl = liveEntity.pendantUrl;
            appLiveItemEntity.rightPendantUrl = liveEntity.getCoverIdentityUrl();
            arrayList.add(appLiveItemEntity);
        }
        return GsonUtils.toJson(arrayList);
    }

    private String getAuthStr(byte[] bArr) {
        if (bArr != null && bArr.length >= 1) {
            try {
                return b0.a(EncryptUtil.DESEncrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", b0.b(bArr)));
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static SLLiveSDK getSingleton() {
        return SingletonHolder.INSTANCE;
    }

    private void initHttpCacheDir(Application application) {
        try {
            HttpResponseCache.install(new File(application.getCacheDir(), "http"), 134217728L);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initQbSdkWebView() {
        m.a(true).a(b.b()).b(b.b()).b(new e() { // from class: e.t.a.b
            @Override // f.a.a0.e
            public final void accept(Object obj) {
                SLLiveSDK.this.a((Boolean) obj);
            }
        });
    }

    private void initSDKSendRequestData() {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().searchActivityListByAppIdService(new RequestParams().getAppIdParams()).c(new ServerResultFunction<ArrayList<ActivityListEntity>>() { // from class: com.slzhibo.library.SLLiveSDK.41
            }).d(new HttpResultFunction<ArrayList<ActivityListEntity>>() { // from class: com.slzhibo.library.SLLiveSDK.40
            }).b(b.b()).a(b.b()).a((r) new SimpleRxObserver<ArrayList<ActivityListEntity>>(false) { // from class: com.slzhibo.library.SLLiveSDK.39
                @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
                public void onError(Throwable th) {
                    super.onError(th);
                    CacheUtils.saveOperateActivityList(null);
                }

                public void accept(ArrayList<ActivityListEntity> arrayList) {
                    if (arrayList != null) {
                        CacheUtils.saveOperateActivityList(arrayList);
                    }
                }
            });
        }
    }

    public void clearUserTokenInfo() {
        UserInfoManager.getInstance().clearTokenInfo();
    }

    public void clickBannerReport(Context context, String str) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getClickAdService(new RequestParams().getClickAdParams(str)).c(new ServerResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.34
            }).d(new HttpResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.33
            }).b(b.b()).a(b.b()).a((r) new SimpleRxObserver<Object>(false) { // from class: com.slzhibo.library.SLLiveSDK.32
                @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                public void accept(Object obj) {
                }
            });
        }
    }

    public void exitSDK(Context context) {
        exitSDK(context, null);
    }

    public Application getApplication() {
        return this.application;
    }

    public void initAnim() {
        e.t.a.f.k.g().f();
        n.b().a();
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
        g.a().a(z);
        c.d().a(application);
        Utils.a(application);
        i.a(application, this.YOUDAO_KEY);
        LitePal.initialize(application);
        initHttpCacheDir(application);
        UserInfoManager.getInstance().setAppId(str);
        SysConfigInfoManager.getInstance().setEnableVisitorPermission(z2);
        SysConfigInfoManager.getInstance().setEnableExchangeProportion(z3);
        e.b.a.b.m.a().b(ConstantUtils.SHOW_MOBIE_TIP, false);
        CacheUtils.cleanCacheDisk(ConstantUtils.GENERAL_TURNTABLE_KEY, ConstantUtils.LUXURY_TURNTABLE_KEY);
        initSDKSendRequestData();
        initQbSdkWebView();
    }

    public void initSysConfig() {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getSysParamsInfoService(new RequestParams().getDefaultParams()).c(new ServerResultFunction<SysParamsInfoEntity>() { // from class: com.slzhibo.library.SLLiveSDK.3
            }).d(new HttpResultFunction<SysParamsInfoEntity>() { // from class: com.slzhibo.library.SLLiveSDK.2
            }).g(new RetryWithDelayUtils(3, 3)).b(b.b()).a(b.b()).a((r) new SimpleRxObserver<SysParamsInfoEntity>(false) { // from class: com.slzhibo.library.SLLiveSDK.1
                @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(int i2, String str) {
                    super.onError(i2, str);
                }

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
                        x.a(SLLiveSDK.this.application);
                        o.b().a(sysParamsInfoEntity);
                    }
                }
            });
        }
    }

    public boolean isLiveAdvChannel() {
        return TextUtils.isEmpty(this.ADV_CHANNEL_TYPE) || TextUtils.equals(this.ADV_CHANNEL_TYPE, "1");
    }

    public boolean isLiveGameChannel() {
        return TextUtils.isEmpty(this.CUSTOMIZE_GAME) || TextUtils.equals(this.CUSTOMIZE_GAME, "1");
    }

    public boolean isUserLogin() {
        return UserInfoManager.getInstance().isLogin();
    }

    public void loadOperationActivityDialog(Context context) {
        if (context != null && (context instanceof FragmentActivity)) {
            final FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            ArrayList<ActivityListEntity> operateActivityListByType = CacheUtils.getOperateActivityListByType(false);
            if (operateActivityListByType != null) {
                m.a(operateActivityListByType).b(b.b()).a(a.a()).b(new e<ArrayList<ActivityListEntity>>() { // from class: com.slzhibo.library.SLLiveSDK.36
                    public void accept(ArrayList<ActivityListEntity> arrayList) throws Exception {
                        if (arrayList != null && !arrayList.isEmpty()) {
                            Iterator<ActivityListEntity> it = arrayList.iterator();
                            while (it.hasNext()) {
                                ActivityListEntity next = it.next();
                                if (next.isCorrectLink()) {
                                    ActivityDBEntity f2 = h.f(next.id);
                                    h.a(next);
                                    if (f2 == null) {
                                        GiftBagWebViewDialog.a(next).show(supportFragmentManager);
                                    } else if (f2.isShowActivityDialog()) {
                                        GiftBagWebViewDialog.a(next).show(supportFragmentManager);
                                    }
                                }
                            }
                        }
                    }
                });
            }
        }
    }

    public void loadUserInfo(UserEntity userEntity) {
        UserInfoManager.getInstance().loadUserInfo(userEntity);
    }

    public void loginSDK(Context context) {
        loginSDK(context, null);
    }

    public void onAllLiveListUpdate(LifecycleTransformer lifecycleTransformer) {
        onAllLiveListUpdate(lifecycleTransformer, null);
    }

    public void onAnchorLiveStatus(final Context context, String str, final OnLiveStatusCallbackListener onLiveStatusCallbackListener) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getLiveStatusService(new RequestParams().getLiveStatusParams(UserInfoManager.getInstance().getAppId(), str)).c(new ServerResultFunction<LiveStatusEntity>() { // from class: com.slzhibo.library.SLLiveSDK.24
            }).d(new HttpResultFunction<LiveStatusEntity>() { // from class: com.slzhibo.library.SLLiveSDK.23
            }).b(b.b()).a(a.a()).a((r) new HttpRxObserver(context, new ResultCallBack<LiveStatusEntity>() { // from class: com.slzhibo.library.SLLiveSDK.22
                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i2, String str2) {
                    OnLiveStatusCallbackListener onLiveStatusCallbackListener2 = onLiveStatusCallbackListener;
                    if (onLiveStatusCallbackListener2 != null) {
                        onLiveStatusCallbackListener2.onLiveStatusFail(i2, str2);
                    }
                }

                public void onSuccess(LiveStatusEntity liveStatusEntity) {
                    OnLiveStatusCallbackListener onLiveStatusCallbackListener2 = onLiveStatusCallbackListener;
                    if (onLiveStatusCallbackListener2 != null) {
                        onLiveStatusCallbackListener2.onLiveStatusSuccess(context, liveStatusEntity);
                    }
                }
            }));
        }
    }

    public void onAppLiveListCallback(int i2, int i3, final ResultCallBack<String> resultCallBack) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getLiveOpenListService(new RequestParams().getLiveOpenListParams(i2, 1, i3)).c(new ServerResultFunction<HttpResultPageModel<LiveEntity>>() { // from class: com.slzhibo.library.SLLiveSDK.27
            }).a(new f.a.a0.h<HttpResultPageModel<LiveEntity>, p<String>>() { // from class: com.slzhibo.library.SLLiveSDK.26
                public p<String> apply(HttpResultPageModel<LiveEntity> httpResultPageModel) throws Exception {
                    return m.a(SLLiveSDK.this.formatAppLiveListJson(httpResultPageModel));
                }
            }).d(new HttpResultFunction()).b(b.b()).a(a.a()).a((r) new SimpleRxObserver<String>(false) { // from class: com.slzhibo.library.SLLiveSDK.25
                @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(int i4, String str) {
                    super.onError(i4, str);
                    ResultCallBack resultCallBack2 = resultCallBack;
                    if (resultCallBack2 != null) {
                        resultCallBack2.onError(i4, str);
                    }
                }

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
            });
        }
    }

    public void onAppRankingCallback(final OnAppRankingCallback onAppRankingCallback) {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getIndexRankService(new RequestParams().getDefaultParams()).c(new ServerResultFunction<List<IndexRankEntity>>() { // from class: com.slzhibo.library.SLLiveSDK.30
            }).d(new HttpResultFunction<List<IndexRankEntity>>() { // from class: com.slzhibo.library.SLLiveSDK.29
            }).b(b.b()).a(a.a()).a((r) new SimpleRxObserver<List<IndexRankEntity>>(false) { // from class: com.slzhibo.library.SLLiveSDK.28
                @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
                public void onError(Throwable th) {
                    super.onError(th);
                    OnAppRankingCallback onAppRankingCallback2 = onAppRankingCallback;
                    if (onAppRankingCallback2 != null) {
                        onAppRankingCallback2.onAppRankingFail();
                    }
                }

                public void accept(List<IndexRankEntity> list) {
                    if (list != null) {
                        List<String> arrayList = new ArrayList<>();
                        List<String> arrayList2 = new ArrayList<>();
                        if (list.isEmpty()) {
                            OnAppRankingCallback onAppRankingCallback2 = onAppRankingCallback;
                            if (onAppRankingCallback2 != null) {
                                onAppRankingCallback2.onAppRankingSuccess(arrayList, arrayList2);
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
                        OnAppRankingCallback onAppRankingCallback3 = onAppRankingCallback;
                        if (onAppRankingCallback3 != null) {
                            onAppRankingCallback3.onAppRankingSuccess(arrayList, arrayList2);
                        }
                    }
                }
            });
        }
    }

    public void onUpdateBalance() {
        h.a.a.c.d().a(new UpdateBalanceEvent());
    }

    public void onUpdateUserAvatar(Context context, final String str) {
        if (context != null && AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getUpdateUserInfoService(new RequestParams().getUpdateAvatarParams(str)).c(new ServerResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.12
            }).d(new HttpResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.11
            }).b(b.b()).a(b.b()).a((r) new HttpRxObserver(context, new ResultCallBack<Object>() { // from class: com.slzhibo.library.SLLiveSDK.10
                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i2, String str2) {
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
            ApiRetrofit.getInstance().getApiService().getUpdateUserInfoService(new RequestParams().getUpdateNicknameParams(str)).c(new ServerResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.15
            }).d(new HttpResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.14
            }).b(b.b()).a(b.b()).a((r) new HttpRxObserver(context, new ResultCallBack<Object>() { // from class: com.slzhibo.library.SLLiveSDK.13
                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i2, String str2) {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                    UserInfoManager.getInstance().setNickname(str);
                }
            }));
        }
    }

    public void onUpdateUserRisk(Context context, final String str) {
        if (context != null && AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getUpdateUserInfoService(new RequestParams().getUpdateIsRiskParams(str)).c(new ServerResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.21
            }).d(new HttpResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.20
            }).b(b.b()).a(b.b()).a((r) new HttpRxObserver(context, new ResultCallBack<Object>() { // from class: com.slzhibo.library.SLLiveSDK.19
                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i2, String str2) {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                    UserInfoManager.getInstance().setRisk(str);
                }
            }));
        }
    }

    public void onUpdateUserSex(Context context, final String str) {
        if (context != null && AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getUpdateUserInfoService(new RequestParams().getUpdateSexParams(str)).c(new ServerResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.18
            }).d(new HttpResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.17
            }).b(b.b()).a(b.b()).a((r) new HttpRxObserver(context, new ResultCallBack<Object>() { // from class: com.slzhibo.library.SLLiveSDK.16
                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i2, String str2) {
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                    UserInfoManager.getInstance().setSex(str);
                }
            }));
        }
    }

    public void setApiKey(String str, String str2, String str3, String str4) {
        g.a().a(str, str2, str3, str4);
    }

    public void statisticsReport(String str) {
        if (e.t.a.g.k.c().b()) {
            HashMap hashMap = new HashMap();
            hashMap.put("eventId", str);
            e.t.a.g.k.c().a().statisticsReportService(hashMap).b(b.b()).a(b.b()).a(new SimpleRxObserver<ResponseBody>() { // from class: com.slzhibo.library.SLLiveSDK.31
                public void accept(ResponseBody responseBody) {
                }
            });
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

    public void toLiveActivity(Context context, String str) {
        LiveEntity liveEntity = new LiveEntity();
        liveEntity.liveId = str;
        AppUtils.startSLLiveActivity(context, liveEntity, "2", context.getString(R$string.fq_live_enter_source_home_page));
    }

    public void toMyLiveActivity(Context context) {
        if (AppUtils.isConsumptionPermissionUser(context)) {
            context.startActivity(new Intent(context, MyLiveActivity.class));
        }
    }

    public void toRankingActivity(Context context, int i2) {
        if (i2 <= 1 && i2 >= 0) {
            Intent intent = new Intent(context, RankingNewActivity.class);
            intent.putExtra(ConstantUtils.RESULT_FLAG, i2);
            if (AppUtils.isEnableWeekStar()) {
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(ConstantUtils.RANK_TYPE_WEEKSTAR);
                intent.putStringArrayListExtra(ConstantUtils.RESULT_ITEM, arrayList);
            }
            context.startActivity(intent);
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

    public void updateAppId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.APP_ID = str;
            UserInfoManager.getInstance().setAppId(str);
        }
    }

    public void updateDataReportUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.DATA_REPORT_URL = str;
            this.DATA_REPORT_CONFIG_URL = str;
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

    public SLLiveSDK() {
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
        f.a.e0.a.a(e.t.a.c.f11729b);
    }

    public void exitSDK(final Context context, final LiveSDKLogoutCallbackListener liveSDKLogoutCallbackListener) {
        if (context != null && AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().getExitSDKService(new RequestParams().getExitSDKParams()).c(new ServerResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.9
            }).d(new HttpResultFunction<Object>() { // from class: com.slzhibo.library.SLLiveSDK.8
            }).b(b.b()).a(a.a()).a((r) new HttpRxObserver(context, new ResultCallBack<Object>() { // from class: com.slzhibo.library.SLLiveSDK.7
                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i2, String str) {
                    LiveSDKLogoutCallbackListener liveSDKLogoutCallbackListener2 = liveSDKLogoutCallbackListener;
                    if (liveSDKLogoutCallbackListener2 != null) {
                        liveSDKLogoutCallbackListener2.onLogoutFailListener(context);
                    }
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onSuccess(Object obj) {
                    h.a.a.c.d().a(new LogoutEvent());
                    UserInfoManager.getInstance().clearLoginInfo();
                    e.t.a.h.f.j.a.e().a();
                    LiveSDKLogoutCallbackListener liveSDKLogoutCallbackListener2 = liveSDKLogoutCallbackListener;
                    if (liveSDKLogoutCallbackListener2 != null) {
                        liveSDKLogoutCallbackListener2.onLogoutSuccessListener(context);
                    }
                }
            }));
        }
    }

    public void loginSDK(final Context context, final LiveSDKLoginCallbackListener liveSDKLoginCallbackListener) {
        if (context != null && AppUtils.isApiService()) {
            e.t.a.i.o.d();
            ApiRetrofit.getInstance().getApiService().getSdkLoginService(new RequestParams().getSDKLoginParams()).c(new ServerResultFunction<UserEntity>() { // from class: com.slzhibo.library.SLLiveSDK.6
            }).d(new HttpResultFunction<UserEntity>() { // from class: com.slzhibo.library.SLLiveSDK.5
            }).b(b.b()).a(a.a()).a((r) new HttpRxObserver(context, new ResultCallBack<UserEntity>() { // from class: com.slzhibo.library.SLLiveSDK.4
                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i2, String str) {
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
                        e.t.a.i.o.b(userEntity.getUserId(), true);
                        if (userEntity.isNewUserBoolean()) {
                            e.t.a.i.o.a(userEntity.getUserId(), AppUtils.isVisitor() ? "2" : "1", 1);
                        }
                        h.c(userEntity.getFollowTargetIds());
                        h.d(userEntity.getShieldTargetIds());
                        if (!UserInfoManager.getInstance().isVisitorUser()) {
                            h.a.a.c.d().a(new LoginEvent());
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

    public void onAllLiveListUpdate(LifecycleTransformer lifecycleTransformer, final ResultCallBack<List<LiveEntity>> resultCallBack) {
        if (AppUtils.isApiService()) {
            m a2 = ApiRetrofit.getInstance().getApiService().getAllListService(new RequestParams().getPageListParams(1, 40)).c(new ServerResultFunction<HttpResultPageModel<LiveEntity>>() { // from class: com.slzhibo.library.SLLiveSDK.35
            }).d(new HttpResultFunction()).b(b.b()).a(b.b());
            if (lifecycleTransformer != null) {
                a2.a((q) lifecycleTransformer);
            }
            a2.b(new e() { // from class: e.t.a.a
                @Override // f.a.a0.e
                public final void accept(Object obj) {
                    SLLiveSDK.a(ResultCallBack.this, (HttpResultPageModel) obj);
                }
            });
        }
    }

    public /* synthetic */ void a(Boolean bool) throws Exception {
        QbSdk.setDownloadWithoutWifi(true);
        QbSdk.initX5Environment(this.application, new QbSdk.PreInitCallback() { // from class: com.slzhibo.library.SLLiveSDK.37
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
        QbSdk.setTbsListener(new TbsListener() { // from class: com.slzhibo.library.SLLiveSDK.38
            @Override // com.tencent.smtt.sdk.TbsListener
            public void onDownloadFinish(int i2) {
            }

            @Override // com.tencent.smtt.sdk.TbsListener
            public void onDownloadProgress(int i2) {
            }

            @Override // com.tencent.smtt.sdk.TbsListener
            public void onInstallFinish(int i2) {
            }
        });
    }
}
