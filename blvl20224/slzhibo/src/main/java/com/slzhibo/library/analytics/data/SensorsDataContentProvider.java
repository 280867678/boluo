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
import e.t.a.d.v.d;
import e.t.a.d.v.e;
import e.t.a.d.v.g.a;
import e.t.a.d.v.g.b;
import e.t.a.d.v.g.c;
import e.t.a.d.v.g.f;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class SensorsDataContentProvider extends ContentProvider {
    public static UriMatcher j = new UriMatcher(-1);
    public static String k;

    /* renamed from: b  reason: collision with root package name */
    public e f3089b;

    /* renamed from: c  reason: collision with root package name */
    public ContentResolver f3090c;

    /* renamed from: d  reason: collision with root package name */
    public c f3091d;

    /* renamed from: e  reason: collision with root package name */
    public a f3092e;

    /* renamed from: f  reason: collision with root package name */
    public b f3093f;

    /* renamed from: g  reason: collision with root package name */
    public f f3094g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f3095h = true;

    /* renamed from: i  reason: collision with root package name */
    public int f3096i = 0;

    public final void a(int i2, Uri uri, ContentValues contentValues) {
        if (i2 == 2) {
            this.f3096i = contentValues.getAsInteger("activity_started_count").intValue();
        } else if (i2 == 3) {
            this.f3091d.a(contentValues.getAsLong("app_start_time"));
        } else if (i2 == 4) {
            this.f3092e.a(contentValues.getAsString("app_end_data"));
        } else if (i2 == 5) {
            this.f3093f.a(contentValues.getAsLong("app_end_time"));
        } else if (i2 == 6) {
            this.f3094g.a(contentValues.getAsInteger("session_interval_time"));
            this.f3090c.notifyChange(uri, null);
        }
    }

    @Override // android.content.ContentProvider
    public ContentProviderResult[] applyBatch(String str, ArrayList<ContentProviderOperation> arrayList) throws OperationApplicationException {
        SQLiteDatabase writableDatabase = this.f3089b.getWritableDatabase();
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
        if (!this.f3095h) {
            return 0;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabase = this.f3089b.getWritableDatabase();
                sQLiteDatabase.beginTransaction();
                int length = contentValuesArr.length;
                for (ContentValues contentValues : contentValuesArr) {
                    insert(uri, contentValues);
                }
                sQLiteDatabase.setTransactionSuccessful();
                return length;
            } catch (SQLiteException unused) {
                this.f3095h = false;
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
        int i2 = 0;
        if (!this.f3095h) {
            return 0;
        }
        try {
            if (1 == j.match(uri)) {
                try {
                    i2 = this.f3089b.getWritableDatabase().delete("events", str, strArr);
                } catch (SQLiteException unused) {
                    this.f3095h = false;
                }
            }
        } catch (Exception unused2) {
        }
        return i2;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (!(!this.f3095h || contentValues == null || contentValues.size() == 0)) {
            try {
                int match = j.match(uri);
                if (match == 1) {
                    try {
                        SQLiteDatabase writableDatabase = this.f3089b.getWritableDatabase();
                        if (contentValues.containsKey(CacheEntity.DATA) && contentValues.containsKey("created_at")) {
                            return ContentUris.withAppendedId(uri, writableDatabase.insert("events", "_id", contentValues));
                        }
                        return uri;
                    } catch (SQLiteException unused) {
                        this.f3095h = false;
                        return uri;
                    }
                } else {
                    a(match, uri, contentValues);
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
        k = str + ".SensorsDataContentProvider";
        this.f3090c = context.getContentResolver();
        j.addURI(k, "events", 1);
        j.addURI(k, "activity_started_count", 2);
        j.addURI(k, "app_start_time", 3);
        j.addURI(k, "app_end_data", 4);
        j.addURI(k, "app_end_time", 5);
        j.addURI(k, "session_interval_time", 6);
        j.addURI(k, "events_login_id", 7);
        this.f3089b = new e(context);
        try {
            if (context.getDatabasePath(str).exists()) {
                JSONArray a2 = new e.t.a.d.v.c(context, str).a();
                for (int i2 = 0; i2 < a2.length(); i2++) {
                    JSONObject jSONObject = a2.getJSONObject(i2);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(CacheEntity.DATA, jSONObject.getString(CacheEntity.DATA));
                    contentValues.put("created_at", jSONObject.getString("created_at"));
                    try {
                        this.f3089b.getWritableDatabase().insert("events", "_id", contentValues);
                    } catch (SQLiteException unused2) {
                        this.f3095h = false;
                    }
                }
            }
            if (this.f3095h) {
                context.deleteDatabase(str);
            }
        } catch (Exception unused3) {
        }
        d.a(context);
        this.f3092e = (a) d.a("app_end_data");
        this.f3091d = (c) d.a("app_start_time");
        this.f3093f = (b) d.a("app_end_time");
        this.f3094g = (f) d.a("session_interval_time");
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor query;
        if (!this.f3095h) {
            return null;
        }
        try {
            int match = j.match(uri);
            if (match == 1) {
                try {
                    query = this.f3089b.getWritableDatabase().query("events", strArr, str, strArr2, null, null, str2);
                } catch (SQLiteException unused) {
                    this.f3095h = false;
                    return null;
                }
            } else {
                query = a(match);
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

    public final Cursor a(int i2) {
        String str;
        Object obj = null;
        if (i2 == 2) {
            obj = Integer.valueOf(this.f3096i);
            str = "activity_started_count";
        } else if (i2 == 3) {
            obj = this.f3091d.a();
            str = "app_start_time";
        } else if (i2 == 4) {
            obj = this.f3092e.a();
            str = "app_end_data";
        } else if (i2 == 5) {
            obj = this.f3093f.a();
            str = "app_end_time";
        } else if (i2 != 6) {
            str = null;
        } else {
            obj = this.f3094g.a();
            str = "session_interval_time";
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{str});
        matrixCursor.addRow(new Object[]{obj});
        return matrixCursor;
    }
}
