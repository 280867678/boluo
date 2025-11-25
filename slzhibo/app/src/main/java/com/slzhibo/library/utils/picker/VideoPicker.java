package com.slzhibo.library.utils.picker;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.utils.picker.MediaItemsDataSource;
import java.util.Set;

/* loaded from: classes12.dex */
public class VideoPicker {
    public static String DEFAULT_FILE_NAME = "imagePicker";
    private static final String[] PROJECTION = {TransferTable.COLUMN_ID, "_data", "_display_name", "width", "height", "mime_type", "_size", "duration", "date_modified"};

    public static void provideAllMediaItems(FragmentActivity fragmentActivity, Set<MimeType> set, MediaItemsDataSource.MediaItemProvider mediaItemProvider) {
        ImageSet imageSet = new ImageSet();
        imageSet.id = "-1";
        provideMediaItemsFromSet(fragmentActivity, imageSet, set, mediaItemProvider);
    }

    public static void provideMediaItemsFromSet(FragmentActivity fragmentActivity, ImageSet imageSet, Set<MimeType> set, MediaItemsDataSource.MediaItemProvider mediaItemProvider) {
        MediaItemsDataSource.create(fragmentActivity, imageSet).setMimeTypeSet(set).loadMediaItems(mediaItemProvider);
    }

    public static HJProductContentEntity getLocalFileInfo(Context context, Uri uri) {
        Cursor query = context.getContentResolver().query(uri, PROJECTION, null, null, null);
        try {
            if (!query.isClosed() && query.moveToFirst()) {
                HJProductContentEntity hJProductContentEntity = new HJProductContentEntity();
                hJProductContentEntity.cursor_id = getLong(query, TransferTable.COLUMN_ID);
                hJProductContentEntity.fileSize = getLong(query, "_size");
                hJProductContentEntity.displayName = getString(query, "_display_name");
                hJProductContentEntity.path = getString(query, "_data");
                if (query != null) {
                    query.close();
                }
                return hJProductContentEntity;
            } else if (query == null) {
                return null;
            } else {
                query.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (query != null) {
                    try {
                        query.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    private static long getLong(Cursor cursor, String str) {
        int hasColumn = hasColumn(cursor, str);
        if (hasColumn != -1) {
            return cursor.getLong(hasColumn);
        }
        return 0L;
    }

    private static String getString(Cursor cursor, String str) {
        int hasColumn = hasColumn(cursor, str);
        return hasColumn != -1 ? cursor.getString(hasColumn) : "";
    }

    private static int hasColumn(Cursor cursor, String str) {
        try {
            return cursor.getColumnIndexOrThrow(str);
        } catch (Exception unused) {
            return -1;
        }
    }
}
