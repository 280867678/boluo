package com.example.boluouitest2zhibo.Fragment.xinlei.utils;

//package com.seven.movie.common.utils;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;

import com.alibaba.android.arouter.launcher.ARouter;
import com.blankj.utilcode.util.ToastUtils;
//import com.common.use.util.StringUtils;
//import com.common.use.util.ToastUtils;
import com.example.boluouitest2zhibo.Fragment.Dialog.LoginDialog;
import com.example.boluouitest2zhibo.Fragment.bus.EventBusHub;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.ChannelInfoMgr;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.bean.PageNavigation;
import com.example.boluouitest2zhibo.Fragment.xinlei.service.PermissionCheck;
import com.jess.arms.integration.AppManager;
//import com.okdl.movie.download.M3U8DloaderTask;
//import com.seven.movie.common.data.ChannelInfoMgr;
//import com.seven.movie.common.data.PageNavigation;
//import com.seven.movie.commondata.entity.PagerData;
//import com.seven.movie.commonres.utils.DownTaskUtil;
//import com.seven.movie.commonres.value.Values;
//import com.seven.movie.commonres.widget.dialog.LoginDialog;
//import com.seven.movie.commonsdk.core.EventBusHub;
//import com.seven.movie.commonsdk.core.RouterHub;
//import com.seven.movie.commonsdk.utils.Utils;
//import com.seven.movie.commonservice.api.ApiConstant;
//import com.seven.movie.commonservice.cache.bean.DownloadData;
//import com.seven.movie.commonservice.cache.entity.SessionUser;
//import com.seven.movie.commonservice.cache.session.SessionManager;
//import com.seven.movie.commonservice.community.bean.rep.CommunityTypeItem;
//import com.seven.movie.commonservice.community.bean.rep.OneDollarResponse;
//import com.seven.movie.commonservice.community.bean.rep.PageResponse;
//import com.seven.movie.commonservice.community.bean.rep.TagDto;
//import com.seven.movie.commonservice.dialog.service.PopupWindowService;
//import com.seven.movie.commonservice.lvideo.service.OnConfirm;
//import com.seven.movie.commonservice.lvideo.service.UploadService;
//import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
//import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
//import com.seven.movie.commonservice.pay.bean.rep.LouFengInfop;
//import com.seven.movie.commonservice.permission.PermissionAspect;
//import com.seven.movie.commonservice.permission.PermissionCheck;
//import com.seven.movie.commonservice.user.bean.SerializableMap;
//import com.seven.movie.commonservice.utils.ARouterUtils;
//import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
//import com.seven.movie.commonservice.wallet.bean.ThirdLoginp;
//import com.seven.movie.community.mvp.p073ui.activity.CommunityPreviewActivity;
//import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupFlag;

import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.internal.AroundClosure;
import org.aspectj.runtime.reflect.Factory;
import org.simple.eventbus.EventBus;

/* loaded from: classes10.dex */
public class StartActivityUtils {
    private static /* synthetic */ JoinPoint.StaticPart ajc$tjp_0 = null;

