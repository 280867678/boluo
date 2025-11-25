package com.slzhibo.library.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alipay.sdk.sys.a;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.PathUtils;
import com.blankj.utilcode.util.RegexUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.eclipsesource.v8.Platform;
import com.iceteck.silicompressorr.FileUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.download.CarDownLoadManager;
import com.slzhibo.library.download.DownLoadRetrofit;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.EventReportRetrofit;
import com.slzhibo.library.http.MLApiRetrofit;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.exception.ExceptionEngine;
import com.slzhibo.library.http.utils.Base64Util;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.IconEntity;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.model.LiveAdEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.service.TokenDialogService;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.activity.live.SLLiveActivity;
import com.slzhibo.library.ui.activity.noble.NobilityOpenActivity;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.ui.view.dialog.alert.TokenInvalidDialog;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.gift.GiftAnimModel;
import com.slzhibo.library.ui.view.span.NetImageSpan;
import com.slzhibo.library.ui.view.span.VerticalImageSpan;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.live.LiveManagerUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes12.dex */
public class AppUtils {
    public static final int ANCHOR_GRADE_MAX = 30;
    public static final int USER_GRADE_MAX = 120;
    private static final int invalidImgResID = -1;
    private static final String placeholderStr = "  ";

    public static boolean cannotBannedNobility(int i, int i2) {
        return i >= i2;
    }

    public static int getAnchorGradeInterval(int i) {
        if (i >= 1 && i <= 5) {
            return 1;
        }
        if (i >= 6 && i <= 10) {
            return 2;
        }
        if (i >= 11 && i <= 15) {
            return 3;
        }
        if (i >= 16 && i <= 20) {
            return 4;
        }
        if (i < 21 || i > 25) {
            return (i < 26 || i > 30) ? 1 : 6;
        }
        return 5;
    }

    public static String getLocalGiftFilePath(String str) {
        return str;
    }

    public static int getUserGradeInterval(int i) {
        if (i >= 1 && i <= 14) {
            return 1;
        }
        if (i >= 15 && i <= 29) {
            return 2;
        }
        if (i >= 30 && i <= 39) {
            return 3;
        }
        if (i >= 40 && i <= 49) {
            return 4;
        }
        if (i >= 50 && i <= 59) {
            return 5;
        }
        if (i >= 60 && i <= 69) {
            return 6;
        }
        if (i >= 70 && i <= 79) {
            return 7;
        }
        if (i >= 80 && i <= 89) {
            return 8;
        }
        if (i >= 90 && i <= 99) {
            return 9;
        }
        if (i >= 100 && i <= 109) {
            return 10;
        }
        if (i < 110 || i > 119) {
            return i >= 120 ? 12 : 1;
        }
        return 11;
    }

    public static boolean highThanBoJue(int i) {
        return i > 3;
    }

    public static boolean isAnchorLiveType(int i) {
        return i == 1;
    }

    public static boolean isAudienceLiveType(int i) {
        return i == 2;
    }

    public static boolean isCanShowOpenNobilityAnim(int i) {
        return i > 2;
    }

    public static boolean isEnableNewYearSkin() {
        return false;
    }

    public static boolean isKickOutErrorCode(int i) {
        return i == 200023;
    }

    public static boolean isNoEnterLivePermissionErrorCode(int i) {
        return i == 200163;
    }

    public static boolean isNobilityUser(int i) {
        return i > 0;
    }

    public static boolean isTokenInvalidErrorCode(int i) {
        return i == 101001;
    }

    public static boolean isYearGuard(int i) {
        return i == 3;
    }

    private AppUtils() {
    }

    public static String getApiURl() {
        return formatUrl(SLLiveSDK.getSingleton().API_URL);
    }

    public static String getUploadUrl() {
        return formatUrl(SLLiveSDK.getSingleton().IMG_UP_URL);
    }

    public static String getImgDownloadURl() {
        return formatUrl(SLLiveSDK.getSingleton().IMG_DOWN_URL);
    }

    public static String getImgUploadUrl() {
        String formatUrl = formatUrl(SLLiveSDK.getSingleton().IMG_UP_URL);
        return formatUrl + "v2/stream_upload_chunk";
    }

    public static String getDataReportUrl() {
        return formatUrl(SLLiveSDK.getSingleton().DATA_REPORT_URL);
    }

    public static String getDataReportConfigUrl() {
        return formatUrl(SLLiveSDK.getSingleton().DATA_REPORT_CONFIG_URL);
    }

    public static String getVideoCallUrl() {
        return formatUrl(SLLiveSDK.getSingleton().ML_CALL_SERVER_URL);
    }

    public static boolean isEnableVideoCallUrl() {
        return !TextUtils.isEmpty(getVideoCallUrl()) && MLApiRetrofit.getInstance().isApiService();
    }

    public static boolean isEnableVideoCallUrlAndRequest(Context context) {
        if (isEnableVideoCallUrl()) {
            return true;
        }
        ToastUtils.showShort(context.getString(R.string.fq_ml_call_url_error_tips));
        SLLiveSDK.getSingleton().onSendMLCallUrlRequest();
        return false;
    }

