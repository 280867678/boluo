package com.blmvl.blvl;



import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.List;
import org.greenrobot.greendao.DaoException;



/* renamed from: h.a.b.a */
public abstract class AbstractDao<T, K> {

    /* renamed from: a */
    public final DaoConfig f20988a;

    /* renamed from: b */
    public final Database f20989b;

    /* renamed from: c */
    public final boolean f20990c = (this.f20989b.mo41826b() instanceof SQLiteDatabase);

    /* renamed from: d */
    public final IdentityScope<K, T> f20991d;

    /* renamed from: e */
    public final IdentityScopeLong<T> f20992e;

    /* renamed from: f */
    public final TableStatements f20993f;

    /* renamed from: g */
    public final int f20994g;

    public AbstractDao(DaoConfig aVar, AbstractDaoSession cVar) {
        this.f20988a = aVar;
        this.f20989b = aVar.f21012b;
        this.f20991d = (IdentityScope<K, T>) aVar.mo41859a();
        IdentityScope<K, T> aVar2 = this.f20991d;
        if (aVar2 instanceof IdentityScopeLong) {
            this.f20992e = (IdentityScopeLong) aVar2;
        } else {
            this.f20992e = null;
        }
        this.f20993f = aVar.f21020j;
        Property fVar = aVar.f21018h;
        this.f20994g = fVar != null ? fVar.f20999a : -1;
    }

    /* renamed from: a */
    public abstract T mo13262a(Cursor cursor, int i);

    /* renamed from: a */
    public abstract K mo13265a(T t, long j);

    /* renamed from: a */
    public List<T> mo41795a(Cursor cursor) {
        try {
            return mo41804b(cursor);
        } finally {
            cursor.close();
        }
    }

    /* renamed from: a */
    public abstract void mo13267a(SQLiteStatement sQLiteStatement, T t);

    /* renamed from: a */
    public abstract void mo13269a(DatabaseStatement cVar, T t);

    /* renamed from: a */
    public void mo41798a(T t) {
    }

    /* renamed from: b */
    public abstract K mo13270b(Cursor cursor, int i);

    /* renamed from: b */
    public String[] mo41807b() {
        return this.f20988a.f21015e;
    }

    /* renamed from: c */
    public final CursorWindow mo41808c(Cursor cursor) {
        CursorWindow cursorWindow;
        this.f20991d.unlock();
        try {
            if (cursor.moveToNext()) {
                cursorWindow = ((CrossProcessCursor) cursor).getWindow();
            } else {
                cursorWindow = null;
            }
            return cursorWindow;
        } finally {
            this.f20991d.lock();
        }
    }

    /* renamed from: d */
    public abstract K mo13272d(T t);

    /* renamed from: d */
    public Property[] mo41811d() {
        return this.f20988a.f21014d;
    }

    /* renamed from: e */
    public String mo41813e() {
        return this.f20988a.f21013c;
    }

    /* renamed from: f */
    public QueryBuilder<T> mo41814f() {
        return QueryBuilder.m26442a(this);
    }

    /* renamed from: f */
    public abstract boolean mo13273f(T t);

    /* renamed from: g */
    public long mo41815g(T t) {
        return mo41793a((Object) t, this.f20993f.mo41908b(), true);
    }

    /* renamed from: h */
    public void mo41816h(T t) {
        if (mo13273f(t)) {
            mo41817i(t);
        } else {
            mo41815g(t);
        }
    }

    /* renamed from: i */
    public void mo41817i(T t) {
        mo41796a();
        DatabaseStatement c = this.f20993f.mo41909c();
        if (this.f20989b.mo41828d()) {
            synchronized (c) {
                if (this.f20990c) {
                    mo41800a((Object) t, (SQLiteStatement) c.mo41838b(), true);
                } else {
                    mo41806b(t, c, true);
                }
            }
            return;
        }
        this.f20989b.mo41823a();
        try {
            synchronized (c) {
                mo41806b(t, c, true);
            }
            this.f20989b.mo41827c();
        } finally {
            this.f20989b.mo41829e();
        }
    }

    /* renamed from: b */
    public final long mo41803b(T t, DatabaseStatement cVar) {
        synchronized (cVar) {
            if (this.f20990c) {
                SQLiteStatement sQLiteStatement = (SQLiteStatement) cVar.mo41838b();
                mo13267a(sQLiteStatement, (Object) t);
                return sQLiteStatement.executeInsert();
            }
            mo13269a(cVar, (Object) t);
            return cVar.mo41839c();
        }
    }

    /* renamed from: e */
    public K mo41812e(T t) {
        K d = mo13272d(t);
        if (d != null) {
            return d;
        }
        if (t == null) {
            throw new NullPointerException("Entity may not be null");
        }
        throw new DaoException("Entity has no key");
    }

    /* renamed from: a */
    public final long mo41793a(T t, DatabaseStatement cVar, boolean z) {
        long j;
        if (this.f20989b.mo41828d()) {
            j = mo41803b(t, cVar);
        } else {
            this.f20989b.mo41823a();
            try {
                j = mo41803b(t, cVar);
                this.f20989b.mo41827c();
            } finally {
                this.f20989b.mo41829e();
            }
        }
        if (z) {
            mo41799a((Object) t, j, true);
        }
        return j;
    }

