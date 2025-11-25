package com.slzhibo.library.ui.view.widget.matisse.internal.loader;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.support.v4.content.CursorLoader;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.utils.picker.MimeType;
import e.t.a.h.f.k.w.e.a.c;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes2.dex */
public class AlbumLoader extends CursorLoader {

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f5346a = MediaStore.Files.getContentUri("external");

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f5347b = {"_id", "bucket_id", "bucket_display_name", "mime_type", "uri", "count"};

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f5348c = {"_id", "bucket_id", "bucket_display_name", "mime_type", "COUNT(*) AS count"};

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f5349d = {"_id", "bucket_id", "bucket_display_name", "mime_type"};

    /* renamed from: e  reason: collision with root package name */
    public static final String[] f5350e = {String.valueOf(1), String.valueOf(3)};

    public AlbumLoader(Context context, String str, String[] strArr) {
        super(context, f5346a, a() ? f5348c : f5349d, str, strArr, "datetaken DESC");
    }

    public static String[] a(int i2) {
        return new String[]{String.valueOf(i2)};
    }

    @Override // android.support.v4.content.Loader
    public void onContentChanged() {
    }

    public static CursorLoader a(Context context) {
        String[] strArr;
        String str = "media_type=? AND _size>0) GROUP BY (bucket_id";
        if (c.g().b()) {
            if (!a()) {
                str = LocalMediaLoader.SELECTION;
            }
            strArr = a(1);
        } else if (c.g().c()) {
            if (!a()) {
                str = LocalMediaLoader.SELECTION;
            }
            strArr = a(3);
        } else {
            str = a() ? "(media_type=? OR media_type=?) AND _size>0) GROUP BY (bucket_id" : "(media_type=? OR media_type=?) AND _size>0";
            strArr = f5350e;
        }
        return new AlbumLoader(context, str, strArr);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.support.v4.content.CursorLoader, android.support.v4.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        Uri uri;
        int i2;
        long j;
        int i3;
        Uri uri2;
        Cursor loadInBackground = super.loadInBackground();
        MatrixCursor matrixCursor = new MatrixCursor(f5347b);
        if (a()) {
            MatrixCursor matrixCursor2 = new MatrixCursor(f5347b);
            if (loadInBackground != null) {
                i3 = 0;
                while (loadInBackground.moveToNext()) {
                    long j2 = loadInBackground.getLong(loadInBackground.getColumnIndex("_id"));
                    long j3 = loadInBackground.getLong(loadInBackground.getColumnIndex("bucket_id"));
                    String string = loadInBackground.getString(loadInBackground.getColumnIndex("bucket_display_name"));
                    String string2 = loadInBackground.getString(loadInBackground.getColumnIndex("mime_type"));
                    Uri a2 = a(loadInBackground);
                    int i4 = loadInBackground.getInt(loadInBackground.getColumnIndex("count"));
                    matrixCursor2.addRow(new String[]{Long.toString(j2), Long.toString(j3), string, string2, a2.toString(), String.valueOf(i4)});
                    i3 += i4;
                }
                uri2 = loadInBackground.moveToFirst() ? a(loadInBackground) : null;
            } else {
                uri2 = null;
                i3 = 0;
            }
            String[] strArr = new String[6];
            String str = Album.f5336f;
            strArr[0] = str;
            strArr[1] = str;
            strArr[2] = "All";
            strArr[3] = null;
            strArr[4] = uri2 == null ? null : uri2.toString();
            strArr[5] = String.valueOf(i3);
            matrixCursor.addRow(strArr);
            return new MergeCursor(new Cursor[]{matrixCursor, matrixCursor2});
        }
        HashMap hashMap = new HashMap();
        if (loadInBackground != null) {
            while (loadInBackground.moveToNext()) {
                long j4 = loadInBackground.getLong(loadInBackground.getColumnIndex("bucket_id"));
                Long l = (Long) hashMap.get(Long.valueOf(j4));
                if (l == null) {
                    j = 1L;
                } else {
                    j = Long.valueOf(l.longValue() + 1);
                }
                hashMap.put(Long.valueOf(j4), j);
            }
        }
        MatrixCursor matrixCursor3 = new MatrixCursor(f5347b);
        if (loadInBackground == null || !loadInBackground.moveToFirst()) {
            i2 = 0;
            uri = null;
        } else {
            uri = a(loadInBackground);
            HashSet hashSet = new HashSet();
            i2 = 0;
            while (true) {
                long j5 = loadInBackground.getLong(loadInBackground.getColumnIndex("bucket_id"));
                if (!hashSet.contains(Long.valueOf(j5))) {
                    long j6 = loadInBackground.getLong(loadInBackground.getColumnIndex("_id"));
                    String string3 = loadInBackground.getString(loadInBackground.getColumnIndex("bucket_display_name"));
                    String string4 = loadInBackground.getString(loadInBackground.getColumnIndex("mime_type"));
                    Uri a3 = a(loadInBackground);
                    long longValue = ((Long) hashMap.get(Long.valueOf(j5))).longValue();
                    matrixCursor3.addRow(new String[]{Long.toString(j6), Long.toString(j5), string3, string4, a3.toString(), String.valueOf(longValue)});
                    hashSet.add(Long.valueOf(j5));
                    i2 = (int) (i2 + longValue);
                }
                if (!loadInBackground.moveToNext()) {
                    break;
                }
            }
        }
        String[] strArr2 = new String[6];
        String str2 = Album.f5336f;
        strArr2[0] = str2;
        strArr2[1] = str2;
        strArr2[2] = "All";
        String str3 = null;
        strArr2[3] = null;
        if (uri != null) {
            str3 = uri.toString();
        }
        strArr2[4] = str3;
        strArr2[5] = String.valueOf(i2);
        matrixCursor.addRow(strArr2);
        return new MergeCursor(new Cursor[]{matrixCursor, matrixCursor3});
    }

    public static Uri a(Cursor cursor) {
        Uri uri;
        long j = cursor.getLong(cursor.getColumnIndex("_id"));
        String string = cursor.getString(cursor.getColumnIndex("mime_type"));
        if (MimeType.isImage(string)) {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (MimeType.isVideo(string)) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MediaStore.Files.getContentUri("external");
        }
        return ContentUris.withAppendedId(uri, j);
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT < 29;
    }
}