    /* loaded from: classes10.dex */
    public static class AjcClosure1 extends AroundClosure{
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.aspectj.runtime.internal.AroundClosure
        public Object run(Object[] objArr) {
            StartActivityUtils.upload_aroundBody0((JoinPoint) this.state[0]);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    private static /* synthetic */ void ajc$preClinit() {
        Factory factory = new Factory("StartActivityUtils.java", StartActivityUtils.class);
        ajc$tjp_0 = factory.makeSJP(JoinPoint.METHOD_EXECUTION, factory.makeMethodSig("9", "upload", "com.seven.movie.common.utils.StartActivityUtils", "", "", "", "void"), 475);
    }

    public static void login() {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
    }

//    public static void register() {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", 2);
//        bundle.putInt(ApiConstant.DATA, 101);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
//    }
//
//    public static void registerFromUpdate() {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", 3);
//        bundle.putInt(ApiConstant.DATA, 101);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
//    }
//
//    public static void registerUniversalPromotion() {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", 2);
//        bundle.putInt(ApiConstant.DATA, 101);
//        bundle.putBoolean(ApiConstant.UNIVERSAL_PROMOTION, true);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
//    }

//    public static void promotionVIPBuy() {
//        if (!ChannelInfoMgr.getPaySwitch()) {
//            ToastUtils.showShort("功能维护中，请稍后尝试");
//            return;
//        }
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", 1);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_VIP, bundle);
//    }

    public static void promotionWalletBuy() {
        if (!ChannelInfoMgr.isWalletPaySwitch()) {
            ToastUtils.showShort("功能维护中，请稍后尝试");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("type", 4);
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_VIP, bundle);
    }

//    public static void loufengPay(String str, String str2, int i, String str3) {
//        LouFengInfop louFengInfop = new LouFengInfop();
//        louFengInfop.setOrderId(str2);
//        louFengInfop.setOrderInfo(str3);
//        louFengInfop.setPrice(i);
//        louFengInfop.setOrderName(str);
//        Bundle bundle = new Bundle();
//        bundle.putParcelable(ApiConstant.DATA, louFengInfop);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_LOU_FENG, bundle);
//    }
//
//    public static void promotionInvatationBuy() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_VIP);
//    }
//
//    public static void payChargeRecord() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_CHARGE_RECORD);
//    }
//
//    public static void payChargeRecord(Bundle bundle) {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_CHARGE_RECORD, bundle);
//    }
//
//    public static void userPromotion() {
//        if (SessionManager.getDefault().getSessionUser().isPromoteVipSwitch()) {
//            promotionVip();
//        } else {
//            promotionShare();
//        }
//    }

//    public static void promotionVip() {
//        if (SessionManager.getDefault().getSessionUser().isPromoteVipSwitch()) {
//            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_PROMOTION_VIP);
//        } else {
//            ToastUtils.showShort("功能尚未开放，敬请期待！");
//        }
//    }
//
//    public static void promotionShare() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_PROMOTION_SHARE);
//    }

//    public static void accountManager() {
//        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
//        Bundle bundle = new Bundle();
//        bundle.putString(ApiConstant.MOBILE_NUM, sessionUser.getCellphone());
//        bundle.putString(ApiConstant.CONTRY_CODE, sessionUser.getCountryCode());
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_MODEL_ACCOUNT_MANAGER, bundle);
//    }

//    public static void historyRecord() {
//        EventBus.getDefault().post(new PagerData(RouterHub.USER_HISTORY, null), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
//    }
//
//    public static void attentionAndFans(Bundle bundle) {
//        EventBus.getDefault().post(new PagerData(RouterHub.LVideo.ATTENTION_AND_FAN, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
//    }
//
//    public static void hotRank(Bundle bundle) {
//        EventBus.getDefault().post(new PagerData(RouterHub.LVideo.LVIDEO_HOTRANK_FRAGMENT, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
//    }

    public static void upInfo(Bundle bundle) {
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_UPINFO_ACTIVITY, bundle);
    }

    public static void collect() {
        EventBus.getDefault().post(new PagerData(RouterHub.ContentComponent.CONTENT_COLLECT, null), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
    }

//    public static void uploadList(int i, int i2) {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", i);
//        bundle.putInt(ApiConstant.FROM, i2);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_WORKS_NEW_ACTIVITY, bundle);
//    }
//
//    public static void redemptionCode() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_REDEMPTION_CODE);
//    }
//
//    public static void redemptionCodeToMyCode() {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", 2);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_REDEMPTION_CODE, bundle);
//    }

//    public static void feedbackDetail() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_FEEDBACK_DETAIL);
//    }

    public static void message() {
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_NEW_MESSAGE);
    }

    public static void setting() {
        ARouter.getInstance().build(RouterHub.UserComponent.USER_SETTING).navigation(AppManager.getAppManager().getTopActivity(), 1000);
    }

    public static void cache() {
//        PermissionUtil.externalStorage(AppManager.getAppManager().getTopActivity(), new PermissionUtil.RequestPermission() { // from class: com.seven.movie.common.utils.StartActivityUtils.1
//            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
//            public void onRequestPermissionSuccess() {
//                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CacheComponent.CACHE_MY_CACHE);
//            }
//
//            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
//            public void onRequestPermissionFailure(List<String> list) {
                ToastUtils.showShort("请开启存储权限StartActivityUtil241");
//            }
//        });
    }

    public static void wallet() {
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_WALLET);
    }

