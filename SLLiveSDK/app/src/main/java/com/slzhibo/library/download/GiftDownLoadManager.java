package com.slzhibo.library.download;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.http.utils.RetryWithDelayUtils;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.db.GiftDownloadItemDBEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class GiftDownLoadManager {

    /* access modifiers changed from: private */
    public static class SingletonHolder {
        private static final GiftDownLoadManager INSTANCE = new GiftDownLoadManager();
    }

    private GiftDownLoadManager() {
    }

    public static GiftDownLoadManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void updateAnimOnlineRes() {
        if (AppUtils.isApiService()) {
            ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<GiftDownloadItemEntity>>(this) {
                /* class com.slzhibo.library.download.GiftDownLoadManager.AnonymousClass3 */
            }).onErrorResumeNext(new HttpResultFunction<List<GiftDownloadItemEntity>>(this) {
                /* class com.slzhibo.library.download.GiftDownLoadManager.AnonymousClass2 */
            }).retryWhen(new RetryWithDelayUtils(3, 3)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<List<GiftDownloadItemEntity>>() {
                /* class com.slzhibo.library.download.GiftDownLoadManager.AnonymousClass1 */

                public void accept(List<GiftDownloadItemEntity> list) {
                    GiftDownLoadManager.this.updateLocalAnim(list);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updateLocalAnim(List<GiftDownloadItemEntity> list) {
        List<GiftDownloadItemEntity> localDownloadList = getLocalDownloadList();
        if (localDownloadList != null && !localDownloadList.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (GiftDownloadItemEntity giftDownloadItemEntity : localDownloadList) {
                linkedHashMap.put(giftDownloadItemEntity.markId, giftDownloadItemEntity);
            }
            for (GiftDownloadItemEntity giftDownloadItemEntity2 : list) {
                if (linkedHashMap.containsKey(giftDownloadItemEntity2.markId)) {
                    GiftDownloadItemEntity giftDownloadItemEntity3 = (GiftDownloadItemEntity) linkedHashMap.get(giftDownloadItemEntity2.markId);
                    if (FileUtils.isFile(AppUtils.getLocalGiftFilePath(giftDownloadItemEntity3.giftDirPath))) {
                        giftDownloadItemEntity2.giftDirPath = giftDownloadItemEntity3.giftDirPath;
                    }
                }
                linkedHashMap2.put(giftDownloadItemEntity2.markId, giftDownloadItemEntity2);
            }
            linkedHashMap.clear();
            localDownloadList.clear();
            localDownloadList.addAll(linkedHashMap2.values());
            list = localDownloadList;
        }
        setLocalDownloadList(list);
        startLoadRes(list);
    }

    public synchronized void updateLocalDownloadList(List<GiftDownloadItemEntity> list) {
        List<GiftDownloadItemEntity> localDownloadList = getLocalDownloadList();
        if (localDownloadList != null) {
            if (!localDownloadList.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (GiftDownloadItemEntity giftDownloadItemEntity : localDownloadList) {
                    linkedHashMap.put(giftDownloadItemEntity.markId, giftDownloadItemEntity);
                }
                for (GiftDownloadItemEntity giftDownloadItemEntity2 : list) {
                    if (linkedHashMap.containsKey(giftDownloadItemEntity2.markId)) {
                        GiftDownloadItemEntity giftDownloadItemEntity3 = (GiftDownloadItemEntity) linkedHashMap.get(giftDownloadItemEntity2.markId);
                        if (FileUtils.isFile(AppUtils.getLocalGiftFilePath(giftDownloadItemEntity3.giftDirPath))) {
                            giftDownloadItemEntity2.giftDirPath = giftDownloadItemEntity3.giftDirPath;
                        }
                    }
                    linkedHashMap2.put(giftDownloadItemEntity2.markId, giftDownloadItemEntity2);
                }
                linkedHashMap.clear();
                localDownloadList.clear();
                localDownloadList.addAll(linkedHashMap2.values());
                list = localDownloadList;
            }
        }
        setLocalDownloadList(list);
    }

    private void startLoadRes(List<GiftDownloadItemEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
            if (isNeedDownload(giftDownloadItemEntity.giftDirPath)) {
                arrayList.add(giftDownloadItemEntity);
            }
        }
        if (arrayList.size() > 0) {
            GiftDownLoaderImpl.getInstance().startDownLoad(arrayList);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002f, code lost:
        return null;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    public synchronized List<GiftDownloadItemEntity> getLocalDownloadList() {
        List<GiftDownloadItemDBEntity> findAll = DBUtils.findAll(GiftDownloadItemDBEntity.class);
        if (findAll == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (GiftDownloadItemDBEntity giftDownloadItemDBEntity : findAll) {
            arrayList.add(formatGiftDownloadItemEntity(giftDownloadItemDBEntity));
        }
        return arrayList;
    }

    public GiftDownloadItemEntity getLocalDownloadGiftItem(String str) {
        List<GiftDownloadItemEntity> localDownloadList = getLocalDownloadList();
        if (localDownloadList == null || localDownloadList.isEmpty()) {
            return null;
        }
        for (GiftDownloadItemEntity giftDownloadItemEntity : localDownloadList) {
            if (TextUtils.equals(str, giftDownloadItemEntity.markId)) {
                return giftDownloadItemEntity;
            }
        }
        return null;
    }

    public GiftDownloadItemEntity getLuckyGiftItem() {
        List<GiftDownloadItemEntity> localDownloadList = getLocalDownloadList();
        if (localDownloadList == null || localDownloadList.isEmpty()) {
            return null;
        }
        for (GiftDownloadItemEntity giftDownloadItemEntity : localDownloadList) {
            if (giftDownloadItemEntity.isLuckyGift()) {
                return giftDownloadItemEntity;
            }
        }
        return null;
    }

    public GiftDownloadItemEntity getShakeGiftItem() {
        List<GiftDownloadItemEntity> localDownloadList = getLocalDownloadList();
        if (localDownloadList == null || localDownloadList.isEmpty()) {
            return null;
        }
        for (GiftDownloadItemEntity giftDownloadItemEntity : localDownloadList) {
            if (giftDownloadItemEntity.isShakeGiftFlag()) {
                return giftDownloadItemEntity;
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0036, code lost:
        return null;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    public synchronized List<GiftDownloadItemEntity> getLocalDownloadListFilterLuckyGift() {
        List<GiftDownloadItemDBEntity> findAll = DBUtils.findAll(GiftDownloadItemDBEntity.class);
        if (findAll == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (GiftDownloadItemDBEntity giftDownloadItemDBEntity : findAll) {
            if (!giftDownloadItemDBEntity.isLuckyGift()) {
                arrayList.add(formatGiftDownloadItemEntity(giftDownloadItemDBEntity));
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003c, code lost:
        return null;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    public synchronized List<GiftDownloadItemEntity> getLocalDownloadListFilterLuckyScoreGift() {
        List<GiftDownloadItemDBEntity> findAll = DBUtils.findAll(GiftDownloadItemDBEntity.class);
        if (findAll == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (GiftDownloadItemDBEntity giftDownloadItemDBEntity : findAll) {
            if (!giftDownloadItemDBEntity.isLuckyGift() && !giftDownloadItemDBEntity.isScoreGift()) {
                arrayList.add(formatGiftDownloadItemEntity(giftDownloadItemDBEntity));
            }
        }
        return arrayList;
    }

    public synchronized void setLocalDownloadList(List<GiftDownloadItemEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
            arrayList.add(formatGiftDownloadItemDBEntity(giftDownloadItemEntity));
        }
        DBUtils.saveGiftDownloadItemList(arrayList);
    }

    private boolean isNeedDownload(String str) {
        return TextUtils.isEmpty(str);
    }

    public synchronized void updateDownloadItem(String str, String str2, int i) {
        DBUtils.updateGiftDownloadItem(str, str2, i);
    }

    public GiftItemEntity getGiftItemEntity(String str) {
        GiftDownloadItemDBEntity giftDownloadItemDBEntity = DBUtils.getGiftDownloadItemDBEntity(str);
        if (giftDownloadItemDBEntity == null) {
            return null;
        }
        if (!FileUtils.isFile(AppUtils.getLocalGiftFilePath(giftDownloadItemDBEntity.giftDirPath))) {
            giftDownloadItemDBEntity.giftDirPath = "";
            DBUtils.updateGiftDownloadItem(giftDownloadItemDBEntity.markId, giftDownloadItemDBEntity.giftDirPath, 0);
        }
        return formatGiftItemEntity(giftDownloadItemDBEntity);
    }

    public String getGiftItemImgUrl(String str) {
        GiftDownloadItemDBEntity giftDownloadItemDBEntity = DBUtils.getGiftDownloadItemDBEntity(str);
        if (giftDownloadItemDBEntity == null) {
            return "";
        }
        return giftDownloadItemDBEntity.imgurl;
    }

    public GiftItemEntity formatGiftItemEntity(GiftDownloadItemEntity giftDownloadItemEntity) {
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.markId = giftDownloadItemEntity.markId;
        giftItemEntity.giftDirPath = giftDownloadItemEntity.giftDirPath;
        giftItemEntity.name = giftDownloadItemEntity.name;
        giftItemEntity.imgurl = giftDownloadItemEntity.imgurl;
        giftItemEntity.price = giftDownloadItemEntity.price;
        giftItemEntity.giftNum = giftDownloadItemEntity.giftNum;
        giftItemEntity.duration = giftDownloadItemEntity.duration;
        giftItemEntity.active_time = giftDownloadItemEntity.active_time;
        giftItemEntity.effect_type = giftDownloadItemEntity.effect_type;
        giftItemEntity.animalUrl = giftDownloadItemEntity.animalUrl;
        giftItemEntity.broadcastRange = giftDownloadItemEntity.broadcastRange;
        giftItemEntity.boxType = giftDownloadItemEntity.boxType;
        giftItemEntity.boxId = giftDownloadItemEntity.boxId;
        giftItemEntity.boxName = giftDownloadItemEntity.boxName;
        giftItemEntity.isBroadcast = giftDownloadItemEntity.isBroadcast;
        giftItemEntity.isStayTuned = giftDownloadItemEntity.isStayTuned;
        giftItemEntity.giftCostType = giftDownloadItemEntity.giftCostType;
        giftItemEntity.giftBatchItemList = giftDownloadItemEntity.giftBatchItemList;
        giftItemEntity.avatar = giftDownloadItemEntity.avatar;
        giftItemEntity.anchorName = giftDownloadItemEntity.anchorName;
        giftItemEntity.userName = giftDownloadItemEntity.userName;
        giftItemEntity.isStarGift = giftDownloadItemEntity.isStarGift;
        giftItemEntity.caption = giftDownloadItemEntity.caption;
        giftItemEntity.isShakeGift = giftDownloadItemEntity.isShakeGift;
        giftItemEntity.boomModeNum = giftDownloadItemEntity.boomModeNum;
        giftItemEntity.currentSendTotalNum = giftDownloadItemEntity.currentSendTotalNum;
        return giftItemEntity;
    }

    public GiftItemEntity formatGiftItemEntity(GiftDownloadItemDBEntity giftDownloadItemDBEntity) {
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.markId = giftDownloadItemDBEntity.markId;
        giftItemEntity.giftDirPath = giftDownloadItemDBEntity.giftDirPath;
        giftItemEntity.name = giftDownloadItemDBEntity.name;
        giftItemEntity.imgurl = giftDownloadItemDBEntity.imgurl;
        giftItemEntity.price = giftDownloadItemDBEntity.price;
        giftItemEntity.giftNum = String.valueOf(giftDownloadItemDBEntity.num);
        giftItemEntity.duration = giftDownloadItemDBEntity.duration;
        giftItemEntity.active_time = giftDownloadItemDBEntity.active_time;
        giftItemEntity.effect_type = giftDownloadItemDBEntity.effect_type;
        giftItemEntity.animalUrl = giftDownloadItemDBEntity.animalUrl;
        giftItemEntity.broadcastRange = giftDownloadItemDBEntity.broadcastRange;
        giftItemEntity.boxType = giftDownloadItemDBEntity.boxType;
        giftItemEntity.boxId = giftDownloadItemDBEntity.boxId;
        giftItemEntity.boxName = giftDownloadItemDBEntity.boxName;
        giftItemEntity.isBroadcast = giftDownloadItemDBEntity.isBroadcast;
        giftItemEntity.giftCostType = giftDownloadItemDBEntity.giftCostType;
        giftItemEntity.giftBatchItemList = formatJsonToGiftBatchList(giftDownloadItemDBEntity.giftBatchJson);
        giftItemEntity.avatar = giftDownloadItemDBEntity.avatar;
        giftItemEntity.anchorName = giftDownloadItemDBEntity.anchorName;
        giftItemEntity.userName = giftDownloadItemDBEntity.userName;
        giftItemEntity.isStarGift = giftDownloadItemDBEntity.isStarGift;
        giftItemEntity.caption = giftDownloadItemDBEntity.caption;
        giftItemEntity.isShakeGift = giftDownloadItemDBEntity.isShakeGift;
        giftItemEntity.boomModeNum = giftDownloadItemDBEntity.boomModeNum;
        return giftItemEntity;
    }

    public GiftDownloadItemDBEntity formatGiftDownloadItemDBEntity(GiftDownloadItemEntity giftDownloadItemEntity) {
        GiftDownloadItemDBEntity giftDownloadItemDBEntity = new GiftDownloadItemDBEntity();
        giftDownloadItemDBEntity.markId = giftDownloadItemEntity.markId;
        giftDownloadItemDBEntity.giftDirPath = giftDownloadItemEntity.giftDirPath;
        giftDownloadItemDBEntity.name = giftDownloadItemEntity.name;
        giftDownloadItemDBEntity.imgurl = giftDownloadItemEntity.imgurl;
        giftDownloadItemDBEntity.price = giftDownloadItemEntity.price;
        giftDownloadItemDBEntity.num = NumberUtils.string2int(giftDownloadItemEntity.giftNum);
        giftDownloadItemDBEntity.duration = giftDownloadItemEntity.duration;
        giftDownloadItemDBEntity.active_time = giftDownloadItemEntity.active_time;
        giftDownloadItemDBEntity.effect_type = giftDownloadItemEntity.effect_type;
        giftDownloadItemDBEntity.animalUrl = giftDownloadItemEntity.animalUrl;
        giftDownloadItemDBEntity.broadcastRange = giftDownloadItemEntity.broadcastRange;
        giftDownloadItemDBEntity.boxType = giftDownloadItemEntity.boxType;
        giftDownloadItemDBEntity.boxId = giftDownloadItemEntity.boxId;
        giftDownloadItemDBEntity.boxName = giftDownloadItemEntity.boxName;
        giftDownloadItemDBEntity.isBroadcast = giftDownloadItemEntity.isBroadcast;
        giftDownloadItemDBEntity.giftCostType = giftDownloadItemEntity.giftCostType;
        giftDownloadItemDBEntity.giftBatchJson = formatGiftBatchListToJson(giftDownloadItemEntity.giftBatchItemList);
        giftDownloadItemDBEntity.avatar = giftDownloadItemEntity.avatar;
        giftDownloadItemDBEntity.anchorName = giftDownloadItemEntity.anchorName;
        giftDownloadItemDBEntity.userName = giftDownloadItemEntity.userName;
        giftDownloadItemDBEntity.isStarGift = giftDownloadItemEntity.isStarGift;
        giftDownloadItemDBEntity.caption = giftDownloadItemEntity.caption;
        giftDownloadItemDBEntity.isShakeGift = giftDownloadItemEntity.isShakeGift;
        giftDownloadItemDBEntity.boomModeNum = giftDownloadItemEntity.boomModeNum;
        return giftDownloadItemDBEntity;
    }

    public GiftDownloadItemEntity formatGiftDownloadItemEntity(GiftDownloadItemDBEntity giftDownloadItemDBEntity) {
        GiftDownloadItemEntity giftDownloadItemEntity = new GiftDownloadItemEntity();
        giftDownloadItemEntity.markId = giftDownloadItemDBEntity.markId;
        giftDownloadItemEntity.giftDirPath = giftDownloadItemDBEntity.giftDirPath;
        giftDownloadItemEntity.name = giftDownloadItemDBEntity.name;
        giftDownloadItemEntity.imgurl = giftDownloadItemDBEntity.imgurl;
        giftDownloadItemEntity.price = giftDownloadItemDBEntity.price;
        giftDownloadItemEntity.giftNum = String.valueOf(giftDownloadItemDBEntity.num);
        giftDownloadItemEntity.duration = giftDownloadItemDBEntity.duration;
        giftDownloadItemEntity.active_time = giftDownloadItemDBEntity.active_time;
        giftDownloadItemEntity.effect_type = giftDownloadItemDBEntity.effect_type;
        giftDownloadItemEntity.animalUrl = giftDownloadItemDBEntity.animalUrl;
        giftDownloadItemEntity.broadcastRange = giftDownloadItemDBEntity.broadcastRange;
        giftDownloadItemEntity.boxType = giftDownloadItemDBEntity.boxType;
        giftDownloadItemEntity.boxId = giftDownloadItemDBEntity.boxId;
        giftDownloadItemEntity.boxName = giftDownloadItemDBEntity.boxName;
        giftDownloadItemEntity.isBroadcast = giftDownloadItemDBEntity.isBroadcast;
        giftDownloadItemEntity.giftCostType = giftDownloadItemDBEntity.giftCostType;
        giftDownloadItemEntity.giftBatchItemList = formatJsonToGiftBatchList(giftDownloadItemDBEntity.giftBatchJson);
        giftDownloadItemEntity.avatar = giftDownloadItemDBEntity.avatar;
        giftDownloadItemEntity.anchorName = giftDownloadItemDBEntity.anchorName;
        giftDownloadItemEntity.userName = giftDownloadItemDBEntity.userName;
        giftDownloadItemEntity.isStarGift = giftDownloadItemDBEntity.isStarGift;
        giftDownloadItemEntity.caption = giftDownloadItemDBEntity.caption;
        giftDownloadItemEntity.isShakeGift = giftDownloadItemDBEntity.isShakeGift;
        giftDownloadItemEntity.boomModeNum = giftDownloadItemDBEntity.boomModeNum;
        return giftDownloadItemEntity;
    }

    public boolean checkGiftExist(GiftItemEntity giftItemEntity) {
        return DBUtils.isGiftDownloadItem(giftItemEntity);
    }

    public void updateAnimOnlineSingleRes(final GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            Observable.just(DBUtils.getGiftDownloadItemDBEntity(giftItemEntity.markId)).map(new Function<GiftDownloadItemDBEntity, Boolean>(this) {
                /* class com.slzhibo.library.download.GiftDownLoadManager.AnonymousClass5 */

                public Boolean apply(GiftDownloadItemDBEntity giftDownloadItemDBEntity) throws Exception {
                    boolean z = giftDownloadItemDBEntity != null && giftDownloadItemDBEntity.downloadStatus != 1;
                    return Boolean.valueOf(z);
                }
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new SimpleRxObserver<Boolean>(this) {
                /* class com.slzhibo.library.download.GiftDownLoadManager.AnonymousClass4 */

                public void accept(Boolean bool) {
                    if (bool.booleanValue()) {
                        GiftDownLoaderImpl instance = GiftDownLoaderImpl.getInstance();
                        GiftItemEntity giftItemEntity = giftItemEntity;
                        instance.downloadFile(giftItemEntity.animalUrl, GiftConfig.INSTANCE.animResRootPath, FileUtils.formatSVGAFileName(giftItemEntity.getLocalDirName()), giftItemEntity);
                    }
                }
            });
        }
    }

    private List<GiftBatchItemEntity> formatJsonToGiftBatchList(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (List) GsonUtils.fromJson(EncryptUtil.DESDecrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", StringUtils.uncompress(str)), new TypeToken<List<GiftBatchItemEntity>>(this) {
                /* class com.slzhibo.library.download.GiftDownLoadManager.AnonymousClass6 */
            }.getType());
        } catch (Exception unused) {
            return null;
        }
    }

    private String formatGiftBatchListToJson(List<GiftBatchItemEntity> list) {
        if (list != null && !list.isEmpty()) {
            try {
                return StringUtils.compress(EncryptUtil.DESEncrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", GsonUtils.toJson(list)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }
}
