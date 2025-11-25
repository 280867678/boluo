package com.slzhibo.library.analytics.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* loaded from: classes6.dex */
public class OldBDatabaseHelper extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OldBDatabaseHelper(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONArray getAllEvents() {
        /*
            r9 = this;
            java.lang.String r0 = "data"
            java.lang.String r1 = "created_at"
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            r3 = 0
            android.database.sqlite.SQLiteDatabase r4 = r9.getReadableDatabase()     // Catch: all -> 0x004e, Exception -> 0x0058
            java.lang.String r5 = "SELECT * FROM %s ORDER BY %s"
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: all -> 0x004e, Exception -> 0x0058
            r7 = 0
            java.lang.String r8 = "events"
            r6[r7] = r8     // Catch: all -> 0x004e, Exception -> 0x0058
            r7 = 1
            r6[r7] = r1     // Catch: all -> 0x004e, Exception -> 0x0058
            java.lang.String r5 = java.lang.String.format(r5, r6)     // Catch: all -> 0x004e, Exception -> 0x0058
            android.database.Cursor r3 = r4.rawQuery(r5, r3)     // Catch: all -> 0x004e, Exception -> 0x0058
        L_0x0023:
            boolean r4 = r3.moveToNext()     // Catch: all -> 0x004e, Exception -> 0x0058
            if (r4 == 0) goto L_0x0048
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: all -> 0x004e, Exception -> 0x0058
            r4.<init>()     // Catch: all -> 0x004e, Exception -> 0x0058
            int r5 = r3.getColumnIndex(r1)     // Catch: all -> 0x004e, Exception -> 0x0058
            java.lang.String r5 = r3.getString(r5)     // Catch: all -> 0x004e, Exception -> 0x0058
            r4.put(r1, r5)     // Catch: all -> 0x004e, Exception -> 0x0058
            int r5 = r3.getColumnIndex(r0)     // Catch: all -> 0x004e, Exception -> 0x0058
            java.lang.String r5 = r3.getString(r5)     // Catch: all -> 0x004e, Exception -> 0x0058
            r4.put(r0, r5)     // Catch: all -> 0x004e, Exception -> 0x0058
            r2.put(r4)     // Catch: all -> 0x004e, Exception -> 0x0058
            goto L_0x0023
        L_0x0048:
            r9.close()
            if (r3 == 0) goto L_0x0061
            goto L_0x005e
        L_0x004e:
            r0 = move-exception
            r9.close()
            if (r3 == 0) goto L_0x0057
            r3.close()
        L_0x0057:
            throw r0
        L_0x0058:
            r9.close()
            if (r3 == 0) goto L_0x0061
        L_0x005e:
            r3.close()
        L_0x0061:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.data.OldBDatabaseHelper.getAllEvents():org.json.JSONArray");
    }
}
