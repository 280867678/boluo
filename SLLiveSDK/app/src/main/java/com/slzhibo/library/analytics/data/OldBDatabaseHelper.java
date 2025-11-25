package com.slzhibo.library.analytics.data;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import org.json.JSONArray;
import org.json.JSONObject;

public class OldBDatabaseHelper extends SQLiteOpenHelper {
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    OldBDatabaseHelper(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 4);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0060, code lost:
        if (0 == 0) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0062, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0065, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x004f, code lost:
        if (r3 != null) goto L_0x0062;
     */
    @SuppressLint("Range")
    public JSONArray getAllEvents() {
        JSONArray jSONArray = new JSONArray();
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().rawQuery(String.format("SELECT * FROM %s ORDER BY %s", "events", "created_at"), null);
            while (cursor.moveToNext()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("created_at", cursor.getString(cursor.getColumnIndex("created_at")));
                jSONObject.put("data", cursor.getString(cursor.getColumnIndex("data")));
                jSONArray.put(jSONObject);
            }
            close();
        } catch (Exception unused) {
            close();
        } catch (Throwable th) {
            close();
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
        return jSONArray;
    }
}
