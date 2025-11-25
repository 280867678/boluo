package com.slzhibo.library.utils;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
//import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.util.Log;

import androidx.annotation.NonNull;

import com.blankj.utilcode.util.Utils;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Method;

public final class UriUtils {
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0175 A[Catch:{ Exception -> 0x01ca }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0176 A[Catch:{ Exception -> 0x01ca }] */
    public static File uri2File(@NonNull Uri uri) {
        Uri uri2;
        boolean z;
        Log.d("UriUtils", uri.toString());
        String authority = uri.getAuthority();
        String scheme = uri.getScheme();
        String path = uri.getPath();
        if (Build.VERSION.SDK_INT >= 24 && path != null && path.startsWith("/external/")) {
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + path.replace("/external", ""));
            if (file.exists()) {
                Log.d("UriUtils", uri + " -> /external");
                return file;
            }
        }
        if ("file".equals(scheme)) {
            if (path != null) {
                return new File(path);
            }
            Log.d("UriUtils", uri + " parse failed. -> 0");
            return null;
        } else if (Build.VERSION.SDK_INT < 19 || !DocumentsContract.isDocumentUri(Utils.getApp(), uri)) {
            if ("content".equals(scheme)) {
                return getFileFromUri(uri, "2");
            }
            Log.d("UriUtils", uri + " parse failed. -> 3");
            return null;
        } else if ("com.android.externalstorage.documents".equals(authority)) {
            String[] split = DocumentsContract.getDocumentId(uri).split(":");
            String str = split[0];
            if ("primary".equalsIgnoreCase(str)) {
                return new File(Environment.getExternalStorageDirectory() + "/" + split[1]);
            }
            StorageManager storageManager = (StorageManager) Utils.getApp().getSystemService(Context.STORAGE_SERVICE);
            try {
                Class<?> cls = Class.forName("android.os.storage.StorageVolume");
                Method method = storageManager.getClass().getMethod("getVolumeList");
                Method method2 = cls.getMethod("getUuid");
                Method method3 = cls.getMethod("getState");
                Method method4 = cls.getMethod("getPath");
                Method method5 = cls.getMethod("isPrimary");
                Method method6 = cls.getMethod("isEmulated");
                Object invoke = method.invoke(storageManager);
                int length = Array.getLength(invoke);
                int i = 0;
                while (i < length) {
                    Object obj = Array.get(invoke, i);
                    if (!"mounted".equals(method3.invoke(obj))) {
                        if (!"mounted_ro".equals(method3.invoke(obj))) {
                            z = false;
                            if (!z) {
                                if (!((Boolean) method5.invoke(obj, new Object[0])).booleanValue() || !((Boolean) method6.invoke(obj, new Object[0])).booleanValue()) {
                                    String str2 = (String) method2.invoke(obj, new Object[0]);
                                    if (str2 != null && str2.equals(str)) {
                                        return new File(method4.invoke(obj) + "/" + split[1]);
                                    }
                                }
                            }
                            i++;
                            invoke = invoke;
                        }
                    }
                    z = true;
                    if (!z) {
                    }
                    i++;
                    invoke = invoke;
                }
            } catch (Exception e) {
                Log.d("UriUtils", uri + " parse failed. " + e + " -> 1_0");
            }
            Log.d("UriUtils", uri + " parse failed. -> 1_0");
            return null;
        } else if ("com.android.providers.downloads.documents".equals(authority)) {
            String documentId = DocumentsContract.getDocumentId(uri);
            if (!TextUtils.isEmpty(documentId)) {
                try {
                    return getFileFromUri(ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), "1_1");
                } catch (NumberFormatException unused) {
                    if (documentId.startsWith("raw:")) {
                        return new File(documentId.substring(4));
                    }
                }
            }
            Log.d("UriUtils", uri + " parse failed. -> 1_1");
            return null;
        } else if ("com.android.providers.media.documents".equals(authority)) {
            String[] split2 = DocumentsContract.getDocumentId(uri).split(":");
            String str3 = split2[0];
            if ("image".equals(str3)) {
                uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            } else if ("video".equals(str3)) {
                uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            } else if ("audio".equals(str3)) {
                uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            } else {
                Log.d("UriUtils", uri + " parse failed. -> 1_2");
                return null;
            }
            return getFileFromUri(uri2, "_id=?", new String[]{split2[1]}, "1_2");
        } else if ("content".equals(scheme)) {
            return getFileFromUri(uri, "1_3");
        } else {
            Log.d("UriUtils", uri + " parse failed. -> 1_4");
            return null;
        }
    }

    private static File getFileFromUri(Uri uri, String str) {
        return getFileFromUri(uri, null, null, str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x009d, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        android.util.Log.d("UriUtils", r7.toString() + " parse failed. -> " + r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00be, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00bf, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00c2, code lost:
        throw r7;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x009f */
    private static File getFileFromUri(Uri uri, String str, String[] strArr, String str2) {
        Cursor query = Utils.getApp().getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
        if (query == null) {
            Log.d("UriUtils", uri.toString() + " parse failed(cursor is null). -> " + str2);
            return null;
        } else if (query.moveToFirst()) {
            int columnIndex = query.getColumnIndex("_data");
            if (columnIndex > -1) {
                File file = new File(query.getString(columnIndex));
                query.close();
                return file;
            }
            Log.d("UriUtils", uri.toString() + " parse failed(columnIndex: " + columnIndex + " is wrong). -> " + str2);
            query.close();
            return null;
        } else {
            Log.d("UriUtils", uri.toString() + " parse failed(moveToFirst return false). -> " + str2);
            query.close();
            return null;
        }
    }
}
