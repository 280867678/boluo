package com.slzhibo.library.http;

import android.support.annotation.NonNull;
import com.slzhibo.library.http.bean.HttpResultModel;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.AnchorStartLiveEntity;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.model.AppealInfoEntity;
import com.slzhibo.library.model.AwardDetailEntity;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.BoomStatusEntity;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.model.CarHistoryRecordEntity;
import com.slzhibo.library.model.ChatPreviewEntity;
import com.slzhibo.library.model.CheckTicketEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.CoverEntity;
import com.slzhibo.library.model.ExpenseCarDetailEntity;
import com.slzhibo.library.model.ExpenseMenuEntity;
import com.slzhibo.library.model.FastLoginEntity;
import com.slzhibo.library.model.GameEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftIncomeExpenseDetail;
import com.slzhibo.library.model.GiftWallEntity;
import com.slzhibo.library.model.GuardIncomeExpenseDetail;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.HJProductIncomeExpenseEntity;
import com.slzhibo.library.model.HJProductKeyEntity;
import com.slzhibo.library.model.HJProductPreUploadEntity;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.model.HdDrawEndEntity;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.model.IncomeMenuEntity;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.model.LYDevEntity;
import com.slzhibo.library.model.LYModelDataEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveAdEntity;
import com.slzhibo.library.model.LiveEndEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveEvaluationEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.LiveInitInfoEntity;
import com.slzhibo.library.model.LiveItemEntity;
import com.slzhibo.library.model.LivePreNoticeEntity;
import com.slzhibo.library.model.LiveStatusEntity;
import com.slzhibo.library.model.LogEventConfigEntity;
import com.slzhibo.library.model.LotteryLuckReportEntity;
import com.slzhibo.library.model.LotteryRecordEntity;
import com.slzhibo.library.model.LotteryTicketNumEntity;
import com.slzhibo.library.model.LotteryTurntableDrawEntity;
import com.slzhibo.library.model.LotteryTurntableInfoEntity;
import com.slzhibo.library.model.LotteryUserRankEntity;
import com.slzhibo.library.model.LuckValueEntity;
import com.slzhibo.library.model.MedalEntity;
import com.slzhibo.library.model.MessageDetailEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.MyCarEntity;
import com.slzhibo.library.model.MyClanEntity;
import com.slzhibo.library.model.MyLiveEntity;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.model.MyTicketEntity;
import com.slzhibo.library.model.NobilityDownLoadEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import com.slzhibo.library.model.NobleIncomeExpenseEntity;
import com.slzhibo.library.model.OnLineUsersEntity;
import com.slzhibo.library.model.PKConfigEntity;
import com.slzhibo.library.model.PKRecordEntity;
import com.slzhibo.library.model.PaidLiveIncomeExpenseEntity;
import com.slzhibo.library.model.PayLiveEntity;
import com.slzhibo.library.model.PopularCardEntity;
import com.slzhibo.library.model.PropConfigEntity;
import com.slzhibo.library.model.PropsIncomeExpenseDetail;
import com.slzhibo.library.model.QMInteractTaskConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.QMInteractTaskListEntity;
import com.slzhibo.library.model.ReceiveGiftRecordPageEntity;
import com.slzhibo.library.model.RelationLastLiveEntity;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.model.ScoreGiftIncomeExpenseDetail;
import com.slzhibo.library.model.StartLiveNotifyEntity;
import com.slzhibo.library.model.StartLiveVerifyEntity;
import com.slzhibo.library.model.SysParamsInfoEntity;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.model.TicketRoomInfoEntity;
import com.slzhibo.library.model.TrumpetStatusEntity;
import com.slzhibo.library.model.TurntableGiftIncomeExpenseDetail;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.model.UserAchieveEntity;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.WSAddressEntity;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.model.YYNoticeEntity;
import com.slzhibo.library.model.YYRTCEntity;
import com.slzhibo.library.model.cache.VersionCacheEntity;
import com.slzhibo.library.model.db.GiftBoxEntity;
import f.a.m;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* loaded from: classes2.dex */
public interface ApiService {
    public static final String BASE_START_LIVE_NOTIFY_URL = "tl/live/startLiveNotify/";
    public static final String BASE_TL_ACTIVITY_URL = "tl/activity/";
    public static final String BASE_TL_ANCHOR_INCOME_SERVER_URL = "tl/statistic/mobile/anchor/income";
    public static final String BASE_TL_ANCHOR_PK_LM_URL = "tl/anchorPk/lianmai/";
    public static final String BASE_TL_ANCHOR_PK_URL = "tl/anchorPk/";
    public static final String BASE_TL_AUDIO_URL = "tl/audio/";
    public static final String BASE_TL_AUDIO_VIDEO_ROOM_ANCHOR_URL = "tl/audio/videoRoom/anchor/";
    public static final String BASE_TL_AUDIO_VIDEO_ROOM_URL = "tl/audio/videoRoom/";
    public static final String BASE_TL_AUDIO_VIDEO_ROOM_USER_URL = "tl/audio/videoRoom/user/";
    public static final String BASE_TL_AUDIO_VOICE_ROOM_ANCHOR_URL = "tl/audio/voiceRoom/anchor/";
    public static final String BASE_TL_AUDIO_VOICE_ROOM_URL = "tl/audio/voiceRoom/";
    public static final String BASE_TL_AUDIO_VOICE_ROOM_USER_URL = "tl/audio/voiceRoom/user/";
    public static final String BASE_TL_AUTH_URL = "tl/auth/";
    public static final String BASE_TL_AUTH_USER_SERVICE_INDEX_URL = "tl/auth/userService/mobile/index/";
    public static final String BASE_TL_BLUETOOTH_URL = "tl/activity/bluetooth/";
    public static final String BASE_TL_CLAN_URL = "tl/clan/clanAdmin/";
    public static final String BASE_TL_EXP_ROOM_ACTION = "tl/exp/room/action";
    public static final String BASE_TL_FOLLOW_SERVER_URL = "tl/follow/mobile/follow/";
    public static final String BASE_TL_GAME_URL = "tl/shop/game/";
    public static final String BASE_TL_GIFT_ANCHOR_INCOME_SERVER_URL = "tl/gift/mobile/anchor/income/";
    public static final String BASE_TL_GIFT_ANCHOR_SERVER_URL = "tl/gift/anchor/";
    public static final String BASE_TL_GIFT_SERVER_URL = "tl/gift/";
    public static final String BASE_TL_GUARD_ANCHOR_INCOME_SERVER_URL = "tl/guard/mobile/anchor/income/";
    public static final String BASE_TL_GUARD_SERVER_URL = "tl/guard/";
    public static final String BASE_TL_GUARD_V1_SERVER_URL = "tl/guard/v1/guard/";
    public static final String BASE_TL_IMPRESSION_URL = "tl/user/impression/";
    public static final String BASE_TL_INDEX_ADV_URL = "tl/index/adv/";
    public static final String BASE_TL_INDEX_CACHE_URL = "tl/index/cache/";
    public static final String BASE_TL_INDEX_LIVE_URL = "tl/index/live/";
    public static final String BASE_TL_INDEX_MOBILE_URL = "tl/index/mobile/";
    public static final String BASE_TL_INDEX_SEARCH_URL = "tl/index/search/";
    public static final String BASE_TL_INDEX_URL = "tl/index/";
    public static final String BASE_TL_INTIMATE_ANCHOR_URL = "tl/activity/intimate/anchor/";
    public static final String BASE_TL_INTIMATE_URL = "tl/activity/intimate/";
    public static final String BASE_TL_INTIMATE_USER_URL = "tl/activity/intimate/user/";
    public static final String BASE_TL_ITEM_GIFT_BOX_SERVER_URL = "tl/item/giftBox/";
    public static final String BASE_TL_ITEM_MOBILE_SERVER_URL = "tl/item/mobile/";
    public static final String BASE_TL_ITEM_PROPS_SERVER_URL = "tl/item/mobile/props/";
    public static final String BASE_TL_ITEM_SERVER_URL = "tl/item/";
    public static final String BASE_TL_ITEM_TASK_BOX_SERVER_URL = "tl/item/taskBox/";
    public static final String BASE_TL_ITEM_USER_PROPS_SERVER_URL = "tl/item/mobile/userProps/";
    public static final String BASE_TL_LIVE_CORE_MOBILE_LIVE_URL = "tl/liveCore/mobile/live/";
    public static final String BASE_TL_LIVE_CORE_URL = "tl/liveCore/";
    public static final String BASE_TL_LIVE_DRAW_URL = "tl/activity/liveDraw/";
    public static final String BASE_TL_LIVE_HISTORY_URL = "tl/liveHistory/";
    public static final String BASE_TL_LIVE_MANGE_MOBILE_MY_LIVE_URL = "tl/liveManage/mobile/myLive/";
    public static final String BASE_TL_LIVE_MANGE_URL = "tl/liveManage/";
    public static final String BASE_TL_LIVE_MOBILE_LIVE_URL = "tl/live/mobile/live/";
    public static final String BASE_TL_LIVE_MOBILE_MY_LIVE_URL = "tl/live/mobile/myLive/";
    public static final String BASE_TL_LIVE_MOBILE_URL = "tl/live/mobile/";
    public static final String BASE_TL_LIVE_TICKET_ROOM_URL = "tl/live/ticketRoom/";
    public static final String BASE_TL_LIVE_URL = "tl/live/";
    public static final String BASE_TL_MESSAGE_URL = "tl/activity/messageBox/";
    public static final String BASE_TL_MOBILE_STATISTICS_SERVER_URL = "tl/statistic/mobile/statistics/";
    public static final String BASE_TL_MOBILE_STATISTIC_SERVER_URL = "tl/statistic/mobile/";
    public static final String BASE_TL_NOBILITY_SERVER_URL = "tl/nobility/";
    public static final String BASE_TL_POPULARITY_CARD = "tl/shop/myPopularityCard/";
    public static final String BASE_TL_REPORT_SERVER_URL = "tl/offence/offenceContent/";
    public static final String BASE_TL_SHOP_CAR_SERVER_URL = "tl/shop/car/";
    public static final String BASE_TL_SHOP_SERVER_URL = "tl/shop/";
    public static final String BASE_TL_STATISTIC_SERVER_URL = "tl/statistic/";
    public static final String BASE_TL_STATISTIC_USER_EXPENSE_SERVER_URL = "tl/statistic/user/expense/";
    public static final String BASE_TL_STORE_ANCHOR_PRODUCT_ITEM_URL = "tl/store/anchor/productItem/";
    public static final String BASE_TL_STORE_ANCHOR_PRODUCT_URL = "tl/store/anchor/product/";
    public static final String BASE_TL_STORE_ANCHOR_URL = "tl/store/anchor/";
    public static final String BASE_TL_STORE_PRODUCT_URL = "tl/store/product/";
    public static final String BASE_TL_STORE_URL = "tl/store/";
    public static final String BASE_TL_STORE_USER_PRODUCT_URL = "tl/store/user/product/";
    public static final String BASE_TL_STORE_USER_URL = "tl/store/user/";
    public static final String BASE_TL_STREAM_SERVER_URL = "tl/streams/stream/";
    public static final String BASE_TL_TURNTABLE_SERVER_URL = "tl/turntable/";
    public static final String BASE_TL_URL = "tl/";
    public static final String BASE_TL_USER_ANCHOR_URL = "tl/user/anchor/";
    public static final String BASE_TL_USER_EXPENSE_SERVER_URL = "tl/statistic/mobile/user/expense";
    public static final String BASE_TL_USER_MOBILE_SERVER_URL = "tl/user/userService/mobile/";
    public static final String BASE_TL_USER_MOBILE_URL = "tl/user/mobile/";
    public static final String BASE_TL_USER_URL = "tl/user/";
    public static final String BASE_USER_CHAT_URL = "tl/chat/userMark/";
    public static final String BASE_USER_MARK_URL = "tl/user/userMark/";

