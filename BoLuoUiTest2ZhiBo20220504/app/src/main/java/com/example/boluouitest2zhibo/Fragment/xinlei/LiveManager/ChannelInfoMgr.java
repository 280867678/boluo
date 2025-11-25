package com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager;

//package com.seven.movie.common.data;

import com.blankj.utilcode.util.GsonUtils;
//import com.common.use.util.GsonUtils;
//import com.common.use.util.StringUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.bean.PageNavigation;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;
//import com.seven.movie.commonservice.cache.session.SessionManager;
//import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
//import com.seven.movie.commonservice.systemsetting.bean.HotfixPatch;

/* loaded from: classes10.dex */
public class ChannelInfoMgr {
    public static final String KEY_CACHE_CHANNEL_INFO = "key_cache_channel_info";
    private static ChannelInfoMgr instance;
    private ChannelInfop channelInfop;
    private PageNavigation mPageNavigation = new PageNavigation();

    private ChannelInfoMgr() {
    }

    public static ChannelInfoMgr getInstance() {
        if (instance == null) {
            instance = new ChannelInfoMgr();
        }
        return instance;
    }

    public PageNavigation getPageNavigation() {
        return this.mPageNavigation;
    }

    public static ChannelInfop getChannelInfo() {
        return getInstance().fetchChannelInfo();
    }

    public static String getMerchantId() {
        return getChannelInfo().getMerchantId();
    }

    public static String getProxyCustomerUrl() {
        return getChannelInfo().getProxyCustomerUrl();
    }

    public static String getDownPotatoAndroid() {
        return getChannelInfo().getDownPotatoAndroid();
    }

    public static boolean getOpenAgent() {
        return getChannelInfo().getIsOpenAgent() == 1;
    }

    public static void setAgentPayControl(boolean z) {
        ChannelInfop channelInfo = getChannelInfo();
        if (channelInfo != null) {
            channelInfo.setAgentPayControl(z ? "1" : "0");
        }
    }

    public static String getMerchantToken() {
        return getChannelInfo().getMerchantToken();
    }

    public static boolean isUniversalPromotionSwitch() {
        return getChannelInfo().getIsSwitchMode() == 1;
    }

    public static boolean getPaySwitch() {
        return getChannelInfo().getPaySwitch();
    }

    public static boolean getIsOpenLive() {
        return getChannelInfo().getIsOpenLive() == 1;
    }

    public static boolean getShowPlayNum() {
        return getChannelInfo().getShowPlayNum() == 1;
    }

    public static boolean isUploadSwitch() {
        return getChannelInfo().isUploadSwitch();
    }

    public static boolean isOpenGamecenter() {
        return getChannelInfo().isOpenGamecenter();
    }

    public static String getUploadDomain() {
        return getChannelInfo().getUploadDomain();
    }

    public static boolean isWalletPaySwitch() {
        return getChannelInfo().getWalletPaySwitch() == 1;
    }

    public static boolean isWithDrawPaySwitch() {
        return getChannelInfo().getWithdrawPaySwitch() == 1;
    }

    public boolean isYellowState() {
        return SessionManager.getDefault().getSessionUser().isYellowState();
    }

    public void cacheChannelInfo(ChannelInfop channelInfop) {
        if (channelInfop != null) {
            this.channelInfop = channelInfop;
            SessionManager.getDefault().putCommonCache(KEY_CACHE_CHANNEL_INFO, GsonUtils.toJson(channelInfop));
        }
    }

    public ChannelInfop fetchChannelInfo() {
        ChannelInfop channelInfop = this.channelInfop;
        if (channelInfop != null) {
            return channelInfop;
        }
        String commonCache = SessionManager.getDefault().getCommonCache(KEY_CACHE_CHANNEL_INFO);
        this.channelInfop = (ChannelInfop) GsonUtils.fromJson(commonCache,  ChannelInfop.class);
        if (!StringUtils.isEmpty(commonCache)) {
            return this.channelInfop;
        }
        this.channelInfop = new ChannelInfop();
        return this.channelInfop;
    }

//    public boolean isBackHotfix() {
//        HotfixPatch androidPatch = fetchChannelInfo().getAndroidPatch();
//        if (androidPatch == null) {
//            return false;
//        }
//        return !androidPatch.isPatchUsable();
//    }
}

