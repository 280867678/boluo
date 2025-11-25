package com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager;



import android.annotation.SuppressLint;
import android.content.Context;

import com.blankj.utilcode.util.EncodeUtils;
import com.blankj.utilcode.util.StringUtils;


import com.example.boluouitest2zhibo.BuildConfig;
import com.example.boluouitest2zhibo.Fragment.xinlei.Impl.LiveModelServiceImpl;
import com.example.boluouitest2zhibo.Fragment.xinlei.Impl.Transformer;
import com.example.boluouitest2zhibo.Fragment.xinlei.app.LiveSDKCallbackListener;
import com.example.boluouitest2zhibo.Fragment.xinlei.bean.LiveConfigResponse;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.BizCallback;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.NetModelCallback;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.AppManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.UriUtils;


import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import timber.log.Timber;

/* loaded from: classes13.dex */
public class LiveInterface {
    public LiveConfigResponse liveConfig;

    public void setupConfig(final boolean z, final BizCallback bizCallback) {
        new LiveModelServiceImpl().queryConfig(Transformer.getInstance().composeNoLoading(), new NetModelCallback<LiveConfigResponse>() { // from class: com.seven.movie.live.app.LiveInterface.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @SuppressLint("TimberArgCount")
            public void onSuccess(LiveConfigResponse liveConfigResponse) {
                Timber.tag("Live").e("query queryConfig", new Object[0]);
                LiveInterface.this.liveConfig = liveConfigResponse;
                ChannelInfoMgr.getChannelInfo().setLiveDownloadDomain(liveConfigResponse.getLiveDownloadDomain());
                if (StringUtils.isEmpty(liveConfigResponse.getLiveApiDomain()) || !UriUtils.isHttpUrl(liveConfigResponse.getLiveApiDomain())) {
                    BizCallback bizCallback2 = bizCallback;
                    if (bizCallback2 != null) {
                        bizCallback2.onError();
                        return;
                    }
                    return;
                }
                if (z) {
                    LiveInterface.this.initSDK(liveConfigResponse);
                    LiveInterface.this.initRes();
                } else {
                    LiveInterface.this.updateSDK(liveConfigResponse);
                }
                LiveInterface.this.loginSDK(liveConfigResponse, bizCallback);
            }

            @SuppressLint("TimberArgCount")
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                Timber.tag("Live").e("login live queryConfig error !", new Object[0]);
                BizCallback bizCallback2 = bizCallback;
                if (bizCallback2 != null) {
                    bizCallback2.onError();
                }
            }
        });
    }

    public void updateSDK(LiveConfigResponse liveConfigResponse) {
        SLLiveSDK.getSingleton().updateServerUrl(liveConfigResponse.getLiveApiDomain(), liveConfigResponse.getLiveUploadDomain(), liveConfigResponse.getLiveDownloadDomain());
        SLLiveSDK.getSingleton().updateDataReportUrl(liveConfigResponse.getReportDomain());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint("TimberArgCount")
    public void initSDK(LiveConfigResponse liveConfigResponse) {
        Timber.tag("Live").i("initSDK", new Object[0]);
        String valueOf = String.valueOf(ChannelInfoMgr.getChannelInfo().getBranchChannelId());
        String valueOf2 = String.valueOf(ChannelInfoMgr.getChannelInfo().getAdvChannel());
        SLLiveSDK.getSingleton().initSDK(AppManager.getAppManager().getApp(), "7", "88888", StringUtils.isEmpty(SessionManager.getDefault().getSessionBrand().getName()) ? ConstantUtils.PLACEHOLDER_STR_ONE : EncodeUtils.urlEncode(EncodeUtils.urlEncode(SessionManager.getDefault().getSessionBrand().getName())), liveConfigResponse.getLiveApiDomain(), liveConfigResponse.getLiveUploadDomain(), liveConfigResponse.getLiveDownloadDomain(), valueOf, valueOf2, true, true, true, "", ChannelInfoMgr.getChannelInfo().getIsOpenCustomGame(), liveConfigResponse.getReportDomain(), "saffsa", new LiveSDKCallbackListener());
    }

    public void initRes() {
        SLLiveSDK.getSingleton().initAnim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loginSDK(LiveConfigResponse liveConfigResponse, final BizCallback bizCallback) {
        SLLiveSDK.getSingleton().clearUserTokenInfo();
        UserEntity userEntity = getUserEntity(liveConfigResponse, bizCallback);
        if (userEntity != null) {
            UserInfoManager.getInstance().loadUserInfo(userEntity);
            SLLiveSDK.getSingleton().loginSDK(AppManager.getAppManager().getApp(), new SLLiveSDK.LiveSDKLoginCallbackListener() { // from class: com.seven.movie.live.app.LiveInterface.2
                @SuppressLint("TimberArgCount")
                @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
                public void onLoginSuccessListener(Context context) {
                    Timber.tag("Live").e("login live success !", new Object[0]);
                    BizCallback bizCallback2 = bizCallback;
                    if (bizCallback2 != null) {
                        bizCallback2.onSuccess();
                    }
                }

                @SuppressLint("TimberArgCount")
                @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
                public void onLoginFailListener(Context context) {
                    Timber.tag("Live").e("login live fail !", new Object[0]);
                    BizCallback bizCallback2 = bizCallback;
                    if (bizCallback2 != null) {
                        bizCallback2.onError();
                    }
                }
            });
        }
    }

    private UserEntity getUserEntity(LiveConfigResponse liveConfigResponse, BizCallback bizCallback) {
        if (liveConfigResponse == null) {
            bizCallback.onError();
            return null;
        } else if (StringUtils.isEmpty(liveConfigResponse.getToken())) {
            bizCallback.onError();
            return null;
        } else {
            int uid = liveConfigResponse.getUid();
            if (uid == 0) {
                bizCallback.onError();
                return null;
            }
            String nickName = liveConfigResponse.getNickName();
            String valueOf = String.valueOf(uid);
            String defaultHeadpic = liveConfigResponse.getDefaultHeadpic();
            UserEntity userEntity = new UserEntity();
            userEntity.setUserId(valueOf);
            userEntity.setName(nickName);
            userEntity.setSex(getGender());
            userEntity.setAvatar(defaultHeadpic);
            userEntity.setAppId("7");
            userEntity.setToken(liveConfigResponse.getToken());
            return userEntity;
        }
    }

    private String getGender() {
        String gender = SessionManager.getDefault().getSessionUser().getGender();
        return (!StringUtils.isEmpty(gender) && !StringUtils.equalsIgnoreCase("0", gender)) ? gender : "2";
    }
}

