package com.slzhibo.library.utils;

//package p067e.slzhibo.library.utils;

import android.content.ContentValues;
//import android.support.p001v4.app.NotificationCompatJellybean;
import android.text.TextUtils;
import com.lzy.okgo.model.Progress;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.UserPrivateMessageEntity;
import com.slzhibo.library.model.db.ActivityBagDBEntity;
import com.slzhibo.library.model.db.ActivityDBEntity;
import com.slzhibo.library.model.db.AnchorLiveDataEntity;
import com.slzhibo.library.model.db.AttentionAnchorDBEntity;
import com.slzhibo.library.model.db.GiftBoxEntity;
import com.slzhibo.library.model.db.GiftDownloadItemDBEntity;
import com.slzhibo.library.model.db.LightImpressionDBEntity;
import com.slzhibo.library.model.db.LiveDataEntity;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.model.db.MsgListEntity;
import com.slzhibo.library.model.db.MsgStatusEntity;
import com.slzhibo.library.model.db.PayLiveDBEntity;
import com.slzhibo.library.model.db.SearchKeywordEntity;
import com.slzhibo.library.model.db.ShieldUserDBEntity;
import com.slzhibo.library.model.db.ShortcutItemEntity;
import com.slzhibo.library.model.db.WatchRecordEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.litepal.LitePal;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: e.t.a.i.h */
/* loaded from: classes2.dex */
public class DBUtils {
    /* renamed from: a */
    public static <T extends LitePalSupport> List<T> m1557a(Class<T> cls, String str, String... strArr) {
        return LitePal.where(strArr).order(str).find(cls);
    }

    /* renamed from: b */
    public static <T extends LitePalSupport> List<T> m1548b(Class<T> cls) {
        return LitePal.findAll(cls, new long[0]);
    }

    /* renamed from: c */
    public static <T extends LitePalSupport> T m1539c(Class<T> cls, String... strArr) {
        List find = LitePal.where(strArr).limit(1).find(cls);
        if (find == null || find.isEmpty()) {
            return null;
        }
        return (T) ((LitePalSupport) find.get(0));
    }

    /* renamed from: d */
    public static List<MsgListEntity> m1535d() {
        return m1557a(MsgListEntity.class, "time desc", "userId = ? and appId = ?", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId());
    }

    /* renamed from: e */
    public static List<ShortcutItemEntity> m1531e() {
        return m1546b(ShortcutItemEntity.class, "userId = ? ", UserInfoManager.getInstance().getUserId());
    }

    /* renamed from: f */
    public static AnchorLiveDataEntity m1527f() {
        return (AnchorLiveDataEntity) m1539c(AnchorLiveDataEntity.class, new String[0]);
    }

    /* renamed from: g */
    public static LiveDataEntity m1525g() {
        return (LiveDataEntity) m1539c(LiveDataEntity.class, new String[0]);
    }

