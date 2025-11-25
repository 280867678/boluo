package com.blmvl.blvl;


/* renamed from: h.a.b.f */
public class Property {

    /* renamed from: a */
    public final int f20999a;

    /* renamed from: b */
    public final Class<?> f21000b;

    /* renamed from: c */
    public final String f21001c;

    /* renamed from: d */
    public final boolean f21002d;

    /* renamed from: e */
    public final String f21003e;

    public Property(int i, Class<?> cls, String str, boolean z, String str2) {
        this.f20999a = i;
        this.f21000b = cls;
        this.f21001c = str;
        this.f21002d = z;
        this.f21003e = str2;
    }

    /* renamed from: a */
    public WhereCondition mo41821a(Object obj) {
        return new WhereCondition.C6267b(this, "=?", obj);
    }
}