//    public static void myPromotion() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_MY_PROMOTION);
//    }
//
//    public static void mySearchPromotion() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_MY_SEARCH_PROMOTION);
//    }
//
//    public static void withDraw() {
//        if (!ChannelInfoMgr.isWithDrawPaySwitch()) {
//            ToastUtils.showShort("功能维护中，请稍后尝试");
//        } else if (isLogin()) {
//            Bundle bundle = new Bundle();
//            bundle.putInt("type", 2);
//            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_NEW_WALLET, bundle);
//        }
//    }
//
//    public static void withDrawByType(int i) {
//        if (!ChannelInfoMgr.isWithDrawPaySwitch()) {
//            ToastUtils.showShort("功能维护中，请稍后尝试");
//            return;
//        }
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", 2);
//        bundle.putInt(ApiConstant.CASH_TYPE, i);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_NEW_WALLET, bundle);
//    }
//
//    public static void JCOrder() {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", 4);
//        bundle.putString(ApiConstant.SMALL_WEB.ALIAS, StringUtils.emptyString(ChannelInfoMgr.getChannelInfo().getAgentPayAppletAlias()));
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
//    }
//
//    public static void JCService(int i) {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", 6);
//        bundle.putInt(ApiConstant.JC_SERVICE_TYPE, i);
//        bundle.putString(ApiConstant.SMALL_WEB.ALIAS, StringUtils.emptyString(ChannelInfoMgr.getChannelInfo().getAgentCustomerAppletAlias()));
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
//    }

//    public static void gameApplets(String str) {
//        gameApplets(str, 7);
//    }

//    public static void gameApplets(String str, int i) {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", i);
//        bundle.putString(ApiConstant.SMALL_WEB.ALIAS, StringUtils.emptyString(str));
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
//    }

//    public static void gameH5Applets(String str, Map<String, Object> map) {
//        gameH5Applets(str, 0, map);
//    }

//    public static void gameH5Applets(String str, int i, Map<String, Object> map) {
//        SerializableMap serializableMap = new SerializableMap();
//        serializableMap.setStringObjectMap(map);
//        Bundle bundle = new Bundle();
//        bundle.putSerializable(ApiConstant.Applets.INIT_PARAMS, serializableMap);
//        bundle.putBoolean("is_on_line", true);
//        bundle.putInt("type", i);
//        bundle.putString(ApiConstant.Applets.WORK_PATH_KEY, StringUtils.emptyString(str));
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
//    }

//    public static void thirdApplets(ThirdLoginp thirdLoginp) {
//        if (thirdLoginp.getOpenType() == 2) {
//            gameH5Applets(thirdLoginp.getUrl(), thirdLoginp.getConfigInfo());
//        } else if (thirdLoginp.getOpenType() != 3) {
//            gameApplets(thirdLoginp.getUrl());
//        }
//    }
//
//    public static void playDetail(int i) {
//        EventBus.getDefault().post(Integer.valueOf(i), EventBusHub.PLAY_SCREEN.ENTRY_PLAY);
//    }
//
//    public static void folderDetail(int i, String str) {
//        Bundle bundle = new Bundle();
//        bundle.putLong(ApiConstant.VIDEO_ID, i);
//        bundle.putString("title", str);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CacheComponent.CACHE_FOLDER_DETAIL, bundle);
//    }
//
//    public static void cachePlayDetail(DownloadData downloadData) {
//        M3U8DloaderTask downTaskByVideoId = DownTaskUtil.getDownTaskByVideoId(downloadData.getId());
//        Bundle bundle = new Bundle();
//        bundle.putString(EventBusHub.DOWN.DOWNLOAD_KEY, downTaskByVideoId.getId());
//        bundle.putSerializable(EventBusHub.DOWN.DOWNLOAD_DATA, downloadData);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.APP_LOCAL_PLAYER, bundle);
//    }
//
//    public static void shareQR() {
//        Bundle bundle = new Bundle();
//        bundle.putBoolean("type", true);
//        ARouterUtils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_SHARE_QR, bundle);
//    }

//    public static void rechargeHelp() {
//        ARouterUtils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_HELP);
//    }
//
//    public static void privilegeIntro() {
//        ARouterUtils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_PRIVILEGE_INTRO);
//    }
//
//    public static void castScreenTips() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.APP_CASET_SCREEN_TIPS);
//    }

//    public static void paymentPassword() {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", 102);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_PASSWORD, bundle);
//    }

//    public static void accountDetail() {
//        accountDetail(null);
//    }

//    public static void accountDetail(Bundle bundle) {
//        if (bundle != null) {
//            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_CASHIN_ORDER, bundle);
//        } else {
//            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_CASHIN_ORDER);
//        }
//    }

