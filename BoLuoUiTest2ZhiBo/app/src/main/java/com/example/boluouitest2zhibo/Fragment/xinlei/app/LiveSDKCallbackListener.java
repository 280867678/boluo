package com.example.boluouitest2zhibo.Fragment.xinlei.app;

//package com.seven.movie.live.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
//import com.common.use.util.ArrayUtils;
//import com.common.use.util.StringUtils;
import com.example.boluouitest2zhibo.Fragment.Dialog.LoginDialog;
import com.example.boluouitest2zhibo.Fragment.bus.EventBusHub;
import com.example.boluouitest2zhibo.Fragment.xinlei.Impl.ChannalInfo;
import com.example.boluouitest2zhibo.Fragment.xinlei.Impl.LiveAdResponse;
import com.example.boluouitest2zhibo.Fragment.xinlei.Impl.LiveModelServiceImpl;
import com.example.boluouitest2zhibo.Fragment.xinlei.Impl.LiveNoticeResponse;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.ChannelInfoMgr;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.LiveManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.base.LiveData;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.PBootADs;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.NetModelCallback;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ARouterUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ApiConstant;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.AppManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ArrayUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.RouterHub;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StartActivityUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;


//import com.seven.movie.common.data.ChannelInfoMgr;
//import com.seven.movie.common.utils.StartActivityUtils;
//import com.seven.movie.commonres.widget.dialog.LoginDialog;
//import com.seven.movie.commonsdk.core.EventBusHub;
//import com.seven.movie.commonsdk.core.RouterHub;
//import com.seven.movie.commonsdk.utils.Utils;
//import com.seven.movie.commonservice.api.ApiConstant;
//import com.seven.movie.commonservice.cache.session.SessionManager;
//import com.seven.movie.commonservice.common.NetModelCallback;
//import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
//import com.seven.movie.commonservice.p069ad.bean.PBootADs;
//import com.seven.movie.commonservice.p069ad.bean.UserWelfareByAd;
//import com.seven.movie.commonservice.pay.listener.PayPwListener;
//import com.seven.movie.commonservice.pay.service.PayPwService;
//import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
//import com.seven.movie.commonservice.utils.ARouterUtils;
//import com.seven.movie.live.app.service.LiveModelServiceImpl;
//import com.seven.movie.live.mvp.model.entity.LiveData;
//import com.seven.movie.live.mvp.model.entity.rep.AdSelf;
//import com.seven.movie.live.mvp.model.entity.rep.ChannalInfo;
//import com.seven.movie.live.mvp.model.entity.rep.LiveAdResponse;
//import com.seven.movie.live.mvp.model.entity.rep.LiveNoticeResponse;
//import com.seven.movie.live.mvp.model.entity.rep.TempOperate;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.Utils;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.LogConstants;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

/* loaded from: classes13.dex */
public class LiveSDKCallbackListener implements SLLiveSDK.SLLiveSDKCallbackListener {

