package com.blmvl.blvl;



import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;


/* renamed from: h.a.b.i.b */
public class IdentityScopeLong<T> implements IdentityScope<Long, T> {

    /* renamed from: a */
    public final LongHashMap<Reference<T>> f21008a = new LongHashMap<>();

    /* renamed from: b */
    public final ReentrantLock f21009b = new ReentrantLock();

    /* renamed from: b */
    public T mo41842a(Long l) {
        return mo41854b(l.longValue());
    }

    /* renamed from: c */
    public void remove(Long l) {
        this.f21009b.lock();
        try {
            this.f21008a.mo41905b(l.longValue());
        } finally {
            this.f21009b.unlock();
        }
    }

    @Override // p523h.p524a.p529b.p532i.IdentityScope
    public void lock() {
        this.f21009b.lock();
    }

    @Override // p523h.p524a.p529b.p532i.IdentityScope
    public void unlock() {
        this.f21009b.unlock();
    }

    /* renamed from: b */
    public T mo41854b(long j) {
        Reference<T> a = this.f21008a.mo41902a(j);
        if (a != null) {
            return a.get();
        }
        return null;
    }

    /* renamed from: a */
    public T get(Long l) {
        return mo41850a(l.longValue());
    }

    /* renamed from: a */
    public T mo41850a(long j) {
        this.f21009b.lock();
        try {
            Reference<T> a = this.f21008a.mo41902a(j);
            if (a != null) {
                return a.get();
            }
            return null;
        } finally {
            this.f21009b.unlock();
        }
    }

    /* renamed from: b */
    public void mo41844a(Long l, T t) {
        mo41856b(l.longValue(), t);
    }

    /* renamed from: b */
    public void mo41856b(long j, T t) {
        this.f21008a.mo41903a(j, new WeakReference(t));
    }

    /* renamed from: a */
    public void put(Long l, T t) {
        mo41852a(l.longValue(), t);
    }

    /* renamed from: a */
    public void mo41852a(long j, T t) {
        this.f21009b.lock();
        try {
            this.f21008a.mo41903a(j, new WeakReference(t));
        } finally {
            this.f21009b.unlock();
        }
    }

    @Override // p523h.p524a.p529b.p532i.IdentityScope
    /* renamed from: a */
    public void mo41843a(int i) {
        this.f21008a.mo41904a(i);
    }
}