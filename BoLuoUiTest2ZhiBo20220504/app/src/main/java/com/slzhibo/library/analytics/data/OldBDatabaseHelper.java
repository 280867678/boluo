package com.slzhibo.library.analytics.data;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.lzy.okgo.cache.CacheEntity;

import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: e.t.a.d.v.c */
/* loaded from: classes2.dex */
public class OldBDatabaseHelper extends SQLiteOpenHelper {
    public OldBDatabaseHelper(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
        if (r3 == null) goto L_0x0061;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004b, code lost:
        if (r3 != null) goto L_0x005e;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONArray m4466a() {
        JSONArray jSONArray = new JSONArray();
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().rawQuery(String.format("SELECT * FROM %s ORDER BY %s", "events", "created_at"), null);
            while (cursor.moveToNext()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("created_at", cursor.getString(cursor.getColumnIndex("created_at")));
                jSONObject.put(CacheEntity.DATA, cursor.getString(cursor.getColumnIndex(CacheEntity.DATA)));
                jSONArray.put(jSONObject);
            }
            close();
        } catch (Exception unused) {
            close();
        } catch (Throwable th) {
            close();
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return jSONArray;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
