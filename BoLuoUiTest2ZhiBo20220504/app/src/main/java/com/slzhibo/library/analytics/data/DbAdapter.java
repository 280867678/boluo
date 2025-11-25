package com.slzhibo.library.analytics.data;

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

import com.lzy.okgo.cache.CacheEntity;
import com.slzhibo.library.analytics.SensorsDataAPI;
import com.slzhibo.library.analytics.data.SensorsDataContentProvider;

import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: e.t.a.d.v.a */
/* loaded from: classes2.dex */
public class DbAdapter {

    /* renamed from: g */
    public static DbAdapter f17573g;

    /* renamed from: a */
    public final File f17574a;

    /* renamed from: b */
    public final DbParams f17575b;

    /* renamed from: c */
    public final Context f17576c;

    /* renamed from: d */
    public int f17577d = 30000;

    /* renamed from: e */
    public long f17578e = 0;

    /* renamed from: f */
    public ContentResolver f17579f;

    public DbAdapter(Context context, String str) {
        this.f17576c = context.getApplicationContext();
        this.f17579f = this.f17576c.getContentResolver();
        this.f17574a = context.getDatabasePath("sensorsdata");
        this.f17575b = DbParams.m4473a(str);
    }

    /* renamed from: a */
    public static DbAdapter m4489a(Context context, String str) {
        if (f17573g == null) {
            f17573g = new DbAdapter(context, str);
        }
        return f17573g;
    }

    /* renamed from: i */
    public static DbAdapter m4475i() {
        DbAdapter aVar = f17573g;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("The static method getInstance(Context context, String packageName) should be called before calling getInstance()");
    }

