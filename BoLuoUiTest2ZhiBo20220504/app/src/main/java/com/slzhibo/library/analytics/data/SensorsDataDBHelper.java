package com.slzhibo.library.analytics.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.lzy.okgo.cache.CacheEntity;

/* renamed from: e.t.a.d.v.e */
/* loaded from: classes2.dex */
public class SensorsDataDBHelper extends SQLiteOpenHelper {

    /* renamed from: b */
    public static final String f17589b = String.format("CREATE TABLE %s (_id INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT NOT NULL, %s INTEGER NOT NULL);", "events", CacheEntity.DATA, "created_at");

    /* renamed from: c */
    public static final String f17590c = String.format("CREATE INDEX IF NOT EXISTS time_idx ON %s (%s);", "events", "created_at");

    public SensorsDataDBHelper(Context context) {
        super(context, "sensorsdata", (SQLiteDatabase.CursorFactory) null, 4);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(f17589b);
        sQLiteDatabase.execSQL(f17590c);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s", "events"));
        sQLiteDatabase.execSQL(f17589b);
        sQLiteDatabase.execSQL(f17590c);
    }
}
