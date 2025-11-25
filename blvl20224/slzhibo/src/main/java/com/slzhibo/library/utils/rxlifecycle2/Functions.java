package com.slzhibo.library.utils.rxlifecycle2;

import f.a.a0.h;
import f.a.a0.j;
import f.a.z.a;
import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public final class Functions {
    public static final h<Throwable, Boolean> RESUME_FUNCTION = new h<Throwable, Boolean>() { // from class: com.slzhibo.library.utils.rxlifecycle2.Functions.1
        public Boolean apply(Throwable th) throws Exception {
            if (th instanceof OutsideLifecycleException) {
                return true;
            }
            a.a(th);
            throw null;
        }
    };
    public static final j<Boolean> SHOULD_COMPLETE = new j<Boolean>() { // from class: com.slzhibo.library.utils.rxlifecycle2.Functions.2
        public boolean test(Boolean bool) throws Exception {
            return bool.booleanValue();
        }
    };
    public static final h<Object, f.a.a> CANCEL_COMPLETABLE = new h<Object, f.a.a>() { // from class: com.slzhibo.library.utils.rxlifecycle2.Functions.3
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // f.a.a0.h
        public f.a.a apply(Object obj) throws Exception {
            return f.a.a.a(new CancellationException());
        }
    };

    public Functions() {
        throw new AssertionError("No instances!");
    }
}
