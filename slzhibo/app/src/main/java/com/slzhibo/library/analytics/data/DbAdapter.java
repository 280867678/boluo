package com.slzhibo.library.analytics.data;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.analytics.SensorsDataAPI;
import com.slzhibo.library.analytics.data.PersistentLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class DbAdapter {
    private static final String TAG = "SA.DbAdapter";
    private static DbAdapter instance;
    private ContentResolver contentResolver;
    private final Context mContext;
    private final File mDatabaseFile;
    private final DbParams mDbParams;
    private int mSessionTime = HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT;
    private long mAppEndTime = 0;

    private DbAdapter(Context context, String str) {
        this.mContext = context.getApplicationContext();
        this.contentResolver = this.mContext.getContentResolver();
        this.mDatabaseFile = context.getDatabasePath("sensorsdata");
        this.mDbParams = DbParams.getInstance(str);
    }

    public static DbAdapter getInstance(Context context, String str) {
        if (instance == null) {
            instance = new DbAdapter(context, str);
        }
        return instance;
    }

    public static DbAdapter getInstance() {
        DbAdapter dbAdapter = instance;
        if (dbAdapter != null) {
            return dbAdapter;
        }
        throw new IllegalStateException("The static method getInstance(Context context, String packageName) should be called before calling getInstance()");
    }

    private long getMaxCacheSize(Context context) {
        try {
            return SensorsDataAPI.sharedInstance(context).getMaxCacheSize();
        } catch (Exception unused) {
            return 33554432L;
        }
    }

    private boolean belowMemThreshold() {
        return this.mDatabaseFile.exists() && this.mDatabaseFile.length() >= getMaxCacheSize(this.mContext);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0076, code lost:
        if (r1 != null) goto L_0x0078;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0078, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0084, code lost:
        if (r1 == null) goto L_0x0087;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0087, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int addJSON(JSONObject r11) {
        /*
            r10 = this;
            r0 = -1
            r1 = 0
            boolean r2 = r10.belowMemThreshold()     // Catch: all -> 0x007c, Exception -> 0x0083
            if (r2 == 0) goto L_0x001e
            java.lang.String r2 = "events"
            r3 = 100
            java.lang.String[] r2 = r10.generateDataString(r2, r3)     // Catch: all -> 0x007c, Exception -> 0x0083
            r3 = -2
            if (r2 != 0) goto L_0x0014
            return r3
        L_0x0014:
            r4 = 0
            r2 = r2[r4]     // Catch: all -> 0x007c, Exception -> 0x0083
            int r0 = r10.cleanupEvents(r2)     // Catch: all -> 0x007c, Exception -> 0x0083
            if (r0 > 0) goto L_0x001e
            return r3
        L_0x001e:
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: all -> 0x007c, Exception -> 0x0083
            r2.<init>()     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r3 = "data"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x007c, Exception -> 0x0083
            r4.<init>()     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r5 = r11.toString()     // Catch: all -> 0x007c, Exception -> 0x0083
            r4.append(r5)     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r5 = "\t"
            r4.append(r5)     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r11 = r11.toString()     // Catch: all -> 0x007c, Exception -> 0x0083
            int r11 = r11.hashCode()     // Catch: all -> 0x007c, Exception -> 0x0083
            r4.append(r11)     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r11 = r4.toString()     // Catch: all -> 0x007c, Exception -> 0x0083
            r2.put(r3, r11)     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.String r11 = "created_at"
            long r3 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x007c, Exception -> 0x0083
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: all -> 0x007c, Exception -> 0x0083
            r2.put(r11, r3)     // Catch: all -> 0x007c, Exception -> 0x0083
            android.content.ContentResolver r11 = r10.contentResolver     // Catch: all -> 0x007c, Exception -> 0x0083
            com.slzhibo.library.analytics.data.DbParams r3 = r10.mDbParams     // Catch: all -> 0x007c, Exception -> 0x0083
            android.net.Uri r3 = r3.getEventUri()     // Catch: all -> 0x007c, Exception -> 0x0083
            r11.insert(r3, r2)     // Catch: all -> 0x007c, Exception -> 0x0083
            android.content.ContentResolver r4 = r10.contentResolver     // Catch: all -> 0x007c, Exception -> 0x0083
            com.slzhibo.library.analytics.data.DbParams r11 = r10.mDbParams     // Catch: all -> 0x007c, Exception -> 0x0083
            android.net.Uri r5 = r11.getEventUri()     // Catch: all -> 0x007c, Exception -> 0x0083
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r1 = r4.query(r5, r6, r7, r8, r9)     // Catch: all -> 0x007c, Exception -> 0x0083
            if (r1 == 0) goto L_0x0076
            int r0 = r1.getCount()     // Catch: all -> 0x007c, Exception -> 0x0083
        L_0x0076:
            if (r1 == 0) goto L_0x0087
        L_0x0078:
            r1.close()
            goto L_0x0087
        L_0x007c:
            r11 = move-exception
            if (r1 == 0) goto L_0x0082
            r1.close()
        L_0x0082:
            throw r11
        L_0x0083:
            if (r1 == 0) goto L_0x0087
            goto L_0x0078
        L_0x0087:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.data.DbAdapter.addJSON(org.json.JSONObject):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0092, code lost:
        if (r1 != null) goto L_0x0094;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0094, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a0, code lost:
        if (r1 == null) goto L_0x00a3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a3, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int addJSON(List<JSONObject> r11) {
        /*
            r10 = this;
            r0 = -1
            r1 = 0
            boolean r2 = r10.belowMemThreshold()     // Catch: all -> 0x0098, Exception -> 0x009f
            r3 = 0
            if (r2 == 0) goto L_0x001e
            java.lang.String r2 = "events"
            r4 = 100
            java.lang.String[] r2 = r10.generateDataString(r2, r4)     // Catch: all -> 0x0098, Exception -> 0x009f
            r4 = -2
            if (r2 != 0) goto L_0x0015
            return r4
        L_0x0015:
            r2 = r2[r3]     // Catch: all -> 0x0098, Exception -> 0x009f
            int r0 = r10.cleanupEvents(r2)     // Catch: all -> 0x0098, Exception -> 0x009f
            if (r0 > 0) goto L_0x001e
            return r4
        L_0x001e:
            int r2 = r11.size()     // Catch: all -> 0x0098, Exception -> 0x009f
            android.content.ContentValues[] r2 = new android.content.ContentValues[r2]     // Catch: all -> 0x0098, Exception -> 0x009f
            java.util.Iterator r11 = r11.iterator()     // Catch: all -> 0x0098, Exception -> 0x009f
        L_0x0028:
            boolean r4 = r11.hasNext()     // Catch: all -> 0x0098, Exception -> 0x009f
            if (r4 == 0) goto L_0x0071
            java.lang.Object r4 = r11.next()     // Catch: all -> 0x0098, Exception -> 0x009f
            org.json.JSONObject r4 = (org.json.JSONObject) r4     // Catch: all -> 0x0098, Exception -> 0x009f
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch: all -> 0x0098, Exception -> 0x009f
            r5.<init>()     // Catch: all -> 0x0098, Exception -> 0x009f
            java.lang.String r6 = "data"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: all -> 0x0098, Exception -> 0x009f
            r7.<init>()     // Catch: all -> 0x0098, Exception -> 0x009f
            java.lang.String r8 = r4.toString()     // Catch: all -> 0x0098, Exception -> 0x009f
            r7.append(r8)     // Catch: all -> 0x0098, Exception -> 0x009f
            java.lang.String r8 = "\t"
            r7.append(r8)     // Catch: all -> 0x0098, Exception -> 0x009f
            java.lang.String r4 = r4.toString()     // Catch: all -> 0x0098, Exception -> 0x009f
            int r4 = r4.hashCode()     // Catch: all -> 0x0098, Exception -> 0x009f
            r7.append(r4)     // Catch: all -> 0x0098, Exception -> 0x009f
            java.lang.String r4 = r7.toString()     // Catch: all -> 0x0098, Exception -> 0x009f
            r5.put(r6, r4)     // Catch: all -> 0x0098, Exception -> 0x009f
            java.lang.String r4 = "created_at"
            long r6 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0098, Exception -> 0x009f
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: all -> 0x0098, Exception -> 0x009f
            r5.put(r4, r6)     // Catch: all -> 0x0098, Exception -> 0x009f
            int r4 = r3 + 1
            r2[r3] = r5     // Catch: all -> 0x0098, Exception -> 0x009f
            r3 = r4
            goto L_0x0028
        L_0x0071:
            android.content.ContentResolver r11 = r10.contentResolver     // Catch: all -> 0x0098, Exception -> 0x009f
            com.slzhibo.library.analytics.data.DbParams r3 = r10.mDbParams     // Catch: all -> 0x0098, Exception -> 0x009f
            android.net.Uri r3 = r3.getEventUri()     // Catch: all -> 0x0098, Exception -> 0x009f
            r11.bulkInsert(r3, r2)     // Catch: all -> 0x0098, Exception -> 0x009f
            android.content.ContentResolver r4 = r10.contentResolver     // Catch: all -> 0x0098, Exception -> 0x009f
            com.slzhibo.library.analytics.data.DbParams r11 = r10.mDbParams     // Catch: all -> 0x0098, Exception -> 0x009f
            android.net.Uri r5 = r11.getEventUri()     // Catch: all -> 0x0098, Exception -> 0x009f
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r1 = r4.query(r5, r6, r7, r8, r9)     // Catch: all -> 0x0098, Exception -> 0x009f
            if (r1 == 0) goto L_0x0092
            int r0 = r1.getCount()     // Catch: all -> 0x0098, Exception -> 0x009f
        L_0x0092:
            if (r1 == 0) goto L_0x00a3
        L_0x0094:
            r1.close()
            goto L_0x00a3
        L_0x0098:
            r11 = move-exception
            if (r1 == 0) goto L_0x009e
            r1.close()
        L_0x009e:
            throw r11
        L_0x009f:
            if (r1 == 0) goto L_0x00a3
            goto L_0x0094
        L_0x00a3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.data.DbAdapter.addJSON(java.util.List):int");
    }

    public void deleteAllEvents() {
        try {
            this.contentResolver.delete(this.mDbParams.getEventUri(), null, null);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
        if (r0 != null) goto L_0x002d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002b, code lost:
        if (r0 != null) goto L_0x002d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002d, code lost:
        r0.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int cleanupEvents(String r14) {
        /*
            r13 = this;
            r0 = 0
            r1 = -1
            android.content.ContentResolver r2 = r13.contentResolver     // Catch: all -> 0x0031, Exception -> 0x0038
            com.slzhibo.library.analytics.data.DbParams r3 = r13.mDbParams     // Catch: all -> 0x0031, Exception -> 0x0038
            android.net.Uri r3 = r3.getEventUri()     // Catch: all -> 0x0031, Exception -> 0x0038
            java.lang.String r4 = "_id <= ?"
            r5 = 1
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: all -> 0x0031, Exception -> 0x0038
            r6 = 0
            r5[r6] = r14     // Catch: all -> 0x0031, Exception -> 0x0038
            r2.delete(r3, r4, r5)     // Catch: all -> 0x0031, Exception -> 0x0038
            android.content.ContentResolver r7 = r13.contentResolver     // Catch: all -> 0x0031, Exception -> 0x0038
            com.slzhibo.library.analytics.data.DbParams r14 = r13.mDbParams     // Catch: all -> 0x0031, Exception -> 0x0038
            android.net.Uri r8 = r14.getEventUri()     // Catch: all -> 0x0031, Exception -> 0x0038
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            android.database.Cursor r0 = r7.query(r8, r9, r10, r11, r12)     // Catch: all -> 0x0031, Exception -> 0x0038
            if (r0 == 0) goto L_0x002b
            int r1 = r0.getCount()     // Catch: all -> 0x0031, Exception -> 0x0038
        L_0x002b:
            if (r0 == 0) goto L_0x003b
        L_0x002d:
            r0.close()     // Catch: Exception -> 0x003b
            goto L_0x003b
        L_0x0031:
            r14 = move-exception
            if (r0 == 0) goto L_0x0037
            r0.close()     // Catch: Exception -> 0x0037
        L_0x0037:
            throw r14
        L_0x0038:
            if (r0 == 0) goto L_0x003b
            goto L_0x002d
        L_0x003b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.data.DbAdapter.cleanupEvents(java.lang.String):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
        if (r11 != null) goto L_0x0054;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
        if (r11 == null) goto L_0x0068;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int cleanupEvents(List<String> r11) {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r11 = r11.iterator()
        L_0x0009:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L_0x0033
            java.lang.Object r1 = r11.next()
            java.lang.String r1 = (java.lang.String) r1
            com.slzhibo.library.analytics.data.DbParams r2 = r10.mDbParams
            android.net.Uri r2 = r2.getEventUri()
            android.content.ContentProviderOperation$Builder r2 = android.content.ContentProviderOperation.newDelete(r2)
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]
            r4 = 0
            r3[r4] = r1
            java.lang.String r1 = "_id = ?"
            android.content.ContentProviderOperation$Builder r1 = r2.withSelection(r1, r3)
            android.content.ContentProviderOperation r1 = r1.build()
            r0.add(r1)
            goto L_0x0009
        L_0x0033:
            r11 = 0
            r1 = -1
            android.content.ContentResolver r2 = r10.contentResolver     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            java.lang.String r3 = com.slzhibo.library.analytics.data.SensorsDataContentProvider.authority     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            r2.applyBatch(r3, r0)     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            android.content.ContentResolver r4 = r10.contentResolver     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            com.slzhibo.library.analytics.data.DbParams r0 = r10.mDbParams     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            android.net.Uri r5 = r0.getEventUri()     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r11 = r4.query(r5, r6, r7, r8, r9)     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
            if (r11 == 0) goto L_0x0052
            int r1 = r11.getCount()     // Catch: all -> 0x0058, RemoteException -> 0x005a, OperationApplicationException -> 0x0061
        L_0x0052:
            if (r11 == 0) goto L_0x0068
        L_0x0054:
            r11.close()     // Catch: Exception -> 0x0068
            goto L_0x0068
        L_0x0058:
            r0 = move-exception
            goto L_0x0080
        L_0x005a:
            r0 = move-exception
            r0.printStackTrace()     // Catch: all -> 0x0058
            if (r11 == 0) goto L_0x0068
            goto L_0x0054
        L_0x0061:
            r0 = move-exception
            r0.printStackTrace()     // Catch: all -> 0x0058
            if (r11 == 0) goto L_0x0068
            goto L_0x0054
        L_0x0068:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "数据库剩余："
            r11.append(r0)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "meme"
            android.util.Log.i(r0, r11)
            return r1
        L_0x0080:
            if (r11 == 0) goto L_0x0085
            r11.close()     // Catch: Exception -> 0x0085
        L_0x0085:
            goto L_0x0087
        L_0x0086:
            throw r0
        L_0x0087:
            goto L_0x0086
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.data.DbAdapter.cleanupEvents(java.util.List):int");
    }

    public void commitActivityCount(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("activity_started_count", Integer.valueOf(i));
        this.contentResolver.insert(this.mDbParams.getActivityStartCountUri(), contentValues);
    }

    public int getActivityCount() {
        Cursor query = this.contentResolver.query(this.mDbParams.getActivityStartCountUri(), null, null, null, null);
        int i = 0;
        if (query != null && query.getCount() > 0) {
            i = 0;
            while (query.moveToNext()) {
                i = query.getInt(0);
            }
        }
        if (query != null) {
            query.close();
        }
        return i;
    }

    public void commitAppStartTime(long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(PersistentLoader.PersistentName.APP_START_TIME, Long.valueOf(j));
        this.contentResolver.insert(this.mDbParams.getAppStartTimeUri(), contentValues);
    }

    public long getAppStartTime() {
        Cursor query = this.contentResolver.query(this.mDbParams.getAppStartTimeUri(), null, null, null, null);
        long j = 0;
        if (query != null && query.getCount() > 0) {
            while (query.moveToNext()) {
                j = query.getLong(0);
            }
        }
        if (query != null) {
            query.close();
        }
        return j;
    }

    public void commitAppEndTime(long j) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(PersistentLoader.PersistentName.APP_PAUSED_TIME, Long.valueOf(j));
            this.contentResolver.insert(this.mDbParams.getAppPausedUri(), contentValues);
        } catch (Exception unused) {
        }
        this.mAppEndTime = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        if (r0 != null) goto L_0x0042;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
        if (r0 == null) goto L_0x0045;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        r0.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long getAppEndTime() {
        /*
            r7 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r7.mAppEndTime
            long r0 = r0 - r2
            int r2 = r7.mSessionTime
            long r2 = (long) r2
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0045
            r0 = 0
            android.content.ContentResolver r1 = r7.contentResolver     // Catch: all -> 0x0038, Exception -> 0x003f
            com.slzhibo.library.analytics.data.DbParams r2 = r7.mDbParams     // Catch: all -> 0x0038, Exception -> 0x003f
            android.net.Uri r2 = r2.getAppPausedUri()     // Catch: all -> 0x0038, Exception -> 0x003f
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r0 = r1.query(r2, r3, r4, r5, r6)     // Catch: all -> 0x0038, Exception -> 0x003f
            if (r0 == 0) goto L_0x0035
            int r1 = r0.getCount()     // Catch: all -> 0x0038, Exception -> 0x003f
            if (r1 <= 0) goto L_0x0035
        L_0x0027:
            boolean r1 = r0.moveToNext()     // Catch: all -> 0x0038, Exception -> 0x003f
            if (r1 == 0) goto L_0x0035
            r1 = 0
            long r1 = r0.getLong(r1)     // Catch: all -> 0x0038, Exception -> 0x003f
            r7.mAppEndTime = r1     // Catch: all -> 0x0038, Exception -> 0x003f
            goto L_0x0027
        L_0x0035:
            if (r0 == 0) goto L_0x0045
            goto L_0x0042
        L_0x0038:
            r1 = move-exception
            if (r0 == 0) goto L_0x003e
            r0.close()
        L_0x003e:
            throw r1
        L_0x003f:
            if (r0 == 0) goto L_0x0045
        L_0x0042:
            r0.close()
        L_0x0045:
            long r0 = r7.mAppEndTime
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.data.DbAdapter.getAppEndTime():long");
    }

    public void commitAppEndData(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(PersistentLoader.PersistentName.APP_END_DATA, str);
        this.contentResolver.insert(this.mDbParams.getAppEndDataUri(), contentValues);
    }

    public String getAppEndData() {
        Cursor query = this.contentResolver.query(this.mDbParams.getAppEndDataUri(), null, null, null, null);
        String str = "";
        if (query != null && query.getCount() > 0) {
            while (query.moveToNext()) {
                str = query.getString(0);
            }
        }
        if (query != null) {
            query.close();
        }
        return str;
    }

    public void commitLoginId(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(PersistentLoader.PersistentName.LOGIN_ID, str);
        this.contentResolver.insert(this.mDbParams.getLoginIdUri(), contentValues);
    }

    public String getLoginId() {
        Cursor query = this.contentResolver.query(this.mDbParams.getLoginIdUri(), null, null, null, null);
        String str = "";
        if (query != null && query.getCount() > 0) {
            while (query.moveToNext()) {
                str = query.getString(0);
            }
        }
        if (query != null) {
            query.close();
        }
        return str;
    }

    public void commitSessionIntervalTime(int i) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(PersistentLoader.PersistentName.APP_SESSION_TIME, Integer.valueOf(i));
            this.contentResolver.insert(this.mDbParams.getSessionTimeUri(), contentValues);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
        if (r0 != null) goto L_0x0034;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        if (r0 == null) goto L_0x0037;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
        return r7.mSessionTime;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getSessionIntervalTime() {
        /*
            r7 = this;
            r0 = 0
            android.content.ContentResolver r1 = r7.contentResolver     // Catch: all -> 0x002a, Exception -> 0x0031
            com.slzhibo.library.analytics.data.DbParams r2 = r7.mDbParams     // Catch: all -> 0x002a, Exception -> 0x0031
            android.net.Uri r2 = r2.getSessionTimeUri()     // Catch: all -> 0x002a, Exception -> 0x0031
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r0 = r1.query(r2, r3, r4, r5, r6)     // Catch: all -> 0x002a, Exception -> 0x0031
            if (r0 == 0) goto L_0x0027
            int r1 = r0.getCount()     // Catch: all -> 0x002a, Exception -> 0x0031
            if (r1 <= 0) goto L_0x0027
        L_0x0019:
            boolean r1 = r0.moveToNext()     // Catch: all -> 0x002a, Exception -> 0x0031
            if (r1 == 0) goto L_0x0027
            r1 = 0
            int r1 = r0.getInt(r1)     // Catch: all -> 0x002a, Exception -> 0x0031
            r7.mSessionTime = r1     // Catch: all -> 0x002a, Exception -> 0x0031
            goto L_0x0019
        L_0x0027:
            if (r0 == 0) goto L_0x0037
            goto L_0x0034
        L_0x002a:
            r1 = move-exception
            if (r0 == 0) goto L_0x0030
            r0.close()
        L_0x0030:
            throw r1
        L_0x0031:
            if (r0 == 0) goto L_0x0037
        L_0x0034:
            r0.close()
        L_0x0037:
            int r0 = r7.mSessionTime
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.data.DbAdapter.getSessionIntervalTime():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public String[] generateDataString(String r12, int r13) {
        /*
            r11 = this;
            java.lang.String r12 = "\t"
            r0 = 1
            r1 = 0
            r2 = 0
            android.content.ContentResolver r3 = r11.contentResolver     // Catch: all -> 0x00b3, SQLiteException -> 0x00bb
            com.slzhibo.library.analytics.data.DbParams r4 = r11.mDbParams     // Catch: all -> 0x00b3, SQLiteException -> 0x00bb
            android.net.Uri r4 = r4.getEventUri()     // Catch: all -> 0x00b3, SQLiteException -> 0x00bb
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: all -> 0x00b3, SQLiteException -> 0x00bb
            r8.<init>()     // Catch: all -> 0x00b3, SQLiteException -> 0x00bb
            java.lang.String r9 = "created_at ASC LIMIT "
            r8.append(r9)     // Catch: all -> 0x00b3, SQLiteException -> 0x00bb
            r8.append(r13)     // Catch: all -> 0x00b3, SQLiteException -> 0x00bb
            java.lang.String r8 = r8.toString()     // Catch: all -> 0x00b3, SQLiteException -> 0x00bb
            android.database.Cursor r13 = r3.query(r4, r5, r6, r7, r8)     // Catch: all -> 0x00b3, SQLiteException -> 0x00bb
            if (r13 == 0) goto L_0x00ab
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x00a7, SQLiteException -> 0x00a9
            r3.<init>()     // Catch: all -> 0x00a7, SQLiteException -> 0x00a9
            java.lang.String r4 = ","
            java.lang.String r5 = "["
            r3.append(r5)     // Catch: all -> 0x00a7, SQLiteException -> 0x00a9
            r5 = r4
            r4 = r2
        L_0x0035:
            boolean r6 = r13.moveToNext()     // Catch: all -> 0x00a7, SQLiteException -> 0x00a9
            if (r6 == 0) goto L_0x00a2
            boolean r6 = r13.isLast()     // Catch: all -> 0x00a7, SQLiteException -> 0x00a9
            if (r6 == 0) goto L_0x0050
            java.lang.String r4 = "]"
            java.lang.String r5 = "_id"
            int r5 = r13.getColumnIndex(r5)     // Catch: all -> 0x00a7, SQLiteException -> 0x00a9
            java.lang.String r5 = r13.getString(r5)     // Catch: all -> 0x00a7, SQLiteException -> 0x00a9
            r10 = r5
            r5 = r4
            r4 = r10
        L_0x0050:
            java.lang.String r6 = "data"
            int r6 = r13.getColumnIndex(r6)     // Catch: Exception -> 0x0035, all -> 0x00a7
            java.lang.String r6 = r13.getString(r6)     // Catch: Exception -> 0x0035, all -> 0x00a7
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: Exception -> 0x0035, all -> 0x00a7
            if (r7 != 0) goto L_0x0035
            int r7 = r6.lastIndexOf(r12)     // Catch: Exception -> 0x0035, all -> 0x00a7
            r8 = -1
            if (r7 <= r8) goto L_0x0090
            java.lang.String r8 = r6.substring(r7)     // Catch: Exception -> 0x0035, all -> 0x00a7
            java.lang.String r9 = ""
            java.lang.String r8 = r8.replaceFirst(r12, r9)     // Catch: Exception -> 0x0035, all -> 0x00a7
            java.lang.String r6 = r6.substring(r1, r7)     // Catch: Exception -> 0x0035, all -> 0x00a7
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: Exception -> 0x0035, all -> 0x00a7
            if (r7 != 0) goto L_0x0035
            boolean r7 = android.text.TextUtils.isEmpty(r8)     // Catch: Exception -> 0x0035, all -> 0x00a7
            if (r7 != 0) goto L_0x0035
            int r7 = r6.hashCode()     // Catch: Exception -> 0x0035, all -> 0x00a7
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: Exception -> 0x0035, all -> 0x00a7
            boolean r7 = r8.equals(r7)     // Catch: Exception -> 0x0035, all -> 0x00a7
            if (r7 != 0) goto L_0x0090
            goto L_0x0035
        L_0x0090:
            int r7 = r6.length()     // Catch: Exception -> 0x0035, all -> 0x00a7
            int r7 = r7 - r0
            r3.append(r6, r1, r7)     // Catch: Exception -> 0x0035, all -> 0x00a7
            java.lang.String r6 = "}"
            r3.append(r6)     // Catch: Exception -> 0x0035, all -> 0x00a7
            r3.append(r5)     // Catch: Exception -> 0x0035, all -> 0x00a7
            goto L_0x0035
        L_0x00a2:
            java.lang.String r12 = r3.toString()     // Catch: all -> 0x00a7, SQLiteException -> 0x00a9
            goto L_0x00ad
        L_0x00a7:
            r12 = move-exception
            goto L_0x00b5
        L_0x00a9:
            goto L_0x00bc
        L_0x00ab:
            r12 = r2
            r4 = r12
        L_0x00ad:
            if (r13 == 0) goto L_0x00c3
            r13.close()
            goto L_0x00c3
        L_0x00b3:
            r12 = move-exception
            r13 = r2
        L_0x00b5:
            if (r13 == 0) goto L_0x00ba
            r13.close()
        L_0x00ba:
            throw r12
        L_0x00bb:
            r13 = r2
        L_0x00bc:
            if (r13 == 0) goto L_0x00c1
            r13.close()
        L_0x00c1:
            r12 = r2
            r4 = r12
        L_0x00c3:
            if (r4 == 0) goto L_0x00cd
            r13 = 2
            java.lang.String[] r13 = new java.lang.String[r13]
            r13[r1] = r4
            r13[r0] = r12
            return r13
        L_0x00cd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.data.DbAdapter.generateDataString(java.lang.String, int):java.lang.String[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a7 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.slzhibo.library.analytics.DataEntity generateDataEntity(int r11) {
        /*
            r10 = this;
            java.lang.String r0 = "\t"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            android.content.ContentResolver r3 = r10.contentResolver     // Catch: all -> 0x0090, SQLiteException -> 0x0098
            com.slzhibo.library.analytics.data.DbParams r4 = r10.mDbParams     // Catch: all -> 0x0090, SQLiteException -> 0x0098
            android.net.Uri r4 = r4.getEventUri()     // Catch: all -> 0x0090, SQLiteException -> 0x0098
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: all -> 0x0090, SQLiteException -> 0x0098
            r8.<init>()     // Catch: all -> 0x0090, SQLiteException -> 0x0098
            java.lang.String r9 = "created_at ASC LIMIT "
            r8.append(r9)     // Catch: all -> 0x0090, SQLiteException -> 0x0098
            r8.append(r11)     // Catch: all -> 0x0090, SQLiteException -> 0x0098
            java.lang.String r8 = r8.toString()     // Catch: all -> 0x0090, SQLiteException -> 0x0098
            android.database.Cursor r11 = r3.query(r4, r5, r6, r7, r8)     // Catch: all -> 0x0090, SQLiteException -> 0x0098
            r3 = r2
            if (r11 == 0) goto L_0x008a
        L_0x002b:
            boolean r4 = r11.moveToNext()     // Catch: all -> 0x0086, SQLiteException -> 0x0088
            if (r4 == 0) goto L_0x008a
            boolean r4 = r11.isLast()     // Catch: all -> 0x0086, SQLiteException -> 0x0088
            if (r4 == 0) goto L_0x0041
            java.lang.String r3 = "_id"
            int r3 = r11.getColumnIndex(r3)     // Catch: all -> 0x0086, SQLiteException -> 0x0088
            java.lang.String r3 = r11.getString(r3)     // Catch: all -> 0x0086, SQLiteException -> 0x0088
        L_0x0041:
            java.lang.String r4 = "data"
            int r4 = r11.getColumnIndex(r4)     // Catch: Exception -> 0x002b, all -> 0x0086
            java.lang.String r4 = r11.getString(r4)     // Catch: Exception -> 0x002b, all -> 0x0086
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: Exception -> 0x002b, all -> 0x0086
            if (r5 != 0) goto L_0x002b
            int r5 = r4.lastIndexOf(r0)     // Catch: Exception -> 0x002b, all -> 0x0086
            r6 = -1
            if (r5 <= r6) goto L_0x0082
            java.lang.String r6 = r4.substring(r5)     // Catch: Exception -> 0x002b, all -> 0x0086
            java.lang.String r7 = ""
            java.lang.String r6 = r6.replaceFirst(r0, r7)     // Catch: Exception -> 0x002b, all -> 0x0086
            r7 = 0
            java.lang.String r4 = r4.substring(r7, r5)     // Catch: Exception -> 0x002b, all -> 0x0086
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: Exception -> 0x002b, all -> 0x0086
            if (r5 != 0) goto L_0x002b
            boolean r5 = android.text.TextUtils.isEmpty(r6)     // Catch: Exception -> 0x002b, all -> 0x0086
            if (r5 != 0) goto L_0x002b
            int r5 = r4.hashCode()     // Catch: Exception -> 0x002b, all -> 0x0086
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: Exception -> 0x002b, all -> 0x0086
            boolean r5 = r6.equals(r5)     // Catch: Exception -> 0x002b, all -> 0x0086
            if (r5 != 0) goto L_0x0082
            goto L_0x002b
        L_0x0082:
            r1.add(r4)     // Catch: Exception -> 0x002b, all -> 0x0086
            goto L_0x002b
        L_0x0086:
            r0 = move-exception
            goto L_0x0092
        L_0x0088:
            goto L_0x0099
        L_0x008a:
            if (r11 == 0) goto L_0x009f
            r11.close()
            goto L_0x009f
        L_0x0090:
            r0 = move-exception
            r11 = r2
        L_0x0092:
            if (r11 == 0) goto L_0x0097
            r11.close()
        L_0x0097:
            throw r0
        L_0x0098:
            r11 = r2
        L_0x0099:
            if (r11 == 0) goto L_0x009e
            r11.close()
        L_0x009e:
            r3 = r2
        L_0x009f:
            if (r3 == 0) goto L_0x00a7
            com.slzhibo.library.analytics.DataEntity r11 = new com.slzhibo.library.analytics.DataEntity
            r11.<init>(r3, r1)
            return r11
        L_0x00a7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.analytics.data.DbAdapter.generateDataEntity(int):com.slzhibo.library.analytics.DataEntity");
    }

    public List<JSONObject> generateDataEntity() {
        Cursor cursor;
        Throwable th;
        JSONObject jSONObject;
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
        try {
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, null);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    try {
                        try {
                            try {
                                String string = cursor.getString(cursor.getColumnIndex("data"));
                                String string2 = cursor.getString(cursor.getColumnIndex(TransferTable.COLUMN_ID));
                                if (!TextUtils.isEmpty(string)) {
                                    int lastIndexOf = string.lastIndexOf("\t");
                                    if (lastIndexOf > -1) {
                                        String replaceFirst = string.substring(lastIndexOf).replaceFirst("\t", "");
                                        String substring = string.substring(0, lastIndexOf);
                                        if (!TextUtils.isEmpty(substring) && !TextUtils.isEmpty(replaceFirst) && replaceFirst.equals(String.valueOf(substring.hashCode()))) {
                                            jSONObject = new JSONObject(substring);
                                            jSONObject.put(AopConstants.DB_ID_KEY, string2);
                                        }
                                    } else {
                                        jSONObject = null;
                                    }
                                    arrayList.add(jSONObject);
                                }
                            } catch (Exception unused) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException unused2) {
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        return arrayList;
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (SQLiteException unused3) {
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        return arrayList;
    }
}
