package com.slzhibo.library.utils;

import android.os.Parcelable;
import android.text.TextUtils;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.cache.BannerCacheEntity;
import com.slzhibo.library.model.cache.ComponentsCacheEntity;
import com.slzhibo.library.model.cache.VersionCacheEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.b.a.b.j;
import e.t.a.g.f;
import e.t.a.i.h;
import f.a.r;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class CacheUtils {
    public static String TAG = "CacheUtils";
    public static long lastCacheVersionTimeMillis;

    /* loaded from: classes2.dex */
    public static class a extends SimpleRxObserver<VersionCacheEntity> {
        /* renamed from: a */
        public void accept(VersionCacheEntity versionCacheEntity) {
            CacheUtils.lastCacheVersionTimeMillis = System.currentTimeMillis();
            VersionCacheEntity versionCacheEntity2 = (VersionCacheEntity) e.b.a.b.c.c().a(ConstantUtils.CACHE_DISK_VERSION_KEY, (Parcelable.Creator<Object>) VersionCacheEntity.CREATOR);
            e.b.a.b.c.c().a(ConstantUtils.CACHE_DISK_VERSION_KEY, (Parcelable) versionCacheEntity);
            j.a(CacheUtils.TAG, versionCacheEntity.toString());
            if (versionCacheEntity2 != null && versionCacheEntity != null && !TextUtils.equals(versionCacheEntity2.getVersion(), versionCacheEntity.getVersion())) {
                CacheUtils.cleanCacheDisk(ConstantUtils.CACHE_DISK_NOTICE_KEY, CacheUtils.getBannerTypeByCacheDisk("1"), CacheUtils.getBannerTypeByCacheDisk("5"), CacheUtils.getBannerTypeByCacheDisk("2"), CacheUtils.getBannerTypeByCacheDisk("3"), CacheUtils.getBannerTypeByCacheDisk("7"));
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends HttpResultFunction<VersionCacheEntity> {
    }

    /* loaded from: classes2.dex */
    public static class c extends ServerResultFunction<VersionCacheEntity> {
    }

    public static void cleanCacheDisk(String... strArr) {
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                e.b.a.b.c.c().c(str);
            }
        }
    }

    public static void clearAllCacheDisk() {
        e.b.a.b.c.c().a();
    }

    public static List<BannerEntity> getBannerListByCacheDisk(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BannerCacheEntity bannerCacheEntity = (BannerCacheEntity) e.b.a.b.c.c().a(getBannerTypeByCacheDisk(str), (Parcelable.Creator<Object>) BannerCacheEntity.CREATOR);
        if (bannerCacheEntity == null) {
            return null;
        }
        return bannerCacheEntity.getDataList();
    }

    public static String getBannerTypeByCacheDisk(String str) {
        return ConstantUtils.CACHE_DISK_BANNER_KEY + str;
    }

    public static BannerEntity getLiveNoticeByCacheDisk() {
        return (BannerEntity) e.b.a.b.c.c().a(ConstantUtils.CACHE_DISK_NOTICE_KEY, (Parcelable.Creator<Object>) BannerEntity.CREATOR);
    }

    public static ComponentsEntity getLocalCacheComponentsByGameId(String str) {
        List<ComponentsEntity> localCacheComponentsList;
        if (TextUtils.isEmpty(str) || (localCacheComponentsList = getLocalCacheComponentsList()) == null || localCacheComponentsList.isEmpty()) {
            return null;
        }
        for (ComponentsEntity componentsEntity : localCacheComponentsList) {
            if (componentsEntity != null && TextUtils.equals(componentsEntity.gameId, str)) {
                return componentsEntity;
            }
        }
        return null;
    }

    public static ComponentsEntity getLocalCacheComponentsById(String str) {
        List<ComponentsEntity> localCacheComponentsList;
        if (TextUtils.isEmpty(str) || (localCacheComponentsList = getLocalCacheComponentsList()) == null || localCacheComponentsList.isEmpty()) {
            return null;
        }
        for (ComponentsEntity componentsEntity : localCacheComponentsList) {
            if (componentsEntity != null && TextUtils.equals(componentsEntity.id, str)) {
                return componentsEntity;
            }
        }
        return null;
    }

    public static List<ComponentsEntity> getLocalCacheComponentsList() {
        ComponentsCacheEntity componentsCacheEntity = (ComponentsCacheEntity) e.b.a.b.c.c().a(ConstantUtils.CACHE_DISK_COMPONENTS_KEY, (Parcelable.Creator<Object>) ComponentsCacheEntity.CREATOR);
        if (componentsCacheEntity == null) {
            return null;
        }
        return componentsCacheEntity.getComponentsList();
    }

    public static ComponentsEntity getLocalCacheRecommendComponents(String str) {
        ComponentsEntity localCacheComponentsByGameId = getLocalCacheComponentsByGameId(str);
        if (localCacheComponentsByGameId != null) {
            return localCacheComponentsByGameId;
        }
        List<ComponentsEntity> localCacheComponentsList = getLocalCacheComponentsList();
        if (localCacheComponentsList == null || localCacheComponentsList.isEmpty()) {
            return null;
        }
        for (ComponentsEntity componentsEntity : localCacheComponentsList) {
            if (componentsEntity != null && componentsEntity.isRecommendComponents()) {
                return componentsEntity;
            }
        }
        return null;
    }

    public static ArrayList<ActivityListEntity> getOperateActivityList() {
        Object a2 = e.b.a.b.c.c().a(ConstantUtils.GIFT_BAG_KEY);
        if (a2 != null && (a2 instanceof ArrayList)) {
            return (ArrayList) a2;
        }
        return null;
    }

    public static ArrayList<ActivityListEntity> getOperateActivityListByType(boolean z) {
        ArrayList<ActivityListEntity> operateActivityList = getOperateActivityList();
        if (operateActivityList == null || operateActivityList.isEmpty()) {
            return null;
        }
        h.a();
        ArrayList<ActivityListEntity> arrayList = new ArrayList<>();
        Iterator<ActivityListEntity> it = operateActivityList.iterator();
        while (it.hasNext()) {
            ActivityListEntity next = it.next();
            if (z) {
                if (next.isLiveActivityAd()) {
                    arrayList.add(next);
                }
            } else if (next.isHomeActivityAd()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static boolean isBannerListByCacheDisk(String str) {
        List<BannerEntity> bannerListByCacheDisk = getBannerListByCacheDisk(str);
        return SLLiveSDK.getSingleton().isLiveAdvChannel() && bannerListByCacheDisk != null && !bannerListByCacheDisk.isEmpty();
    }

    public static boolean isLiveNoticeByCacheDisk() {
        return SLLiveSDK.getSingleton().isLiveAdvChannel() && getLiveNoticeByCacheDisk() != null;
    }

    public static boolean isLocalCacheComponents(String str) {
        return getLocalCacheComponentsByGameId(str) != null;
    }

    public static void saveBannerListByCacheDisk(String str, List<BannerEntity> list) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel() && list != null && !list.isEmpty()) {
            BannerCacheEntity bannerCacheEntity = new BannerCacheEntity();
            bannerCacheEntity.setDataList(list);
            e.b.a.b.c.c().a(getBannerTypeByCacheDisk(str), (Parcelable) bannerCacheEntity);
        }
    }

    public static void saveLiveNoticeByCacheDisk(BannerEntity bannerEntity) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            e.b.a.b.c.c().a(ConstantUtils.CACHE_DISK_NOTICE_KEY, (Parcelable) bannerEntity);
        }
    }

    public static void saveLocalComponentsCache(List<ComponentsEntity> list) {
        ComponentsCacheEntity componentsCacheEntity = new ComponentsCacheEntity();
        componentsCacheEntity.setComponentsList(list);
        e.b.a.b.c.c().a(ConstantUtils.CACHE_DISK_COMPONENTS_KEY, (Parcelable) componentsCacheEntity);
    }

    public static void saveOperateActivityList(ArrayList<ActivityListEntity> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            cleanCacheDisk(ConstantUtils.GIFT_BAG_KEY);
        } else {
            e.b.a.b.c.c().a(ConstantUtils.GIFT_BAG_KEY, (Serializable) arrayList);
        }
    }

    public static void updateCacheVersion() {
        long j = lastCacheVersionTimeMillis;
        if (j == 0 || ((System.currentTimeMillis() - j) % 3600000) / 60000 >= 10) {
            j.a(TAG, "重新请求缓存版本接口");
            f.b().a().getCacheVersionService(UserInfoManager.getInstance().getAppId()).c(new c()).d(new b()).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((r) new a());
        }
    }
}