    private static final String KEY_CACHE_LIVE_AD = "key_cache_live_ad";
    private static final String KEY_CACHE_LIVE_GAME_LIST = "key_cache_live_game_list";
    private static final String KEY_CACHE_LIVE_NOTICE = "key_cache_live_notice";
    private LiveModelServiceImpl mLiveModelService = new LiveModelServiceImpl();

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onScoreListener(Context context) {
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onUserOfflineListener(Context context) {
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onGiftRechargeListener(Context context) {
        StartActivityUtils.promotionWalletBuy();
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onLoginListener(final Context context) {
        LoginDialog loginDialog = new LoginDialog(context);
        loginDialog.setText("使用此功能，请先登录");
        loginDialog.setRightOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.live.app.-$$Lambda$LiveSDKCallbackListener$TMlKGw7GTsbJQrKGy_rJ-Os-t6U
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveSDKCallbackListener.lambda$onLoginListener$0(context, view);
            }
        });
        loginDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onLoginListener$0(Context context, View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        Utils.navigation(context, RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onIncomeWithdrawalListener(Context context) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_NEW_WALLET, bundle);
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onAdClickListener(Context context, String str) {
        PBootADs pBootADs;
        try {
            pBootADs = (PBootADs) GsonUtils.fromJson(str,  PBootADs.class);
        } catch (Exception unused) {
            pBootADs = null;
        }
        if (pBootADs != null && pBootADs.getTargetType() != 1 && pBootADs.getTargetType() != 2) {
            if (pBootADs.getTargetValue() == null && str.contains("id") && str.contains(LogConstants.APP_ID)) {
                pBootADs.setTargetType(5);
                pBootADs.setTargetValue(((AdSelf) GsonUtils.fromJson(str,  AdSelf.class)).getAppId());
            }
            pBootADs.setNoRecord(true);
            EventBus.getDefault().post(pBootADs, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
        }
    }

    @SuppressLint("TimberArgCount")
    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onAdvChannelListener(final Context context, String str, final SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
        final String str2 = "key_cache_live_ad_" + str;
        String fetchLiveCache = fetchLiveCache(str2);
        if (StringUtils.isNotEmpty(fetchLiveCache)) {
            Timber.tag("Live").i("fetch cache ad data:" + fetchLiveCache, new Object[0]);
            if (fetchLiveCache.equals("Empty")) {
                fetchLiveCache = "";
            }
            onAdvChannelCallbackListener.onAdvDataSuccess(context, fetchLiveCache);
            return;
        }
        this.mLiveModelService.liveAdList(str, new NetModelCallback<List<LiveAdResponse>>() { // from class: com.seven.movie.live.app.LiveSDKCallbackListener.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str3, String str4) {
                NetModelCallback.CC.$default$onFail(this, str3, str4);
            }

            public void onSuccess(List<LiveAdResponse> list) {
                if (ArrayUtils.isEmpty(list)) {
                    onAdvChannelCallbackListener.onAdvDataSuccess(context, "");
                    LiveSDKCallbackListener.this.putLiveCache(str2, "");
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (LiveAdResponse liveAdResponse : list) {
                    arrayList.add(liveAdResponse.convertBanner());
                }
                String json = GsonUtils.toJson(arrayList);
                LiveSDKCallbackListener.this.putLiveCache(str2, json);
                onAdvChannelCallbackListener.onAdvDataSuccess(context, json);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str3) {
                SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener2 = onAdvChannelCallbackListener;
                if (onAdvChannelCallbackListener2 != null) {
                    onAdvChannelCallbackListener2.onAdvDataFail(101, str3);
                }
            }
        });
    }

    @SuppressLint("TimberArgCount")
    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onAdvChannelLiveNoticeListener(final Context context, final SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
        String fetchLiveCache = fetchLiveCache(KEY_CACHE_LIVE_NOTICE);
        if (StringUtils.isNotEmpty(fetchLiveCache)) {
            Timber.Tree tag = Timber.tag("Live");
            tag.i("fetch cache notice data:" + fetchLiveCache, new Object[0]);
            if (fetchLiveCache.equals("Empty")) {
                fetchLiveCache = "";
            }
            onAdvChannelCallbackListener.onAdvDataSuccess(context, fetchLiveCache);
            return;
        }
        this.mLiveModelService.selectLiveNotice(new NetModelCallback<LiveNoticeResponse>() { // from class: com.seven.movie.live.app.LiveSDKCallbackListener.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(LiveNoticeResponse liveNoticeResponse) {
                SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener2 = onAdvChannelCallbackListener;
                if (onAdvChannelCallbackListener2 == null) {
                    return;
                }
                if (liveNoticeResponse == null) {
                    onAdvChannelCallbackListener2.onAdvDataSuccess(context, "");
                    LiveSDKCallbackListener.this.putLiveCache(LiveSDKCallbackListener.KEY_CACHE_LIVE_NOTICE, "");
                    return;
                }
                String json = GsonUtils.toJson(liveNoticeResponse);
                LiveSDKCallbackListener.this.putLiveCache(LiveSDKCallbackListener.KEY_CACHE_LIVE_NOTICE, json);
                onAdvChannelCallbackListener.onAdvDataSuccess(context, json);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener2 = onAdvChannelCallbackListener;
                if (onAdvChannelCallbackListener2 != null) {
                    onAdvChannelCallbackListener2.onAdvDataFail(101, str);
                }
            }
        });
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onAdvChannelHitsListener(Context context, String str, String str2) {
        UserWelfareByAd userWelfareByAd = new UserWelfareByAd();
        userWelfareByAd.setAdType(Integer.valueOf(str2).intValue());
        userWelfareByAd.setAdvertiseId(Integer.valueOf(str).intValue());
        EventBus.getDefault().post(userWelfareByAd, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS_RECORD);
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onUserHomepageListener(Context context, UserEntity userEntity) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep("", Integer.valueOf(userEntity.userId).intValue(), ""));
        StartActivityUtils.upInfo(bundle);
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onAppCommonCallbackListener(Context context, int i, SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
        switch (i) {
            case 273:
                updateToken(onCommonCallbackListener);
                return;
            case 274:
                fetchGameData(onCommonCallbackListener);
                return;
            case 275:
                openLiveData(onCommonCallbackListener);
                return;
            default:
                return;
        }
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onSDKCommonCallbackListener(Context context, int i, Object obj) {
        if (i != 276 && i == 277) {
            EventBus.getDefault().post(true, EventBusHub.REFRESH_BALANCE);
        }
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onLiveGameJSListener(Context context, String str) {
        StartActivityUtils.promotionWalletBuy();
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public boolean onEnterLivePermissionListener(Context context, int i) {
        return !new TempOperate().checkVip();
    }

    @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
    public void onEnterLivePermissionListener(LiveEntity liveEntity, final SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
        if (liveEntity.isPayLiveTicket() || liveEntity.isPayLiveNeedBuyTicket()) {
            ((PayPwService) ARouterUtils.convertServiceForUri(RouterHub.MODULE_PAY.PAY_PW_SERVICE)).onPwOnClick(new PayPwListener() { // from class: com.seven.movie.live.app.-$$Lambda$LiveSDKCallbackListener$foS3GxM8v5yrfjrszwCztIyZq3U
                @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
                public final void pay() {
//                    LiveSDKCallbackListener.lambda$onEnterLivePermissionListener$1(SLLiveSDK.OnCommonCallbackListener.this);
                }
            });
        } else if (onCommonCallbackListener != null) {
            onCommonCallbackListener.onDataSuccess(AppManager.getAppManager().getApp(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onEnterLivePermissionListener$1(SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
        if (onCommonCallbackListener != null) {
            onCommonCallbackListener.onDataSuccess(AppManager.getAppManager().getApp(), null);
        }
    }

    private void updateToken(final SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
        this.mLiveModelService.getChannelInfo(new NetModelCallback<ChannalInfo>() { // from class: com.seven.movie.live.app.LiveSDKCallbackListener.3
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(ChannalInfo channalInfo) {
                SLLiveSDK.getSingleton().updateGameChannelField(channalInfo.getChannel(), ChannelInfoMgr.getChannelInfo().getIsOpenCustomGame());
                SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener2 = onCommonCallbackListener;
                if (onCommonCallbackListener2 != null) {
                    onCommonCallbackListener2.onDataSuccess(AppManager.getAppManager().getApp(), channalInfo.getToken());
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener2 = onCommonCallbackListener;
                if (onCommonCallbackListener2 != null) {
                    onCommonCallbackListener2.onDataFail(null, -1);
                }
            }
        });
    }

    private void fetchGameData(SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
        if (onCommonCallbackListener != null) {
            onCommonCallbackListener.onDataSuccess(AppManager.getAppManager().getApp(), GsonUtils.toJson(new ArrayList()));
        }
    }

    private void openLiveData(final SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
        if (onCommonCallbackListener != null) {
            this.mLiveModelService.fetchLiveShowToken(new NetModelCallback<String>() { // from class: com.seven.movie.live.app.LiveSDKCallbackListener.4
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(String str) {
                    String app_domain = ServiceTransfer.getInstance().getApp_domain();
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(str);
                    stringBuffer.append("#");
                    stringBuffer.append(app_domain);
                    stringBuffer.append("#");
                    stringBuffer.append(DeviceUtils.getAppPackageName(AppManager.getAppManager().getApp()));
                    onCommonCallbackListener.onDataSuccess(AppManager.getAppManager().getApp(), stringBuffer.toString());
                    LiveManager.getInstance().enterOpenLive();
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                    SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener2 = onCommonCallbackListener;
                    if (onCommonCallbackListener2 != null) {
                        onCommonCallbackListener2.onDataFail(null, -1);
                    }
                }
            });
        }
    }

    private String fetchLiveCache(String str) {
        String commonCache = SessionManager.getDefault().getCommonCache(str);
        if (StringUtils.isEmpty(commonCache)) {
            return "";
        }
        LiveData liveData = (LiveData) GsonUtils.fromJson(commonCache,  LiveData.class);
        long currentTimeMillis = System.currentTimeMillis() - liveData.getCreateTime();
        boolean z = currentTimeMillis <= DateUtils.ONE_HOUR_MILLIONS;
        Timber.Tree tag = Timber.tag("Live");
        tag.i("fetchLiveCache cacheKey:" + str + " diffTime:" + currentTimeMillis + " afterOneHour:" + z, new Object[0]);
        return z ? liveData.getData() : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putLiveCache(String str, String str2) {
        if (!StringUtils.isEmpty(str)) {
            if (StringUtils.isEmpty(str2)) {
                str2 = "Empty";
            }
            LiveData liveData = new LiveData();
            liveData.setData(str2);
            liveData.setCreateTime(System.currentTimeMillis());
            liveData.setKey(str);
            SessionManager.getDefault().putCommonCache(str, GsonUtils.toJson(liveData));
        }
    }
}

