package com.blmvl.blvl;



/* renamed from: h.a.b.j.e */
public class TableStatements {

    /* renamed from: a */
    public final Database f21032a;

    /* renamed from: b */
    public final String f21033b;

    /* renamed from: c */
    public final String[] f21034c;

    /* renamed from: d */
    public final String[] f21035d;

    /* renamed from: e */
    public DatabaseStatement f21036e;

    /* renamed from: f */
    public DatabaseStatement f21037f;

    /* renamed from: g */
    public DatabaseStatement f21038g;

    public TableStatements(Database aVar, String str, String[] strArr, String[] strArr2) {
        this.f21032a = aVar;
        this.f21033b = str;
        this.f21034c = strArr;
        this.f21035d = strArr2;
    }

    /* renamed from: a */
    public DatabaseStatement mo41907a() {
        if (this.f21038g == null) {
            DatabaseStatement b = this.f21032a.mo41825b(SqlUtils.m26420a(this.f21033b, this.f21035d));
            synchronized (this) {
                if (this.f21038g == null) {
                    this.f21038g = b;
                }
            }
            if (this.f21038g != b) {
                b.close();
            }
        }
        return this.f21038g;
    }

    /* renamed from: b */
    public DatabaseStatement mo41908b() {
        if (this.f21036e == null) {
            DatabaseStatement b = this.f21032a.mo41825b(SqlUtils.m26418a("INSERT INTO ", this.f21033b, this.f21034c));
            synchronized (this) {
                if (this.f21036e == null) {
                    this.f21036e = b;
                }
            }
            if (this.f21036e != b) {
                b.close();
            }
        }
        return this.f21036e;
    }

    /* renamed from: c */
    public DatabaseStatement mo41909c() {
        if (this.f21037f == null) {
            DatabaseStatement b = this.f21032a.mo41825b(SqlUtils.m26421a(this.f21033b, this.f21034c, this.f21035d));
            synchronized (this) {
                if (this.f21037f == null) {
                    this.f21037f = b;
                }
            }
            if (this.f21037f != b) {
                b.close();
            }
        }
        return this.f21037f;
    }
}