//    public static void makeMoney() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_MAKE_MONEY);
//    }

    public static boolean isLogin() {
        if (SessionManager.getDefault().isLogin()) {
            return true;
        }
        LoginDialog loginDialog = new LoginDialog(AppManager.getAppManager().getTopActivity());
        loginDialog.setText("使用此功能，请先登录");
        loginDialog.setRightOnClickListener($$Lambda$StartActivityUtils$yX1VdNgxo1YlOvYRq733KrTFINc.INSTANCE);
        loginDialog.show();
        return false;
    }

    public static boolean isLogin(Context context, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener) {
        if (SessionManager.getDefault().isLogin()) {
            return true;
        }
        LoginDialog loginDialog = new LoginDialog(context);
        loginDialog.setText("使用此功能，请先登录");
        loginDialog.setRightOnClickListener(onClickListener2);
        loginDialog.setLeftOnClickListener(onClickListener);
        loginDialog.setOnDismissListener(onDismissListener);
        loginDialog.show();
        return false;
    }

    public static boolean isLogin(String str) {
        if (SessionManager.getDefault().isLogin()) {
            return true;
        }
        LoginDialog loginDialog = new LoginDialog(AppManager.getAppManager().getTopActivity());
        loginDialog.setText(str);
        loginDialog.setRightOnClickListener($$Lambda$StartActivityUtils$NlcYdkwi1NZGZH_JPonFSiff6mY.INSTANCE);
        loginDialog.show();
        return false;
    }

    public static void avatar() {
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_AVATAR);
    }

//    public static void quotaConversion() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_QUOTA_CONVERSION);
//    }
//
//    public static void recylingDialog(QuotaConversionWalletp quotaConversionWalletp, int i, long j) {
//        Bundle bundle = new Bundle();
//        bundle.putParcelable(ApiConstant.DATA, quotaConversionWalletp);
//        bundle.putInt("type", i);
//        bundle.putLong("balance", j);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_RECYCLING_DIALOG, bundle);
//    }

//    public static void gameCenter() {
//        PageNavigation pageNavigation = ChannelInfoMgr.getInstance().getPageNavigation();
//        if (pageNavigation.navIndexToGame() != -1) {
//            SessionManager.getDefault().putCommonCache(EventBusHub.HOME_GAME_SELECT, true);
//            EventBus.getDefault().post(Integer.valueOf(pageNavigation.navIndexToGame()), EventBusHub.MAIN.PAGE_TO_INDEX_ID);
//        } else if (pageNavigation.checkPageNavIndex(4) != -1) {
//            EventBus.getDefault().post(Integer.valueOf(pageNavigation.checkPageNavIndex(4)), EventBusHub.MAIN.PAGE_TO_INDEX_ID);
//        } else if (ChannelInfoMgr.isOpenGamecenter()) {
//            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_GAME_CENTER_NEW_MAIN);
//        } else {
//            ToastUtils.showShort("功能尚未开放，敬请期待！");
//        }
//    }

    public static void creator() {
        PageNavigation pageNavigation = ChannelInfoMgr.getInstance().getPageNavigation();
        if (pageNavigation.checkPageNavIndex(6) != -1) {
            EventBus.getDefault().post(Integer.valueOf(pageNavigation.checkPageNavIndex(6)), EventBusHub.MAIN.PAGE_TO_INDEX_ID);
        } else {
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_CREATION_CENTER_NEW);
        }
    }

//    public static void universalPromotion() {
//        PageNavigation pageNavigation = ChannelInfoMgr.getInstance().getPageNavigation();
//        if (pageNavigation.checkPageNavIndex(5) != -1) {
//            EventBus.getDefault().post(Integer.valueOf(pageNavigation.checkPageNavIndex(5)), EventBusHub.MAIN.PAGE_TO_INDEX_ID);
//            return;
//        }
//        Bundle bundle = new Bundle();
//        bundle.putBoolean(ApiConstant.IS_ACTIVITY, true);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_UNIVERSAL_PROMOTION_MAIN_ACTIVITY, bundle);
//    }

    @PermissionCheck({1})
    public static void upload() {
        PermissionAspect.aspectOf().aroundJoinPointPermissionCheck(new AjcClosure1(new Object[]{Factory.makeJP(ajc$tjp_0, null, null)}).linkClosureAndJoinPoint(65536));
    }

    static final /* synthetic */ void upload_aroundBody0(JoinPoint joinPoint) {
        ARouter.getInstance().build(RouterHub.UploadComponent.UPLOAD_TIPS_SERVICE).withFlags(67108864).navigation(AppManager.getAppManager().getTopActivity());
    }