    /* renamed from: b */
    public void m4484b() {
        try {
            this.f17579f.delete(this.f17575b.m4469e(), null, null);
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public List<JSONObject> m4481c() {
        Cursor cursor;
        Throwable th;
        JSONObject jSONObject;
        ArrayList arrayList = new ArrayList();
        Cursor cursor2 = null;
        try {
            cursor = this.f17579f.query(this.f17575b.m4469e(), null, null, null, null);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    try {
                        try {
                            try {
                                String string = cursor.getString(cursor.getColumnIndex(CacheEntity.DATA));
                                String string2 = cursor.getString(cursor.getColumnIndex("_id"));
                                if (!TextUtils.isEmpty(string)) {
                                    int lastIndexOf = string.lastIndexOf("\t");
                                    if (lastIndexOf > -1) {
                                        String replaceFirst = string.substring(lastIndexOf).replaceFirst("\t", "");
                                        String substring = string.substring(0, lastIndexOf);
                                        if (!TextUtils.isEmpty(substring) && !TextUtils.isEmpty(replaceFirst) && replaceFirst.equals(String.valueOf(substring.hashCode()))) {
                                            jSONObject = new JSONObject(substring);
                                            jSONObject.put("DB_ID_KEY", string2);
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

    /* renamed from: d */
    public int m4480d() {
        Cursor query = this.f17579f.query(this.f17575b.m4474a(), null, null, null, null);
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

    /* renamed from: e */
    public String m4479e() {
        Cursor query = this.f17579f.query(this.f17575b.m4472b(), null, null, null, null);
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

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
        if (r0 != null) goto L_0x0042;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
        if (r0 == null) goto L_0x0045;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        r0.close();
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long m4478f() {
        if (System.currentTimeMillis() - this.f17578e > this.f17577d) {
            Cursor cursor = null;
            try {
                cursor = this.f17579f.query(this.f17575b.m4471c(), null, null, null, null);
                if (cursor != null && cursor.getCount() > 0) {
                    while (cursor.moveToNext()) {
                        this.f17578e = cursor.getLong(0);
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }
        return this.f17578e;
    }

    /* renamed from: g */
    public long m4477g() {
        Cursor query = this.f17579f.query(this.f17575b.m4470d(), null, null, null, null);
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
        return r7.f17577d;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m4476h() {
        Cursor cursor = null;
        try {
            cursor = this.f17579f.query(this.f17575b.m4468f(), null, null, null, null);
            if (cursor != null && cursor.getCount() > 0) {
                while (cursor.moveToNext()) {
                    this.f17577d = cursor.getInt(0);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* renamed from: b */
    public void m4483b(long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_start_time", Long.valueOf(j));
        this.f17579f.insert(this.f17575b.m4470d(), contentValues);
    }

    /* renamed from: a */
    public final long m4490a(Context context) {
        try {
            return SensorsDataAPI.m18467a(context).mo4535l();
        } catch (Exception unused) {
            return 33554432L;
        }
    }

    /* renamed from: a */
    public final boolean m4493a() {
        return this.f17574a.exists() && this.f17574a.length() >= m4490a(this.f17576c);
    }

    /* renamed from: b */
    public void m4482b(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_end_data", str);
        this.f17579f.insert(this.f17575b.m4472b(), contentValues);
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m4485a(JSONObject jSONObject) {
        String[] a;
        int i = -1;
        Cursor cursor = null;
        try {
            if (m4493a() && ((a = m4487a("events", 100)) == null || (i = m4488a(a[0])) <= 0)) {
                return -2;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(CacheEntity.DATA, jSONObject.toString() + "\t" + jSONObject.toString().hashCode());
            contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
            this.f17579f.insert(this.f17575b.m4469e(), contentValues);
            cursor = this.f17579f.query(this.f17575b.m4469e(), null, null, null, null);
            if (cursor != null) {
                i = cursor.getCount();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m4488a(String str) {
        Cursor cursor = null;
        int i = -1;
        try {
            this.f17579f.delete(this.f17575b.m4469e(), "_id <= ?", new String[]{str});
            cursor = this.f17579f.query(this.f17575b.m4469e(), null, null, null, null);
            if (cursor != null) {
                i = cursor.getCount();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
        if (r11 != null) goto L_0x0054;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
        if (r11 == null) goto L_0x0068;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m4486a(List<String> list) {
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ContentProviderOperation.newDelete(this.f17575b.m4469e()).withSelection("_id = ?", new String[]{it.next()}).build());
        }
        Cursor cursor = null;
        int i = -1;
        try {
            try {
                try {
                    this.f17579f.applyBatch(SensorsDataContentProvider.f4588k, arrayList);
                    cursor = this.f17579f.query(this.f17575b.m4469e(), null, null, null, null);
                    if (cursor != null) {
                        i = cursor.getCount();
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused) {
                            Log.i("meme", "数据库剩余：" + i);
                            return i;
                        }
                    }
                    Log.i("meme", "数据库剩余：" + i);
                    return i;
                }
            } catch (OperationApplicationException e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public void m4492a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("activity_started_count", Integer.valueOf(i));
        this.f17579f.insert(this.f17575b.m4474a(), contentValues);
    }

    /* renamed from: a */
    public void m4491a(long j) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_end_time", Long.valueOf(j));
            this.f17579f.insert(this.f17575b.m4471c(), contentValues);
        } catch (Exception unused) {
        }
        this.f17578e = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String[] m4487a(String str, int i) {
        String str2;
        String str3;
        Cursor cursor;
        Throwable th;
        try {
            cursor = this.f17579f.query(this.f17575b.m4469e(), null, null, null, "created_at ASC LIMIT " + i);
            if (cursor != null) {
                try {
                    try {
                        StringBuilder sb = new StringBuilder();
                        String str4 = ",";
                        sb.append("[");
                        str3 = null;
                        while (cursor.moveToNext()) {
                            if (cursor.isLast()) {
                                str4 = "]";
                                str3 = cursor.getString(cursor.getColumnIndex("_id"));
                            }
                            try {
                                String string = cursor.getString(cursor.getColumnIndex(CacheEntity.DATA));
                                if (!TextUtils.isEmpty(string)) {
                                    int lastIndexOf = string.lastIndexOf("\t");
                                    if (lastIndexOf > -1) {
                                        String replaceFirst = string.substring(lastIndexOf).replaceFirst("\t", "");
                                        string = string.substring(0, lastIndexOf);
                                        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(replaceFirst) && replaceFirst.equals(String.valueOf(string.hashCode()))) {
                                        }
                                    }
                                    sb.append((CharSequence) string, 0, string.length() - 1);
                                    sb.append("}");
                                    sb.append(str4);
                                }
                            } catch (Exception unused) {
                            }
                        }
                        str2 = sb.toString();
                    } catch (SQLiteException unused2) {
                        if (cursor != null) {
                            cursor.close();
                        }
                        str2 = null;
                        str3 = null;
                        if (str3 == null) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } else {
                str2 = null;
                str3 = null;
            }
            if (cursor != null) {
                cursor.close();
            }
        } catch (SQLiteException unused3) {
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        if (str3 == null) {
            return new String[]{str3, str2};
        }
        return null;
    }
}