    @POST("tl/activity/liveDraw/saveWinningUserAddress")
    m<HttpResultModel<Object>> addAddress(@Body Map<String, Object> map);

    @POST("tl/store/productItem/addWatchTimes")
    m<HttpResultModel<Object>> addWatchTimesReportService(@Body Map<String, Object> map);

    @POST("tl/activity/messageBox//addWinningMessage")
    m<HttpResultModel<Object>> addWinningMessage(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/intimateTaskList")
    m<HttpResultModel<List<QMInteractTaskEntity>>> anchorAcceptedTaskListService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/intimateTaskList")
    m<HttpResultModel<HttpResultPageModel<QMInteractTaskEntity>>> anchorSelectTaskListService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/showTask")
    m<HttpResultModel<QMInteractTaskListEntity>> anchorShowTaskListService(@Body Map<String, Object> map);

    @POST("tl/auth/quickLogin/authorizedLogin")
    m<HttpResultModel<FastLoginEntity>> authorizedLoginService(@Body Map<String, Object> map);

    @POST("tl/activity/bluetooth/countdown")
    m<HttpResultModel<Object>> bluetoothCountdownService(@Body Map<String, Object> map);

    @POST("tl/activity/bluetooth/send")
    m<HttpResultModel<LYDevEntity>> bluetoothSendService(@Body Map<String, Object> map);

    @POST("tl/activity/bluetooth/tease")
    m<HttpResultModel<Object>> bluetoothTeaseService(@Body Map<String, Object> map);

    @POST("tl/live/mobile/live/broadcastClickCountUpdate")
    m<HttpResultModel<Object>> broadcastClickCountUpdate(@Body Map<String, Object> map);

    @POST("tl/activity/liveDraw/cancelAppeal")
    m<HttpResultModel<HttpResultPageModel<Object>>> cancelAppealInfoService(@Body Map<String, Object> map);

    @POST("tl/user/userMark/cancel")
    m<HttpResultModel<Object>> cancelWearCenterService(@Body Map<String, Object> map);

    @POST("tl/liveCore/mobile/live/submit/changeLiveStream")
    m<HttpResultModel<Object>> changeLiveStreamService(@Body Map<String, Object> map);

    @POST("tl/item/taskBox/finished")
    m<HttpResultModel<Object>> changeTaskState(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/chargeTaskDel")
    m<HttpResultModel<Object>> chargeTaskDelService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/chargeTaskList")
    m<HttpResultModel<List<QMInteractTaskEntity>>> chargeTaskListService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/publish")
    m<HttpResultModel<Object>> chargeTaskPublishService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/chargeTaskUpdate")
    m<HttpResultModel<QMInteractTaskEntity>> chargeTaskUpdateService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/configGiftThreshold")
    m<HttpResultModel<Object>> configGiftThresholdService(@Body Map<String, Object> map);

    @Streaming
    @GET
    m<ResponseBody> downLoadFile(@NonNull @Url String str);

    @POST("tl/user/userMark/equip")
    m<HttpResultModel<Object>> equipWearCenterService(@Body Map<String, Object> map);

    @POST("tl/shop/game/anchorIncome/list")
    m<HttpResultModel<HttpResultPageModel<GameEntity>>> gameAnchorIncomeListService(@Body Map<String, Object> map);

    @POST("tl/shop/game/anchorIncome")
    m<HttpResultModel<GameEntity>> gameAnchorIncomeService(@Body Map<String, Object> map);

    @POST("tl/shop/game/clanAdminIncome/list")
    m<HttpResultModel<HttpResultPageModel<GameEntity>>> gameClanAdminIncomeListService(@Body Map<String, Object> map);

    @POST("tl/shop/game/clanAdminIncome")
    m<HttpResultModel<GameEntity>> gameClanAdminIncomeService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/acceptInvitePk")
    m<HttpResultModel<Object>> getAcceptInvitePkService(@Body Map<String, Object> map);

    @POST("tl/achievement/wall")
    m<HttpResultModel<HttpResultPageModel<UserAchieveEntity>>> getAchieveWallService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/addBlack")
    m<HttpResultModel<Object>> getAddBlackService(@Body Map<String, Object> map);

    @POST("tl/live/mobile/live/addHerald")
    m<HttpResultModel<Object>> getAddLivePreNoticeService(@Body Map<String, Object> map);

    @POST("tl/index/live/list")
    m<HttpResultModel<HttpResultPageModel<LiveEntity>>> getAllListService(@Body Map<String, Object> map);

    @POST("tl/user/mobile/anchor/ispass")
    m<HttpResultModel<AnchorEntity>> getAnchorAuthService(@Body Map<String, Object> map);

    @POST("tl/liveHistory/liveFeedback/add")
    m<HttpResultModel<Object>> getAnchorFeedbackService(@Body Map<String, Object> map);

    @POST("tl/user/anchor/isFrozen")
    m<HttpResultModel<AnchorEntity>> getAnchorFrozenStatusService(@Body Map<String, Object> map);

    @POST("tl/guard/anchor/list")
    m<HttpResultModel<HttpResultPageModel<AnchorEntity>>> getAnchorGuardListService(@Body Map<String, Object> map);

    @POST("tl/user/anchor/info")
    m<HttpResultModel<AnchorEntity>> getAnchorInfoService(@Body Map<String, Object> map);

    @POST("tl/live/mobile/live/detail")
    m<HttpResultModel<LiveEndEntity>> getAnchorLiveDetailService(@Body Map<String, Object> map);

    @POST("tl/liveCore/mobile/live/startLive/submit")
    m<HttpResultModel<Object>> getAnchorStartLiveSubmitService(@Body Map<String, Object> map);

    @POST("tl/liveCore/mobile/live/startLive/verify")
    m<HttpResultModel<StartLiveVerifyEntity>> getAnchorStartPayLiveService(@Body Map<String, Object> map);

    @POST("tl/sysParam/appParamConfig/view")
    m<HttpResultModel<H5WebDataEntity>> getAppParamConfigService(@Body Map<String, Object> map);

    @POST("tl/activity/liveDraw/appealInfo")
    m<HttpResultModel<AppealInfoEntity>> getAppealInfoService(@Body Map<String, Object> map);

    @POST("tl/activity/liveDraw/appeal/list")
    m<HttpResultModel<HttpResultPageModel<AppealHistoryEntity>>> getAppealListService(@Body Map<String, Object> map);

    @POST("tl/follow/mobile/follow/followAnchorList")
    m<HttpResultModel<HttpResultPageModel<LiveEntity>>> getAttentionAnchorListService(@Body Map<String, Object> map);

    @POST("tl/follow/mobile/follow/addOrCancel")
    m<HttpResultModel<Object>> getAttentionAnchorService(@Body Map<String, Object> map);

    @POST("tl/activity/liveDraw/getUserWinningDetailById")
    m<HttpResultModel<AwardDetailEntity>> getAwardDetail(@Body Map<String, Object> map);

    @POST("tl/activity/liveDraw/searchMyWinningRecodePageByUserId")
    m<HttpResultModel<HttpResultPageModel<AwardHistoryEntity>>> getAwardListService(@Body Map<String, Object> map);

    @POST("tl/user/userMark/badgeListForOwn")
    m<HttpResultModel<HttpResultPageModel<MedalEntity>>> getBadgeListForOwnService(@Body Map<String, Object> map);

    @POST("tl/user/userMark/badgeListForUsed")
    m<HttpResultModel<HttpResultPageModel<MedalEntity>>> getBadgeListForUsedService(@Body Map<String, Object> map);

    @POST("tl/liveManage/getBanPostUserIdAndLiveId")
    m<HttpResultModel<LiveItemEntity>> getBanPostService(@Body Map<String, Object> map);

    @POST("tl/liveManage/mobile/myLive/banPostSetting/list")
    m<HttpResultModel<HttpResultPageModel<BannedEntity>>> getBannedListService(@Body Map<String, Object> map);

    @POST("tl/liveManage/mobile/myLive/banPostSetting/banPost")
    m<HttpResultModel<Object>> getBannedSetService(@Body Map<String, Object> map);

    @POST("tl/index/adv/list")
    m<HttpResultModel<List<BannerEntity>>> getBannerListService(@Body Map<String, Object> map);

    @POST("tl/index/bluetoothList")
    m<HttpResultModel<HttpResultPageModel<LiveEntity>>> getBluetoothListTagListService(@Body Map<String, Object> map);

    @POST("tl/turntable/boomStatus")
    m<HttpResultModel<BoomStatusEntity>> getBoomStatusService(@Body Map<String, Object> map);

    @POST("tl/shop/car/buy")
    m<HttpResultModel<Object>> getBuyCarService(@Body Map<String, Object> map);

    @POST("tl/liveCore/user/buyLiveTicket")
    m<HttpResultModel<MyAccountEntity>> getBuyLiveTicketService(@Body Map<String, Object> map);

    @GET("tl/index/cache/version")
    m<HttpResultModel<VersionCacheEntity>> getCacheVersionService(@Query("appId") String str);

    @POST("tl/anchorPk/cancelInvitePK")
    m<HttpResultModel<Object>> getCancelInvitePkService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/cancelRandomMathPK")
    m<HttpResultModel<Object>> getCancelRandomMathPKService(@Body Map<String, Object> map);

    @POST("tl/shop/car/resource")
    m<HttpResultModel<List<CarDownloadEntity>>> getCarDownloadList(@Body Map<String, Object> map);

    @POST("tl/shop/car/record")
    m<HttpResultModel<List<CarHistoryRecordEntity>>> getCarHistoryRecordListService(@Body Map<String, Object> map);

    @POST("tl/shop/car/list")
    m<HttpResultModel<List<CarEntity>>> getCarListService(@Body Map<String, Object> map);

    @POST("tl/statistic/mobile/statistics/income")
    m<HttpResultModel<List<AnchorEntity>>> getCharmTopListService(@Body Map<String, Object> map);

    @POST("tl/chat/userMark/chatPreview")
    m<HttpResultModel<ChatPreviewEntity>> getChatPreviewService(@Body Map<String, Object> map);

    @POST("tl/liveCore/user/checkTicket")
    m<HttpResultModel<CheckTicketEntity>> getCheckTicketService(@Body Map<String, Object> map);

    @POST("tl/index/adv/hits")
    m<HttpResultModel<Object>> getClickAdService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/config/get")
    m<HttpResultModel<PKConfigEntity>> getConfigInfoService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/config/update")
    m<HttpResultModel<Object>> getConfigUpdateService(@Body Map<String, Object> map);

    @POST("tl/user/sys/countryCode/findAllCountryCode")
    m<HttpResultModel<List<CountryCodeEntity>>> getCountryCodeService(@Body Map<String, Object> map);

    @POST("tl/user/userService/mobile/live/getCurrentOnlineUserList")
    m<HttpResultModel<OnLineUsersEntity>> getCurrentOnlineUserListService(@Body Map<String, Object> map);

    @POST("tl/statistic/mobile/statistics/expendByAnchorId")
    m<HttpResultModel<List<AnchorEntity>>> getDedicateTopListService(@Body Map<String, Object> map);

    @POST("tl/activity/liveDraw/searchAnchorDrawResultByDrawId")
    m<HttpResultModel<HdDrawEndEntity>> getEndLiveDrawInfoService(@Body Map<String, Object> map);

    @POST("tl/live/enjoyList")
    m<HttpResultModel<List<LiveEntity>>> getEnjoyListService(@Body Map<String, Object> map);

    @POST("tl/nobility/enterHide/set")
    m<HttpResultModel<Object>> getEnterHideService(@Body Map<String, Object> map);

    @POST("tl/auth/userService/mobile/index/leaveLiveModule")
    m<HttpResultModel<Object>> getExitSDKService(@Body Map<String, Object> map);

    @POST("tl/statistic/mobile/user/expense/car")
    m<HttpResultModel<HttpResultPageModel<ExpenseCarDetailEntity>>> getExpenseCarListService(@Body Map<String, Object> map);

    @POST("tl/statistic/mobile/user/expense/gift")
    m<HttpResultModel<HttpResultPageModel<GiftIncomeExpenseDetail>>> getExpenseGiftListService(@Body Map<String, Object> map);

    @POST("tl/statistic/mobile/user/expense/guard")
    m<HttpResultModel<HttpResultPageModel<GuardIncomeExpenseDetail>>> getExpenseGuardListService(@Body Map<String, Object> map);

    @POST("tl/statistic/user/expense/nobility")
    m<HttpResultModel<HttpResultPageModel<NobleIncomeExpenseEntity>>> getExpenseNobleListService(@Body Map<String, Object> map);

    @POST("tl/statistic/user/expense/liveTicket")
    m<HttpResultModel<HttpResultPageModel<PaidLiveIncomeExpenseEntity>>> getExpensePaidLiveService(@Body Map<String, Object> map);

    @POST("tl/store/user/product/expense")
    m<HttpResultModel<HttpResultPageModel<HJProductIncomeExpenseEntity>>> getExpenseProductService(@Body Map<String, Object> map);

    @POST("tl/item/mobile/props/expendRecords")
    m<HttpResultModel<HttpResultPageModel<PropsIncomeExpenseDetail>>> getExpensePropsListService(@Body Map<String, Object> map);

    @POST("tl/statistic/expense/prop")
    m<HttpResultModel<HttpResultPageModel<PropsIncomeExpenseDetail>>> getExpensePropsPriceListService(@Body Map<String, Object> map);

    @POST("tl/statistic/user/expense/score")
    m<HttpResultModel<HttpResultPageModel<ScoreGiftIncomeExpenseDetail>>> getExpenseScoreGiftListService(@Body Map<String, Object> map);

    @POST(BASE_TL_USER_EXPENSE_SERVER_URL)
    m<HttpResultModel<ExpenseMenuEntity>> getExpenseStatisticsService(@Body Map<String, Object> map);

    @POST("tl/statistic/user/expense/luckyGift")
    m<HttpResultModel<HttpResultPageModel<TurntableGiftIncomeExpenseDetail>>> getExpenseTurntableGiftListService(@Body Map<String, Object> map);

    @POST("tl/index/feeList")
    m<HttpResultModel<HttpResultPageModel<LiveEntity>>> getFeeTagListService(@Body Map<String, Object> map);

    @POST("tl/shop/component/list")
    m<HttpResultModel<List<ComponentsEntity>>> getGameComponentService(@Body Map<String, Object> map);

    @POST("tl/shop/giftBag/get")
    m<HttpResultModel<ActivityListEntity>> getGiftBagService(@Body Map<String, Object> map);

    @POST("tl/item/giftBox/list")
    m<HttpResultModel<List<GiftBoxEntity>>> getGiftBoxListService(@Body Map<String, Object> map);

    @POST("tl/gift/anchor/giftWall/list")
    m<HttpResultModel<List<GiftWallEntity>>> getGiftWallAnchorListService(@Body Map<String, Object> map);

    @POST("tl/gift/giftWall")
    m<HttpResultModel<List<GiftWallEntity.GiftWallGiftItemEntity>>> getGiftWallListService(@Body Map<String, Object> map);

    @POST("tl/gift/anchor/giftWall")
    m<HttpResultModel<GiftWallEntity>> getGiftWallService(@Body Map<String, Object> map);

    @POST("tl/activity/liveDraw/searchMyGivenPrizeRecordPageByUserId")
    m<HttpResultModel<HttpResultPageModel<AwardHistoryEntity>>> getGivenAwardListService(@Body Map<String, Object> map);

    @POST("tl/guard/v1/guard/list")
    m<HttpResultModel<List<GuardItemEntity>>> getGuardListService(@Body Map<String, Object> map);

    @POST("tl/statistic/mobile/statistics/indexRank")
    m<HttpResultModel<List<AnchorEntity>>> getHomeCharmTopListService(@Body Map<String, Object> map);

    @POST("tl/index/search/hotKey")
    m<HttpResultModel<List<LabelEntity>>> getHotKeyListService(@Body Map<String, Object> map);

    @POST("tl/liveManage/mobile/myLive/liveManager")
    m<HttpResultModel<HttpResultPageModel<BannedEntity>>> getHouseListService(@Body Map<String, Object> map);

    @POST("tl/liveManage/mobile/myLive/liveManager/set")
    m<HttpResultModel<Object>> getHouseManagerSetService(@Body Map<String, Object> map);

    @POST("tl/user/impression/list")
    m<HttpResultModel<List<ImpressionEntity>>> getImpressionListService(@Body Map<String, Object> map);

    @POST("tl/gift/mobile/anchor/income/gift")
    m<HttpResultModel<HttpResultPageModel<GiftIncomeExpenseDetail>>> getIncomeGiftListService(@Body Map<String, Object> map);

    @POST("tl/guard/mobile/anchor/income/guard")
    m<HttpResultModel<HttpResultPageModel<GuardIncomeExpenseDetail>>> getIncomeGuardListService(@Body Map<String, Object> map);

    @POST("tl/nobility/anchor/income")
    m<HttpResultModel<HttpResultPageModel<NobleIncomeExpenseEntity>>> getIncomeNobleListService(@Body Map<String, Object> map);

    @POST("tl/liveHistory/mobile/anchor/income/liveTicket")
    m<HttpResultModel<HttpResultPageModel<PaidLiveIncomeExpenseEntity>>> getIncomePaidLiveService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/product/income")
    m<HttpResultModel<HttpResultPageModel<HJProductIncomeExpenseEntity>>> getIncomeProductService(@Body Map<String, Object> map);

    @POST("tl/item/mobile/props/incomeRecords")
    m<HttpResultModel<HttpResultPageModel<PropsIncomeExpenseDetail>>> getIncomePropsListService(@Body Map<String, Object> map);

    @POST("tl/item/anchor/income/propRecord")
    m<HttpResultModel<HttpResultPageModel<PropsIncomeExpenseDetail>>> getIncomePropsPriceListService(@Body Map<String, Object> map);

    @POST("tl/shop/anchor/income/scoreGift")
    m<HttpResultModel<HttpResultPageModel<ScoreGiftIncomeExpenseDetail>>> getIncomeScoreGiftListService(@Body Map<String, Object> map);

    @POST(BASE_TL_ANCHOR_INCOME_SERVER_URL)
    m<HttpResultModel<IncomeMenuEntity>> getIncomeStatisticsService(@Body Map<String, Object> map);

    @POST("tl/gift/anchor/income/luckyGift")
    m<HttpResultModel<HttpResultPageModel<TurntableGiftIncomeExpenseDetail>>> getIncomeTurntableGiftListService(@Body Map<String, Object> map);

    @POST("tl/statistic/mobile/statistics/getIndexRankConfig")
    m<HttpResultModel<List<String>>> getIndexRankConfigService(@Body Map<String, Object> map);

    @POST("tl/statistic/indexRank")
    m<HttpResultModel<List<IndexRankEntity>>> getIndexRankService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/invitePk")
    m<HttpResultModel<Object>> getInvitePkService(@Body Map<String, Object> map);

    @POST("tl/user/isOpenWeekGuard")
    m<HttpResultModel<GuardItemEntity>> getIsOpenWeekGuardService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/lianmai/joinChannel")
    m<HttpResultModel<Object>> getJoinLinkMicRoomService(@Body Map<String, Object> map);

    @POST("tl/liveManage/judgeUserBanPost")
    m<HttpResultModel<UserEntity>> getJudgeUserBanPostService(@Body Map<String, Object> map);

    @POST("tl/index/mobile/labels")
    m<HttpResultModel<List<LabelEntity>>> getLabelListService(@Body Map<String, Object> map);

    @POST("tl/gift/lastStarGiftAnchorList")
    m<HttpResultModel<List<WeekStarAnchorEntity>>> getLastStarGiftAnchorListService(@Body Map<String, Object> map);

    @POST("tl/gift/v2/liveCountPage")
    m<HttpResultModel<ReceiveGiftRecordPageEntity>> getLiveCountPageService(@Body Map<String, Object> map);

    @POST("tl/liveHistory/liveEvaluation/add")
    m<HttpResultModel<Object>> getLiveEndEvaluationService(@Body Map<String, Object> map);

    @POST("tl/exp/room/action/enter")
    m<HttpResultModel<Object>> getLiveEnterActionService(@Body Map<String, Object> map);

    @POST("tl/liveHistory/liveEvaluation/get")
    m<HttpResultModel<LiveEvaluationEntity>> getLiveEvaluationService(@Body Map<String, Object> map);

    @POST("tl/liveCore/mobile/live/getLiveInitInfo")
    m<HttpResultModel<LiveInitInfoEntity>> getLiveInitInfoService(@Body Map<String, Object> map);

    @POST(BASE_TL_EXP_ROOM_ACTION)
    m<HttpResultModel<Object>> getLiveLeaveActionService(@Body Map<String, Object> map);

    @POST("tl/index/liveOpenList")
    m<HttpResultModel<HttpResultPageModel<LiveEntity>>> getLiveOpenListService(@Body Map<String, Object> map);

    @GET("tl/index/live/getLivePopularity")
    m<HttpResultModel<LiveEntity>> getLivePopularityService(@Query("appId") String str, @Query("userAppId") String str2, @Query("liveId") String str3);

    @POST("tl/live/mobile/live/getHerald")
    m<HttpResultModel<LivePreNoticeEntity>> getLivePreNoticeService(@Body Map<String, Object> map);

    @POST("tl/live/liveStatus")
    m<HttpResultModel<LiveStatusEntity>> getLiveStatusService(@Body Map<String, Object> map);

    @POST("tl/data/event/config")
    m<HttpResultModel<List<LogEventConfigEntity>>> getLogEventConfigService(@Body Map<String, Object> map);

    @POST("tl/turntable/mobile/drawRecord")
    m<HttpResultModel<HttpResultPageModel<LotteryRecordEntity>>> getLotteryDrawRecordService(@Body Map<String, Object> map);

    @POST("tl/turntable/lotteryTicket/list")
    m<HttpResultModel<HttpResultPageModel<MyTicketEntity>>> getLotteryTicketListService(@Body Map<String, Object> map);

    @POST("tl/turntable/lotteryTicket/num")
    @Deprecated
    m<HttpResultModel<LotteryTicketNumEntity>> getLotteryTicketService(@Body Map<String, Object> map);

    @POST("tl/turntable/luckValue")
    m<HttpResultModel<LuckValueEntity>> getLuckValueService(@Body Map<String, Object> map);

    @POST("tl/activity/messageBox/pageListWinningLeaveMessage")
    m<HttpResultModel<HttpResultPageModel<MessageDetailEntity>>> getMessageDetail(@Body Map<String, Object> map);

    @POST("tl/live/msgBroadcast/send")
    m<HttpResultModel<Object>> getMsgBroadcastService(@Body Map<String, Object> map);

    @POST("tl/shop/car/me")
    m<HttpResultModel<List<MyCarEntity>>> getMyCarListService(@Body Map<String, Object> map);

    @POST("tl/clan/clanAdmin/anchor/list")
    m<HttpResultModel<HttpResultPageModel<MyClanEntity>>> getMyClanListService(@Body Map<String, Object> map);

    @POST("tl/guard/me")
    m<HttpResultModel<GuardItemEntity>> getMyGuardInfoService(@Body Map<String, Object> map);

    @POST("tl/live/mobile/myLive/initData")
    m<HttpResultModel<MyLiveEntity>> getMyLiveInitDataService(@Body Map<String, Object> map);

    @POST("tl/nobility/myNobility")
    m<HttpResultModel<MyNobilityEntity>> getMyNobilityService(@Body Map<String, Object> map);

    @POST("tl/nobility/buy")
    m<HttpResultModel<MyAccountEntity>> getNobilityBuyService(@Body Map<String, Object> map);

    @POST("tl/nobility/list")
    m<HttpResultModel<List<NobilityEntity>>> getNobilityListService(@Body Map<String, Object> map);

    @POST("tl/nobility/record")
    m<HttpResultModel<HttpResultPageModel<NobilityOpenRecordEntity>>> getNobilityOpenRecordListService(@Body Map<String, Object> map);

    @POST("tl/nobility/myRecommendList")
    m<HttpResultModel<HttpResultPageModel<NobilityRecommendHistoryEntity>>> getNobilityRecommendListtService(@Body Map<String, Object> map);

    @POST("tl/nobility/source/list")
    m<HttpResultModel<List<NobilityDownLoadEntity>>> getNobilitySourceListService(@Body Map<String, Object> map);

    @POST("tl/index/adv/notice")
    m<HttpResultModel<BannerEntity>> getNoticeListService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/productItem/list")
    m<HttpResultModel<HttpResultPageModel<HJProductContentEntity>>> getOnLineProductListService(@Body Map<String, Object> map);

    @POST("tl/guard/v1/guard/save")
    m<HttpResultModel<GuardItemEntity>> getOpenGuardService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/blackList")
    m<HttpResultModel<HttpResultPageModel<AnchorEntity>>> getPKBlackListService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/getFP")
    m<HttpResultModel<PKRecordEntity>> getPKFPService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/getFP/list")
    m<HttpResultModel<List<AnchorEntity>>> getPKRankListService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/getAnchorPkRecordPage")
    m<HttpResultModel<HttpResultPageModel<PKRecordEntity>>> getPKRecordListService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/lianmai/matchTimeout")
    m<HttpResultModel<Object>> getPKTimeoutService(@Body Map<String, Object> map);

    @POST("tl/liveCore/mobile/live/submit/chargeInfo")
    m<HttpResultModel<PayLiveEntity>> getPayLiveSubmitService(@Body Map<String, Object> map);

    @POST("tl/channel/app/live/api")
    m<HttpResultModel<Object>> getPhoneCodeService(@Body Map<String, Object> map);

    @POST("tl/store/productItem/getPlayUrl")
    m<HttpResultModel<Object>> getPlayUrlService(@Body Map<String, Object> map);

    @POST("tl/shop/myPopularityCard/additionRemainTime")
    m<HttpResultModel<PopularCardEntity>> getPopularityCardAdditionRemainTimeService(@Body Map<String, Object> map);

    @POST("tl/shop/myPopularityCard/list")
    m<HttpResultModel<List<PopularCardEntity>>> getPopularityCardListService(@Body Map<String, Object> map);

    @POST("tl/live/mobile/live/getPreStartLiveInfo")
    m<HttpResultModel<CoverEntity>> getPreStartLiveInfoService(@Body Map<String, Object> map);

    @POST("tl/user/userMark/prefixListForOwn")
    m<HttpResultModel<HttpResultPageModel<MedalEntity>>> getPrefixForOwnService(@Body Map<String, Object> map);

    @POST("tl/user/userMark/prefixListForUsed")
    m<HttpResultModel<HttpResultPageModel<MedalEntity>>> getPrefixListForUsedService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/productItem/count")
    m<HttpResultModel<HJProductEntity>> getProductItemCountService(@Body Map<String, Object> map);

    @POST("tl/store/user/productReport/get")
    m<HttpResultModel<ReportTypeEntity>> getProductReportService(@Body Map<String, Object> map);

    @POST("tl/item/fragmentConfig/get")
    m<HttpResultModel<PropConfigEntity>> getPropFragmentConfigService(@Body Map<String, Object> map);

    @POST("tl/channel/queryBalance")
    m<HttpResultModel<MyAccountEntity>> getQueryBalanceService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/randomMatchPk")
    m<HttpResultModel<Object>> getRandomMatchPkService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/lianmai/readyPK")
    m<HttpResultModel<Object>> getReadyPKService(@Body Map<String, Object> map);

    @POST("tl/liveHistory/queryRecentlyTicketRoom")
    m<HttpResultModel<RelationLastLiveEntity>> getRecentlyTicketRoomService(@Body Map<String, Object> map);

    @POST("tl/user/anchor/commendatory")
    m<HttpResultModel<List<AnchorEntity>>> getRecommendAnchorService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/rejectInvitePk")
    m<HttpResultModel<Object>> getRejectInvitePkService(@Body Map<String, Object> map);

    @POST("tl/live/startLiveNotify/remainCount")
    m<HttpResultModel<StartLiveNotifyEntity>> getRemainCountService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/removeBlack")
    m<HttpResultModel<Object>> getRemoveBlackService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/lianmai/rtcDisconnected")
    m<HttpResultModel<Object>> getRtcDisconnectedService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/lianmai/rtcError")
    m<HttpResultModel<Object>> getRtcErrorService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/getRunAwayTimes")
    m<HttpResultModel<PKRecordEntity>> getRunAwayTimesService(@Body Map<String, Object> map);

    @POST("tl/activity/liveDraw/saveGivenPrizeInfo")
    m<HttpResultModel<Object>> getSaveGivenPrizeInfoService(@Body Map<String, Object> map);

    @POST("tl/offence/offenceContent/save")
    m<HttpResultModel<Object>> getSaveReportService(@Body Map<String, Object> map);

    @POST("tl/auth/userService/mobile/index/syncUserInfo2LiveModuleAndGetToken")
    m<HttpResultModel<UserEntity>> getSdkLoginService(@Body Map<String, Object> map);

    @POST("tl/index/search/anchor")
    m<HttpResultModel<HttpResultPageModel<AnchorEntity>>> getSearchAnchorListService(@Body Map<String, Object> map);

    @POST("tl/anchorPk/searchInviteAnchorPage")
    m<HttpResultModel<HttpResultPageModel<AnchorEntity>>> getSearchInviteAnchorListService(@Body Map<String, Object> map);

    @POST("tl/index/search/live")
    m<HttpResultModel<HttpResultPageModel<LiveEntity>>> getSearchLiveListService(@Body Map<String, Object> map);

    @POST("tl/index/mobile/myLive/searchUsers")
    m<HttpResultModel<List<BannedEntity>>> getSearchUserListService(@Body Map<String, Object> map);

    @POST("tl/activity/messageBox/sendOfflinePrivateMessage")
    m<HttpResultModel<Object>> getSendOfflinePrivateMessageService(@Body Map<String, Object> map);

    @POST("tl/activity/messageBox/getSendPrizeUnRead")
    m<HttpResultModel<MessageDetailEntity>> getSendPrizeUnReadService(@Body Map<String, Object> map);

    @POST("tl/index/live/searchByTag")
    m<HttpResultModel<HttpResultPageModel<LiveEntity>>> getSortListService(@Body Map<String, Object> map);

    @POST("tl/gift/starGifList")
    m<HttpResultModel<List<GiftDownloadItemEntity>>> getStarGifListService(@Body Map<String, Object> map);

    @POST("tl/gift/starGiftAnchorList")
    m<HttpResultModel<List<WeekStarAnchorEntity>>> getStarGiftAnchorListService(@Body Map<String, Object> map);

    @POST("tl/gift/starGiftAnchorList/rank")
    m<HttpResultModel<WeekStarAnchorEntity>> getStarGiftAnchorRankService(@Body Map<String, Object> map);

    @POST("tl/gift/starGiftUserList")
    m<HttpResultModel<List<WeekStarAnchorEntity>>> getStarGiftUserListService(@Body Map<String, Object> map);

    @POST("tl/gift/starGiftUserList/rank")
    m<HttpResultModel<WeekStarAnchorEntity>> getStarGiftUserRankService(@Body Map<String, Object> map);

    @POST("tl/live/getStartLiveAppConfig")
    m<HttpResultModel<LiveHelperAppConfigEntity>> getStartLiveAppConfigService(@Body Map<String, Object> map);

    @POST("tl/liveCore/mobile/live/startLive")
    m<HttpResultModel<AnchorStartLiveEntity>> getStartLiveService(@Body Map<String, Object> map);

    @POST("tl/statistic/mobile/statistics/expend")
    m<HttpResultModel<List<AnchorEntity>>> getStrengthTopListService(@Body Map<String, Object> map);

    @POST("tl/user/mobile/auth")
    m<HttpResultModel<Object>> getSubmitAnchorAuthService(@Body Map<String, Object> map);

    @POST("tl/live/ticketRoom/switch")
    m<HttpResultModel<Object>> getSwitchTicketRoomService(@Body Map<String, Object> map);

    @POST("tl/index/tlInitConfig")
    m<HttpResultModel<SysParamsInfoEntity>> getSysParamsInfoService(@Body Map<String, Object> map);

    @POST("tl/item/taskBox/list")
    m<HttpResultModel<List<TaskBoxEntity>>> getTaskBoxList(@Body Map<String, Object> map);

    @POST("tl/item/taskBox/take")
    m<HttpResultModel<Object>> getTaskBoxTake(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/getTaskConfig")
    m<HttpResultModel<QMInteractTaskConfigEntity>> getTaskConfigService(@Body Map<String, Object> map);

    @POST("tl/live/ticketRoom/baseInfo")
    m<HttpResultModel<TicketRoomInfoEntity>> getTicketRoomBaseInfoService(@Body Map<String, Object> map);

    @POST("tl/live/ticketRoom/userList")
    m<HttpResultModel<HttpResultPageModel<UserEntity>>> getTicketRoomUserListService(@Body Map<String, Object> map);

    @POST("tl/nobility/trumpet/detail")
    m<HttpResultModel<TrumpetStatusEntity>> getTrumpetStatus(@Body Map<String, Object> map);

    @POST("tl/statistic/mobile/luckyGift")
    m<HttpResultModel<List<AnchorEntity>>> getTurntableAnchorRankService(@Body Map<String, Object> map);

    @POST("tl/turntable/awardInfo")
    m<HttpResultModel<LotteryTurntableInfoEntity>> getTurntableAwardInfoService(@Body Map<String, Object> map);

    @POST("tl/turntable/draw")
    m<HttpResultModel<LotteryTurntableDrawEntity>> getTurntableDrawService(@Body Map<String, Object> map);

    @POST("tl/turntable/luckReportHistory/list")
    m<HttpResultModel<HttpResultPageModel<LotteryLuckReportEntity>>> getTurntableLuckReportService(@Body Map<String, Object> map);

    @POST("tl/statistic/mobile/drawRank")
    m<HttpResultModel<List<LotteryUserRankEntity>>> getTurntableUserRankService(@Body Map<String, Object> map);

    @POST("tl/auth/updateToken")
    m<HttpResultModel<UserEntity>> getUpdateTokenService(@Body Map<String, Object> map);

    @POST("tl/user/userService/mobile/index/syncUserInfo2LiveModule")
    m<HttpResultModel<Object>> getUpdateUserInfoService(@Body Map<String, Object> map);

    @POST("tl/streams/stream/errorReport")
    m<HttpResultModel<Object>> getUploadErrorReportService(@Body Map<String, Object> map);

    @POST("tl/live/mobile/live/liveCoverAuthAdd")
    m<HttpResultModel<Object>> getUploadLiveCoverService(@Body Map<String, Object> map);

    @POST("tl/shop/car/use")
    m<HttpResultModel<Object>> getUseCarService(@Body Map<String, Object> map);

    @POST("tl/item/propFragment/use")
    m<HttpResultModel<Object>> getUsePropService(@Body Map<String, Object> map);

    @POST("tl/user/getUserCardInfo")
    m<HttpResultModel<UserEntity>> getUserCardInfo(@Body Map<String, Object> map);

    @POST("tl/user/businessCard/extraInfo")
    m<HttpResultModel<UserCardEntity>> getUserCardService(@Body Map<String, Object> map);

    @POST("tl/user/mobile/user/userInfo")
    m<HttpResultModel<UserEntity>> getUserInfoService(@Body Map<String, Object> map);

    @POST("tl/audio/voiceRoom/user/getNotice")
    m<HttpResultModel<YYNoticeEntity>> getUserLinkNoticeService(@Body Map<String, Object> map);

    @POST("tl/activity/liveDraw/getUserParticipationDrawFlag")
    m<HttpResultModel<HdDrawEndEntity>> getUserParticipationDrawFlagService(@Body Map<String, Object> map);

    @POST("tl/item/mobile/userProps/list")
    m<HttpResultModel<HttpResultPageModel<BackpackItemEntity>>> getUserPropsListService(@Body Map<String, Object> map);

    @POST("tl/index/liveList")
    m<HttpResultModel<HttpResultPageModel<LiveAdEntity>>> getV03AllListService(@Body Map<String, Object> map);

    @POST("tl/index/recommendList")
    m<HttpResultModel<HttpResultPageModel<LiveAdEntity>>> getV03RecommendListService(@Body Map<String, Object> map);

    @POST("tl/nobility/vipSeat/list")
    m<HttpResultModel<List<UserEntity>>> getVipSeatListService(@Body Map<String, Object> map);

    @POST("tl/live/watchHistory/report")
    m<HttpResultModel<Object>> getWatchHistoryService(@Body Map<String, Object> map);

    @POST("tl/liveCore/getWsConnectAddressAndKey")
    m<HttpResultModel<WSAddressEntity>> getWebSocketAddressService(@Body Map<String, Object> map);

    @POST("tl/activity/messageBox/getWinningUnRead")
    m<HttpResultModel<MessageDetailEntity>> getWinningUnReadService(@Body Map<String, Object> map);

    @POST("tl/gift/v2/giftList")
    m<HttpResultModel<List<GiftDownloadItemEntity>>> giftListV2(@Body Map<String, Object> map);

    @POST("tl/store/anchor/isOpenShop")
    m<HttpResultModel<HJShopEntity>> isOpenShopService(@Body Map<String, Object> map);

    @POST("tl/activity/bluetooth/modelData")
    m<HttpResultModel<LYModelDataEntity>> modelDataListService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/openShop/apply")
    m<HttpResultModel<Object>> openShopApplyService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/product/add")
    m<HttpResultModel<Object>> productAddService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/product/update/status")
    m<HttpResultModel<Object>> productBatchEditService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/product/setting/list")
    m<HttpResultModel<HttpResultPageModel<HJProductEntity>>> productConfigListService(@Body Map<String, Object> map);

    @POST("tl/store/user/shelf/detail")
    m<HttpResultModel<HJProductEntity>> productDetailWindowService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/product/edit")
    m<HttpResultModel<Object>> productEditService(@Body Map<String, Object> map);

    @POST("tl/store/product/info")
    m<HttpResultModel<HJProductEntity>> productInfoService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/product/key")
    m<HttpResultModel<HJProductKeyEntity>> productKeyService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/productItem/upload")
    m<HttpResultModel<HJProductPreUploadEntity>> productPreUploadService(@Body Map<String, Object> map);

    @POST("tl/store/user/product/subscribeInfo/list")
    m<HttpResultModel<HttpResultPageModel<HJProductEntity>>> productSubscribeListService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/productItem/complete")
    m<HttpResultModel<Object>> productUploadCompleteService(@Body Map<String, Object> map);

    @POST("tl/nobility/recommend")
    m<HttpResultModel<Object>> recommend(@Body Map<String, Object> map);

    @POST("tl/store/product/purchased/removeIsUpdateStatus")
    m<HttpResultModel<Object>> removeIsUpdateStatusService(@Body Map<String, Object> map);

    @POST("tl/shop/activity/searchActivityListByAppId")
    m<HttpResultModel<ArrayList<ActivityListEntity>>> searchActivityListByAppIdService(@Body Map<String, Object> map);

    @POST("tl/live/liveInfoForRecommend")
    m<HttpResultModel<AnchorEntity>> searchLive(@Body Map<String, Object> map);

    @POST("tl/nobility/trumpet/send")
    m<HttpResultModel<Object>> sendTrumpet(@Body Map<String, Object> map);

    @POST("tl/nobility/rank/hidden")
    m<HttpResultModel<Object>> setHiddenInRankList(@Body Map<String, Object> map);

    @POST("tl/store/anchor/shopApplyRecord/get")
    m<HttpResultModel<HJShopEntity>> shopApplyRecordService(@Body Map<String, Object> map);

    @POST("tl/store/anchor/shopAuthInfo")
    m<HttpResultModel<HJShopEntity>> shopAuthInfoService(@Body Map<String, Object> map);

    @POST("tl/live/startLiveNotify/clickCountUpdate")
    m<HttpResultModel<Object>> startLiveNoticeClickCountUpdateService(@Body Map<String, Object> map);

    @POST("tl/statistic/buriendPoints/event")
    m<ResponseBody> statisticsReportService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/status/update")
    m<HttpResultModel<Object>> statusUpdateService(@Body Map<String, Object> map);

    @POST("tl/activity/liveDraw/submitAppeal")
    m<HttpResultModel<Object>> submitAppealService(@Body Map<String, Object> map);

    @POST("tl/store/user/productReport/submit")
    m<HttpResultModel<Object>> submitProductReportService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/taskConfigAdd")
    m<HttpResultModel<QMInteractTaskEntity>> taskConfigAddService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/anchor/taskConfigDel")
    m<HttpResultModel<Object>> taskConfigDelService(@Body Map<String, Object> map);

    @POST("tl/gift/thermometer/bomb")
    m<HttpResultModel<Object>> thermometerBombService(@Body Map<String, Object> map);

    @POST("tl/nobility/trumpet/clickCountUpdate")
    m<HttpResultModel<Object>> updateClickTrumpetCount(@Body Map<String, Object> map);

    @POST("tl/user/impression/update")
    m<HttpResultModel<List<ImpressionEntity>>> updateImpressionListService(@Body Map<String, Object> map);

    @Headers({"urlName:upload"})
    @POST
    m<HttpResultModel<UploadFileEntity>> uploadFile(@Url String str, @Body RequestBody requestBody);

    @POST("data/action/log")
    m<HttpResultModel<Object>> uploadLogEventService(@Body Map<String, Object> map);

    @POST("tl/shop/myPopularityCard/use")
    m<HttpResultModel<Object>> usePopularityCardService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/user/commit")
    m<HttpResultModel<Object>> userCommitTaskListService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/user/userPendingTask")
    m<HttpResultModel<QMInteractTaskEntity>> userPendingTaskService(@Body Map<String, Object> map);

    @POST("tl/store/user/product/buy")
    m<HttpResultModel<MyAccountEntity>> userProductBuyService(@Body Map<String, Object> map);

    @POST("tl/store/productItem/list")
    m<HttpResultModel<HttpResultPageModel<HJProductDetailEntity>>> userProductDetailListService(@Body Map<String, Object> map);

    @POST("tl/store/user/product/list")
    m<HttpResultModel<List<HJProductEntity>>> userProductListService(@Body Map<String, Object> map);

    @POST("tl/store/product/purchased/list")
    m<HttpResultModel<HttpResultPageModel<HJProductEntity>>> userProductPurchasedListService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/user/record")
    m<HttpResultModel<List<QMInteractTaskEntity>>> userRecordListService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/user/showTask")
    m<HttpResultModel<QMInteractTaskListEntity>> userShowTaskListService(@Body Map<String, Object> map);

    @POST("tl/activity/intimate/user/taskList")
    m<HttpResultModel<QMInteractTaskListEntity>> userTaskListService(@Body Map<String, Object> map);

    @POST("tl/audio/videoRoom/anchor/setQuiet")
    m<HttpResultModel<Object>> videoRoomAnchorSetQuietService(@Body Map<String, Object> map);

    @POST("tl/audio/videoRoom/anchor/call/detail")
    m<HttpResultModel<YYLinkApplyEntity>> videoRoomLinkDetailService(@Body Map<String, Object> map);

    @POST("tl/audio/videoRoom/user/invite/deal")
    m<HttpResultModel<YYRTCEntity>> videoRoomUserAcceptService(@Body Map<String, Object> map);

    @POST("tl/audio/videoRoom/user/apply/call")
    m<HttpResultModel<Object>> videoRoomUserApplyLinkService(@Body Map<String, Object> map);

    @POST("tl/audio/videoRoom/user/apply/list")
    m<HttpResultModel<List<YYLinkApplyEntity>>> videoRoomUserApplyListService(@Body Map<String, Object> map);

    @POST("tl/audio/videoRoom/user/connectSuccess")
    m<HttpResultModel<Object>> videoRoomUserConnectSuccessService(@Body Map<String, Object> map);

    @POST("tl/audio/videoRoom/user/disconnect")
    m<HttpResultModel<Object>> videoRoomUserDisconnectLinkService(@Body Map<String, Object> map);

    @POST("tl/audio/videoRoom/user/rtcError")
    m<HttpResultModel<Object>> videoRoomUserRTCErrorService(@Body Map<String, Object> map);

    @POST("tl/audio/voiceRoom/user/getUserSurplusLikeNum")
    m<HttpResultModel<YYLinkApplyEntity>> voiceRoomGetLikeNumService(@Body Map<String, Object> map);

    @POST("tl/audio/voiceRoom/user/likeSeat")
    m<HttpResultModel<Object>> voiceRoomLikeActionService(@Body Map<String, Object> map);

    @POST("tl/audio/voiceRoom/anchor/muteSeat")
    m<HttpResultModel<Object>> voiceRoomMuteActionService(@Body Map<String, Object> map);

    @POST("tl/audio/voiceRoom/user/seat/list")
    m<HttpResultModel<List<YYLinkApplyEntity>>> voiceRoomSeatListService(@Body Map<String, Object> map);

    @POST("tl/audio/voiceRoom/user/accept")
    m<HttpResultModel<YYRTCEntity>> voiceRoomUserAcceptService(@Body Map<String, Object> map);

    @POST("tl/audio/voiceRoom/user/apply/list")
    m<HttpResultModel<List<YYLinkApplyEntity>>> voiceRoomUserApplyListService(@Body Map<String, Object> map);

    @POST("tl/audio/voiceRoom/user/apply/call")
    m<HttpResultModel<Object>> voiceRoomUserApplyService(@Body Map<String, Object> map);

    @POST("tl/audio/voiceRoom/user/disconnect")
    m<HttpResultModel<Object>> voiceRoomUserDisconnectLinkService(@Body Map<String, Object> map);

    @POST("tl/audio/voiceRoom/user/refuse")
    m<HttpResultModel<YYRTCEntity>> voiceRoomUserRefuseService(@Body Map<String, Object> map);
}