//    public static void uploadVideo(String str, long j, long j2, String str2) {
//        Bundle bundle = new Bundle();
//        bundle.putString(ApiConstant.DATA, str);
//        bundle.putLong("duration", j);
//        bundle.putLong(ApiConstant.VIDEO_SIZE, j2);
//        bundle.putString(ApiConstant.DURATION_UPLOAD_CONFIG, str2);
//        ARouter.getInstance().build(RouterHub.LVideo.LVIDEO_UPLOAD_ACTIVITY).withFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR).with(bundle).navigation(AppManager.getAppManager().getTopActivity());
//    }
//
//    public static void videoCut(String str) {
//        Bundle bundle = new Bundle();
//        bundle.putString(ApiConstant.DATA, str);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_SELECT_VIDEO_CUT_ACTIVITY, bundle);
//    }
//
//    public static void uploadExplanation(Bundle bundle) {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_EXPLANATION_ACTIVITY, bundle);
//    }
//
//    public static void shareActivity(Bundle bundle) {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SHARE_ACTIVITY_WEB, bundle);
//    }
//
//    public static void normalWebviewActivity(Bundle bundle) {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SHARE_NORMAL_ACTIVITY_WEB, bundle);
//    }
//
//    public static void myBuyVideo() {
//        myBuyVideo(1);
//    }

//    public static void myBuyVideo(int i) {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", i);
//        EventBus.getDefault().post(new PagerData(RouterHub.LVideo.LVIDEO_MY_PURCHASE_ACTIVITY, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
//    }

//    public static void questionDetail(Bundle bundle) {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_QUESTION_DETAIL, bundle);
//    }
//
//    public static void upCenter() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_LEVEL_CENTER_ACTIVITY);
//    }

//    public static void playerActivity(int i) {
//        openPlayerActivity(i, false, 0, null);
//    }
//
//    public static void playerActivity(int i, boolean z, int i2) {
//        openPlayerActivity(i, z, i2, null);
//    }
//
//    public static void playerActivity(int i, boolean z, int i2, int i3) {
//        openPlayerActivity(i, z, i2, null, null, i3);
//    }
//
//    public static void playerActivity(int i, boolean z, PVideoDetail pVideoDetail, PVideoAddr pVideoAddr, int i2) {
//        openPlayerActivity(i, z, 0, pVideoDetail, pVideoAddr, i2);
//    }

//    private static void openPlayerActivity(int i, boolean z, int i2, PVideoDetail pVideoDetail) {
//        openPlayerActivity(i, z, i2, pVideoDetail, null, 0);
//    }

//    private static void openPlayerActivity(int i, boolean z, int i2, PVideoDetail pVideoDetail, PVideoAddr pVideoAddr, int i3) {
//        Bundle bundle = new Bundle();
//        bundle.putInt("args_video_id", i);
//        bundle.putInt(RouterHub.PlayerComponent.ARGS_VIDEO_COMMENT_ID, i2);
//        bundle.putBoolean(RouterHub.PlayerComponent.ARGS_VIDEO_OPEN_COMMENT, z);
//        bundle.putInt(RouterHub.PlayerComponent.ARGS_VIDEO_PLAY_TYPE_ID, i3);
//        if (pVideoDetail != null) {
//            bundle.putParcelable(RouterHub.PlayerComponent.ARGS_VIDEO_DETAIL, pVideoDetail);
//        }
//        if (pVideoAddr != null) {
//            bundle.putParcelable(RouterHub.PlayerComponent.ARGS_VIDEO_ADDRESS, pVideoAddr);
//        }
//        ARouter.getInstance().build(RouterHub.PlayerComponent.PLAYER_DETAIL_ACTIVITY).with(bundle).withFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR).navigation(AppManager.getAppManager().getTopActivity());
//    }

//    public static void openLVideoPlayerActivity(int i, int i2) {
//        Bundle bundle = new Bundle();
//        bundle.putInt(ApiConstant.VIDEO_ID, i);
//        bundle.putInt("args_video_comment_id", i2);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_SINGLE_VIDEO_ACTIVITY, bundle);
//    }

//    public static void openLVideoPlayerActivity(int i) {
//        openLVideoPlayerActivity(i, 0);
//    }
//
//    public static void openReviewLongVideoDetail(Bundle bundle) {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.APP_LONG_VIDEO_REVIEW_DETAIL, bundle);
//    }

    public static void signature() {
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_SIGNATURE);
    }

//    public static void communitySendPost(Activity activity) {
//        communitySendPost(activity, null);
//    }

//    public static void communitySendPost(Activity activity, int[] iArr) {
//        communitySendPost(activity, iArr, "", 0);
//    }

