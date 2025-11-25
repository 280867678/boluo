package com.slzhibo.library.analytics.data;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import com.j256.ormlite.field.FieldType;
import com.slzhibo.library.analytics.data.persistent.PersistentAppEndData;
import com.slzhibo.library.analytics.data.persistent.PersistentAppPaused;
import com.slzhibo.library.analytics.data.persistent.PersistentAppStartTime;
import com.slzhibo.library.analytics.data.persistent.PersistentSessionIntervalTime;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SensorsDataContentProvider extends ContentProvider {
    public static String authority;
    private static UriMatcher uriMatcher = new UriMatcher(-1);
    private ContentResolver contentResolver;
    private SensorsDataDBHelper dbHelper;
    private PersistentAppEndData persistentAppEndData;
    private PersistentAppPaused persistentAppPaused;
    private PersistentAppStartTime persistentAppStartTime;
    private PersistentSessionIntervalTime persistentSessionIntervalTime;
    private boolean isDbWritable = true;
    private int startActivityCount = 0;

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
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
        authority = str + ".SensorsDataContentProvider";
        this.contentResolver = context.getContentResolver();
        uriMatcher.addURI(authority, "events", 1);
        uriMatcher.addURI(authority, "activity_started_count", 2);
        uriMatcher.addURI(authority, "app_start_time", 3);
        uriMatcher.addURI(authority, "app_end_data", 4);
        uriMatcher.addURI(authority, "app_end_time", 5);
        uriMatcher.addURI(authority, "session_interval_time", 6);
        uriMatcher.addURI(authority, "events_login_id", 7);
        this.dbHelper = new SensorsDataDBHelper(context);
        try {
            if (context.getDatabasePath(str).exists()) {
                JSONArray allEvents = new OldBDatabaseHelper(context, str).getAllEvents();
                for (int i = 0; i < allEvents.length(); i++) {
                    JSONObject jSONObject = allEvents.getJSONObject(i);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data", jSONObject.getString("data"));
                    contentValues.put("created_at", jSONObject.getString("created_at"));
                    try {
                        this.dbHelper.getWritableDatabase().insert("events", FieldType.FOREIGN_ID_FIELD_SUFFIX, contentValues);
                    } catch (SQLiteException unused2) {
                        this.isDbWritable = false;
                    }
                }
            }
            if (this.isDbWritable) {
                context.deleteDatabase(str);
            }
        } catch (Exception unused3) {
        }
        PersistentLoader.initLoader(context);
        this.persistentAppEndData = (PersistentAppEndData) PersistentLoader.loadPersistent("app_end_data");
        this.persistentAppStartTime = (PersistentAppStartTime) PersistentLoader.loadPersistent("app_start_time");
        this.persistentAppPaused = (PersistentAppPaused) PersistentLoader.loadPersistent("app_end_time");
        this.persistentSessionIntervalTime = (PersistentSessionIntervalTime) PersistentLoader.loadPersistent("session_interval_time");
        return true;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        int i = 0;
        if (!this.isDbWritable) {
            return 0;
        }
        try {
            if (1 == uriMatcher.match(uri)) {
                try {
                    i = this.dbHelper.getWritableDatabase().delete("events", str, strArr);
                } catch (SQLiteException unused) {
                    this.isDbWritable = false;
                }
            }
        } catch (Exception unused2) {
        }
        return i;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (!(!this.isDbWritable || contentValues == null || contentValues.size() == 0)) {
            try {
                int match = uriMatcher.match(uri);
                if (match == 1) {
                    try {
                        SQLiteDatabase writableDatabase = this.dbHelper.getWritableDatabase();
                        if (contentValues.containsKey("data") && contentValues.containsKey("created_at")) {
                            return ContentUris.withAppendedId(uri, writableDatabase.insert("events", FieldType.FOREIGN_ID_FIELD_SUFFIX, contentValues));
                        }
                        return uri;
                    } catch (SQLiteException unused) {
                        this.isDbWritable = false;
                        return uri;
                    }
                } else {
                    insert(match, uri, contentValues);
                }
            } catch (Exception unused2) {
            }
        }
        return uri;
    }

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        if (!this.isDbWritable) {
            return 0;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabase = this.dbHelper.getWritableDatabase();
                sQLiteDatabase.beginTransaction();
                int length = contentValuesArr.length;
                for (ContentValues contentValues : contentValuesArr) {
                    insert(uri, contentValues);
                }
                sQLiteDatabase.setTransactionSuccessful();
                return length;
            } catch (SQLiteException unused) {
                this.isDbWritable = false;
                return 0;
            }
        } finally {
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor query;
        if (!this.isDbWritable) {
            return null;
        }
        try {
            int match = uriMatcher.match(uri);
            if (match == 1) {
                try {
                    query = this.dbHelper.getWritableDatabase().query("events", strArr, str, strArr2, null, null, str2);
                } catch (SQLiteException unused) {
                    this.isDbWritable = false;
                    return null;
                }
            } else {
                query = query(match);
            }
            return query;
        } catch (Exception unused2) {
            return null;
        }
    }

    private void insert(int i, Uri uri, ContentValues contentValues) {
        if (i == 2) {
            this.startActivityCount = contentValues.getAsInteger("activity_started_count").intValue();
        } else if (i == 3) {
            this.persistentAppStartTime.commit(contentValues.getAsLong("app_start_time"));
        } else if (i == 4) {
            this.persistentAppEndData.commit(contentValues.getAsString("app_end_data"));
        } else if (i == 5) {
            this.persistentAppPaused.commit(contentValues.getAsLong("app_end_time"));
        } else if (i == 6) {
            this.persistentSessionIntervalTime.commit(contentValues.getAsInteger("session_interval_time"));
            this.contentResolver.notifyChange(uri, null);
        }
    }

    private Cursor query(int i) {
        String str;
        Object obj = null;
        if (i == 2) {
            obj = Integer.valueOf(this.startActivityCount);
            str = "activity_started_count";
        } else if (i == 3) {
            obj = this.persistentAppStartTime.get();
            str = "app_start_time";
        } else if (i == 4) {
            obj = this.persistentAppEndData.get();
            str = "app_end_data";
        } else if (i == 5) {
            obj = this.persistentAppPaused.get();
            str = "app_end_time";
        } else if (i != 6) {
            str = null;
        } else {
            obj = this.persistentSessionIntervalTime.get();
            str = "session_interval_time";
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{str});
        matrixCursor.addRow(new Object[]{obj});
        return matrixCursor;
    }
}
