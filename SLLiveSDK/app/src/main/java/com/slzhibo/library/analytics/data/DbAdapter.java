package com.slzhibo.library.analytics.data;

import android.annotation.SuppressLint;
import android.content.ContentProviderOperation;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.OperationApplicationException;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.j256.ormlite.field.FieldType;
import com.slzhibo.library.analytics.SensorsDataAPI;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

public class DbAdapter {
    private static DbAdapter instance;
    private final ContentResolver contentResolver;
    private long mAppEndTime = 0;
    private final Context mContext;
    private final File mDatabaseFile;
    private final DbParams mDbParams;
    private int mSessionTime = 30000;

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
            return 33554432;
        }
    }

    private boolean belowMemThreshold() {
        return this.mDatabaseFile.exists() && this.mDatabaseFile.length() >= getMaxCacheSize(this.mContext);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x007a, code lost:
        if (r1 != null) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x007c, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0088, code lost:
        if (0 == 0) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x008b, code lost:
        return r0;
     */
    public int addJSON(JSONObject jSONObject) {
        String[] generateDataString;
        int i = -1;
        Cursor cursor = null;
        try {
            if (belowMemThreshold() && ((generateDataString = generateDataString("events", 100)) == null || (i = cleanupEvents(generateDataString[0])) <= 0)) {
                return -2;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("data", jSONObject.toString() + "\t" + jSONObject.toString().hashCode());
            contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
            this.contentResolver.insert(this.mDbParams.getEventUri(), contentValues);
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, null);
            if (cursor != null) {
                i = cursor.getCount();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
        return i;
    }

    public void deleteAllEvents() {
        try {
            this.contentResolver.delete(this.mDbParams.getEventUri(), null, null);
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0039, code lost:
        if (0 == 0) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002c, code lost:
        if (r0 != null) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
        r0.close();
     */
    @SuppressLint("Range")
    public int cleanupEvents(String str) {
        Cursor cursor = null;
        int i = -1;
        try {
            this.contentResolver.delete(this.mDbParams.getEventUri(), "_id <= ?", new String[]{str});
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, null);
            if (cursor != null) {
                i = cursor.getCount();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    cursor.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        return i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0066, code lost:
        if (0 == 0) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0053, code lost:
        if (r11 != null) goto L_0x0055;
     */
    @SuppressLint("Range")
    public int cleanupEvents(List<String> list) {
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(ContentProviderOperation.newDelete(this.mDbParams.getEventUri()).withSelection("_id = ?", new String[]{it2.next()}).build());
        }
        Cursor cursor = null;
        int i = -1;
        try {
            this.contentResolver.applyBatch(SensorsDataContentProvider.authority, arrayList);
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, null);
            if (cursor != null) {
                i = cursor.getCount();
            }
        } catch (OperationApplicationException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            if (0 != 0) {
                try {
                    cursor.close();
                } catch (Exception unused) {
                }
            }
            Log.i("meme", "数据库剩余：" + i);
            return i;
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    cursor.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        return i;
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
            int i2 = 0;
            while (query.moveToNext()) {
                i2 = query.getInt(0);
            }
            i = i2;
        }
        if (query != null) {
            query.close();
        }
        return i;
    }

    public void commitAppStartTime(long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_start_time", Long.valueOf(j));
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
            contentValues.put("app_end_time", Long.valueOf(j));
            this.contentResolver.insert(this.mDbParams.getAppPausedUri(), contentValues);
        } catch (Exception unused) {
        }
        this.mAppEndTime = j;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0035, code lost:
        if (r0 != null) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0040, code lost:
        if (0 == 0) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0042, code lost:
        r0.close();
     */
    public long getAppEndTime() {
        if (System.currentTimeMillis() - this.mAppEndTime > ((long) this.mSessionTime)) {
            Cursor cursor = null;
            try {
                cursor = this.contentResolver.query(this.mDbParams.getAppPausedUri(), null, null, null, null);
                if (cursor != null && cursor.getCount() > 0) {
                    while (cursor.moveToNext()) {
                        this.mAppEndTime = cursor.getLong(0);
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }
        return this.mAppEndTime;
    }

    public void commitAppEndData(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_end_data", str);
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

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (0 == 0) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0034, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0039, code lost:
        return r7.mSessionTime;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r0 != null) goto L_0x0034;
     */
    @SuppressLint("Range")
    public int getSessionIntervalTime() {
        Cursor cursor = null;
        int i = -1;
        try {
            cursor = this.contentResolver.query(this.mDbParams.getSessionTimeUri(), null, null, null, null);
            if (cursor != null && cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    this.mSessionTime = cursor.getInt(0);
                }
            }
            if (cursor != null) {
                i = cursor.getCount();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
        return i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00af, code lost:
        r12 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00bf, code lost:
        r13.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00c6, code lost:
        r13.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00af A[ExcHandler: all (th java.lang.Throwable), Splitter:B:4:0x0029] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00d5 A[RETURN] */
    @SuppressLint("Range")
    public String[] generateDataString(String str, int i) {
        String str2 = null;
        String str3 = null;
        Cursor cursor;
        try {
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, "created_at ASC LIMIT " + i);
            if (cursor != null) {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("[");
                    String str4 = ",";
                    str3 = null;
                    while (cursor.moveToNext()) {
                        if (cursor.isLast()) {
                            str4 = "]";
                            str3 = cursor.getString(cursor.getColumnIndex(FieldType.FOREIGN_ID_FIELD_SUFFIX));
                        }
                        String string = cursor.getString(cursor.getColumnIndex("data"));
                        if (!TextUtils.isEmpty(string)) {
                            int lastIndexOf = string.lastIndexOf("\t");
                            if (lastIndexOf > -1) {
                                String replaceFirst = string.substring(lastIndexOf).replaceFirst("\t", "");
                                string = string.substring(0, lastIndexOf);
                                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(replaceFirst)) {
                                    if (!replaceFirst.equals(String.valueOf(string.hashCode()))) {
                                    }
                                }
                            }
                            sb.append((CharSequence) string, 0, string.length() - 1);
                            sb.append("}");
                            sb.append(str4);
                        }
                    }
                    str2 = sb.toString();
                } catch (Exception unused) {
                } catch (Throwable th) {
                }
            } else {
                str2 = null;
                str3 = null;
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (SQLiteException unused2) {
            cursor = null;
            if (cursor != null) {
            }
            str2 = null;
            str3 = null;
            if (str3 == null) {
            }
        } catch (Throwable th2) {
            Throwable th3 = th2;
            cursor = null;
            if (cursor != null) {
            }
            try {
                throw th3;
            } catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        if (str3 == null) {
            return null;
        }
        return new String[]{str3, str2};
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0080, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008e, code lost:
        r3.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:4:0x001b */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0080 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:4:0x001b] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:4:0x001b A[LOOP:0: B:4:0x001b->B:37:0x001b, LOOP_START, SYNTHETIC, Splitter:B:4:0x001b] */
    public List<JSONObject> generateDataEntity() {
        Cursor cursor;
        JSONObject jSONObject = null;
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
        try {
            cursor = this.contentResolver.query(this.mDbParams.getEventUri(), null, null, null, null);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    try {
                        @SuppressLint("Range") String string = cursor.getString(cursor.getColumnIndex("data"));
                        @SuppressLint("Range") String string2 = cursor.getString(cursor.getColumnIndex(FieldType.FOREIGN_ID_FIELD_SUFFIX));
                        if (!TextUtils.isEmpty(string)) {
                            int lastIndexOf = string.lastIndexOf("\t");
                            if (lastIndexOf > -1) {
                                String replaceFirst = string.substring(lastIndexOf).replaceFirst("\t", "");
                                String substring = string.substring(0, lastIndexOf);
                                if (!TextUtils.isEmpty(substring) && !TextUtils.isEmpty(replaceFirst)) {
                                    if (replaceFirst.equals(String.valueOf(substring.hashCode()))) {
                                        jSONObject = new JSONObject(substring);
                                        jSONObject.put("DB_ID_KEY", string2);
                                    }
                                }
                            } else {
                                jSONObject = null;
                            }
                            arrayList.add(jSONObject);
                        }
                    } catch (SQLiteException unused) {
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        return arrayList;
                    } catch (Throwable th) {
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (SQLiteException unused2) {
            if (cursor2 != null) {
            }
            return arrayList;
        } catch (Throwable th2) {
            Throwable th3 = th2;
            cursor = null;
            if (cursor != null) {
            }
            try {
                throw th3;
            } catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return arrayList;
    }
}