//    public static void communitySendPost(Activity activity, int[] iArr, String str, int i) {
//        if (!((UploadService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE)).isUploadTask()) {
//            ToastUtils.showShort("您目前尚有贴子正在上传，请上传完后再试");
//        } else if (!SessionManager.getDefault().isSVIPUP()) {
//            PopupWindowService popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
//            if (TextUtils.isEmpty(str)) {
//                str = "成为【超级VIP】即可发布帖子";
//            }
//            popupWindowService.centerPopupChoose(activity, str, "去购买", new OnConfirm() { // from class: com.seven.movie.common.utils.StartActivityUtils.2
//                @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
//                public void onConfirm() {
//                    StartActivityUtils.promotionVIPBuy();
//                }
//            }, "取消", null);
//        } else {
//            Bundle bundle = new Bundle();
//            if (!(iArr == null || iArr.length == 0)) {
//                bundle.putIntArray(RouterHub.CommunityComponent.ARGS_COMMUNITY_POST_TAG_IDS, iArr);
//            }
//            bundle.putInt(RouterHub.CommunityComponent.ARGS_COMMUNITY_POST_TYPE, i);
//            Utils.navigation(activity, RouterHub.CommunityComponent.COMMUNITY_POST_CONTENT_ACTIVITY, bundle);
//        }
//    }

//    public static void startBlogTag(int i, String str) {
//        Bundle bundle = new Bundle();
//        bundle.putParcelable(EventBusHub.Community.TAG_DATA, new TagDto(i, str));
//        ARouter.getInstance().build(RouterHub.CommunityComponent.COMMUNITY_TAG_DETAIL_ACTIVITY).with(bundle).withFlags(335544320).navigation(AppManager.getAppManager().getTopActivity());
//    }

//    public static void startCommunity() {
//        int checkPageNavIndex = ChannelInfoMgr.getInstance().getPageNavigation().checkPageNavIndex(13);
//        if (!Values.getInstance().getMainActivityName().equals(AppManager.getAppManager().getTopActivity().getClass().getSimpleName())) {
//            ARouter.getInstance().build(RouterHub.CommunityComponent.COMMUNITY_HOME_ACTIVITY).withFlags(335544320).navigation(AppManager.getAppManager().getTopActivity());
//        } else if (checkPageNavIndex == -1) {
//            ARouter.getInstance().build(RouterHub.CommunityComponent.COMMUNITY_HOME_ACTIVITY).withFlags(335544320).navigation(AppManager.getAppManager().getTopActivity());
//        } else {
//            EventBus.getDefault().post(Integer.valueOf(checkPageNavIndex), EventBusHub.MAIN.PAGE_TO_INDEX_ID);
//        }
//    }

//    public static void startCommunityDetail(int i, PageResponse pageResponse) {
//        startCommunityDetail(i, pageResponse, -1, -1);
//    }

//    public static void startCommunityDetail(int i, PageResponse pageResponse, int i2, int i3) {
//        Bundle bundle = new Bundle();
//        if (pageResponse != null) {
//            bundle.putParcelable(EventBusHub.Community.DETAIL_DATA, pageResponse);
//        }
//        if (i != 0) {
//            bundle.putInt(EventBusHub.Community.DETAIL_POSTS_ID, i);
//        }
//        bundle.putInt(EventBusHub.Community.DETAIL_PAGE_ID, i2);
//        bundle.putInt(EventBusHub.Community.DETAIL_POSITION, i3);
//        ARouter.getInstance().build(RouterHub.CommunityComponent.COMMUNITY_DETAIL_ACTIVITY).with(bundle).withFlags(335544320).navigation(AppManager.getAppManager().getTopActivity());
//    }

//    public static void startCommunityApplyMovieDetail(int i, int i2) {
//        Bundle bundle = new Bundle();
//        if (i != 0) {
//            bundle.putInt(EventBusHub.Community.DETAIL_POSTS_ID, i);
//            bundle.putInt(EventBusHub.Community.DETAIL_POSITION, i2);
//        }
//        ARouter.getInstance().build(RouterHub.CommunityComponent.COMMUNITY_APPLY_MOVIE_DETAIL_ACTIVITY).with(bundle).withFlags(335544320).navigation(AppManager.getAppManager().getTopActivity());
//    }

//    public static void startChatList() {
//        startChatList(false);
//    }

