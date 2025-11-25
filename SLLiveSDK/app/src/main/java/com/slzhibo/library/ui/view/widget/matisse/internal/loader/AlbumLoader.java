package com.slzhibo.library.ui.view.widget.matisse.internal.loader;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
//import androidx.core.content.CursorLoader;
import androidx.loader.content.CursorLoader;

import com.j256.ormlite.field.FieldType;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import com.slzhibo.library.utils.picker.MimeType;
import java.util.HashMap;
import java.util.HashSet;

public class AlbumLoader extends CursorLoader {
    private static final String[] COLUMNS = {FieldType.FOREIGN_ID_FIELD_SUFFIX, "bucket_id", "bucket_display_name", "mime_type", "uri", com.gen.mh.webapp_extensions.matisse.internal.loader.AlbumLoader.COLUMN_COUNT};
    private static final String[] PROJECTION = {FieldType.FOREIGN_ID_FIELD_SUFFIX, "bucket_id", "bucket_display_name", "mime_type", "COUNT(*) AS count"};
    private static final String[] PROJECTION_29 = {FieldType.FOREIGN_ID_FIELD_SUFFIX, "bucket_id", "bucket_display_name", "mime_type"};
    private static final Uri QUERY_URI = MediaStore.Files.getContentUri("external");
    private static final String[] SELECTION_ARGS = {String.valueOf(1), String.valueOf(3)};

    private static boolean beforeAndroidTen() {
        return true;
    }

    @Override // android.support.v4.content.Loader
    public void onContentChanged() {
    }