    /* renamed from: c */
    public void mo41810c(K k) {
        mo41796a();
        DatabaseStatement a = this.f20993f.mo41907a();
        if (this.f20989b.mo41828d()) {
            synchronized (a) {
                mo41801a((Object) k, a);
            }
        } else {
            this.f20989b.mo41823a();
            try {
                synchronized (a) {
                    mo41801a((Object) k, a);
                }
                this.f20989b.mo41827c();
            } finally {
                this.f20989b.mo41829e();
            }
        }
        IdentityScope<K, T> aVar = this.f20991d;
        if (aVar != null) {
            aVar.remove(k);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007d  */
    /* renamed from: b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<T> mo41804b(android.database.Cursor r7) {
        /*
        // Method dump skipped, instructions count: 139
        */
        throw new UnsupportedOperationException("Method not decompiled: p523h.p524a.p529b.AbstractDao.mo41804b(android.database.Cursor):java.util.List");
    }

    /* renamed from: a */
    public void mo41799a(T t, long j, boolean z) {
        if (j != -1) {
            mo41802a((Object) mo13265a(t, j), (Object) t, z);
        } else {
            DaoLog.m26346b("Could not insert row (executeInsert returned -1)");
        }
    }

    /* renamed from: a */
    public final void mo41797a(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i = 0;
        while (true) {
            list.add(mo41794a(cursor, 0, false));
            int i2 = i + 1;
            if (i2 >= startPosition) {
                CursorWindow c = mo41808c(cursor);
                if (c != null) {
                    startPosition = c.getStartPosition() + c.getNumRows();
                } else {
                    return;
                }
            } else if (!cursor.moveToNext()) {
                return;
            }
            i = i2 + 1;
        }
    }

    /* renamed from: a */
    public final T mo41794a(Cursor cursor, int i, boolean z) {
        if (this.f20992e != null) {
            if (i != 0 && cursor.isNull(this.f20994g + i)) {
                return null;
            }
            long j = cursor.getLong(this.f20994g + i);
            IdentityScopeLong<T> bVar = this.f20992e;
            T a = z ? bVar.mo41850a(j) : bVar.mo41854b(j);
            if (a != null) {
                return a;
            }
            T a2 = mo13262a(cursor, i);
            mo41798a((Object) a2);
            if (z) {
                this.f20992e.mo41852a(j, a2);
            } else {
                this.f20992e.mo41856b(j, a2);
            }
            return a2;
        } else if (this.f20991d != null) {
            K b = mo13270b(cursor, i);
            if (i != 0 && b == null) {
                return null;
            }
            IdentityScope<K, T> aVar = this.f20991d;
            T a3 = z ? aVar.get(b) : aVar.mo41842a(b);
            if (a3 != null) {
                return a3;
            }
            T a4 = mo13262a(cursor, i);
            mo41802a((Object) b, (Object) a4, z);
            return a4;
        } else if (i != 0 && mo13270b(cursor, i) == null) {
            return null;
        } else {
            T a5 = mo13262a(cursor, i);
            mo41798a((Object) a5);
            return a5;
        }
    }

    /* renamed from: c */
    public Database mo41809c() {
        return this.f20989b;
    }

    /* renamed from: b */
    public void mo41805b(T t) {
        mo41796a();
        mo41810c((Object) mo41812e(t));
    }

    /* renamed from: b */
    public void mo41806b(T t, DatabaseStatement cVar, boolean z) {
        mo13269a(cVar, (Object) t);
        int length = this.f20988a.f21015e.length + 1;
        K d = mo13272d(t);
        if (d instanceof Long) {
            cVar.mo41836a(length, d.longValue());
        } else if (d != null) {
            cVar.mo41837a(length, d.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        cVar.execute();
        mo41802a((Object) d, (Object) t, z);
    }

    /* renamed from: a */
    public final void mo41801a(K k, DatabaseStatement cVar) {
        if (k instanceof Long) {
            cVar.mo41836a(1, k.longValue());
        } else if (k != null) {
            cVar.mo41837a(1, k.toString());
        } else {
            throw new DaoException("Cannot delete entity, key is null");
        }
        cVar.execute();
    }

    /* renamed from: a */
    public void mo41800a(T t, SQLiteStatement sQLiteStatement, boolean z) {
        mo13267a(sQLiteStatement, (Object) t);
        int length = this.f20988a.f21015e.length + 1;
        K d = mo13272d(t);
        if (d instanceof Long) {
            sQLiteStatement.bindLong(length, d.longValue());
        } else if (d != null) {
            sQLiteStatement.bindString(length, d.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        sQLiteStatement.execute();
        mo41802a((Object) d, (Object) t, z);
    }

    /* renamed from: a */
    public final void mo41802a(K k, T t, boolean z) {
        mo41798a((Object) t);
        IdentityScope<K, T> aVar = this.f20991d;
        if (aVar != null && k != null) {
            if (z) {
                aVar.put(k, t);
            } else {
                aVar.mo41844a(k, t);
            }
        }
    }

    /* renamed from: a */
    public void mo41796a() {
        if (this.f20988a.f21016f.length != 1) {
            throw new DaoException(this + " (" + this.f20988a.f21013c + ") does not have a single-column primary key");
        }
    }
}
