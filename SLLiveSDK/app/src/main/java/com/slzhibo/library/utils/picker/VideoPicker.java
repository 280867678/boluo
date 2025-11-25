package com.slzhibo.library.utils.picker;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
//import android.support.v4.app.FragmentActivity;
import androidx.fragment.app.FragmentActivity;

import com.j256.ormlite.field.FieldType;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.utils.picker.MediaItemsDataSource;
import java.util.Set;

public class VideoPicker {
    private static final String[] PROJECTION = {FieldType.FOREIGN_ID_FIELD_SUFFIX, "_data", "_display_name", "width", "height", "mime_type", "_size", "duration", "date_modified"};

    public static void provideAllMediaItems(FragmentActivity fragmentActivity, Set<MimeType> set, MediaItemsDataSource.MediaItemProvider mediaItemProvider) {
        ImageSet imageSet = new ImageSet();
        imageSet.id = ImageSet.ID_ALL_MEDIA;
        provideMediaItemsFromSet(fragmentActivity, imageSet, set, mediaItemProvider);
    }

    public static void provideMediaItemsFromSet(FragmentActivity fragmentActivity, ImageSet imageSet, Set<MimeType> set, MediaItemsDataSource.MediaItemProvider mediaItemProvider) {
        MediaItemsDataSource.create(fragmentActivity, imageSet).setMimeTypeSet(set).loadMediaItems(mediaItemProvider);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0052, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0053, code lost:
        if (r6 != null) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0059, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005a, code lost:
        r7.addSuppressed(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005d, code lost:
        throw r0;
     */
    public static HJProductContentEntity getLocalFileInfo(Context context, Uri uri) {
        Cursor query = context.getContentResolver().query(uri, PROJECTION, null, null, null);
        if (!query.isClosed() && query.moveToFirst()) {
            HJProductContentEntity hJProductContentEntity = new HJProductContentEntity();
            hJProductContentEntity.cursor_id = getLong(query, FieldType.FOREIGN_ID_FIELD_SUFFIX);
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
    }

    private static long getLong(Cursor cursor, String str) {
        int hasColumn = hasColumn(cursor, str);
        if (hasColumn != -1) {
            return cursor.getLong(hasColumn);
        }
        return 0;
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
