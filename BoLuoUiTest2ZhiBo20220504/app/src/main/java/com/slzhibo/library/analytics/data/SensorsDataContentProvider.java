package com.slzhibo.library.analytics.data;

import android.content.ContentProvider;
import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.OperationApplicationException;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;

import com.lzy.okgo.cache.CacheEntity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

import com.slzhibo.library.analytics.data.persistent.PersistentAppEndData;
import com.slzhibo.library.analytics.data.persistent.PersistentAppPaused;
import com.slzhibo.library.analytics.data.persistent.PersistentAppStartTime;
import com.slzhibo.library.analytics.data.persistent.PersistentSessionIntervalTime;

/* loaded from: classes2.dex */
public class SensorsDataContentProvider extends ContentProvider {

    /* renamed from: j */
    public static UriMatcher f4587j = new UriMatcher(-1);

    /* renamed from: k */
    public static String f4588k;

    /* renamed from: b */
    public SensorsDataDBHelper f4589b;

    /* renamed from: c */
    public ContentResolver f4590c;

    /* renamed from: d */
    public PersistentAppStartTime f4591d;

    /* renamed from: e */
    public PersistentAppEndData f4592e;

    /* renamed from: f */
    public PersistentAppPaused f4593f;

    /* renamed from: g */
    public PersistentSessionIntervalTime f4594g;

    /* renamed from: h */
    public boolean f4595h = true;

    /* renamed from: i */
    public int f4596i = 0;

    /* renamed from: a */
    public final void m18439a(int i, Uri uri, ContentValues contentValues) {
        if (i == 2) {
            this.f4596i = contentValues.getAsInteger("activity_started_count").intValue();
        } else if (i == 3) {
            this.f4591d.m4458a(contentValues.getAsLong("app_start_time"));
        } else if (i == 4) {
            this.f4592e.m4458a(contentValues.getAsString("app_end_data"));
        } else if (i == 5) {
            this.f4593f.m4458a(contentValues.getAsLong("app_end_time"));
        } else if (i == 6) {
            this.f4594g.m4458a(contentValues.getAsInteger("session_interval_time"));
            this.f4590c.notifyChange(uri, null);
        }
    }

    @Override // android.content.ContentProvider
    public ContentProviderResult[] applyBatch(String str, ArrayList<ContentProviderOperation> arrayList) throws OperationApplicationException {
        SQLiteDatabase writableDatabase = this.f4589b.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            ContentProviderResult[] applyBatch = super.applyBatch(arrayList);
            writableDatabase.setTransactionSuccessful();
            return applyBatch;
        } finally {
            if (writableDatabase != null) {
                writableDatabase.endTransaction();
            }
        }
    }

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        if (!this.f4595h) {
            return 0;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabase = this.f4589b.getWritableDatabase();
                sQLiteDatabase.beginTransaction();
                int length = contentValuesArr.length;
                for (ContentValues contentValues : contentValuesArr) {
                    insert(uri, contentValues);
                }
                sQLiteDatabase.setTransactionSuccessful();
                return length;
            } catch (SQLiteException unused) {
                this.f4595h = false;
                return 0;
            }
        } finally {
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        int i = 0;
        if (!this.f4595h) {
            return 0;
        }
        try {
            if (1 == f4587j.match(uri)) {
                try {
                    i = this.f4589b.getWritableDatabase().delete("events", str, strArr);
                } catch (SQLiteException unused) {
                    this.f4595h = false;
                }
            }
        } catch (Exception unused2) {
        }
        return i;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (!(!this.f4595h || contentValues == null || contentValues.size() == 0)) {
            try {
                int match = f4587j.match(uri);
                if (match == 1) {
                    try {
                        SQLiteDatabase writableDatabase = this.f4589b.getWritableDatabase();
                        if (contentValues.containsKey(CacheEntity.DATA) && contentValues.containsKey("created_at")) {
                            return ContentUris.withAppendedId(uri, writableDatabase.insert("events", "_id", contentValues));
                        }
                        return uri;
                    } catch (SQLiteException unused) {
                        this.f4595h = false;
                        return uri;
                    }
                } else {
                    m18439a(match, uri, contentValues);
                }
            } catch (Exception unused2) {
            }
        }
        return uri;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        String str;
        Context context = getContext();
        if (context == null) {
            return true;
        }
        try {
            str = context.getApplicationContext().getPackageName();
        } catch (UnsupportedOperationException unused) {
            str = "com.live.sdk.demo";
        }
        f4588k = str + ".SensorsDataContentProvider";
        this.f4590c = context.getContentResolver();
        f4587j.addURI(f4588k, "events", 1);
        f4587j.addURI(f4588k, "activity_started_count", 2);
        f4587j.addURI(f4588k, "app_start_time", 3);
        f4587j.addURI(f4588k, "app_end_data", 4);
        f4587j.addURI(f4588k, "app_end_time", 5);
        f4587j.addURI(f4588k, "session_interval_time", 6);
        f4587j.addURI(f4588k, "events_login_id", 7);
        this.f4589b = new SensorsDataDBHelper(context);
        try {
            if (context.getDatabasePath(str).exists()) {
                JSONArray a = new OldBDatabaseHelper(context, str).m4466a();
                for (int i = 0; i < a.length(); i++) {
                    JSONObject jSONObject = a.getJSONObject(i);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(CacheEntity.DATA, jSONObject.getString(CacheEntity.DATA));
                    contentValues.put("created_at", jSONObject.getString("created_at"));
                    try {
                        this.f4589b.getWritableDatabase().insert("events", "_id", contentValues);
                    } catch (SQLiteException unused2) {
                        this.f4595h = false;
                    }
                }
            }
            if (this.f4595h) {
                context.deleteDatabase(str);
            }
        } catch (Exception unused3) {
        }
        PersistentLoader.m4465a(context);
        this.f4592e = (PersistentAppEndData) PersistentLoader.m4464a("app_end_data");
        this.f4591d = (PersistentAppStartTime) PersistentLoader.m4464a("app_start_time");
        this.f4593f = (PersistentAppPaused) PersistentLoader.m4464a("app_end_time");
        this.f4594g = (PersistentSessionIntervalTime) PersistentLoader.m4464a("session_interval_time");
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor query;
        if (!this.f4595h) {
            return null;
        }
        try {
            int match = f4587j.match(uri);
            if (match == 1) {
                try {
                    query = this.f4589b.getWritableDatabase().query("events", strArr, str, strArr2, null, null, str2);
                } catch (SQLiteException unused) {
                    this.f4595h = false;
                    return null;
                }
            } else {
                query = m18440a(match);
            }
            return query;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    /* renamed from: a */
    public final Cursor m18440a(int i) {
        String str;
        Object obj = null;
        if (i == 2) {
            obj = Integer.valueOf(this.f4596i);
            str = "activity_started_count";
        } else if (i == 3) {
            obj = this.f4591d.m4459a();
            str = "app_start_time";
        } else if (i == 4) {
            obj = this.f4592e.m4459a();
            str = "app_end_data";
        } else if (i == 5) {
            obj = this.f4593f.m4459a();
            str = "app_end_time";
        } else if (i != 6) {
            str = null;
        } else {
            obj = this.f4594g.m4459a();
            str = "session_interval_time";
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{str});
        matrixCursor.addRow(new Object[]{obj});
        return matrixCursor;
    }
}
