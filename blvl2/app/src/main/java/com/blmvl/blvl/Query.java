package com.blmvl.blvl;



import java.util.List;
import com.blmvl.blvl.AbstractDao;

/* renamed from: h.a.b.k.e */
public class Query<T> extends AbstractQueryWithLimit<T> {

    /* renamed from: h.a.b.k.e$b */
    /* compiled from: Query */
    public static final class C6265b<T2> extends AbstractQueryData<T2, Query<T2>> {

        /* renamed from: e */
        public final int f21054e;

        /* renamed from: f */
        public final int f21055f;

        public C6265b(AbstractDao<T2, ?> aVar, String str, String[] strArr, int i, int i2) {
            super(aVar, str, strArr);
            this.f21054e = i;
            this.f21055f = i2;
        }

        @Override // p523h.p524a.p529b.p534k.AbstractQueryData
        /* renamed from: a */
        public Query<T2> mo41911a() {
            return new Query<>(this, this.f21045b, this.f21044a, (String[]) this.f21046c.clone(), this.f21054e, this.f21055f);
        }
    }

    /* renamed from: a */
    public static <T2> Query<T2> m26438a(AbstractDao<T2, ?> aVar, String str, Object[] objArr, int i, int i2) {
        return (Query) new C6265b(aVar, str, AbstractQuery.m26433a(objArr), i, i2).mo41912b();
    }

    /* renamed from: b */
    public List<T> mo41914b() {
        mo41910a();
        return this.f21040b.mo41820a(this.f21039a.mo41809c().mo41822a(this.f21041c, this.f21042d));
    }

    public Query(C6265b<T> bVar, AbstractDao<T, ?> aVar, String str, String[] strArr, int i, int i2) {
        super(aVar, str, strArr, i, i2);
    }
}
