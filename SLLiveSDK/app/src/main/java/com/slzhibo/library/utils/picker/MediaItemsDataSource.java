package com.slzhibo.library.utils.picker;

import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.v4.app.FragmentActivity;
//import android.support.v4.app.LoaderManager;
//import android.support.v4.content.Loader;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;

import com.j256.ormlite.field.FieldType;
import com.slzhibo.library.R;
import com.slzhibo.library.model.HJProductContentEntity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;

public class MediaItemsDataSource implements LoaderManager.LoaderCallbacks<Cursor> {
    private Cursor cursor;
    private final WeakReference<FragmentActivity> mContext;
    private final LoaderManager mLoaderManager;
    private MediaItemProvider mediaItemProvider;
    private Set<MimeType> mimeTypeSet = MimeType.ofAll();
    private MediaItemPreloadProvider preloadProvider;
    private final int preloadSize = 40;
    private final Runnable runnable = new Runnable() {
        /* class com.slzhibo.library.utils.picker.MediaItemsDataSource.AnonymousClass1 */

        public void run() {
            FragmentActivity fragmentActivity = (FragmentActivity) MediaItemsDataSource.this.mContext.get();
            ArrayList arrayList = new ArrayList();
            ArrayList<HJProductContentEntity> arrayList2 = new ArrayList<>();
            if (!fragmentActivity.isDestroyed() && !MediaItemsDataSource.this.cursor.isClosed() && MediaItemsDataSource.this.cursor.moveToFirst()) {
                do {
                    HJProductContentEntity hJProductContentEntity = new HJProductContentEntity();
                    try {
                        hJProductContentEntity.cursor_id = MediaItemsDataSource.this.getLong(MediaItemsDataSource.this.cursor, FieldType.FOREIGN_ID_FIELD_SUFFIX);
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
    private final ImageSet set;
    private Thread thread;

    public interface MediaItemPreloadProvider {
        void providerMediaItems(ArrayList<HJProductContentEntity> arrayList);
    }

    public interface MediaItemProvider {
        void providerMediaItems(ArrayList<HJProductContentEntity> arrayList, ImageSet imageSet);
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(@NonNull Loader<Cursor> loader) {
    }

    public MediaItemsDataSource setMimeTypeSet(Set<MimeType> set2) {
        this.mimeTypeSet = set2;
        return this;
    }

    public void loadMediaItems(MediaItemProvider mediaItemProvider2) {
        this.mediaItemProvider = mediaItemProvider2;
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

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    @NonNull
    public Loader<Cursor> onCreateLoader(int i, Bundle bundle) {
        FragmentActivity fragmentActivity = this.mContext.get();
        if (fragmentActivity == null) {
            return null;
        }
        return MediaItemsLoader.newInstance(fragmentActivity, this.set, this.mimeTypeSet);
    }

    public void onLoadFinished(@NonNull Loader<Cursor> loader, Cursor cursor2) {
        boolean z = true;
        boolean z2 = this.mContext.get() == null;
        if (cursor2 != null) {
            z = false;
        }
        if ((!z2 && !z) && !cursor2.isClosed()) {
            this.cursor = cursor2;
            Thread thread2 = this.thread;
            if (thread2 == null || !thread2.isAlive()) {
                this.thread = new Thread(this.runnable);
                this.thread.start();
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void notifyPreloadItem(final FragmentActivity fragmentActivity, final ArrayList<HJProductContentEntity> arrayList) {
        fragmentActivity.runOnUiThread(new Runnable() {
            /* class com.slzhibo.library.utils.picker.MediaItemsDataSource.AnonymousClass2 */

            public void run() {
                if (!fragmentActivity.isDestroyed()) {
                    MediaItemsDataSource.this.preloadProvider.providerMediaItems(arrayList);
                    MediaItemsDataSource.this.preloadProvider = null;
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void notifyMediaItem(final FragmentActivity fragmentActivity, final ArrayList<HJProductContentEntity> arrayList, final ImageSet imageSet) {
        fragmentActivity.runOnUiThread(new Runnable() {
            /* class com.slzhibo.library.utils.picker.MediaItemsDataSource.AnonymousClass3 */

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

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private long getLong(Cursor cursor2, String str) {
        int hasColumn = hasColumn(cursor2, str);
        if (hasColumn != -1) {
            return cursor2.getLong(hasColumn);
        }
        return 0;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int getInt(Cursor cursor2, String str) {
        int hasColumn = hasColumn(cursor2, str);
        if (hasColumn != -1) {
            return cursor2.getInt(hasColumn);
        }
        return 0;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private String getString(Cursor cursor2, String str) {
        int hasColumn = hasColumn(cursor2, str);
        return hasColumn != -1 ? cursor2.getString(hasColumn) : "";
    }

    private int hasColumn(Cursor cursor2, String str) {
        try {
            return cursor2.getColumnIndexOrThrow(str);
        } catch (Exception unused) {
            return -1;
        }
    }
}
