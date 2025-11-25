package com.blmvl.blvl;
import java.util.HashMap;
import java.util.Map;

/* renamed from: h.a.b.c */
public class AbstractDaoSession {

    /* renamed from: a */
    public final Map<Class<?>, AbstractDao<?, ?>> f20997a = new HashMap();

    public AbstractDaoSession(Database aVar) {
    }

    /* renamed from: a */
    public <T> void mo41819a(Class<T> cls, AbstractDao<T, ?> aVar) {
        this.f20997a.put(cls, aVar);
    }
}
