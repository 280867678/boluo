package com.blmvl.blvl;



import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: h.a.b.i.c */
public class IdentityScopeObject<K, T> implements IdentityScope<K, T> {

    /* renamed from: a */
    public final HashMap<K, Reference<T>> f21010a = new HashMap<>();

    /* renamed from: b */
    public final ReentrantLock f21011b = new ReentrantLock();

    @Override // p523h.p524a.p529b.p532i.IdentityScope
    /* renamed from: a */
    public T mo41842a(K k) {
        Reference<T> reference = this.f21010a.get(k);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // p523h.p524a.p529b.p532i.IdentityScope
    /* renamed from: a */
    public void mo41843a(int i) {
    }

    @Override // p523h.p524a.p529b.p532i.IdentityScope
    public T get(K k) {
        this.f21011b.lock();
        try {
            Reference<T> reference = this.f21010a.get(k);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.f21011b.unlock();
        }
    }

    @Override // p523h.p524a.p529b.p532i.IdentityScope
    public void lock() {
        this.f21011b.lock();
    }

    @Override // p523h.p524a.p529b.p532i.IdentityScope
    public void put(K k, T t) {
        this.f21011b.lock();
        try {
            this.f21010a.put(k, new WeakReference(t));
        } finally {
            this.f21011b.unlock();
        }
    }

    @Override // p523h.p524a.p529b.p532i.IdentityScope
    public void remove(K k) {
        this.f21011b.lock();
        try {
            this.f21010a.remove(k);
        } finally {
            this.f21011b.unlock();
        }
    }

    @Override // p523h.p524a.p529b.p532i.IdentityScope
    public void unlock() {
        this.f21011b.unlock();
    }

    @Override // p523h.p524a.p529b.p532i.IdentityScope
    /* renamed from: a */
    public void mo41844a(K k, T t) {
        this.f21010a.put(k, new WeakReference(t));
    }
}
