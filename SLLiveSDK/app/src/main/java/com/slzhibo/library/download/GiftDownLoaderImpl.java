package com.slzhibo.library.download;

import android.text.TextUtils;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.GlideUtils;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import okhttp3.ResponseBody;

public class GiftDownLoaderImpl implements IGiftDownLoader {

    /* access modifiers changed from: private */
    public static class SingletonHolder {
        private static final GiftDownLoaderImpl INSTANCE = new GiftDownLoaderImpl();
    }

    private GiftDownLoaderImpl() {
    }

    public static GiftDownLoaderImpl getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void startDownLoad(List<GiftDownloadItemEntity> list) {
        if (!(list == null || list.isEmpty())) {
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                if (giftDownloadItemEntity != null && !TextUtils.isEmpty(giftDownloadItemEntity.animalUrl)) {
                    downloadFile(giftDownloadItemEntity.animalUrl, GiftConfig.INSTANCE.animResRootPath, FileUtils.formatSVGAFileName(giftDownloadItemEntity.getLocalDirName()), giftDownloadItemEntity);
                }
            }
        }
    }

    public synchronized void downloadFile(String str, final String str2, final String str3, final GiftDownloadItemEntity giftDownloadItemEntity) {
        if (AppUtils.isDownloadService()) {
            GiftDownLoadManager.getInstance().updateDownloadItem(giftDownloadItemEntity.markId, giftDownloadItemEntity.giftDirPath, 1);
            DownLoadRetrofit.getInstance().getApiService().downLoadFile(GlideUtils.formatDownUrl(str)).map(new Function<ResponseBody, File>() { // from class: com.slzhibo.library.download.GiftDownLoaderImpl.2
                public File apply(ResponseBody responseBody) throws Exception {
                    return FileUtils.saveFile(responseBody, str2, str3);
                }
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new FileDownLoadObserver<File>() { // from class: com.slzhibo.library.download.GiftDownLoaderImpl.1
                public void onDownLoadSuccess(File file) {
                    GiftDownLoaderImpl.this.dealDownLoadItem(giftDownloadItemEntity);
                }

                @Override // com.slzhibo.library.download.FileDownLoadObserver
                public void onDownLoadFail(Throwable th) {
                    GiftDownLoadManager instance = GiftDownLoadManager.getInstance();
                    GiftDownloadItemEntity giftDownloadItemEntity2 = giftDownloadItemEntity;
                    instance.updateDownloadItem(giftDownloadItemEntity2.markId, giftDownloadItemEntity2.giftDirPath, 0);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void dealDownLoadItem(GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity != null) {
            giftDownloadItemEntity.giftDirPath = FileUtils.formatSVGAFileName(getGiftDirPath(giftDownloadItemEntity.getLocalDirName()));
            GiftDownLoadManager.getInstance().updateDownloadItem(giftDownloadItemEntity.markId, giftDownloadItemEntity.giftDirPath, 2);
        }
    }

    private String getGiftDirPath(String str) {
        return GiftConfig.INSTANCE.animResRootPath + str;
    }
}
