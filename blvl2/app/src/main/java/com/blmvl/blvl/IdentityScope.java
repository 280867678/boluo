package com.blmvl.blvl;

/* renamed from: h.a.b.i.a */
public interface IdentityScope<K, T> {
    /* renamed from: a */
    T mo41842a(K k);

    /* renamed from: a */
    void mo41843a(int i);

    /* renamed from: a */
    void mo41844a(K k, T t);

    T get(K k);

    void lock();

    void put(K k, T t);

    void remove(K k);

    void unlock();
}
