package com.slzhibo.library.analytics.data.persistent;

import android.content.SharedPreferences;

import java.util.concurrent.Future;

/* renamed from: e.t.a.d.v.g.f */
/* loaded from: classes2.dex */
public class PersistentSessionIntervalTime extends PersistentIdentity<Integer> {

    /* compiled from: PersistentSessionIntervalTime.java */
    /* renamed from: e.t.a.d.v.g.f$a */
    /* loaded from: classes2.dex */
    public class C4796a implements AbstractC4794a<Integer> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public String mo4455a(Integer num) {
            return num == null ? "" : num.toString();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p067e.p304t.p305a.p306d.p307v.p308g.PersistentIdentity.AbstractC4794a
        public Integer create() {
            return 30000;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p067e.p304t.p305a.p306d.p307v.p308g.PersistentIdentity.AbstractC4794a
        public Integer load(String str) {
            return Integer.valueOf(str);
        }
    }

    public PersistentSessionIntervalTime(Future<SharedPreferences> future) {
        super(future, "session_interval_time", new C4796a());
    }
}