    private static String formatUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.endsWith("/")) {
            return str;
        }
        return str + "/";
    }

    public static boolean isApiService() {
        return ApiRetrofit.getInstance().isApiService();
    }

    public static boolean isDownloadService() {
        return DownLoadRetrofit.getInstance().isApiService();
    }

    public static boolean isEventStatisticsService() {
        return EventReportRetrofit.getInstance().isApiService();
    }

    public static boolean isApiDomainError(Context context) {
        if (isApiService()) {
            return false;
        }
        ToastUtils.showShort(context.getString(R.string.fq_api_domain_error_tips));
        return true;
    }

    public static boolean isLiving(String str) {
        return TextUtils.equals("1", str);
    }

    public static boolean isVisitor() {
        return UserInfoManager.getInstance().isVisitorUser();
    }

    public static boolean isConsumptionPermissionUser() {
        if (isLogin()) {
            return true;
        }
        return isVisitor() && SysConfigInfoManager.getInstance().isEnableVisitorPermission();
    }

    public static boolean isConsumptionPermissionUser(Context context) {
        if (isConsumptionPermissionUser()) {
            return true;
        }
        onLoginListener(context);
        return false;
    }

    public static boolean isLogin() {
        return UserInfoManager.getInstance().isLogin() && !isVisitor();
    }

    public static boolean isLogin(Context context) {
        if (isLogin()) {
            return true;
        }
        onLoginListener(context);
        return false;
    }

    public static void onLoginListener(Context context) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onLoginListener(context);
        }
    }

    public static void onRechargeListener(Context context) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onGiftRechargeListener(context);
        }
    }

    public static void onScoreListener(Context context) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onScoreListener(context);
        }
    }

    public static void onCustomAdBannerClickListener(Context context, String str) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdClickListener(context, str);
        }
    }

    public static void onAdvChannelHitsListener(Context context, String str, String str2) {
        SLLiveSDK.getSingleton().clickBannerReport(context, str);
        if (!SLLiveSDK.getSingleton().isLiveAdvChannel() && SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelHitsListener(context, str, str2);
        }
    }

    public static void onBalanceUpdateCallback(Context context) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onSDKCommonCallbackListener(context, 277, null);
        }
    }

    public static void startSLLiveActivityByHomeList(Context context, LiveEntity liveEntity, String str) {
        if (liveEntity == null) {
            ToastUtils.showShort(context.getString(R.string.fq_yh_enter_live_fail_tips));
        } else if (liveEntity.isAd) {
            onLiveListClickAdEvent(context, liveEntity);
        } else if (liveEntity.isToLiveRoomByItemType()) {
            startSLLiveActivity(context, liveEntity, "1", str);
        }
    }

    public static void startSLLiveActivityBySearch(Context context, LiveEntity liveEntity) {
        startSLLiveActivity(context, liveEntity, "2", context.getString(R.string.fq_live_enter_source_search));
    }

    public static void startSLLiveActivity(Context context, LiveEntity liveEntity, String str, String str2) {
        if (!isApiDomainError(context)) {
            if (TextUtils.isEmpty(UserInfoManager.getInstance().getToken())) {
                onLoginListener(context);
            } else if (isVisitor() && !SysConfigInfoManager.getInstance().isEnableVisitorLive()) {
                onLoginListener(context);
            } else if (UserInfoManager.getInstance().isEnterLivePermission()) {
                LiveManagerUtils.getInstance().initCurrentLiveItemInfo(liveEntity.liveId, liveEntity);
                if (LiveManagerUtils.getInstance().getCurrentLiveItem() == null) {
                    ToastUtils.showShort(context.getString(R.string.fq_yh_enter_live_fail_tips));
                    return;
                }
                Intent intent = new Intent(context, SLLiveActivity.class);
                intent.putExtra(ConstantUtils.RESULT_FLAG, str);
                intent.putExtra(ConstantUtils.RESULT_ENTER_SOURCE, str2);
                intent.addFlags(268435456);
                context.startActivity(intent);
            } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                SLLiveSDK.getSingleton().sdkCallbackListener.onEnterLivePermissionListener(context, 1);
            }
        }
    }

    public static LiveEntity formatLiveEntity(AnchorEntity anchorEntity) {
        LiveEntity liveEntity = new LiveEntity();
        liveEntity.anchorId = anchorEntity.userId;
        liveEntity.liveId = anchorEntity.liveId;
        liveEntity.isLiving = anchorEntity.isLiving;
        liveEntity.liveStatus = anchorEntity.liveStatus;
        liveEntity.avatar = anchorEntity.avatar;
        liveEntity.pullStreamUrl = anchorEntity.pullStreamUrl;
        liveEntity.sex = anchorEntity.sex;
        liveEntity.nickname = anchorEntity.nickname;
        return liveEntity;
    }

    public static LiveEntity formatLiveEntity(WeekStarAnchorEntity weekStarAnchorEntity) {
        LiveEntity liveEntity = new LiveEntity();
        liveEntity.liveId = weekStarAnchorEntity.liveId;
        liveEntity.userId = weekStarAnchorEntity.anchorId;
        liveEntity.avatar = weekStarAnchorEntity.avatar;
        liveEntity.sex = weekStarAnchorEntity.sex;
        liveEntity.nickname = weekStarAnchorEntity.anchorName;
        liveEntity.expGrade = weekStarAnchorEntity.expGrade;
        return liveEntity;
    }

    public static boolean isAttentionUser(Context context, String str) {
        if (context == null || !isConsumptionPermissionUser(context)) {
            return false;
        }
        if (!TextUtils.equals(UserInfoManager.getInstance().getUserId(), str)) {
            return true;
        }
        ToastUtils.showShort(context.getString(R.string.fq_text_no_attention_oneself));
        return false;
    }

    public static String getLiveSysMsgStr() {
        Application application = SLLiveSDK.getSingleton().getApplication();
        return application != null ? application.getResources().getString(R.string.fq_system_msg) : "";
    }

    public static int getLiveSysMsgStrLen() {
        return getLiveSysMsgStr().length();
    }

    public static RequestBody getImgUploadRequestBody(File file) {
        MultipartBody.Builder addFormDataPart = new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("offset", "0");
        MultipartBody.Builder addFormDataPart2 = addFormDataPart.addFormDataPart("clienttime", System.currentTimeMillis() + "").addFormDataPart("clientver", ResultHandleSubscriber.ERROR_CODE_DATA_PARSE).addFormDataPart("md5", StringUtils.getFileMD5(file)).addFormDataPart("mid", "1f76c6e987e4bc406ac6092fb127e2ae370dd078");
        MultipartBody.Builder addFormDataPart3 = addFormDataPart2.addFormDataPart("size", file.length() + "").addFormDataPart("key", MD5Utils.getMd5(file.getName())).addFormDataPart("type", "cover").addFormDataPart("extend_name", getExtendName(file.getName())).addFormDataPart("appid", ResultHandleSubscriber.ERROR_CODE_BAD_NET);
        return addFormDataPart3.addFormDataPart("chunk_size", file.length() + "").addFormDataPart("file", file.getName(), RequestBody.create(MediaType.parse(FileUtils.MIME_TYPE_IMAGE), file)).build();
    }

    private static String getExtendName(String str) {
        try {
            return str.split("\\.")[1];
        } catch (Exception unused) {
            return "jpg";
        }
    }

    public static String formatLivePopularityCount(long j) {
        if (j < 10000) {
            return String.valueOf(j);
        }
        if (j < 10000) {
            return "0";
        }
        DecimalFormat decimalFormat = new DecimalFormat("###0.0");
        decimalFormat.setGroupingUsed(false);
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        return NumberUtils.CovertFloat(decimalFormat.format(Math.ceil(Math.floor(j / 100) / 10.0d) / 10.0d)) + SystemUtils.getResString(R.string.fq_count_unit_w);
    }

    public static String formatTenThousandUnit(String str) {
        return TextUtils.isEmpty(str) ? "0" : NumberUtils.formatStarNum(NumberUtils.string2long(str), false);
    }

    public static String formatOnlineUserCount(String str) {
        return formatTenThousandUnit(str);
    }

    public static void formatTvNumTypeface(Context context, TextView textView, String str) {
        textView.setText(str);
    }

    @DrawableRes
    public static int getGenderRes(String str) {
        if (TextUtils.equals("1", str)) {
            return R.drawable.fq_ic_gender_male;
        }
        if (TextUtils.equals("2", str)) {
            return R.drawable.fq_ic_gender_female;
        }
        return R.drawable.fq_ic_gender_male;
    }

    @DrawableRes
    public static int getUserGradeBackgroundResource(boolean z, int i) {
        switch (getUserGradeInterval(i)) {
            case 1:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_1 : R.drawable.fq_shape_user_grade_second_bg_1;
            case 2:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_2 : R.drawable.fq_shape_user_grade_second_bg_2;
            case 3:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_3 : R.drawable.fq_shape_user_grade_second_bg_3;
            case 4:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_4 : R.drawable.fq_shape_user_grade_second_bg_4;
            case 5:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_5 : R.drawable.fq_shape_user_grade_second_bg_5;
            case 6:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_6 : R.drawable.fq_shape_user_grade_second_bg_6;
            case 7:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_7 : R.drawable.fq_shape_user_grade_second_bg_7;
            case 8:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_8 : R.drawable.fq_shape_user_grade_second_bg_8;
            case 9:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_9 : R.drawable.fq_shape_user_grade_second_bg_9;
            case 10:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_10 : R.drawable.fq_shape_user_grade_second_bg_10;
            case 11:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_11 : R.drawable.fq_shape_user_grade_second_bg_11;
            case 12:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_12 : R.drawable.fq_shape_user_grade_second_bg_12;
            default:
                return z ? R.drawable.fq_shape_user_grade_second_bg_white_1 : R.drawable.fq_shape_user_grade_second_bg_1;
        }
    }

    @DrawableRes
    public static int getUserGradeIconResource(boolean z, int i) {
        switch (getUserGradeInterval(i)) {
            case 1:
                return z ? R.drawable.fq_ic_grade_user_second_1_small : R.drawable.fq_ic_grade_user_second_1;
            case 2:
                return z ? R.drawable.fq_ic_grade_user_second_2_small : R.drawable.fq_ic_grade_user_second_2;
            case 3:
                return z ? R.drawable.fq_ic_grade_user_second_3_small : R.drawable.fq_ic_grade_user_second_3;
            case 4:
                return z ? R.drawable.fq_ic_grade_user_second_4_small : R.drawable.fq_ic_grade_user_second_4;
            case 5:
                return z ? R.drawable.fq_ic_grade_user_second_5_small : R.drawable.fq_ic_grade_user_second_5;
            case 6:
                return z ? R.drawable.fq_ic_grade_user_second_6_small : R.drawable.fq_ic_grade_user_second_6;
            case 7:
                return z ? R.drawable.fq_ic_grade_user_second_7_small : R.drawable.fq_ic_grade_user_second_7;
            case 8:
                return z ? R.drawable.fq_ic_grade_user_second_8_small : R.drawable.fq_ic_grade_user_second_8;
            case 9:
                return z ? R.drawable.fq_ic_grade_user_second_9_small : R.drawable.fq_ic_grade_user_second_9;
            case 10:
                return z ? R.drawable.fq_ic_grade_user_second_10_small : R.drawable.fq_ic_grade_user_second_10;
            case 11:
                return z ? R.drawable.fq_ic_grade_user_second_11_small : R.drawable.fq_ic_grade_user_second_11;
            case 12:
                return z ? R.drawable.fq_ic_grade_user_second_12_small : R.drawable.fq_ic_grade_user_second_12;
            default:
                return z ? R.drawable.fq_ic_grade_user_second_1_small : R.drawable.fq_ic_grade_user_second_1;
        }
    }

    @DrawableRes
    public static int getUserGradeBgDrawableRes(String str) {
        switch (getUserGradeInterval(NumberUtils.string2int(str))) {
            case 1:
                return R.drawable.fq_ic_grade_user_second_bg_1;
            case 2:
                return R.drawable.fq_ic_grade_user_second_bg_2;
            case 3:
                return R.drawable.fq_ic_grade_user_second_bg_3;
            case 4:
                return R.drawable.fq_ic_grade_user_second_bg_4;
            case 5:
                return R.drawable.fq_ic_grade_user_second_bg_5;
            case 6:
                return R.drawable.fq_ic_grade_user_second_bg_6;
            case 7:
                return R.drawable.fq_ic_grade_user_second_bg_7;
            case 8:
                return R.drawable.fq_ic_grade_user_second_bg_8;
            case 9:
                return R.drawable.fq_ic_grade_user_second_bg_9;
            case 10:
                return R.drawable.fq_ic_grade_user_second_bg_10;
            case 11:
                return R.drawable.fq_ic_grade_user_second_bg_11;
            case 12:
                return R.drawable.fq_ic_grade_user_second_bg_12;
            default:
                return R.drawable.fq_ic_grade_user_second_bg_1;
        }
    }

    public static boolean isMaxGradeForAnchor(String str) {
        return NumberUtils.string2int(formatExpGrade(str)) >= 30;
    }

    public static List<BannerEntity> getImgBannerItem(List<BannerEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (BannerEntity bannerEntity : list) {
                if (bannerEntity != null && (bannerEntity.terminal.contains("all") || bannerEntity.terminal.contains(Platform.ANDROID))) {
                    arrayList.add(bannerEntity);
                }
            }
        }
        return arrayList;
    }

    public static String formatExpGrade(String str) {
        return TextUtils.isEmpty(str) ? "1" : str;
    }

    public static String formatExp(String str) {
        return TextUtils.isEmpty(str) ? "0" : str;
    }

    public static long getOnlineCountSynInterval() {
        return NumberUtils.string2long(SysConfigInfoManager.getInstance().getOnlineCountSynInterval(), NumberUtils.string2long("10"));
    }

    public static long getGiftNoticeInterval() {
        return NumberUtils.string2long(SysConfigInfoManager.getInstance().getGiftTrumpetPlayPeriod(), NumberUtils.string2long(ConstantUtils.DEFAULT_GIFT_INTERVAL_MILLISECOND));
    }

    public static String getEnableTranslationLevel() {
        String enableTranslationLevel = SysConfigInfoManager.getInstance().getEnableTranslationLevel();
        return TextUtils.isEmpty(enableTranslationLevel) ? "5" : enableTranslationLevel;
    }

    public static boolean isEnableTranslation(String str) {
        return NumberUtils.string2int(str) >= NumberUtils.string2int(getEnableTranslationLevel(), NumberUtils.string2int("5"));
    }

    public static String getEnableJoinLevel() {
        String entryNoticeLevelThreshold = SysConfigInfoManager.getInstance().getEntryNoticeLevelThreshold();
        return TextUtils.isEmpty(entryNoticeLevelThreshold) ? "10" : entryNoticeLevelThreshold;
    }

    public static boolean isEnableJoinLevel(String str) {
        return NumberUtils.string2int(str) >= NumberUtils.string2int(getEnableJoinLevel(), NumberUtils.string2int("10"));
    }

    public static int getGradeSet10CharacterLimit() {
        return NumberUtils.string2int(SysConfigInfoManager.getInstance().getGradeSet10CharacterLimit(), NumberUtils.string2int(ConstantUtils.DEFAULT_CHARACTER_LIMIT));
    }

    public static int getNobilityTypeThresholdForHasPreventBanned() {
        return SysConfigInfoManager.getInstance().getNobilityTypeThresholdForHasPreventBanned();
    }

    public static long getSocketHeartBeatInterval() {
        return SysConfigInfoManager.getInstance().getSocketHeartBeatInterval() * 1000;
    }

    public static LiveEntity formatLiveEntity(BannerEntity bannerEntity) {
        LiveEntity liveEntity = new LiveEntity();
        if (bannerEntity == null) {
            return null;
        }
        liveEntity.liveId = bannerEntity.url;
        return liveEntity;
    }

    public static String formatLiveSocketUrl(String str, String str2, String str3, String str4, String str5, String str6) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(a.b);
        sb.append(str4);
        sb.append(a.b);
        sb.append(str5);
        sb.append(a.b);
        sb.append(UserInfoManager.getInstance().getAppId());
        sb.append(a.b);
        sb.append(str3);
        sb.append("/");
        sb.append(UserInfoManager.getInstance().getToken());
        sb.append("/");
        sb.append(str6);
        if (!SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            sb.append("/");
            sb.append(SLLiveSDK.getSingleton().ADV_CHANNEL_ID);
        } else {
            sb.append("/");
            sb.append("-1");
        }
        sb.append("/");
        sb.append("v330");
        sb.append("/");
        sb.append("1");
        try {
            String DESEncrypt = EncryptUtil.DESEncrypt(CommonTransferUtils.getSingleton().ENCRYPT_SOCKET_KEY, sb.toString());
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append("/");
            stringBuffer.append(DESEncrypt);
            return stringBuffer.toString();
        } catch (Exception e) {
            e.printStackTrace();
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str);
            stringBuffer2.append("/");
            stringBuffer2.append(sb.toString());
            return stringBuffer2.toString();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String getGuardTypeStr(Context context, String str) {
        char c;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return context.getString(R.string.fq_guard_week);
        }
        if (c != 1) {
            return c != 2 ? "" : context.getString(R.string.fq_guard_year);
        }
        return context.getString(R.string.fq_guard_month);
    }

    public static boolean isShowUserAvatarDialog(ChatEntity chatEntity) {
        if (chatEntity == null) {
            return false;
        }
        return chatEntity.getMsgType() == 3 || chatEntity.getMsgType() == 1 || chatEntity.getMsgType() == 0 || chatEntity.getMsgType() == 15;
    }

    public static void startDialogService(Context context, Class<? extends IntentService> cls) {
        startDialogService(context, cls, null);
    }

    public static void startDialogService(Context context, Class<? extends IntentService> cls, String str) {
        if (!isRunBackground(context)) {
            if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
                Intent intent = new Intent(context, cls);
                if (!TextUtils.isEmpty(str)) {
                    intent.putExtra(ConstantUtils.RESULT_ITEM, str);
                }
                context.startService(intent);
            }
        }
    }

    public static boolean isRunBackground(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(context.getPackageName())) {
                return runningAppProcessInfo.importance == 400;
            }
        }
        return false;
    }

    public static boolean isHouseManager(String str) {
        return TextUtils.equals(str, "3");
    }

    public static boolean isHouseSuperManager(String str) {
        return TextUtils.equals(str, "5");
    }

    public static boolean isAudience(String str) {
        return TextUtils.equals(str, "2");
    }

    public static boolean isAnchor(String str) {
        return TextUtils.equals(str, "1");
    }

    public static boolean isGuardUser(int i) {
        return i > NumberUtils.string2int("0");
    }

    public static boolean isSuperAdmin() {
        return UserInfoManager.getInstance().isSuperAdmin();
    }

    public static boolean isSuperAdmin(String str) {
        return TextUtils.equals(UserInfoManager.getInstance().getAppId(), str) && UserInfoManager.getInstance().isSuperAdmin();
    }

    public static boolean isYearGuard(String str) {
        return TextUtils.equals(str, "3");
    }

    public static boolean isSocketEventSuc(String str) {
        return TextUtils.equals(str, "1");
    }

    public static boolean isGiftNeedUpdate(String str) {
        return TextUtils.equals(str, ConstantUtils.GIFT_NEED_UPDATE);
    }

    public static boolean hasCar(String str) {
        return !TextUtils.isEmpty(str) && !TextUtils.equals(str, "-1");
    }

    public static File getLocalCarResAbsoluteFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return FileUtils.getFileByPath(str);
    }

    public static InputStream getCarSVGAFileInputStream(String str) throws Exception {
        File localCarResAbsoluteFile;
        CarDownloadEntity carItemEntity = CarDownLoadManager.getInstance().getCarItemEntity(str);
        if (carItemEntity != null && !TextUtils.isEmpty(carItemEntity.animLocalPath) && (localCarResAbsoluteFile = getLocalCarResAbsoluteFile(carItemEntity.animLocalPath)) != null && localCarResAbsoluteFile.exists()) {
            return new FileInputStream(localCarResAbsoluteFile);
        }
        return null;
    }

    public static InputStream getCarSVGAFileInputStream(String str, String str2) throws Exception {
        File localCarResAbsoluteFile;
        CarDownloadEntity carItemEntity = CarDownLoadManager.getInstance().getCarItemEntity(str);
        if (carItemEntity != null && TextUtils.equals(carItemEntity.versionCode, str2) && !TextUtils.isEmpty(carItemEntity.animLocalPath) && (localCarResAbsoluteFile = getLocalCarResAbsoluteFile(carItemEntity.animLocalPath)) != null && localCarResAbsoluteFile.exists()) {
            return new FileInputStream(localCarResAbsoluteFile);
        }
        return null;
    }

    public static String getStickerWaterImgPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(PathUtils.getExternalAppFilesPath());
        sb.append(File.separator);
        sb.append("waterLogo");
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        sb.append(File.separator);
        sb.append("waterLogo");
        sb.append(UserInfoManager.getInstance().getUserId());
        sb.append(".png");
        return sb.toString();
    }

    public static String formatContributionValue(SocketMessageEvent.ResultData resultData) {
        String str = TextUtils.isEmpty(resultData.giftNum) ? "1" : resultData.giftNum;
        String str2 = resultData.price;
        if (TextUtils.isEmpty(str2)) {
            return String.valueOf(new Double(0.0d).longValue());
        }
        return String.valueOf(new Double(NumberUtils.mul(getFormatVirtualGold(str2), NumberUtils.string2Double(str))).longValue());
    }

    public static double getFormatVirtualGold(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        return NumberUtils.mul(changeF2Y(str), 10.0d);
    }

    public static HttpResultPageModel<LiveEntity> formatHttpResultPageModel(HttpResultPageModel<LiveAdEntity> httpResultPageModel) {
        HttpResultPageModel<LiveEntity> httpResultPageModel2 = new HttpResultPageModel<>();
        httpResultPageModel2.pageNumber = httpResultPageModel.pageNumber;
        httpResultPageModel2.pageSize = httpResultPageModel.pageSize;
        httpResultPageModel2.totalRowsCount = httpResultPageModel.totalRowsCount;
        httpResultPageModel2.totalPageCount = httpResultPageModel.totalPageCount;
        httpResultPageModel2.dataList = formatLiveEntityList(httpResultPageModel.dataList);
        return httpResultPageModel2;
    }

    private static List<LiveEntity> formatLiveEntityList(List<LiveAdEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (LiveAdEntity liveAdEntity : list) {
            arrayList.add(liveAdEntity.getNewStarLiveEntity());
        }
        return arrayList;
    }

    public static void clickBannerEvent(Context context, BannerEntity bannerEntity) {
        if (bannerEntity != null) {
            onAdvChannelHitsListener(context, bannerEntity.id, "2");
            if (bannerEntity.isLiveSDKCallback()) {
                onCustomAdBannerClickListener(context, bannerEntity.url);
            } else if (bannerEntity.isJumpLiveRoom()) {
                LiveEntity formatLiveEntity = formatLiveEntity(bannerEntity);
                if (bannerEntity != null) {
                    startSLLiveActivity(context, formatLiveEntity, "2", context.getString(R.string.fq_live_enter_source_ad));
                }
            } else if (!bannerEntity.isJumpWebUrl()) {
            } else {
                if (bannerEntity.isJumpCustomUrl()) {
                    onSysWebView(context, bannerEntity.url);
                    return;
                }
                Intent intent = new Intent(context, WebViewActivity.class);
                intent.putExtra("url", bannerEntity.url);
                intent.putExtra("title", bannerEntity.name);
                context.startActivity(intent);
            }
        }
    }

    public static void onLiveListClickAdEvent(Context context, LiveEntity liveEntity) {
        if (liveEntity != null) {
            onAdvChannelHitsListener(context, liveEntity.id, "2");
            if (TextUtils.equals(liveEntity.liveType, "3")) {
                onCustomAdBannerClickListener(context, liveEntity.tag);
            } else if (TextUtils.equals(liveEntity.role, "1")) {
                Intent intent = new Intent(context, WebViewActivity.class);
                intent.putExtra("url", liveEntity.tag);
                intent.putExtra("title", liveEntity.nickname);
                context.startActivity(intent);
            } else {
                onSysWebView(context, liveEntity.tag);
            }
        }
    }

    public static void onSysWebView(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str) && RegexUtils.isURL(str)) {
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                context.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }

    public static String getScreenshotPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(PathUtils.getExternalAppCachePath());
        sb.append(File.separator);
        sb.append("imgCache");
        com.blankj.utilcode.util.FileUtils.createOrExistsDir(sb.toString());
        sb.append(File.separator);
        sb.append("screenshot.png");
        return sb.toString();
    }

    public static Bitmap getViewBitmap(Activity activity, View view) {
        view.setDrawingCacheEnabled(true);
        view.setWillNotCacheDrawing(false);
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        Bitmap createBitmap = Bitmap.createBitmap(drawingCache, 0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        view.destroyDrawingCache();
        return createBitmap;
    }

    public static Bitmap toConformBitmap(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
            return null;
        }
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(createScaledBitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        canvas.save();
        canvas.restore();
        return createBitmap;
    }

    public static void updateRefreshLayoutFinishStatus(SmartRefreshLayout smartRefreshLayout, boolean z, boolean z2) {
        if (z2) {
            smartRefreshLayout.resetNoMoreData();
            if (z) {
                smartRefreshLayout.finishLoadMoreWithNoMoreData();
            }
        } else if (z) {
            smartRefreshLayout.finishLoadMoreWithNoMoreData();
        } else {
            smartRefreshLayout.finishLoadMore();
        }
    }

    @DrawableRes
    public static int getNobilityBadgeDrawableRes(int i) {
        switch (i) {
            case 1:
                return R.drawable.fq_ic_nobility_badge_1;
            case 2:
                return R.drawable.fq_ic_nobility_badge_2;
            case 3:
                return R.drawable.fq_ic_nobility_badge_3;
            case 4:
                return R.drawable.fq_ic_nobility_badge_4;
            case 5:
                return R.drawable.fq_ic_nobility_badge_5;
            case 6:
                return R.drawable.fq_ic_nobility_badge_6;
            case 7:
                return R.drawable.fq_ic_nobility_badge_7;
            default:
                return R.drawable.fq_ic_nobility_badge_1;
        }
    }

    @DrawableRes
    public static int getNobilityBadgeMsgDrawableRes(int i) {
        switch (i) {
            case 1:
                return R.drawable.fq_ic_nobility_badge_msg_1;
            case 2:
                return R.drawable.fq_ic_nobility_badge_msg_2;
            case 3:
                return R.drawable.fq_ic_nobility_badge_msg_3;
            case 4:
                return R.drawable.fq_ic_nobility_badge_msg_4;
            case 5:
                return R.drawable.fq_ic_nobility_badge_msg_5;
            case 6:
                return R.drawable.fq_ic_nobility_badge_msg_6;
            case 7:
                return R.drawable.fq_ic_nobility_badge_msg_7;
            default:
                return R.drawable.fq_ic_nobility_badge_msg_1;
        }
    }

    @DrawableRes
    public static int getNobilityEnterBadgeDrawableRes(int i) {
        if (i == 5) {
            return R.drawable.fq_ic_nobility_welcome_avatar_bg_gj;
        }
        if (i == 6) {
            return R.drawable.fq_ic_nobility_welcome_avatar_bg_gw;
        }
        if (i != 7) {
            return -1;
        }
        return R.drawable.fq_ic_nobility_welcome_avatar_bg_hd;
    }

    @DrawableRes
    public static int getNobilityAvatarBgDrawableRes(int i) {
        switch (i) {
            case 1:
                return R.drawable.fq_shape_nobility_avatar_bg_1;
            case 2:
                return R.drawable.fq_shape_nobility_avatar_bg_2;
            case 3:
                return R.drawable.fq_shape_nobility_avatar_bg_3;
            case 4:
                return R.drawable.fq_shape_nobility_avatar_bg_4;
            case 5:
                return R.drawable.fq_shape_nobility_avatar_bg_5;
            case 6:
                return R.drawable.fq_shape_nobility_avatar_bg_6;
            case 7:
                return R.drawable.fq_shape_nobility_avatar_bg_7;
            default:
                return R.drawable.fq_shape_nobility_avatar_bg_1;
        }
    }

    @DrawableRes
    public static int getNobilityCardBgDrawableRes(int i) {
        switch (i) {
            case 1:
                return R.drawable.fq_ic_nobility_card_bg_1;
            case 2:
                return R.drawable.fq_ic_nobility_card_bg_2;
            case 3:
                return R.drawable.fq_ic_nobility_card_bg_3;
            case 4:
                return R.drawable.fq_ic_nobility_card_bg_4;
            case 5:
                return R.drawable.fq_ic_nobility_card_bg_5;
            case 6:
                return R.drawable.fq_ic_nobility_card_bg_6;
            case 7:
                return R.drawable.fq_ic_nobility_card_bg_7;
            default:
                return R.drawable.fq_ic_nobility_card_bg_1;
        }
    }

    public static String getNobilityBadgeName(Context context, int i) {
        String[] stringArray = context.getResources().getStringArray(R.array.fq_nobility_name);
        switch (i) {
            case 1:
                return stringArray[0];
            case 2:
                return stringArray[1];
            case 3:
                return stringArray[2];
            case 4:
                return stringArray[3];
            case 5:
                return stringArray[4];
            case 6:
                return stringArray[5];
            case 7:
                return stringArray[6];
            default:
                return "";
        }
    }

    public static boolean isNobilityUser() {
        return isNobilityUser(UserInfoManager.getInstance().getNobilityType());
    }

    public static AnchorEntity formatAnchorEntity(UserEntity userEntity) {
        AnchorEntity anchorEntity = new AnchorEntity();
        anchorEntity.userId = userEntity.getUserId();
        anchorEntity.avatar = userEntity.getAvatar();
        anchorEntity.nickname = TextUtils.isEmpty(userEntity.getName()) ? userEntity.nickname : userEntity.getName();
        anchorEntity.sex = userEntity.getSex();
        anchorEntity.expGrade = userEntity.getExpGrade();
        anchorEntity.role = userEntity.getRole();
        anchorEntity.signature = userEntity.getSignature();
        anchorEntity.openId = userEntity.getOpenId();
        anchorEntity.appId = userEntity.getAppId();
        if (TextUtils.isEmpty(userEntity.getUserRole())) {
            anchorEntity.userRole = isAnchor(userEntity.getRole()) ? "1" : userEntity.getUserRole();
        } else {
            anchorEntity.userRole = userEntity.getUserRole();
        }
        anchorEntity.nobilityType = userEntity.getNobilityType();
        anchorEntity.guardType = userEntity.guardType;
        anchorEntity.isRankHide = userEntity.isRankHide;
        return anchorEntity;
    }

    public static UserEntity formatUserEntity(AnchorEntity anchorEntity) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(anchorEntity.userId);
        userEntity.setAvatar(anchorEntity.avatar);
        userEntity.setName(!TextUtils.isEmpty(anchorEntity.nickname) ? anchorEntity.nickname : anchorEntity.name);
        userEntity.setSex(anchorEntity.sex);
        userEntity.setExpGrade(anchorEntity.expGrade);
        userEntity.setGuardType(NumberUtils.string2int(anchorEntity.guardType));
        userEntity.setRole(anchorEntity.role);
        userEntity.setNobilityType(anchorEntity.nobilityType);
        userEntity.setLiveId(anchorEntity.liveId);
        userEntity.setOpenId(anchorEntity.openId);
        userEntity.setAppId(anchorEntity.appId);
        userEntity.setLiveStatus(anchorEntity.isLiving);
        userEntity.setUserRole(anchorEntity.userRole);
        userEntity.isRankHide = anchorEntity.isRankHide;
        return userEntity;
    }

    public static UserEntity formatUserEntity(ChatEntity chatEntity) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(chatEntity.getUid());
        userEntity.setAvatar(chatEntity.getUserAvatar());
        userEntity.setName(chatEntity.getMsgSendName());
        userEntity.setSex(chatEntity.getSex());
        userEntity.setExpGrade(chatEntity.getExpGrade());
        userEntity.setGuardType(chatEntity.getGuardType());
        userEntity.setRole(chatEntity.getRole());
        userEntity.setNobilityType(chatEntity.getNobilityType());
        userEntity.setOpenId(chatEntity.getOpenId());
        userEntity.setAppId(chatEntity.getAppId());
        userEntity.setUserRole(chatEntity.getUserRole());
        return userEntity;
    }

    public static UserEntity formatUserEntity(GiftAnimModel giftAnimModel) {
        UserEntity userEntity = new UserEntity();
        userEntity.setAvatar(giftAnimModel.getSendUserAvatar());
        userEntity.setUserId(giftAnimModel.getSendUserId());
        userEntity.setName(giftAnimModel.getSendUserName());
        userEntity.setSex(giftAnimModel.getSendUserSex());
        userEntity.setExpGrade(giftAnimModel.getSendUserExpGrade());
        userEntity.setGuardType(giftAnimModel.getSendUserGuardType());
        userEntity.setRole(giftAnimModel.getSendRole());
        userEntity.setUserRole(giftAnimModel.getSendUserRole());
        userEntity.setNobilityType(giftAnimModel.getSendUserNobilityType());
        userEntity.setOpenId(giftAnimModel.openId);
        userEntity.setAppId(giftAnimModel.appId);
        return userEntity;
    }

    public static String formatLiveVipCount(long j) {
        if (j > 10000) {
            return formatTenThousandUnit(String.valueOf(j));
        }
        return NumberUtils.formatThreeNumStr(j);
    }

    public static boolean isEnableTurntable() {
        return SysConfigInfoManager.getInstance().isEnableTurntable();
    }

    public static boolean isEnableNobility() {
        return SysConfigInfoManager.getInstance().isEnableNobility();
    }

    public static boolean isEnableGuard() {
        return SysConfigInfoManager.getInstance().isEnableGuard();
    }

    public static boolean isEnableScore() {
        return SysConfigInfoManager.getInstance().isEnableScore();
    }

    public static boolean isEnableWeekStar() {
        return SysConfigInfoManager.getInstance().isEnableWeekStar();
    }

    public static boolean isEnableCommerce() {
        return SysConfigInfoManager.getInstance().isEnableCommerce();
    }

    public static boolean isEnableGiftWall() {
        return SysConfigInfoManager.getInstance().isEnableGiftWall();
    }

    public static boolean isEnableAchievement() {
        return SysConfigInfoManager.getInstance().isEnableAchievement();
    }

    public static boolean isEnableComponents() {
        return SysConfigInfoManager.getInstance().isEnableComponents();
    }

    public static boolean isEnablePrivateMsg() {
        return SysConfigInfoManager.getInstance().isEnablePrivateMsg();
    }

    public static boolean isEnableLiveHelperJump() {
        return SysConfigInfoManager.getInstance().isEnableLiveHelperJump();
    }

    public static boolean isEnableLogEventReport() {
        return SysConfigInfoManager.getInstance().isEnableLogEventReport();
    }

    public static boolean isEnableQMInteract() {
        return SysConfigInfoManager.getInstance().isEnableQMInteract();
    }

    public static boolean isEnableYYLink() {
        return SysConfigInfoManager.getInstance().isEnableYYLink();
    }

    public static boolean isAttentionAnchor(String str) {
        return isConsumptionPermissionUser() && DBUtils.isAttentionAnchor(str);
    }

    public static void toNobilityOpenActivity(Context context, AnchorEntity anchorEntity) {
        if (context == null || !isConsumptionPermissionUser(context)) {
            return;
        }
        if (!isEnableNobility()) {
            ToastUtils.showShort(context.getString(R.string.fq_nobility_model_close));
            return;
        }
        Intent intent = new Intent(context, NobilityOpenActivity.class);
        if (anchorEntity != null) {
            intent.putExtra(ConstantUtils.RESULT_ITEM, anchorEntity);
        }
        context.startActivity(intent);
    }

    public static void onUserHomepageListener(Context context, AnchorEntity anchorEntity) {
        anchorEntity.role = "1";
        onUserHomepageListener(context, formatUserEntity(anchorEntity));
    }

    public static void onUserHomepageListener(Context context, UserEntity userEntity) {
        if (context != null && isConsumptionPermissionUser(context) && userEntity != null) {
            if (!TextUtils.equals(userEntity.getAppId(), UserInfoManager.getInstance().getAppId())) {
                ToastUtils.showShort(context.getString(R.string.fq_open_homepage_tips));
                return;
            }
            userEntity.setUserId(userEntity.getOpenId());
            if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                SLLiveSDK.getSingleton().sdkCallbackListener.onUserHomepageListener(context, userEntity);
            }
        }
    }

    public static String getUploadPicPath() {
        StringBuilder sb = new StringBuilder();
        sb.append(PathUtils.getExternalAppFilesPath());
        sb.append(File.separator);
        sb.append(ConstantUtils.IMG_DIR);
        sb.append(File.separator);
        File file = new File(sb.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        return sb.toString();
    }

    public static List<LiveEntity> removeDuplicateList(List<LiveEntity> list, List<LiveEntity> list2) {
        ArrayList arrayList = new ArrayList();
        if (!(list2 == null || list == null)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap((int) ((list2.size() / 0.75f) + 1.0f));
            for (LiveEntity liveEntity : list2) {
                linkedHashMap.put(liveEntity.userId, liveEntity);
            }
            for (LiveEntity liveEntity2 : list) {
                linkedHashMap.remove(liveEntity2.userId);
            }
            arrayList.addAll(linkedHashMap.values());
        }
        return arrayList;
    }

    public static List<GiftDownloadItemEntity> formatWeekStarGiftList(Context context, List<GiftDownloadItemEntity> list) {
        if (!(list == null || list.isEmpty())) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 5; i++) {
            GiftDownloadItemEntity giftDownloadItemEntity = new GiftDownloadItemEntity();
            giftDownloadItemEntity.name = context.getString(R.string.fq_week_star_unspecified);
            giftDownloadItemEntity.imgurl = "";
            giftDownloadItemEntity.markId = "";
            arrayList.add(giftDownloadItemEntity);
        }
        return arrayList;
    }

    public static ImpressionEntity getAnchorImpressionEntity(AnchorEntity anchorEntity) {
        if (anchorEntity == null) {
            return null;
        }
        ImpressionEntity impressionEntity = new ImpressionEntity();
        impressionEntity.anchorId = anchorEntity.userId;
        impressionEntity.anchorName = anchorEntity.nickname;
        impressionEntity.anchorOpenId = anchorEntity.openId;
        impressionEntity.anchorAppId = anchorEntity.appId;
        return impressionEntity;
    }

    public static String formatUserNickName(String str) {
        return StringUtils.formatStrLen(str, 7);
    }

    public static String formatUserNickNameByNotice(String str) {
        return StringUtils.formatStrLen(str, 5);
    }

    public static String formatDisplayPrice(double d, boolean z) {
        if (d < 0.0d) {
            d = 0.0d;
        }
        return formatDisplayPrice(String.valueOf(new Double(d).longValue()), z);
    }

    public static String formatDisplayPrice(String str, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0")) {
            return "0";
        }
        double formatPriceExchangeProportion = formatPriceExchangeProportion(str);
        NumberFormat instance = NumberFormat.getInstance();
        instance.setGroupingUsed(z);
        if (formatPriceExchangeProportion > 0.0d) {
            instance.setMinimumFractionDigits(2);
        }
        String format = instance.format(formatPriceExchangeProportion);
        return format.endsWith(".00") ? format.substring(0, format.length() - 3) : format;
    }

    public static String formatGameDisplayPrice(String str, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0")) {
            return "0";
        }
        double formatPriceExchangeProportion = formatPriceExchangeProportion(str);
        NumberFormat instance = NumberFormat.getInstance();
        instance.setGroupingUsed(z);
        if (formatPriceExchangeProportion > 0.0d) {
            instance.setMinimumFractionDigits(1);
        }
        return instance.format(formatPriceExchangeProportion);
    }

    public static double formatPriceExchangeProportion(String str) {
        double changeF2Y = changeF2Y(str);
        return SysConfigInfoManager.getInstance().isEnableExchangeProportion() ? changeF2Y : NumberUtils.mul(changeF2Y, 10.0d);
    }

    public static double changeF2Y(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        return new BigDecimal(str).divide(new BigDecimal(Double.toString(100.0d))).doubleValue();
    }

    public static String formatMoneyUnitStr(Context context, String str, boolean z) {
        return getLiveMoneyUnitStr(context) + formatDisplayPrice(str, z);
    }

    public static String getLiveMoneyUnitStr(Context context) {
        return context.getString(R.string.fq_sl_money_str) + ConstantUtils.PLACEHOLDER_STR_ONE;
    }

    public static String getLiveMoneyUnitStr(Context context, String str) {
        return getLiveMoneyUnitStr(context) + str;
    }

    public static String getNobilityGoldUnitStr(Context context) {
        return context.getString(R.string.fq_nobility_gold);
    }

    public static String getComponentsGameWebUrl(ComponentsEntity componentsEntity, String str, String str2, String str3, String str4) {
        String str5 = SLLiveSDK.getSingleton().GAME_CHANNEL;
        String str6 = SLLiveSDK.getSingleton().APP_NAME;
        String str7 = componentsEntity.targetUrl;
        String str8 = componentsEntity.gameId;
        String formatUrl = formatUrl(str7);
        StringBuilder sb = new StringBuilder();
        sb.append(formatUrl);
        sb.append("?");
        if (!TextUtils.isEmpty(str8)) {
            sb.append(ApiConstant.GAME_ID);
            sb.append("=");
            sb.append(str8);
            sb.append(a.b);
        }
        sb.append("token");
        sb.append("=");
        sb.append(str);
        sb.append(a.b);
        sb.append("appid");
        sb.append("=");
        sb.append(str5);
        sb.append(a.b);
        sb.append("app_name");
        sb.append("=");
        sb.append(str6);
        sb.append(a.b);
        sb.append("platform");
        sb.append("=");
        sb.append(UserInfoManager.getInstance().getAppId());
        sb.append(a.b);
        sb.append(LogConstants.ACCOUNT);
        sb.append("=");
        sb.append(UserInfoManager.getInstance().getAppOpenId());
        if (componentsEntity.isPartRecommendFlag()) {
            sb.append(a.b);
            sb.append("anchor_appid");
            sb.append("=");
            sb.append(str3);
            sb.append(a.b);
            sb.append("anchor_openid");
            sb.append("=");
            sb.append(str2);
            sb.append(a.b);
            sb.append("ratio");
            sb.append("=");
            sb.append(str4);
        }
        return sb.toString();
    }

    public static void initUserCardDynamicMark(Context context, TextView textView, UserGradeView userGradeView, String str, String str2, int i, List<String> list, boolean z) {
        IconEntity dynamicMarkIconEntity = getDynamicMarkIconEntity(context, userGradeView, str, str2, i, list, z);
        List<String> markUrls = dynamicMarkIconEntity.getMarkUrls();
        SpannableString spannableString = new SpannableString(dynamicMarkIconEntity.value);
        int i2 = 0;
        for (int i3 = 0; i3 < markUrls.size(); i3++) {
            String str3 = markUrls.get(i3);
            int i4 = (i2 + 2) - 1;
            char c = 65535;
            switch (str3.hashCode()) {
                case -2082608924:
                    if (str3.equals(ConstantUtils.NOBILITY_TYPE_ICON_KEY)) {
                        c = 3;
                        break;
                    }
                    break;
                case -1962995782:
                    if (str3.equals(ConstantUtils.EXP_GRADE_ICON_KEY)) {
                        c = 0;
                        break;
                    }
                    break;
                case -186628225:
                    if (str3.equals(ConstantUtils.GUARD_TYPE_ICON_KEY)) {
                        c = 2;
                        break;
                    }
                    break;
                case 3506294:
                    if (str3.equals(ConstantUtils.ROLE_ICON_KEY)) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                Drawable drawable = dynamicMarkIconEntity.userGradeDrawable;
                if (drawable != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable), i2, i4, 33);
                }
            } else if (c == 1) {
                Drawable drawable2 = dynamicMarkIconEntity.roleDrawable;
                if (drawable2 != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable2), i2, i4, 33);
                }
            } else if (c == 2) {
                Drawable drawable3 = dynamicMarkIconEntity.guardDrawable;
                if (drawable3 != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable3), i2, i4, 33);
                }
            } else if (c == 3) {
                Drawable drawable4 = dynamicMarkIconEntity.nobilityDrawable;
                if (drawable4 != null) {
                    spannableString.setSpan(new VerticalImageSpan(drawable4), i2, i4, 33);
                }
            } else if (textView != null) {
                NetImageSpan netImageSpan = new NetImageSpan(textView);
                netImageSpan.setUrl(str3);
                netImageSpan.setHeight(ConvertUtils.dp2px(20.0f));
                spannableString.setSpan(netImageSpan, i2, i4, 33);
            }
            i2 = i4 + 1;
        }
        textView.setText(spannableString);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static IconEntity getDynamicMarkIconEntity(Context r12, UserGradeView r13, String r14, String r15, int r16, List<String> r17, boolean r18) {
        /*
            r0 = r12
            r1 = r17
            com.slzhibo.library.model.IconEntity r2 = new com.slzhibo.library.model.IconEntity
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.urls = r3
            if (r1 == 0) goto L_0x00dc
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = 0
            r5 = 0
        L_0x0018:
            int r6 = r17.size()
            if (r5 >= r6) goto L_0x00d6
            java.lang.Object r6 = r1.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            int r7 = r6.hashCode()
            r8 = -1962995782(0xffffffff8aff0fba, float:-2.4561522E-32)
            r9 = 2
            r10 = 1
            r11 = -1
            if (r7 == r8) goto L_0x004f
            r8 = -186628225(0xfffffffff4e0477f, float:-1.4215388E32)
            if (r7 == r8) goto L_0x0045
            r8 = 3506294(0x358076, float:4.913364E-39)
            if (r7 == r8) goto L_0x003b
            goto L_0x0059
        L_0x003b:
            java.lang.String r7 = "role"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x0059
            r7 = 1
            goto L_0x005a
        L_0x0045:
            java.lang.String r7 = "guardType"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x0059
            r7 = 2
            goto L_0x005a
        L_0x004f:
            java.lang.String r7 = "expGrade"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L_0x0059
            r7 = 0
            goto L_0x005a
        L_0x0059:
            r7 = -1
        L_0x005a:
            java.lang.String r8 = "  "
            if (r7 == 0) goto L_0x00af
            if (r7 == r10) goto L_0x0092
            if (r7 == r9) goto L_0x0075
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L_0x0070
            java.util.List<java.lang.String> r7 = r2.urls
            r7.add(r6)
            r3.append(r8)
        L_0x0070:
            r7 = r13
            r9 = r15
            r10 = r18
            goto L_0x00d2
        L_0x0075:
            int r7 = getGuardIconRes(r16)
            if (r7 == r11) goto L_0x0070
            android.graphics.drawable.Drawable r7 = androidx.core.content.ContextCompat.getDrawable(r12, r7)
            android.graphics.drawable.Drawable r7 = formatDrawableBounds(r7)
            r2.guardDrawable = r7
            android.graphics.drawable.Drawable r7 = r2.guardDrawable
            if (r7 == 0) goto L_0x0070
            r3.append(r8)
            java.util.List<java.lang.String> r7 = r2.urls
            r7.add(r6)
            goto L_0x0070
        L_0x0092:
            int r7 = getRoleMsgIconRes(r14)
            if (r7 == r11) goto L_0x0070
            android.graphics.drawable.Drawable r7 = androidx.core.content.ContextCompat.getDrawable(r12, r7)
            android.graphics.drawable.Drawable r7 = formatDrawableBounds(r7)
            r2.roleDrawable = r7
            android.graphics.drawable.Drawable r7 = r2.roleDrawable
            if (r7 == 0) goto L_0x0070
            r3.append(r8)
            java.util.List<java.lang.String> r7 = r2.urls
            r7.add(r6)
            goto L_0x0070
        L_0x00af:
            r7 = r13
            r9 = r15
            r10 = r18
            r13.initUserGradeMsg(r15, r10)
            android.graphics.Bitmap r11 = getViewBitmap(r13)
            if (r11 == 0) goto L_0x00d2
            android.graphics.drawable.Drawable r11 = com.blankj.utilcode.util.ImageUtils.bitmap2Drawable(r11)
            android.graphics.drawable.Drawable r11 = formatDrawableBounds(r11)
            r2.userGradeDrawable = r11
            android.graphics.drawable.Drawable r11 = r2.userGradeDrawable
            if (r11 == 0) goto L_0x00d2
            r3.append(r8)
            java.util.List<java.lang.String> r8 = r2.urls
            r8.add(r6)
        L_0x00d2:
            int r5 = r5 + 1
            goto L_0x0018
        L_0x00d6:
            java.lang.String r0 = r3.toString()
            r2.value = r0
        L_0x00dc:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.AppUtils.getDynamicMarkIconEntity(android.content.Context, com.slzhibo.library.ui.view.custom.UserGradeView, java.lang.String, java.lang.String, int, java.util.List, boolean):com.slzhibo.library.model.IconEntity");
    }

    public static Drawable formatDrawableBounds(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        return drawable;
    }

    public static Bitmap getViewBitmap(View view) {
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            return Bitmap.createBitmap(view.getDrawingCache());
        } catch (Exception unused) {
            return null;
        }
    }

    @DrawableRes
    private static int getRoleMsgIconRes(String str) {
        if (isAnchor(str)) {
            return R.drawable.fq_ic_live_msg_anchor_big_2;
        }
        if (isHouseManager(str)) {
            return R.drawable.fq_ic_live_msg_manager_big_2;
        }
        if (isHouseSuperManager(str)) {
            return R.drawable.fq_ic_live_msg_super_big_2;
        }
        return -1;
    }

    @DrawableRes
    public static int getGuardIconRes(int i) {
        if (i == 1 || i == 2) {
            return R.drawable.fq_ic_live_msg_mouth_guard_big;
        }
        if (i != 3) {
            return -1;
        }
        return R.drawable.fq_ic_live_msg_year_guard_big;
    }

    public static String appendGiftStringWithIndex(GiftItemEntity giftItemEntity) {
        return StringUtils.getString(R.string.fq_give_to_anchor) + giftItemEntity.name + StringUtils.getString(R.string.fq_text_gift_multiple) + giftItemEntity.sendIndex;
    }

    public static String appendGiftStringNoIndex(GiftItemEntity giftItemEntity) {
        return StringUtils.getString(R.string.fq_give_to_anchor) + giftItemEntity.name;
    }

    public static String appendBatchGiftString(GiftItemEntity giftItemEntity) {
        return StringUtils.getString(R.string.fq_give_to_anchor) + giftItemEntity.name + ConstantUtils.PLACEHOLDER_STR_ONE + giftItemEntity.giftNum + StringUtils.getString(R.string.fq_text_gift_multiple) + giftItemEntity.sendIndex;
    }

    public static String getBluetoothDeviceText(Context context) {
        return context.getString(R.string.fq_bluetooth_device_text_tips);
    }

    public static void setTextViewLeftDrawable(Context context, TextView textView, @DrawableRes int i, int i2, int i3) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        drawable.setBounds(0, 0, ConvertUtils.dp2px(i2), ConvertUtils.dp2px(i3));
        textView.setCompoundDrawables(drawable, null, null, null);
    }

    public static boolean isChatEnterMsg(String str, String str2, String str3, int i) {
        return isGuardUser(NumberUtils.string2int(str2)) || hasCar(str3) || isHouseSuperManager(str) || isHouseManager(str) || isNobilityUser(i);
    }

    public static String getCurrentOnlineUserXORField(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                sb.append((char) (str.charAt(i) ^ 486179962918L));
            }
            return new String(Base64Util.decode(sb.toString(), "UTF-8"));
        } catch (Exception unused) {
            return "";
        }
    }

    public static void toLiveHelperApp(final Context context, final String str, final String str2, FragmentManager fragmentManager) {
        if (!TextUtils.isEmpty(str)) {
            if (!com.blankj.utilcode.util.AppUtils.isAppInstalled(str)) {
                SureCancelDialog.newInstance(context.getString(R.string.fq_tip), context.getString(R.string.fq_live_helper_download_tips), context.getString(R.string.fq_btn_cancel), context.getString(R.string.fq_download_now), new View.OnClickListener() { // from class: com.slzhibo.library.utils.AppUtils.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        AppUtils.onSysWebView(context, str2);
                    }
                }).show(fragmentManager);
            } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                SLLiveSDK.getSingleton().sdkCallbackListener.onAppCommonCallbackListener(context, 275, new SLLiveSDK.OnCommonCallbackListener() { // from class: com.slzhibo.library.utils.AppUtils.1
                    @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
                    public void onDataSuccess(Context context2, Object obj) {
                        try {
                            if (obj instanceof String) {
                                String DESEncrypt = EncryptUtil.DESEncrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", (String) obj);
                                Intent launchIntentForPackage = context2.getPackageManager().getLaunchIntentForPackage(str);
                                launchIntentForPackage.addFlags(268435456);
                                launchIntentForPackage.putExtra("branchChannelId", SLLiveSDK.getSingleton().ADV_CHANNEL_ID);
                                launchIntentForPackage.putExtra("channelToken", DESEncrypt);
                                context2.startActivity(launchIntentForPackage);
                            }
                        } catch (Exception unused) {
                        }
                    }

                    @Override // com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener
                    public void onDataFail(Throwable th, int i) {
                        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
                        launchIntentForPackage.addFlags(268435456);
                        launchIntentForPackage.putExtra("branchChannelId", SLLiveSDK.getSingleton().ADV_CHANNEL_ID);
                        launchIntentForPackage.putExtra("channelToken", "");
                        context.startActivity(launchIntentForPackage);
                    }
                });
            }
        }
    }

    public static void handlerTokenInvalid(Context context) {
        if (context instanceof SLLiveActivity) {
            startDialogService(context, TokenDialogService.class);
            ((SLLiveActivity) context).finish();
        } else if (!TextUtils.isEmpty(UserInfoManager.getInstance().getToken())) {
            TokenInvalidDialog.newInstance().show(((FragmentActivity) context).getSupportFragmentManager());
        }
    }

    public static boolean isCurrentLoginUser(String str) {
        return TextUtils.equals(str, UserInfoManager.getInstance().getUserId());
    }

    public static String getUserApplyLinkErrorCodeTips(String str) {
        List<String> listByCommaSplit = StringUtils.getListByCommaSplit(str);
        if (listByCommaSplit == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str2 : listByCommaSplit) {
            i++;
            sb.append(i);
            sb.append(".");
            sb.append(str2);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return sb.toString();
    }

    public static boolean isToastAPIRequestErrorMsg(int i, String str) {
        return (TextUtils.isEmpty(str) || i == 30000 || i == 30001 || i == 200023 || i == 200163 || i == 300006 || i == 200166 || i == 200168 || i == 200111 || i == 200112 || i == 210024 || i == 210184 || i == 210170 || i == 210171 || i == 210164 || ExceptionEngine.isExceptionErrorCode(i)) ? false : true;
    }

    public static String getTimePickerTimeLabel(Context context, int i) {
        if (context == null || i < 0) {
            return "";
        }
        try {
            return context.getResources().getStringArray(R.array.fq_time_picker_time_label_menu)[i];
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getH5ReadConfigInfoJson() {
        HashMap hashMap = new HashMap();
        hashMap.put("type", "ready");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("token", UserInfoManager.getInstance().getToken());
        hashMap2.put(LogConstants.APP_ID, UserInfoManager.getInstance().getAppId());
        hashMap2.put(LogConstants.OPEN_ID, UserInfoManager.getInstance().getAppOpenId());
        hashMap2.put("baseUrl", formatApiUrl());
        hashMap.put("data", hashMap2);
        return GsonUtils.toJson(hashMap);
    }

    private static String formatApiUrl() {
        String apiURl = getApiURl();
        return apiURl.endsWith("/") ? apiURl.substring(0, apiURl.length() - 1) : apiURl;
    }

    public static boolean isBalanceNotEnoughToRecharge(Context context, int i) {
        boolean z = i == 300006;
        if (z) {
            onRechargeListener(context);
        }
        return z;
    }

    public static String formatPriceByCent(String str) {
        double d;
        double string2Double = NumberUtils.string2Double(str);
        if (SysConfigInfoManager.getInstance().isEnableExchangeProportion()) {
            d = NumberUtils.mul(string2Double, 100.0d);
        } else {
            d = new BigDecimal(Double.toString(NumberUtils.mul(string2Double, 100.0d))).divide(new BigDecimal(10)).doubleValue();
        }
        return String.valueOf(new Double(d).longValue());
    }

    public static void initMLStatusView(Context context, TextView textView, String str) {
        Drawable drawable;
        if (!TextUtils.isEmpty(str)) {
            char c = 65535;
            switch (str.hashCode()) {
                case 48:
                    if (str.equals("0")) {
                        c = 2;
                        break;
                    }
                    break;
                case 49:
                    if (str.equals("1")) {
                        c = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                textView.setText(R.string.fq_ml_status_kx);
                textView.setTextColor(ContextCompat.getColor(context, R.color.fq_ml_status_kx));
                textView.setBackgroundResource(R.drawable.fq_ml_shape_status_kx_bg);
                drawable = ContextCompat.getDrawable(context, R.drawable.fq_ml_shape_dot_kx_bg);
            } else if (c == 1) {
                textView.setText(R.string.fq_ml_status_busy);
                textView.setTextColor(ContextCompat.getColor(context, R.color.fq_ml_status_busy));
                textView.setBackgroundResource(R.drawable.fq_ml_shape_status_busy_bg);
                drawable = ContextCompat.getDrawable(context, R.drawable.fq_ml_shape_dot_busy_bg);
            } else if (c != 2) {
                drawable = null;
            } else {
                textView.setText(R.string.fq_ml_status_offline);
                textView.setTextColor(ContextCompat.getColor(context, R.color.fq_ml_status_offline));
                textView.setBackgroundResource(R.drawable.fq_ml_shape_status_offline_bg);
                drawable = ContextCompat.getDrawable(context, R.drawable.fq_ml_shape_dot_offline_bg);
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                textView.setCompoundDrawables(drawable, null, null, null);
            }
        }
    }

    public static String formatMLVideoCallSocketUrl(String str, String str2) {
        try {
            String AESEncrypt = EncryptUtil.AESEncrypt(CommonTransferUtils.getSingleton().ML_ENCRYPT_SOCKET_KEY, str2);
            return str + "/" + AESEncrypt;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getAnchorAcademyH5Url() {
        return getUploadUrl() + PayResultp.HTML + "/dist/index.html?" + System.currentTimeMillis();
    }
}
