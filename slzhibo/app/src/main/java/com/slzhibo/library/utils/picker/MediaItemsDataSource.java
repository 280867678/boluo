package com.slzhibo.library.utils.picker;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.slzhibo.library.R;
import com.slzhibo.library.model.HJProductContentEntity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes12.dex */
public class MediaItemsDataSource implements LoaderManager.LoaderCallbacks<Cursor> {
    private static final int LOADER_ID = 2;
    private Cursor cursor;
    private WeakReference<FragmentActivity> mContext;
    private LoaderManager mLoaderManager;
    private MediaItemProvider mediaItemProvider;
    private MediaItemPreloadProvider preloadProvider;
    private ImageSet set;
    private Thread thread;
    private int preloadSize = 40;
    private Set<MimeType> mimeTypeSet = MimeType.ofAll();
    private Runnable runnable = new Runnable() { // from class: com.slzhibo.library.utils.picker.MediaItemsDataSource.1
        @Override // java.lang.Runnable
        public void run() {
            FragmentActivity fragmentActivity = (FragmentActivity) MediaItemsDataSource.this.mContext.get();
            ArrayList arrayList = new ArrayList();
            ArrayList<HJProductContentEntity> arrayList2 = new ArrayList<>();
            if (!fragmentActivity.isDestroyed() && !MediaItemsDataSource.this.cursor.isClosed() && MediaItemsDataSource.this.cursor.moveToFirst()) {
                do {
                    HJProductContentEntity hJProductContentEntity = new HJProductContentEntity();
                    try {
                        hJProductContentEntity.cursor_id = MediaItemsDataSource.this.getLong(MediaItemsDataSource.this.cursor, TransferTable.COLUMN_ID);
                        hJProductContentEntity.mimeType = MediaItemsDataSource.this.getString(MediaItemsDataSource.this.cursor, "mime_type");
                        hJProductContentEntity.displayName = MediaItemsDataSource.this.getString(MediaItemsDataSource.this.cursor, "_display_name");
                        hJProductContentEntity.fileSize = MediaItemsDataSource.this.getLong(MediaItemsDataSource.this.cursor, "_size");
                        try {
                            hJProductContentEntity.path = MediaItemsDataSource.this.getString(MediaItemsDataSource.this.cursor, "_data");
                        } catch (Exception unused) {
                        }
                        Uri uri = hJProductContentEntity.getUri();
                        if (uri != null) {
                            hJProductContentEntity.setUriPath(uri.toString());
                        }
                        if (hJProductContentEntity.path == null || hJProductContentEntity.path.length() == 0) {
                            hJProductContentEntity.path = uri.toString();
                        }
                        hJProductContentEntity.width = MediaItemsDataSource.this.getInt(MediaItemsDataSource.this.cursor, "width");
                        hJProductContentEntity.height = MediaItemsDataSource.this.getInt(MediaItemsDataSource.this.cursor, "height");
                        hJProductContentEntity.setVideo(MimeType.isVideo(hJProductContentEntity.mimeType));
                        hJProductContentEntity.time = MediaItemsDataSource.this.getLong(MediaItemsDataSource.this.cursor, "date_modified");
                        String str = hJProductContentEntity.path;
                        if (!(str == null || str.length() == 0)) {
                            if (hJProductContentEntity.isVideo()) {
                                MediaItemsDataSource mediaItemsDataSource = MediaItemsDataSource.this;
                                hJProductContentEntity.duration = mediaItemsDataSource.getLong(mediaItemsDataSource.cursor, "duration");
                                if (MediaItemsDataSource.this.set.isAllMedia()) {
                                    arrayList2.add(hJProductContentEntity);
                                }
                            } else if ((hJProductContentEntity.width == 0 || hJProductContentEntity.height == 0) && !hJProductContentEntity.isUriPath()) {
                                int[] imageWidthHeight = PBitmapUtils.getImageWidthHeight(hJProductContentEntity.path);
                                hJProductContentEntity.width = imageWidthHeight[0];
                                hJProductContentEntity.height = imageWidthHeight[1];
                            }
                            arrayList.add(hJProductContentEntity);
                            if (MediaItemsDataSource.this.preloadProvider != null && arrayList.size() == MediaItemsDataSource.this.preloadSize) {
                                MediaItemsDataSource.this.notifyPreloadItem(fragmentActivity, arrayList);
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    if (fragmentActivity.isDestroyed() || MediaItemsDataSource.this.cursor.isClosed()) {
                        break;
                    }
                } while (MediaItemsDataSource.this.cursor.moveToNext());
            }
            ImageSet imageSet = null;
            if (arrayList2.size() > 0) {
                imageSet = new ImageSet();
                imageSet.id = "-2";
                imageSet.coverPath = arrayList2.get(0).path;
                imageSet.cover = arrayList2.get(0);
                imageSet.count = arrayList2.size();
                imageSet.imageItems = arrayList2;
                imageSet.name = fragmentActivity.getString(R.string.fq_hj_str_folder_item_video);
            }
            MediaItemsDataSource.this.notifyMediaItem(fragmentActivity, arrayList, imageSet);
        }
    };

    /* loaded from: classes12.dex */
    public interface MediaItemPreloadProvider {
        void providerMediaItems(ArrayList<HJProductContentEntity> arrayList);
    }

    /* loaded from: classes12.dex */
    public interface MediaItemProvider {
        void providerMediaItems(ArrayList<HJProductContentEntity> arrayList, ImageSet imageSet);
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(@NonNull Loader<Cursor> loader) {
    }

    public MediaItemsDataSource setMimeTypeSet(Set<MimeType> set) {
        this.mimeTypeSet = set;
        return this;
    }

    public MediaItemsDataSource preloadSize(int i) {
        this.preloadSize = i;
        return this;
    }

    public void loadMediaItems(MediaItemProvider mediaItemProvider) {
        this.mediaItemProvider = mediaItemProvider;
        this.mLoaderManager.initLoader(2, null, this);
    }

    public static MediaItemsDataSource create(FragmentActivity fragmentActivity, ImageSet imageSet) {
        return new MediaItemsDataSource(fragmentActivity, imageSet);
    }

    private MediaItemsDataSource(FragmentActivity fragmentActivity, ImageSet imageSet) {
        this.set = imageSet;
        this.mContext = new WeakReference<>(fragmentActivity);
        this.mLoaderManager = LoaderManager.getInstance(this.mContext.get());
    }

    @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
    @NonNull
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        FragmentActivity fragmentActivity = this.mContext.get();
        if (fragmentActivity == null) {
            return null;
        }
        return MediaItemsLoader.newInstance(fragmentActivity, this.set, this.mimeTypeSet);
    }

    public void onLoadFinished(@NonNull Loader<Cursor> loader, Cursor cursor) {
        boolean z = true;
        boolean z2 = this.mContext.get() == null;
        if (cursor != null) {
            z = false;
        }
        if ((!z2 && !z) && !cursor.isClosed()) {
            this.cursor = cursor;
            Thread thread = this.thread;
            if (thread == null || !thread.isAlive()) {
                this.thread = new Thread(this.runnable);
                this.thread.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyPreloadItem(final FragmentActivity fragmentActivity, final ArrayList<HJProductContentEntity> arrayList) {
        fragmentActivity.runOnUiThread(new Runnable() { // from class: com.slzhibo.library.utils.picker.MediaItemsDataSource.2
            @Override // java.lang.Runnable
            public void run() {
                if (!fragmentActivity.isDestroyed()) {
                    MediaItemsDataSource.this.preloadProvider.providerMediaItems(arrayList);
                    MediaItemsDataSource.this.preloadProvider = null;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediaItem(final FragmentActivity fragmentActivity, final ArrayList<HJProductContentEntity> arrayList, final ImageSet imageSet) {
        fragmentActivity.runOnUiThread(new Runnable() { // from class: com.slzhibo.library.utils.picker.MediaItemsDataSource.3
            @Override // java.lang.Runnable
            public void run() {
                if (!fragmentActivity.isDestroyed()) {
                    if (MediaItemsDataSource.this.mediaItemProvider != null) {
                        MediaItemsDataSource.this.mediaItemProvider.providerMediaItems(arrayList, imageSet);
                    }
                    if (MediaItemsDataSource.this.mLoaderManager != null) {
                        MediaItemsDataSource.this.mLoaderManager.destroyLoader(2);
                    }
                }
            }
        });
    }

    public void setPreloadProvider(MediaItemPreloadProvider mediaItemPreloadProvider) {
        this.preloadProvider = mediaItemPreloadProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getLong(Cursor cursor, String str) {
        int hasColumn = hasColumn(cursor, str);
        if (hasColumn != -1) {
            return cursor.getLong(hasColumn);
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getInt(Cursor cursor, String str) {
        int hasColumn = hasColumn(cursor, str);
        if (hasColumn != -1) {
            return cursor.getInt(hasColumn);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getString(Cursor cursor, String str) {
        int hasColumn = hasColumn(cursor, str);
        return hasColumn != -1 ? cursor.getString(hasColumn) : "";
    }

    private int hasColumn(Cursor cursor, String str) {
        try {
            return cursor.getColumnIndexOrThrow(str);
        } catch (Exception unused) {
            return -1;
        }
    }
}
