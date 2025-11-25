package com.slzhibo.library.utils.rxlifecycle2;

import com.slzhibo.library.utils.rxlifecycle2.internal.Preconditions;
import f.a.a0.b;
import f.a.a0.h;
import f.a.a0.j;
import f.a.m;

/* loaded from: classes2.dex */
public class RxLifecycle {
    public RxLifecycle() {
        throw new AssertionError("No instances");
    }

    public static <T, R> LifecycleTransformer<T> bind(m<R> mVar) {
        return new LifecycleTransformer<>(mVar);
    }

    public static <T, R> LifecycleTransformer<T> bindUntilEvent(m<R> mVar, R r) {
        Preconditions.checkNotNull(mVar, "lifecycle == null");
        Preconditions.checkNotNull(r, "event == null");
        return bind(takeUntilEvent(mVar, r));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <R> m<Boolean> takeUntilCorrespondingEvent(m<R> mVar, h<R, R> hVar) {
        return m.a(mVar.d(1L).c((h<? super R, ? extends R>) hVar), mVar.c(1L), new b<R, R, Boolean>() { // from class: com.slzhibo.library.utils.rxlifecycle2.RxLifecycle.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // f.a.a0.b
            public Boolean apply(R r, R r2) throws Exception {
                return Boolean.valueOf(r2.equals(r));
            }
        }).e(Functions.RESUME_FUNCTION).a((j) Functions.SHOULD_COMPLETE);
    }

    public static <R> m<R> takeUntilEvent(m<R> mVar, final R r) {
        return mVar.a((j<? super R>) new j<R>() { // from class: com.slzhibo.library.utils.rxlifecycle2.RxLifecycle.1
            @Override // f.a.a0.j
            public boolean test(R r2) throws Exception {
                return r2.equals(r);
            }
        });
    }

    public static <T, R> LifecycleTransformer<T> bind(m<R> mVar, h<R, R> hVar) {
        Preconditions.checkNotNull(mVar, "lifecycle == null");
        Preconditions.checkNotNull(hVar, "correspondingEvents == null");
        return bind(takeUntilCorrespondingEvent(mVar.g(), hVar));
    }
}