//    public static void startChatList(boolean z) {
//        Bundle bundle = new Bundle();
//        bundle.putBoolean(ApiConstant.IS_LOUFENG, z);
//        ARouter.getInstance().build(RouterHub.ChatComponent.CHAT_LIST_ACTIVITY).with(bundle).navigation(AppManager.getAppManager().getTopActivity());
//    }

//    public static void startChatSession(int i) {
//        startChatSession(i, false);
//    }

//    public static void startChatSession(int i, Boolean bool) {
//        Bundle bundle = new Bundle();
//        bundle.putInt(RouterHub.ChatComponent.ARGS_CHAT_SESSION_FROM_UID, i);
//        bundle.putBoolean(ApiConstant.IS_LOUFENG, bool.booleanValue());
//        ARouter.getInstance().build(RouterHub.ChatComponent.CHAT_SESSION_ACTIVITY).with(bundle).navigation(AppManager.getAppManager().getTopActivity());
//    }

//    public static void startAgentMakeMoney() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_PROMOTION_MAKE_MONEY);
//    }
//
//    public static void changeUser() {
//        List<Activity> activityList = AppManager.getAppManager().getActivityList();
//        if (activityList.size() >= 2) {
//            for (int i = 0; i < activityList.size() - 1; i++) {
//                activityList.get(i).finish();
//            }
//        }
//        ARouter.getInstance().build(RouterHub.APP_MAIN_ACTIVITY).withBoolean(RouterHub.APP_MAIN_ACTIVITY_ARGS_IS_NEW_USER, true).navigation(AppManager.getAppManager().getTopActivity());
//        AppManager.getAppManager().getTopActivity().finish();
//    }

//    public static void startOneDollerDating(int i) {
//        startOneDollerDating(i, 1, 1);
//    }
//
//    public static void startOneDollerDating(int i, int i2) {
//        startOneDollerDating(i, i2, 2);
//    }

//    public static void startOneDollerDating(int i, int i2, int i3) {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", i);
//        bundle.putInt(ApiConstant.DATA, i2);
//        bundle.putInt(ApiConstant.FROM, i3);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CommunityComponent.COMMUNITY_ONE_DOLLAR_DATING_ACTIVITY, bundle);
//    }

//    public static void startInvestRecord(OneDollarResponse oneDollarResponse) {
//        Bundle bundle = new Bundle();
//        bundle.putParcelable(ApiConstant.DATA, oneDollarResponse);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CommunityComponent.COMMUNITY_INVEST_RECORD_ACTIVITY, bundle);
//    }

//    public static void startMyInvest() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CommunityComponent.COMMUNITY_MY_INVEST_ACTIVITY);
//    }

//    public static void startShowBigPic(ImageView imageView, String str) {
//        ((PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE)).imageViewerPopupView(AppManager.getAppManager().getTopActivity(), imageView, str);
//    }

//    public static void startUploadRechargeRecord(String str, int i) {
//        Bundle bundle = new Bundle();
//        bundle.putString(ApiConstant.DATA, str);
//        bundle.putInt("position", i);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_RECHARGE_RECORD, bundle);
//    }

//    public static void startCommunityPreview(int i, ArrayList<CommunityTypeItem> arrayList) {
//        Bundle bundle = new Bundle();
//        bundle.putInt(CommunityPreviewActivity.SELECT, i);
//        bundle.putParcelableArrayList(CommunityPreviewActivity.DATA, arrayList);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CommunityComponent.COMMUNITY_PREVIEW_ACTIVITY, bundle);
//    }

//    public static void startFeedBackDetail(int i, String str) {
//        startFeedBackDetail(i, str, false);
//    }

//    public static void startFeedBackDetail(int i, String str, boolean z) {
//        startFeedBackDetail(i, str, z, 0, "", "");
//    }

//    public static void startFeedBackDetail(int i, String str, boolean z, int i2, String str2, String str3) {
//        startFeedBackDetail(i, str, z, i2, str2, "", 0, str3);
//    }

//    public static void startFeedBackDetail(int i, String str, boolean z, String str2, int i2) {
//        startFeedBackDetail(i, str, z, 0, "", str2, i2, "");
//    }

//    public static void startFeedBackDetail(int i, String str, boolean z, int i2, String str2, String str3, int i3, String str4) {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", i);
//        bundle.putString("title", str);
//        bundle.putBoolean(ApiConstant.IS_OTHER_INTO, z);
//        bundle.putInt(ApiConstant.VIDEO_ID, i2);
//        bundle.putString(ApiConstant.GOODS_ID, str3);
//        bundle.putInt(ApiConstant.RECHARGE_ID, i3);
//        bundle.putString(ApiConstant.FILM_NAME, str2);
//        bundle.putString(ApiConstant.CLIENT_FAIL_REASON, str4);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_FEEDBACK_DETAIL_2, bundle);
//    }

