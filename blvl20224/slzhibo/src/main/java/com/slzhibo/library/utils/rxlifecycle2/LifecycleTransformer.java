package com.slzhibo.library.utils.rxlifecycle2;

import com.slzhibo.library.utils.rxlifecycle2.internal.Preconditions;
import f.a.c;
import f.a.d;
import f.a.f;
import f.a.h;
import f.a.i;
import f.a.k;
import f.a.l;
import f.a.m;
import f.a.p;
import f.a.q;
import f.a.t;
import f.a.v;
import f.a.w;
import h.b.a;
import io.reactivex.BackpressureStrategy;

/* loaded from: classes2.dex */
public final class LifecycleTransformer<T> implements q<T, T>, h<T, T>, w<T, T>, l<T, T>, d {
    public final m<?> observable;

    public LifecycleTransformer(m<?> mVar) {
        Preconditions.checkNotNull(mVar, "observable == null");
        this.observable = mVar;
    }

    @Override // f.a.q
    public p<T> apply(m<T> mVar) {
        return mVar.a((p) this.observable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LifecycleTransformer.class != obj.getClass()) {
            return false;
        }
        return this.observable.equals(((LifecycleTransformer) obj).observable);
    }

    public int hashCode() {
        return this.observable.hashCode();
    }

    public String toString() {
        return "LifecycleTransformer{observable=" + this.observable + '}';
    }

    public a<T> apply(f<T> fVar) {
        return fVar.a((a) this.observable.a(BackpressureStrategy.LATEST));
    }

    public v<T> apply(t<T> tVar) {
        return tVar.a(this.observable.c());
    }

    public k<T> apply(i<T> iVar) {
        return iVar.a(this.observable.b());
    }

    public c apply(f.a.a aVar) {
        return f.a.a.a(aVar, this.observable.b(Functions.CANCEL_COMPLETABLE));
    }
}
