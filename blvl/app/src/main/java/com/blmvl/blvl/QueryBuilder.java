package com.blmvl.blvl;

import android.app.DownloadManager;

import java.util.ArrayList;
import java.util.List;

public class QueryBuilder<T> {

    /* renamed from: j */
    public static boolean f21056j;

    /* renamed from: k */
    public static boolean f21057k;

    /* renamed from: a */
    public final WhereCollector<T> f21058a;

    /* renamed from: b */
    public StringBuilder f21059b;

    /* renamed from: c */
    public final List<Object> f21060c;

    /* renamed from: d */
    public final List<Join<T, ?>> f21061d;

    /* renamed from: e */
    public final AbstractDao<T, ?> f21062e;

    /* renamed from: f */
    public final String f21063f;

    /* renamed from: g */
    public Integer f21064g;

    /* renamed from: h */
    public Integer f21065h;

    /* renamed from: i */
    public boolean f21066i;

    public QueryBuilder(AbstractDao<T, ?> aVar) {
        this(aVar, "T");
    }

    /* renamed from: a */
    public static <T2> QueryBuilder<T2> m26442a(AbstractDao<T2, ?> aVar) {
        return new QueryBuilder<>(aVar);
    }

    /* renamed from: b */
    public final StringBuilder mo41921b() {
        StringBuilder sb = new StringBuilder(SqlUtils.m26419a(this.f21062e.mo41813e(), this.f21063f, this.f21062e.mo41807b(), this.f21066i));
        mo41919a(sb, this.f21063f);
        StringBuilder sb2 = this.f21059b;
        if (sb2 != null && sb2.length() > 0) {
            sb.append(" ORDER BY ");
            sb.append((CharSequence) this.f21059b);
        }
        return sb;
    }

    public QueryBuilder(AbstractDao<T, ?> aVar, String str) {
        this.f21062e = aVar;
        this.f21063f = str;
        this.f21060c = new ArrayList();
        this.f21061d = new ArrayList();
        this.f21058a = new WhereCollector<>(aVar, str);
    }

    /* renamed from: a */
    public QueryBuilder<T> mo41917a(WhereCondition hVar, WhereCondition... hVarArr) {
        this.f21058a.mo41924a(hVar, hVarArr);
        return this;
    }

    /* renamed from: a */
    public Query<T> mo41916a() {
        StringBuilder b = mo41921b();
        int a = mo41915a(b);
        int b2 = mo41920b(b);
        String sb = b.toString();
        mo41918a(sb);
        return DownloadManager.Query.m26438a(this.f21062e, sb, this.f21060c.toArray(), a, b2);
    }

    /* renamed from: b */
    public final int mo41920b(StringBuilder sb) {
        if (this.f21065h == null) {
            return -1;
        }
        if (this.f21064g != null) {
            sb.append(" OFFSET ?");
            this.f21060c.add(this.f21065h);
            return this.f21060c.size() - 1;
        }
        throw new IllegalStateException("Offset cannot be set without limit");
    }

    /* renamed from: a */
    public final int mo41915a(StringBuilder sb) {
        if (this.f21064g == null) {
            return -1;
        }
        sb.append(" LIMIT ?");
        this.f21060c.add(this.f21064g);
        return this.f21060c.size() - 1;
    }

    /* renamed from: a */
    public final void mo41918a(String str) {
        if (f21056j) {
            DaoLog.m26344a("Built SQL for query: " + str);
        }
        if (f21057k) {
            DaoLog.m26344a("Values for query: " + this.f21060c);
        }
    }

    /* renamed from: a */
    public final void mo41919a(StringBuilder sb, String str) {
        this.f21060c.clear();
        for (Join<T, ?> dVar : this.f21061d) {
            sb.append(" JOIN ");
            sb.append('\"');
            sb.append(dVar.f21049b.mo41813e());
            sb.append('\"');
            sb.append(' ');
            sb.append(dVar.f21052e);
            sb.append(" ON ");
            SqlUtils.m26424a(sb, dVar.f21048a, dVar.f21050c);
            sb.append('=');
            SqlUtils.m26424a(sb, dVar.f21052e, dVar.f21051d);
        }
        boolean z = !this.f21058a.mo41926a();
        if (z) {
            sb.append(" WHERE ");
            this.f21058a.mo41925a(sb, str, this.f21060c);
        }
        for (Join<T, ?> dVar2 : this.f21061d) {
            if (!dVar2.f21053f.mo41926a()) {
                if (!z) {
                    sb.append(" WHERE ");
                    z = true;
                } else {
                    sb.append(" AND ");
                }
                dVar2.f21053f.mo41925a(sb, dVar2.f21052e, this.f21060c);
            }
        }
    }
}