//    public static void startFeedBackOrder() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_FEEDBACK_ORDER);
//    }
//
//    public static void startFeedBackOrder2(int i) {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", i);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_FEEDBACK_ORDER_2, bundle);
//    }
//
//    public static void startFeedBackHistory() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_FEEDBACK_HISTORY);
//    }

    public static void startChatOrder(String str) {
        ARouter.getInstance().build(RouterHub.ChatComponent.CHAT_ORDER_SESSION_ACTIVITY).withString(RouterHub.ChatComponent.ARGS_ORDER_CHAT_SESSION_WORK_CODE, str).navigation(AppManager.getAppManager().getTopActivity());
    }

//    public static void startVipRights() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_VIP_RIGHTS);
//    }
//
//    public static void startGameActivity(int i) {
//        Bundle bundle = new Bundle();
//        bundle.putInt(ApiConstant.GAME_ID, i);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_GAME_ACTIVITY, bundle);
//    }
//
//    public static void startGamePromotion() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_GAME_PROMOTIONS);
//    }
//
//    public static void startSearchCommit(int i) {
//        Bundle bundle = new Bundle();
//        bundle.putInt(ApiConstant.OBJ_ID, i);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SEARCH_COMMIT_ACTIVITY, bundle);
//    }
//
//    public static void startMyApplyMovie() {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CommunityComponent.COMMUNITY_MY_APPLY_MOVIE_ACTIVITY);
//    }
//
//    public static void startAllMovie(int i, int i2, int i3, boolean z) {
//        Bundle bundle = new Bundle();
//        bundle.putInt("args_video_comment_id", i);
//        bundle.putInt(ApiConstant.UP_ID, i2);
//        bundle.putInt(ApiConstant.BEST_ID, i3);
//        bundle.putBoolean(ApiConstant.SHOW_SELECT_BEST_MOVIE, z);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CommunityComponent.COMMUNITY_FUSH_MOVIE_ACTIVITY, bundle);
//    }

//    public static void startSearchMcn(int i, int i2) {
//        Bundle bundle = new Bundle();
//        bundle.putInt("type", i);
//        bundle.putInt(EventBusHub.SEARCH_TYPE, i2);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SEARCH_MCN_RESULT_ACTIVITY, bundle);
//    }

//    public static void startSearchApplyMovie(int i) {
//        Bundle bundle = new Bundle();
//        bundle.putInt(ApiConstant.OBJ_ID, i);
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SEARCH_APPLY_MOVIE_ACTIVITY, bundle);
//    }
//
//    public static void startActressDetail(Bundle bundle) {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.ACTRESS_CLASSIFY_DETAIL_ACTIVITY, bundle);
//    }
//
//    public static void startPayHelper(Bundle bundle) {
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SHARE_PAY_HELPER, bundle);
//    }
}

final /* synthetic */ class $$Lambda$StartActivityUtils$NlcYdkwi1NZGZH_JPonFSiff6mY implements View.OnClickListener {
    public static final /* synthetic */ $$Lambda$StartActivityUtils$NlcYdkwi1NZGZH_JPonFSiff6mY INSTANCE = new $$Lambda$StartActivityUtils$NlcYdkwi1NZGZH_JPonFSiff6mY();

    private /* synthetic */ $$Lambda$StartActivityUtils$NlcYdkwi1NZGZH_JPonFSiff6mY() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        StartActivityUtils.login();
    }
}







/* compiled from: lambda */
/* renamed from: com.seven.movie.common.utils.-$$Lambda$StartActivityUtils$yX1VdNgxo1YlOvYRq733KrTFINc  reason: invalid class name */
/* loaded from: classes10.dex */
final /* synthetic */ class $$Lambda$StartActivityUtils$yX1VdNgxo1YlOvYRq733KrTFINc implements View.OnClickListener {
    public static final /* synthetic */ $$Lambda$StartActivityUtils$yX1VdNgxo1YlOvYRq733KrTFINc INSTANCE = new $$Lambda$StartActivityUtils$yX1VdNgxo1YlOvYRq733KrTFINc();

    private /* synthetic */ $$Lambda$StartActivityUtils$yX1VdNgxo1YlOvYRq733KrTFINc() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        StartActivityUtils.login();
    }
}