    /* renamed from: h */
    public static GiftDownloadItemDBEntity m1522h(String str) {
        try {
            return (GiftDownloadItemDBEntity) m1539c(GiftDownloadItemDBEntity.class, "markId = ?", str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static boolean m1521i() {
        List<MsgListEntity> d = m1535d();
        return d != null && !d.isEmpty();
    }

    /* renamed from: j */
    public static void m1518j(String str) {
        if (((SearchKeywordEntity) m1539c(SearchKeywordEntity.class, "keyword = ?", str)) == null) {
            new SearchKeywordEntity(System.currentTimeMillis(), str).save();
        } else {
            m1559a(SearchKeywordEntity.class, "insertTime", System.currentTimeMillis(), "keyword = ?", str);
        }
    }

    /* renamed from: a */
    public static <T extends LitePalSupport> List<T> m1560a(Class<T> cls, String str) {
        return LitePal.order(str).find(cls);
    }

    /* renamed from: b */
    public static <T extends LitePalSupport> List<T> m1546b(Class<T> cls, String... strArr) {
        return LitePal.where(strArr).find(cls);
    }

    /* renamed from: e */
    public static void m1528e(List<GiftDownloadItemDBEntity> list) {
        try {
            m1562a(GiftDownloadItemDBEntity.class);
            m1541b(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    public static ActivityDBEntity m1526f(String str) {
        return (ActivityDBEntity) m1539c(ActivityDBEntity.class, "appId = ? and userId = ? and activityId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str);
    }

    /* renamed from: g */
    public static List<String> m1524g(String str) {
        ArrayList arrayList = new ArrayList();
        for (GiftBoxEntity giftBoxEntity : m1546b(GiftBoxEntity.class, "userId = ? and liveId = ?", UserInfoManager.getInstance().getUserId(), str)) {
            arrayList.add(giftBoxEntity.giftBoxUniqueCode);
        }
        return arrayList;
    }

    /* renamed from: h */
    public static List<String> m1523h() {
        ArrayList arrayList = new ArrayList();
        List<ShieldUserDBEntity> b = m1546b(ShieldUserDBEntity.class, "userId = ?", UserInfoManager.getInstance().getUserId());
        if (b != null && !b.isEmpty()) {
            for (ShieldUserDBEntity shieldUserDBEntity : b) {
                arrayList.add(shieldUserDBEntity.targetId);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static <T extends LitePalSupport> boolean m1563a(T t) {
        return t.save();
    }

    /* renamed from: b */
    public static <T extends LitePalSupport> void m1541b(List<T> list) {
        LitePal.saveAll(list);
    }

    /* renamed from: i */
    public static boolean m1520i(String str) {
        return ((AttentionAnchorDBEntity) m1539c(AttentionAnchorDBEntity.class, "userId = ? and anchorId = ?", UserInfoManager.getInstance().getUserId(), str)) != null;
    }

    /* renamed from: a */
    public static <T extends LitePalSupport> int m1562a(Class<T> cls) {
        return LitePal.deleteAll((Class<?>) cls, new String[0]);
    }

    /* renamed from: b */
    public static <T extends LitePalSupport> T m1547b(Class<T> cls, String str, String... strArr) {
        List find = LitePal.where(strArr).order(str).limit(1).find(cls);
        if (find == null || find.isEmpty()) {
            return null;
        }
        return (T) ((LitePalSupport) find.get(0));
    }

    /* renamed from: c */
    public static void m1538c(String str) {
        m1556a(GiftBoxEntity.class, "userId = ? and liveId = ?", UserInfoManager.getInstance().getUserId(), str);
    }

    /* renamed from: d */
    public static void m1534d(String str) {
        for (MsgDetailListEntity msgDetailListEntity : m1561a(MsgDetailListEntity.class, 50, "userId = ? and targetId = ?", UserInfoManager.getInstance().getUserId(), str)) {
            msgDetailListEntity.delete();
        }
    }

    /* renamed from: a */
    public static <T extends LitePalSupport> int m1556a(Class<T> cls, String... strArr) {
        return LitePal.deleteAll((Class<?>) cls, strArr);
    }

    /* renamed from: c */
    public static List<MsgDetailListEntity> m1537c(String str, String str2) {
        return m1546b(MsgDetailListEntity.class, "userId = ? and targetId = ?", str, str2);
    }

    /* renamed from: e */
    public static boolean m1529e(String str, String str2) {
        return ((PayLiveDBEntity) m1539c(PayLiveDBEntity.class, "appId = ? and userId = ? and liveId = ? and liveCount = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str, str2)) != null;
    }

    /* renamed from: j */
    public static boolean m1519j() {
        MsgStatusEntity msgStatusEntity = (MsgStatusEntity) m1539c(MsgStatusEntity.class, "userId = ? and appId = ? ", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId());
        return msgStatusEntity != null && TextUtils.equals(msgStatusEntity.readStatus, "0");
    }

    /* renamed from: a */
    public static <T extends LitePalSupport> int m1558a(Class<T> cls, String str, String str2, String... strArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(str, str2);
        return LitePal.updateAll((Class<?>) cls, contentValues, strArr);
    }

    /* renamed from: c */
    public static void m1536c(List<String> list) {
        if (!(list == null || list.isEmpty())) {
            m1562a(AttentionAnchorDBEntity.class);
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    AttentionAnchorDBEntity attentionAnchorDBEntity = new AttentionAnchorDBEntity();
                    attentionAnchorDBEntity.userId = UserInfoManager.getInstance().getUserId();
                    attentionAnchorDBEntity.anchorId = str;
                    arrayList.add(attentionAnchorDBEntity);
                }
            }
            m1541b(arrayList);
        }
    }

    /* renamed from: d */
    public static void m1532d(List<String> list) {
        if (!(list == null || list.isEmpty())) {
            m1562a(ShieldUserDBEntity.class);
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    ShieldUserDBEntity shieldUserDBEntity = new ShieldUserDBEntity();
                    shieldUserDBEntity.userId = UserInfoManager.getInstance().getUserId();
                    shieldUserDBEntity.targetId = str;
                    arrayList.add(shieldUserDBEntity);
                }
            }
            m1541b(arrayList);
        }
    }

    /* renamed from: b */
    public static void m1543b(String str, String str2, String str3) {
        if (((MsgDetailListEntity) m1539c(MsgDetailListEntity.class, "userId = ? and messageId = ? ", str, str2)) != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("status", str3);
            LitePal.updateAll(MsgDetailListEntity.class, contentValues, "userId = ? and messageId = ? ", str, str2);
        }
    }

    /* renamed from: e */
    public static List<ActivityBagDBEntity> m1530e(String str) {
        return m1546b(ActivityBagDBEntity.class, "appId = ? and userId = ? and activityId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str);
    }

    /* renamed from: a */
    public static <T extends LitePalSupport> int m1559a(Class<T> cls, String str, long j, String... strArr) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(str, Long.valueOf(j));
        return LitePal.updateAll((Class<?>) cls, contentValues, strArr);
    }

    /* renamed from: a */
    public static <T extends LitePalSupport> List<T> m1561a(Class<T> cls, int i, String... strArr) {
        List<T> find = LitePal.where(strArr).limit(i).find(cls);
        if (find == null || find.isEmpty()) {
            return null;
        }
        return find;
    }

    /* renamed from: b */
    public static void m1549b() {
        m1556a(MsgListEntity.class, "userId = ? and appId = ?", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId());
        m1556a(MsgDetailListEntity.class, "userId = ?", UserInfoManager.getInstance().getUserId());
    }

    /* renamed from: a */
    public static void m1564a(WatchRecordEntity watchRecordEntity) {
        if (((WatchRecordEntity) m1539c(WatchRecordEntity.class, "liveId = ? and userId = ?", watchRecordEntity.liveId, UserInfoManager.getInstance().getUserId())) == null) {
            watchRecordEntity.save();
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("userId", watchRecordEntity.userId);
        contentValues.put("liveId", watchRecordEntity.liveId);
        contentValues.put("title", watchRecordEntity.title);
        contentValues.put("label", watchRecordEntity.label);
        contentValues.put("anchorNickname", watchRecordEntity.anchorNickname);
        contentValues.put("liveTime", Long.valueOf(watchRecordEntity.liveTime));
        LitePal.updateAll(WatchRecordEntity.class, contentValues, "liveId = ? and userId = ?", watchRecordEntity.liveId, UserInfoManager.getInstance().getUserId());
    }

    /* renamed from: b */
    public static void m1542b(String str, boolean z) {
        if (z) {
            ShieldUserDBEntity shieldUserDBEntity = new ShieldUserDBEntity();
            shieldUserDBEntity.userId = UserInfoManager.getInstance().getUserId();
            shieldUserDBEntity.targetId = str;
            m1563a(shieldUserDBEntity);
            return;
        }
        m1556a(ShieldUserDBEntity.class, "userId = ? and targetId = ?", UserInfoManager.getInstance().getUserId(), str);
    }

    /* renamed from: c */
    public static List<ActivityDBEntity> m1540c() {
        return m1546b(ActivityDBEntity.class, "appId = ? and userId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId());
    }

    /* renamed from: d */
    public static List<String> m1533d(String str, String str2) {
        LightImpressionDBEntity lightImpressionDBEntity = (LightImpressionDBEntity) m1539c(LightImpressionDBEntity.class, "appId = ? and userId = ? and anchorId = ? and anchorAppId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str, str2);
        if (lightImpressionDBEntity == null) {
            return null;
        }
        return C5970b0.m1617c(lightImpressionDBEntity.impressionIds);
    }

    /* renamed from: b */
    public static int m1545b(String str) {
        return m1556a(ActivityDBEntity.class, "appId = ? and userId = ? and activityId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str);
    }

    /* renamed from: a */
    public static void m1569a(LiveDataEntity liveDataEntity) {
        if (((LiveDataEntity) m1539c(LiveDataEntity.class, "liveId = ? ", liveDataEntity.liveId)) == null) {
            liveDataEntity.save();
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("anchorId", liveDataEntity.anchorId);
        contentValues.put("appId", liveDataEntity.appId);
        contentValues.put("liveId", liveDataEntity.liveId);
        contentValues.put(Progress.TAG, liveDataEntity.tag);
        contentValues.put(ConstantUtils.EXP_GRADE_ICON_KEY, liveDataEntity.expGrade);
        contentValues.put("nickname", liveDataEntity.nickname);
        contentValues.put("viewerLevel", liveDataEntity.viewerLevel);
        contentValues.put("endTime", Long.valueOf(liveDataEntity.endTime));
        contentValues.put("startTime", Long.valueOf(liveDataEntity.startTime));
        LitePal.updateAll(LiveDataEntity.class, contentValues, "liveId = ? ", liveDataEntity.liveId);
    }

    /* renamed from: b */
    public static ActivityBagDBEntity m1544b(String str, String str2) {
        return (ActivityBagDBEntity) m1539c(ActivityBagDBEntity.class, "appId = ? and userId = ? and activityId = ? and bagId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str, str2);
    }

    /* renamed from: a */
    public static void m1571a(GiftBoxEntity giftBoxEntity) {
        if (giftBoxEntity != null) {
            giftBoxEntity.save();
        }
    }

    /* renamed from: a */
    public static void m1568a(MsgDetailListEntity msgDetailListEntity) {
        if (msgDetailListEntity != null) {
            msgDetailListEntity.save();
        }
    }

    /* renamed from: a */
    public static boolean m1550a(List<UserPrivateMessageEntity> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<UserPrivateMessageEntity> it = list.iterator();
        while (it.hasNext()) {
            if (((MsgDetailListEntity) m1539c(MsgDetailListEntity.class, "messageId = ? ", it.next().messageId)) != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m1567a(MsgListEntity msgListEntity) {
        if (((MsgListEntity) m1539c(MsgListEntity.class, "userId = ? and appId = ? and targetId = ?", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId(), msgListEntity.targetId)) == null) {
            msgListEntity.save();
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", msgListEntity.appId);
        contentValues.put("userId", msgListEntity.userId);
        contentValues.put("targetId", msgListEntity.targetId);
        contentValues.put("time", msgListEntity.time);
        LitePal.updateAll(MsgListEntity.class, contentValues, "userId = ? and appId = ? and targetId = ?", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId(), msgListEntity.targetId);
    }

    /* renamed from: a */
    public static void m1566a(MsgStatusEntity msgStatusEntity) {
        if (((MsgStatusEntity) m1539c(MsgStatusEntity.class, "userId = ? and appId = ? ", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId())) == null) {
            msgStatusEntity.save();
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", msgStatusEntity.appId);
        contentValues.put("userId", msgStatusEntity.userId);
        contentValues.put("readStatus", msgStatusEntity.readStatus);
        LitePal.updateAll(MsgStatusEntity.class, contentValues, "userId = ? and appId = ? ", UserInfoManager.getInstance().getUserId(), UserInfoManager.getInstance().getAppId());
    }

    /* renamed from: a */
    public static void m1565a(ShortcutItemEntity shortcutItemEntity) {
        if (shortcutItemEntity != null) {
            shortcutItemEntity.save();
        }
    }

    /* renamed from: a */
    public static void m1553a(String str, String str2, int i) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("giftDirPath", str2);
            contentValues.put("downloadStatus", Integer.valueOf(i));
            LitePal.updateAll(GiftDownloadItemDBEntity.class, contentValues, "markId = ? ", str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static boolean m1572a(GiftItemEntity giftItemEntity) {
        try {
            return ((GiftDownloadItemDBEntity) m1539c(GiftDownloadItemDBEntity.class, "markId = ?", giftItemEntity.markId)) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static void m1551a(String str, boolean z) {
        if (z) {
            AttentionAnchorDBEntity attentionAnchorDBEntity = new AttentionAnchorDBEntity();
            attentionAnchorDBEntity.userId = UserInfoManager.getInstance().getUserId();
            attentionAnchorDBEntity.anchorId = str;
            m1563a(attentionAnchorDBEntity);
            return;
        }
        m1556a(AttentionAnchorDBEntity.class, "userId = ? and anchorId = ?", UserInfoManager.getInstance().getUserId(), str);
    }

    /* renamed from: a */
    public static void m1570a(LightImpressionDBEntity lightImpressionDBEntity) {
        if (((LightImpressionDBEntity) m1539c(LightImpressionDBEntity.class, "appId = ? and userId = ? and anchorId = ? and anchorAppId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), lightImpressionDBEntity.anchorId, lightImpressionDBEntity.anchorAppId)) == null) {
            lightImpressionDBEntity.save();
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", lightImpressionDBEntity.appId);
        contentValues.put("userId", lightImpressionDBEntity.userId);
        contentValues.put("anchorId", lightImpressionDBEntity.anchorId);
        contentValues.put("anchorAppId", lightImpressionDBEntity.anchorAppId);
        contentValues.put("impressionIds", lightImpressionDBEntity.impressionIds);
        LitePal.updateAll(LightImpressionDBEntity.class, contentValues, "appId = ? and userId = ? and anchorId = ? and anchorAppId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), lightImpressionDBEntity.anchorId, lightImpressionDBEntity.anchorAppId);
    }

    /* renamed from: a */
    public static void m1552a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !m1529e(str, str2)) {
            PayLiveDBEntity payLiveDBEntity = new PayLiveDBEntity();
            payLiveDBEntity.appId = UserInfoManager.getInstance().getAppId();
            payLiveDBEntity.userId = UserInfoManager.getInstance().getUserId();
            payLiveDBEntity.liveId = str;
            payLiveDBEntity.liveCount = str2;
            payLiveDBEntity.createTime = str3;
            payLiveDBEntity.save();
        }
    }

    /* renamed from: a */
    public static void m1554a(String str, String str2) {
        m1556a(PayLiveDBEntity.class, "appId = ? and userId = ? and liveId = ? and liveCount = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str, str2);
    }

    /* renamed from: a */
    public static void m1575a(ActivityListEntity activityListEntity) {
        if (activityListEntity != null) {
            ActivityDBEntity f = m1526f(activityListEntity.f4621id);
            long currentTimeMillis = System.currentTimeMillis();
            String appId = UserInfoManager.getInstance().getAppId();
            String userId = UserInfoManager.getInstance().getUserId();
            String str = activityListEntity.f4621id;
            if (f != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("appId", appId);
                contentValues.put("userId", userId);
                contentValues.put("activityId", str);
                contentValues.put("activityName", activityListEntity.name);
                contentValues.put("startTime", Long.valueOf(activityListEntity.startTime));
                contentValues.put("endTime", Long.valueOf(activityListEntity.endTime));
                contentValues.put("createTime", Long.valueOf(currentTimeMillis));
                contentValues.put("frequency", activityListEntity.frequency);
                contentValues.put("todayRemindStatus", f.todayRemindStatus);
                LitePal.updateAll(ActivityDBEntity.class, contentValues, "appId = ? and userId = ? and activityId = ?", appId, userId, str);
                return;
            }
            ActivityDBEntity activityDBEntity = new ActivityDBEntity();
            activityDBEntity.appId = appId;
            activityDBEntity.userId = userId;
            activityDBEntity.activityId = str;
            activityDBEntity.activityName = activityListEntity.name;
            activityDBEntity.startTime = activityListEntity.startTime;
            activityDBEntity.endTime = activityListEntity.endTime;
            activityDBEntity.createTime = currentTimeMillis;
            activityDBEntity.frequency = activityListEntity.frequency;
            activityDBEntity.todayRemindStatus = "0";
            activityDBEntity.save();
        }
    }

    /* renamed from: a */
    public static int m1574a(ActivityListEntity activityListEntity, String str) {
        if (activityListEntity == null) {
            return -1;
        }
        return m1558a(ActivityDBEntity.class, "todayRemindStatus", str, "appId = ? and userId = ? and activityId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), activityListEntity.f4621id);
    }

    /* renamed from: a */
    public static void m1573a(ActivityListEntity activityListEntity, String str, String str2) {
        if (activityListEntity != null) {
            ActivityBagDBEntity b = m1544b(activityListEntity.f4621id, str);
            long currentTimeMillis = System.currentTimeMillis();
            String appId = UserInfoManager.getInstance().getAppId();
            String userId = UserInfoManager.getInstance().getUserId();
            String str3 = activityListEntity.f4621id;
            if (b != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("appId", appId);
                contentValues.put("userId", userId);
                contentValues.put("activityId", str3);
                contentValues.put("bagId", str);
                contentValues.put("createTime", Long.valueOf(currentTimeMillis));
                contentValues.put("buyStatus", str2);
                LitePal.updateAll(ActivityBagDBEntity.class, contentValues, "appId = ? and userId = ? and activityId = ? and bagId = ?", appId, userId, str3, str);
                return;
            }
            ActivityBagDBEntity activityBagDBEntity = new ActivityBagDBEntity();
            activityBagDBEntity.appId = appId;
            activityBagDBEntity.userId = userId;
            activityBagDBEntity.activityId = str3;
            activityBagDBEntity.bagId = str;
            activityBagDBEntity.createTime = currentTimeMillis;
            activityBagDBEntity.buyStatus = str2;
            activityBagDBEntity.save();
        }
    }

    /* renamed from: a */
    public static int m1555a(String str) {
        return m1556a(ActivityBagDBEntity.class, "appId = ? and userId = ? and activityId = ?", UserInfoManager.getInstance().getAppId(), UserInfoManager.getInstance().getUserId(), str);
    }

    /* renamed from: a */
    public static void m1576a() {
        List<ActivityDBEntity> c = m1540c();
        if (!(c == null || c.isEmpty())) {
            for (ActivityDBEntity activityDBEntity : c) {
                if (System.currentTimeMillis() > activityDBEntity.endTime * 1000) {
                    m1545b(activityDBEntity.activityId);
                    m1555a(activityDBEntity.activityId);
                }
            }
        }
    }
}

