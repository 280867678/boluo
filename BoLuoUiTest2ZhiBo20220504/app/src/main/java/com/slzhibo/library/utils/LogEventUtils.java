package com.slzhibo.library.utils;

//package p067e.slzhibo.library.utils;

import android.text.TextUtils;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.example.boluouitest2zhibo.R;
import com.luck.picture.lib.model.LocalMediaLoader;
//import com.slzhibo.library.R.string;
import com.slzhibo.library.analytics.SensorsDataAPI;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.db.AnchorLiveDataEntity;
import com.slzhibo.library.model.db.LiveDataEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.List;
import com.slzhibo.library.analytics.PropertyBuilder;
import com.slzhibo.library.utils.live.LiveDataTimer;

/* renamed from: e.t.a.i.o */
/* loaded from: classes2.dex */
public class LogEventUtils {

    /* renamed from: a */
    public static volatile List<String> f20291a;

    /* renamed from: a */
    public static void m1174a(String str, String str2) {
        if (!m1163b("LiveListDuration") && !TextUtils.isEmpty(str)) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("type", str2);
            t.mo4546b(str, b.m4563a());
        }
    }

    /* renamed from: b */
    public static boolean m1163b(String str) {
        return !m1183a() || !m1160c(str);
    }

    /* renamed from: c */
    public static boolean m1160c(String str) {
        return f20291a != null && f20291a.contains(str);
    }

    /* renamed from: d */
    public static void m1158d(String str) {
        if (!m1163b("RechargeClick")) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("entrance", str);
            t.mo4550a("RechargeClick", b.m4563a());
        }
    }

    /* renamed from: e */
    public static void m1157e() {
        if (!m1163b("SearchButtonClick")) {
            SensorsDataAPI.m18441t().mo4542d("SearchButtonClick");
        }
    }

    /* renamed from: f */
    public static void m1155f() {
        if (!m1163b("SearchColumClick")) {
            SensorsDataAPI.m18441t().mo4542d("SearchColumClick");
        }
    }

    /* renamed from: b */
    public static String m1166b() {
        if (m1163b("LiveListDuration")) {
            return null;
        }
        return SensorsDataAPI.m18441t().mo4541e("LiveListDuration");
    }

    /* renamed from: c */
    public static void m1161c() {
        if (!m1163b("AppInstall")) {
            SensorsDataAPI.m18441t().mo4542d("AppInstall");
        }
    }

    /* renamed from: e */
    public static void m1156e(String str) {
        if (!m1163b("StartRealNameAuthentication")) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("resultsSubmitted", str);
            t.mo4550a("StartRealNameAuthentication", b.m4563a());
        }
    }

    /* renamed from: b */
    public static void m1165b(AnchorEntity anchorEntity, GiftItemEntity giftItemEntity, String str, String str2, String str3) {
        if (!m1163b("PropSend") && anchorEntity != null && giftItemEntity != null) {
            boolean z = NumberUtils.string2int(giftItemEntity.price) > 0;
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("anchorOpenId", anchorEntity.openId);
            b.m4562a("anchorAppId", anchorEntity.appId);
            b.m4562a("anchorLabel", anchorEntity.tag);
            b.m4562a("anchorLevel", anchorEntity.expGrade);
            b.m4562a("anchorNickName", anchorEntity.nickname);
            String str4 = "0";
            b.m4562a("cost", z ? m1177a(giftItemEntity.price) : str4);
            b.m4562a("propName", giftItemEntity.name);
            if (z) {
                str4 = "1";
            }
            b.m4562a("propType", str4);
            b.m4562a("giftNumber", str);
            b.m4562a("liveId", str2);
            b.m4562a("userLevel", str3);
            t.mo4550a("PropSend", b.m4563a());
        }
    }

    /* renamed from: d */
    public static void m1159d() {
        if (!m1163b("LoginButtonClick")) {
            SensorsDataAPI.m18441t().mo4542d("LoginButtonClick");
        }
    }

    /* renamed from: a */
    public static void m1172a(String str, String str2, String str3, String str4) {
        if (!m1163b("SearchResultClick")) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("anchorOpenId", str);
            b.m4562a("anchorAppId", str2);
            b.m4562a("anchorNickName", str3);
            b.m4562a("keyWord", str4);
            t.mo4550a("SearchResultClick", b.m4563a());
        }
    }

    /* renamed from: a */
    public static void m1182a(AnchorEntity anchorEntity, int i, String str) {
        if (!m1163b("BarrageSend") && anchorEntity != null) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("anchorOpenId", anchorEntity.openId);
            b.m4562a("anchorAppId", anchorEntity.appId);
            b.m4562a("anchorLabel", anchorEntity.tag);
            b.m4562a("anchorLevel", anchorEntity.expGrade);
            b.m4562a("anchorNickName", anchorEntity.nickname);
            b.m4562a("barrageType", String.valueOf(i));
            b.m4562a("isFollowAnchor", DBUtils.m1520i(anchorEntity.userId) ? "1" : "0");
            b.m4562a("liveId", anchorEntity.liveId);
            b.m4562a("userLevel", str);
            t.mo4550a("BarrageSend", b.m4563a());
        }
    }

    /* renamed from: b */
    public static void m1164b(AnchorEntity anchorEntity, String str, String str2, String str3) {
        if (!m1163b("LeaveRoom") && anchorEntity != null) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("anchorOpenId", anchorEntity.openId);
            b.m4562a("anchorLabel", anchorEntity.tag);
            b.m4562a("anchorLevel", anchorEntity.expGrade);
            b.m4562a("anchorNickName", anchorEntity.nickname);
            b.m4562a("anchorAppId", anchorEntity.appId);
            b.m4562a("duration", str);
            b.m4562a("isFollowAnchor", DBUtils.m1520i(anchorEntity.userId) ? "1" : "0");
            b.m4562a("liveId", str2);
            b.m4562a("userLevel", str3);
            t.mo4550a("LeaveRoom", b.m4563a());
        }
    }

    /* renamed from: a */
    public static void m1181a(AnchorEntity anchorEntity, GiftItemEntity giftItemEntity, String str, String str2, String str3) {
        String str4;
        if (!m1163b("GiftSend") && anchorEntity != null && giftItemEntity != null) {
            String str5 = "0";
            if (giftItemEntity.isScoreGift()) {
                str4 = str5;
            } else {
                str5 = m1177a(giftItemEntity.price);
                str4 = String.valueOf(NumberUtils.string2int(str5) * 10);
            }
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("anchorOpenId", anchorEntity.openId);
            b.m4562a("anchorAppId", anchorEntity.appId);
            b.m4562a("anchorLabel", anchorEntity.tag);
            b.m4562a("anchorLevel", anchorEntity.expGrade);
            b.m4562a("anchorNickName", anchorEntity.nickname);
            b.m4562a("cost", str5);
            b.m4562a("exp", str4);
            b.m4562a("giftName", giftItemEntity.name);
            b.m4562a("giftType", giftItemEntity.isScoreGift() ? "1" : "2");
            b.m4562a("animationType", String.valueOf(giftItemEntity.effect_type));
            b.m4562a("giftNumber", str);
            b.m4562a("liveId", str2);
            b.m4562a("userLevel", str3);
            t.mo4550a("GiftSend", b.m4563a());
        }
    }

    /* renamed from: b */
    public static void m1162b(String str, boolean z) {
        if (!m1163b("LoginSuccess")) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("account", str);
            b.m4562a("isSuccess", z ? "1" : "0");
            t.mo4550a("LoginSuccess", b.m4563a());
        }
    }

    /* renamed from: a */
    public static void m1176a(String str, int i) {
        if (!m1163b("GetCodeResult")) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("isSuccess", String.valueOf(i));
            b.m4562a("phone", str);
            b.m4562a("serviceType", SystemUtils.m1599a(R.string.fq_anchor_identy));
            t.mo4550a("GetCodeResult", b.m4563a());
        }
    }

    /* renamed from: a */
    public static void m1167a(boolean z, boolean z2, boolean z3, String str) {
        if (!m1163b("SendSearchRequest")) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            String str2 = "1";
            b.m4562a("hasResult", z ? str2 : "0");
            b.m4562a("usedHistoryWords", z2 ? str2 : "0");
            if (!z3) {
                str2 = "0";
            }
            b.m4562a("usedRecommendWords", str2);
            b.m4562a("keyWord", str);
            t.mo4550a("SendSearchRequest", b.m4563a());
        }
    }

    /* renamed from: a */
    public static void m1171a(String str, String str2, String str3, String str4, String str5) {
        if (!m1163b("GiftButtonClick")) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("anchorOpenId", str);
            b.m4562a("anchorAppId", str2);
            b.m4562a("anchorNickName", str3);
            b.m4562a("liveId", str4);
            b.m4562a("userLevel", str5);
            t.mo4550a("GiftButtonClick", b.m4563a());
        }
    }

    /* renamed from: a */
    public static void m1169a(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        if (!m1163b("Follow")) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("anchorOpenId", str);
            b.m4562a("anchorAppId", str2);
            b.m4562a("anchorLabel", str3);
            b.m4562a("anchorLevel", str4);
            b.m4562a("anchorNickName", str5);
            b.m4562a("entrance", str6);
            b.m4562a("action", z ? "1" : "0");
            b.m4562a("liveId", str7);
            t.mo4550a("Follow", b.m4563a());
        }
    }

    /* renamed from: a */
    public static void m1178a(LiveDataEntity liveDataEntity) {
        if (!m1163b("LeaveRoom") && liveDataEntity != null) {
            long j = ((liveDataEntity.endTime - liveDataEntity.startTime) % 3600000) / 60000;
            if (j >= 1) {
                SensorsDataAPI t = SensorsDataAPI.m18441t();
                PropertyBuilder b = PropertyBuilder.m4561b();
                b.m4562a("anchorOpenId", liveDataEntity.anchorId);
                b.m4562a("anchorLabel", liveDataEntity.tag);
                b.m4562a("anchorLevel", liveDataEntity.expGrade);
                b.m4562a("anchorNickName", liveDataEntity.nickname);
                b.m4562a("anchorAppId", liveDataEntity.appId);
                b.m4562a("duration", Long.valueOf(j));
                b.m4562a("isFollowAnchor", DBUtils.m1520i(liveDataEntity.anchorId) ? "1" : "0");
                b.m4562a("liveId", liveDataEntity.liveId);
                b.m4562a("userLevel", liveDataEntity.viewerLevel);
                t.mo4550a("LeaveRoom", b.m4563a());
            }
        }
    }

    /* renamed from: a */
    public static void m1173a(String str, String str2, int i) {
        if (!m1163b("RegisterSuccess")) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("account", str);
            b.m4562a("registerMethod", str2);
            b.m4562a("isSuccess", String.valueOf(i));
            t.mo4550a("RegisterSuccess", b.m4563a());
        }
    }

    /* renamed from: a */
    public static void m1179a(AnchorLiveDataEntity anchorLiveDataEntity) {
        if (!m1163b("EndLive") && anchorLiveDataEntity != null) {
            long j = ((anchorLiveDataEntity.endTime - anchorLiveDataEntity.startTime) % 3600000) / 60000;
            if (j >= 1) {
                SensorsDataAPI t = SensorsDataAPI.m18441t();
                PropertyBuilder b = PropertyBuilder.m4561b();
                b.m4562a("anchorOpenId", anchorLiveDataEntity.anchorId);
                b.m4562a("anchorAppId", anchorLiveDataEntity.appId);
                b.m4562a("anchorLabel", anchorLiveDataEntity.tag);
                b.m4562a("anchorLevel", anchorLiveDataEntity.expGrade);
                b.m4562a("anchorNickName", anchorLiveDataEntity.nickname);
                b.m4562a("coinPrice", m1177a(anchorLiveDataEntity.coinNum));
                b.m4562a("barrageCount", anchorLiveDataEntity.barrageNum);
                b.m4562a("duration", String.valueOf(j));
                b.m4562a("viewerCount", anchorLiveDataEntity.viewerCount);
                b.m4562a("liveId", anchorLiveDataEntity.liveId);
                t.mo4550a("EndLive", b.m4563a());
            }
        }
    }

    /* renamed from: a */
    public static void m1180a(AnchorEntity anchorEntity, String str, String str2, String str3) {
        if (!m1163b("InRoom") && anchorEntity != null) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("anchorOpenId", anchorEntity.openId);
            b.m4562a("anchorAppId", anchorEntity.appId);
            b.m4562a("anchorLabel", anchorEntity.tag);
            b.m4562a("anchorLevel", anchorEntity.expGrade);
            b.m4562a("anchorNickName", anchorEntity.nickname);
            b.m4562a("source", str3);
            b.m4562a("isFollowAnchor", DBUtils.m1520i(anchorEntity.userId) ? "1" : "0");
            b.m4562a("liveId", str);
            b.m4562a("userLevel", str2);
            t.mo4550a("InRoom", b.m4563a());
        }
    }

    /* renamed from: a */
    public static void m1170a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (!m1163b("BuyCar")) {
            SensorsDataAPI t = SensorsDataAPI.m18441t();
            PropertyBuilder b = PropertyBuilder.m4561b();
            b.m4562a("carId", str);
            b.m4562a("carType", str2);
            b.m4562a("duration", str3);
            b.m4562a("carName", str4);
            b.m4562a("cost", m1177a(str5));
            b.m4562a("userLevel", str6);
            t.mo4550a("BuyCar", b.m4563a());
        }
    }

    /* renamed from: a */
    public static void m1175a(String str, Runnable runnable, long j, long j2) {
        if (!m1163b(str)) {
            LiveDataTimer.m1318c().m1320a(runnable, j, j2);
        }
    }

    /* renamed from: a */
    public static void m1168a(String str, boolean z) {
        if (!m1163b(str)) {
            if (z) {
                LiveDataTimer.m1318c().m1319b();
                DBUtils.m1562a(AnchorLiveDataEntity.class);
                return;
            }
            LiveDataTimer.m1318c().m1319b();
            DBUtils.m1562a(LiveDataEntity.class);
        }
    }

    /* renamed from: a */
    public static String m1177a(String str) {
        return AppUtils.formatDisplayPrice(str, false);
    }

    /* renamed from: a */
    public static boolean m1183a() {
        return AppUtils.isEnableLogEventReport();
    }
}

