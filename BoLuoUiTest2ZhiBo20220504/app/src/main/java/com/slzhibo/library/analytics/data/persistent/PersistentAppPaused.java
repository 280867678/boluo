package com.slzhibo.library.analytics.data.persistent;

import android.content.SharedPreferences;

import java.util.concurrent.Future;

/* renamed from: e.t.a.d.v.g.b */
/* loaded from: classes2.dex */
public class PersistentAppPaused extends PersistentIdentity<Long> {

    /* compiled from: PersistentAppPaused.java */
    /* renamed from: e.t.a.d.v.g.b$a */
    /* loaded from: classes2.dex */
    public class C4792a implements AbstractC4794a<Long> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public String mo4455a(Long l) {
            return l == null ? create().toString() : String.valueOf(l);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p067e.p304t.p305a.p306d.p307v.p308g.PersistentIdentity.AbstractC4794a
        public Long create() {
            return 0L;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p067e.p304t.p305a.p306d.p307v.p308g.PersistentIdentity.AbstractC4794a
        public Long load(String str) {
            return Long.valueOf(str);
        }
    }

    public PersistentAppPaused(Future<SharedPreferences> future) {
        super(future, "app_end_time", new C4792a());
    }
}