    private static String[] getSelectionArgsForSingleMediaType(int i) {
        return new String[]{String.valueOf(i)};
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    private AlbumLoader(Context context, String str, String[] strArr) {
        super(context, QUERY_URI, beforeAndroidTen() ? PROJECTION : PROJECTION_29, str, strArr, "datetaken DESC");
    }

    public static CursorLoader newInstance(Context context) {
        String[] strArr;
        String str = "media_type=? AND _size>0) GROUP BY (bucket_id";
        if (SelectionSpec.getInstance().onlyShowImages()) {
            if (!beforeAndroidTen()) {
                str = "media_type=? AND _size>0";
            }
            strArr = getSelectionArgsForSingleMediaType(1);
        } else if (SelectionSpec.getInstance().onlyShowVideos()) {
            if (!beforeAndroidTen()) {
                str = "media_type=? AND _size>0";
            }
            strArr = getSelectionArgsForSingleMediaType(3);
        } else {
            str = beforeAndroidTen() ? "(media_type=? OR media_type=?) AND _size>0) GROUP BY (bucket_id" : "(media_type=? OR media_type=?) AND _size>0";
            strArr = SELECTION_ARGS;
        }
        return new AlbumLoader(context, str, strArr);
    }

    @Override // android.support.v4.content.AsyncTaskLoader, android.support.v4.content.CursorLoader, android.support.v4.content.CursorLoader
    public Cursor loadInBackground() {
        Uri uri;
        int i;
        long j;
        int i2;
        Uri uri2;
        String str;
        Cursor loadInBackground = super.loadInBackground();
        MatrixCursor matrixCursor = new MatrixCursor(COLUMNS);
        if (beforeAndroidTen()) {
            MatrixCursor matrixCursor2 = new MatrixCursor(COLUMNS);
            if (loadInBackground != null) {
                i2 = 0;
                while (loadInBackground.moveToNext()) {
                    @SuppressLint("Range") long j2 = loadInBackground.getLong(loadInBackground.getColumnIndex(FieldType.FOREIGN_ID_FIELD_SUFFIX));
                    @SuppressLint("Range") long j3 = loadInBackground.getLong(loadInBackground.getColumnIndex("bucket_id"));
                    @SuppressLint("Range") String string = loadInBackground.getString(loadInBackground.getColumnIndex("bucket_display_name"));
                    @SuppressLint("Range") String string2 = loadInBackground.getString(loadInBackground.getColumnIndex("mime_type"));
                    Uri uri3 = getUri(loadInBackground);
                    @SuppressLint("Range") int i3 = loadInBackground.getInt(loadInBackground.getColumnIndex(com.gen.mh.webapp_extensions.matisse.internal.loader.AlbumLoader.COLUMN_COUNT));
                    matrixCursor2.addRow(new String[]{Long.toString(j2), Long.toString(j3), string, string2, uri3.toString(), String.valueOf(i3)});
                    i2 += i3;
                }
                uri2 = loadInBackground.moveToFirst() ? getUri(loadInBackground) : null;
            } else {
                uri2 = null;
                i2 = 0;
            }
            String[] strArr = new String[6];
            String str2 = Album.ALBUM_ID_ALL;
            strArr[0] = str2;
            strArr[1] = str2;
            strArr[2] = com.gen.mh.webapp_extensions.matisse.internal.entity.Album.ALBUM_NAME_ALL;
            strArr[3] = null;
            if (uri2 == null) {
                str = null;
            } else {
                str = uri2.toString();
            }
            strArr[4] = str;
            strArr[5] = String.valueOf(i2);
            matrixCursor.addRow(strArr);
            return new MergeCursor(new Cursor[]{matrixCursor, matrixCursor2});
        }
        HashMap hashMap = new HashMap();
        if (loadInBackground != null) {
            while (loadInBackground.moveToNext()) {
                @SuppressLint("Range") long j4 = loadInBackground.getLong(loadInBackground.getColumnIndex("bucket_id"));
                Long l = (Long) hashMap.get(Long.valueOf(j4));
                if (l == null) {
                    j = 1L;
                } else {
                    j = Long.valueOf(l.longValue() + 1);
                }
                hashMap.put(Long.valueOf(j4), j);
            }
        }
        MatrixCursor matrixCursor3 = new MatrixCursor(COLUMNS);
        if (loadInBackground == null || !loadInBackground.moveToFirst()) {
            i = 0;
            uri = null;
        } else {
            uri = getUri(loadInBackground);
            HashSet hashSet = new HashSet();
            i = 0;
            while (true) {
                @SuppressLint("Range") long j5 = loadInBackground.getLong(loadInBackground.getColumnIndex("bucket_id"));
                if (!hashSet.contains(Long.valueOf(j5))) {
                    @SuppressLint("Range") long j6 = loadInBackground.getLong(loadInBackground.getColumnIndex(FieldType.FOREIGN_ID_FIELD_SUFFIX));
                    @SuppressLint("Range") String string3 = loadInBackground.getString(loadInBackground.getColumnIndex("bucket_display_name"));
                    @SuppressLint("Range") String string4 = loadInBackground.getString(loadInBackground.getColumnIndex("mime_type"));
                    Uri uri4 = getUri(loadInBackground);
                    long longValue = ((Long) hashMap.get(Long.valueOf(j5))).longValue();
                    matrixCursor3.addRow(new String[]{Long.toString(j6), Long.toString(j5), string3, string4, uri4.toString(), String.valueOf(longValue)});
                    hashSet.add(Long.valueOf(j5));
                    i = (int) (((long) i) + longValue);
                }
                if (!loadInBackground.moveToNext()) {
                    break;
                }
            }
        }
        String[] strArr2 = new String[6];
        String str3 = Album.ALBUM_ID_ALL;
        strArr2[0] = str3;
        strArr2[1] = str3;
        strArr2[2] = com.gen.mh.webapp_extensions.matisse.internal.entity.Album.ALBUM_NAME_ALL;
        String str4 = null;
        strArr2[3] = null;
        if (uri != null) {
            str4 = uri.toString();
        }
        strArr2[4] = str4;
        strArr2[5] = String.valueOf(i);
        matrixCursor.addRow(strArr2);
        return new MergeCursor(new Cursor[]{matrixCursor, matrixCursor3});
    }

    private static Uri getUri(Cursor cursor) {
        Uri uri;
        @SuppressLint("Range") long j = cursor.getLong(cursor.getColumnIndex(FieldType.FOREIGN_ID_FIELD_SUFFIX));
        @SuppressLint("Range") String string = cursor.getString(cursor.getColumnIndex("mime_type"));
        if (MimeType.isImage(string)) {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (MimeType.isVideo(string)) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MediaStore.Files.getContentUri("external");
        }
        return ContentUris.withAppendedId(uri, j);
    }
}
