package com.slzhibo.library.utils;

import android.text.TextUtils;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.analytics.PropertyBuilder;
import com.slzhibo.library.analytics.SensorsDataAPI;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.db.AnchorLiveDataEntity;
import com.slzhibo.library.model.db.LiveDataEntity;
import com.slzhibo.library.utils.live.LiveDataTimer;
import java.util.List;

public class LogEventUtils {
    public static volatile List<String> eventName;

    private static boolean isEnable(String str) {
        return eventName != null && eventName.contains(str);
    }

    public static boolean intercept(String str) {
        return !isReport() || !isEnable(str);
    }

    public static void uploadLiveListDuration(String str, String str2) {
        if (!intercept("LiveListDuration") && !TextUtils.isEmpty(str)) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("type", str2);
            sharedInstance.trackTimerEnd(str, newInstance.toJSONObject());
        }
    }

    public static String startLiveListDuration() {
        if (intercept("LiveListDuration")) {
            return null;
        }
        return SensorsDataAPI.sharedInstance().trackTimerStart("LiveListDuration");
    }

    public static void uploadSearchResultEvent(String str, String str2, String str3, String str4) {
        if (!intercept("SearchResultClick")) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("anchorOpenId", str);
            newInstance.append("anchorAppId", str2);
            newInstance.append("anchorNickName", str3);
            newInstance.append("keyWord", str4);
            sharedInstance.track("SearchResultClick", newInstance.toJSONObject());
        }
    }

    public static void uploadRechargeClick(String str) {
        if (!intercept("RechargeClick")) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("entrance", str);
            sharedInstance.track("RechargeClick", newInstance.toJSONObject());
        }
    }

    public static void uploadBarrageSend(AnchorEntity anchorEntity, int i, String str) {
        if (!intercept("BarrageSend") && anchorEntity != null) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("anchorOpenId", anchorEntity.openId);
            newInstance.append("anchorAppId", anchorEntity.appId);
            newInstance.append("anchorLabel", anchorEntity.tag);
            newInstance.append("anchorLevel", anchorEntity.expGrade);
            newInstance.append("anchorNickName", anchorEntity.nickname);
            newInstance.append("barrageType", String.valueOf(i));
            newInstance.append("isFollowAnchor", DBUtils.isAttentionAnchor(anchorEntity.userId) ? "1" : "0");
            newInstance.append("liveId", anchorEntity.liveId);
            newInstance.append("userLevel", str);
            sharedInstance.track("BarrageSend", newInstance.toJSONObject());
        }
    }

    public static void uploadSendGift(AnchorEntity anchorEntity, GiftItemEntity giftItemEntity, String str, String str2, String str3) {
        String str4;
        if (!intercept("GiftSend") && anchorEntity != null && giftItemEntity != null) {
            String str5 = "0";
            if (giftItemEntity.isScoreGift()) {
                str4 = str5;
            } else {
                str5 = formatPrice(giftItemEntity.price);
                str4 = String.valueOf(NumberUtils.string2int(str5) * 10);
            }
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("anchorOpenId", anchorEntity.openId);
            newInstance.append("anchorAppId", anchorEntity.appId);
            newInstance.append("anchorLabel", anchorEntity.tag);
            newInstance.append("anchorLevel", anchorEntity.expGrade);
            newInstance.append("anchorNickName", anchorEntity.nickname);
            newInstance.append("cost", str5);
            newInstance.append("exp", str4);
            newInstance.append("giftName", giftItemEntity.name);
            newInstance.append("giftType", giftItemEntity.isScoreGift() ? "1" : "2");
            newInstance.append("animationType", String.valueOf(giftItemEntity.effect_type));
            newInstance.append("giftNumber", str);
            newInstance.append("liveId", str2);
            newInstance.append("userLevel", str3);
            sharedInstance.track("GiftSend", newInstance.toJSONObject());
        }
    }

    public static void uploadSendProp(AnchorEntity anchorEntity, GiftItemEntity giftItemEntity, String str, String str2, String str3) {
        if (!intercept("PropSend") && anchorEntity != null && giftItemEntity != null) {
            boolean z = NumberUtils.string2int(giftItemEntity.price) > 0;
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("anchorOpenId", anchorEntity.openId);
            newInstance.append("anchorAppId", anchorEntity.appId);
            newInstance.append("anchorLabel", anchorEntity.tag);
            newInstance.append("anchorLevel", anchorEntity.expGrade);
            newInstance.append("anchorNickName", anchorEntity.nickname);
            String str4 = "0";
            newInstance.append("cost", z ? formatPrice(giftItemEntity.price) : str4);
            newInstance.append("propName", giftItemEntity.name);
            if (z) {
                str4 = "1";
            }
            newInstance.append("propType", str4);
            newInstance.append("giftNumber", str);
            newInstance.append("liveId", str2);
            newInstance.append("userLevel", str3);
            sharedInstance.track("PropSend", newInstance.toJSONObject());
        }
    }

    public static void uploadGetCodeResult(String str, int i) {
        if (!intercept("GetCodeResult")) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("isSuccess", String.valueOf(i));
            newInstance.append("phone", str);
            newInstance.append("serviceType", SystemUtils.getResString(R.string.fq_anchor_identy));
            sharedInstance.track("GetCodeResult", newInstance.toJSONObject());
        }
    }

    public static void uploadSendSearchRequest(boolean z, boolean z2, boolean z3, String str) {
        String str2;
        if (!intercept("SendSearchRequest")) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            String str3 = "1";
            newInstance.append("hasResult", z ? str3 : "0");
            if (z2) {
                str2 = str3;
            } else {
                str2 = "0";
            }
            newInstance.append("usedHistoryWords", str2);
            if (!z3) {
                str3 = "0";
            }
            newInstance.append("usedRecommendWords", str3);
            newInstance.append("keyWord", str);
            sharedInstance.track("SendSearchRequest", newInstance.toJSONObject());
        }
    }

    public static void uploadGiftButtonClick(String str, String str2, String str3, String str4, String str5) {
        if (!intercept("GiftButtonClick")) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("anchorOpenId", str);
            newInstance.append("anchorAppId", str2);
            newInstance.append("anchorNickName", str3);
            newInstance.append("liveId", str4);
            newInstance.append("userLevel", str5);
            sharedInstance.track("GiftButtonClick", newInstance.toJSONObject());
        }
    }

    public static void uploadSearchButtonClick() {
        if (!intercept("SearchButtonClick")) {
            SensorsDataAPI.sharedInstance().track("SearchButtonClick");
        }
    }

    public static void uploadSearchColumClick() {
        if (!intercept("SearchColumClick")) {
            SensorsDataAPI.sharedInstance().track("SearchColumClick");
        }
    }

    public static void uploadLoginButtonClick() {
        if (!intercept("LoginButtonClick")) {
            SensorsDataAPI.sharedInstance().track("LoginButtonClick");
        }
    }

    public static void uploadStartRealNameAuthentication(String str) {
        if (!intercept("StartRealNameAuthentication")) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("resultsSubmitted", str);
            sharedInstance.track("StartRealNameAuthentication", newInstance.toJSONObject());
        }
    }

    public static void uploadFollow(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        if (!intercept("Follow")) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("anchorOpenId", str);
            newInstance.append("anchorAppId", str2);
            newInstance.append("anchorLabel", str3);
            newInstance.append("anchorLevel", str4);
            newInstance.append("anchorNickName", str5);
            newInstance.append("entrance", str6);
            newInstance.append("action", z ? "1" : "0");
            newInstance.append("liveId", str7);
            sharedInstance.track("Follow", newInstance.toJSONObject());
        }
    }

    public static void uploadLeaveRoom(AnchorEntity anchorEntity, String str, String str2, String str3) {
        if (!intercept("LeaveRoom") && anchorEntity != null) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("anchorOpenId", anchorEntity.openId);
            newInstance.append("anchorLabel", anchorEntity.tag);
            newInstance.append("anchorLevel", anchorEntity.expGrade);
            newInstance.append("anchorNickName", anchorEntity.nickname);
            newInstance.append("anchorAppId", anchorEntity.appId);
            newInstance.append("duration", str);
            newInstance.append("isFollowAnchor", DBUtils.isAttentionAnchor(anchorEntity.userId) ? "1" : "0");
            newInstance.append("liveId", str2);
            newInstance.append("userLevel", str3);
            sharedInstance.track("LeaveRoom", newInstance.toJSONObject());
        }
    }

    public static void uploadLeaveRoom(LiveDataEntity liveDataEntity) {
        if (!intercept("LeaveRoom") && liveDataEntity != null) {
            long j = ((liveDataEntity.endTime - liveDataEntity.startTime) % 3600000) / 60000;
            if (j >= 1) {
                SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
                PropertyBuilder newInstance = PropertyBuilder.newInstance();
                newInstance.append("anchorOpenId", liveDataEntity.anchorId);
                newInstance.append("anchorLabel", liveDataEntity.tag);
                newInstance.append("anchorLevel", liveDataEntity.expGrade);
                newInstance.append("anchorNickName", liveDataEntity.nickname);
                newInstance.append("anchorAppId", liveDataEntity.appId);
                newInstance.append("duration", Long.valueOf(j));
                newInstance.append("isFollowAnchor", DBUtils.isAttentionAnchor(liveDataEntity.anchorId) ? "1" : "0");
                newInstance.append("liveId", liveDataEntity.liveId);
                newInstance.append("userLevel", liveDataEntity.viewerLevel);
                sharedInstance.track("LeaveRoom", newInstance.toJSONObject());
            }
        }
    }

    public static void uploadRegisterSuccess(String str, String str2, int i) {
        if (!intercept("RegisterSuccess")) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("account", str);
            newInstance.append("registerMethod", str2);
            newInstance.append("isSuccess", String.valueOf(i));
            sharedInstance.track("RegisterSuccess", newInstance.toJSONObject());
        }
    }

    public static void uploadLoginSuccess(String str, boolean z) {
        if (!intercept("LoginSuccess")) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("account", str);
            newInstance.append("isSuccess", z ? "1" : "0");
            sharedInstance.track("LoginSuccess", newInstance.toJSONObject());
        }
    }

    public static void uploadEndLive(AnchorLiveDataEntity anchorLiveDataEntity) {
        if (!intercept("EndLive") && anchorLiveDataEntity != null) {
            long j = ((anchorLiveDataEntity.endTime - anchorLiveDataEntity.startTime) % 3600000) / 60000;
            if (j >= 1) {
                SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
                PropertyBuilder newInstance = PropertyBuilder.newInstance();
                newInstance.append("anchorOpenId", anchorLiveDataEntity.anchorId);
                newInstance.append("anchorAppId", anchorLiveDataEntity.appId);
                newInstance.append("anchorLabel", anchorLiveDataEntity.tag);
                newInstance.append("anchorLevel", anchorLiveDataEntity.expGrade);
                newInstance.append("anchorNickName", anchorLiveDataEntity.nickname);
                newInstance.append("coinPrice", formatPrice(anchorLiveDataEntity.coinNum));
                newInstance.append("barrageCount", anchorLiveDataEntity.barrageNum);
                newInstance.append("duration", String.valueOf(j));
                newInstance.append("viewerCount", anchorLiveDataEntity.viewerCount);
                newInstance.append("liveId", anchorLiveDataEntity.liveId);
                sharedInstance.track("EndLive", newInstance.toJSONObject());
            }
        }
    }

    public static void uploadInRoom(AnchorEntity anchorEntity, String str, String str2, String str3) {
        if (!intercept("InRoom") && anchorEntity != null) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("anchorOpenId", anchorEntity.openId);
            newInstance.append("anchorAppId", anchorEntity.appId);
            newInstance.append("anchorLabel", anchorEntity.tag);
            newInstance.append("anchorLevel", anchorEntity.expGrade);
            newInstance.append("anchorNickName", anchorEntity.nickname);
            newInstance.append("source", str3);
            newInstance.append("isFollowAnchor", DBUtils.isAttentionAnchor(anchorEntity.userId) ? "1" : "0");
            newInstance.append("liveId", str);
            newInstance.append("userLevel", str2);
            sharedInstance.track("InRoom", newInstance.toJSONObject());
        }
    }

    public static void uploadBuyCar(String str, String str2, String str3, String str4, String str5, String str6) {
        if (!intercept("BuyCar")) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            PropertyBuilder newInstance = PropertyBuilder.newInstance();
            newInstance.append("carId", str);
            newInstance.append("carType", str2);
            newInstance.append("duration", str3);
            newInstance.append("carName", str4);
            newInstance.append("cost", formatPrice(str5));
            newInstance.append("userLevel", str6);
            sharedInstance.track("BuyCar", newInstance.toJSONObject());
        }
    }

    public static void uploadAppInstall() {
        if (!intercept("AppInstall")) {
            SensorsDataAPI.sharedInstance().track("AppInstall");
        }
    }

    public static void startLiveDataTimerTask(String str, Runnable runnable, long j, long j2) {
        if (!intercept(str)) {
            LiveDataTimer.getInstance().timer(runnable, j, j2);
        }
    }

    public static void shutDownTimerTask(String str, boolean z) {
        if (!intercept(str)) {
            if (z) {
                LiveDataTimer.getInstance().shutdownTimerTask();
                DBUtils.deleteAll(AnchorLiveDataEntity.class);
                return;
            }
            LiveDataTimer.getInstance().shutdownTimerTask();
            DBUtils.deleteAll(LiveDataEntity.class);
        }
    }

    private static String formatPrice(String str) {
        return AppUtils.formatDisplayPrice(str, false);
    }

    private static boolean isReport() {
        return AppUtils.isEnableLogEventReport();
    }
}
