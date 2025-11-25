package com.slzhibo.library.analytics.data.persistent;

import android.content.SharedPreferences;

import java.util.concurrent.Future;

/* renamed from: e.t.a.d.v.g.a */
/* loaded from: classes2.dex */
public class PersistentAppEndData extends PersistentIdentity<String> {

    /* compiled from: PersistentAppEndData.java */
    /* renamed from: e.t.a.d.v.g.a$a */
    /* loaded from: classes2.dex */
    public class C4791a implements AbstractC4794a<String> {
        @Override // p067e.p304t.p305a.p306d.p307v.p308g.PersistentIdentity.AbstractC4794a
        public String create() {
            return "";
        }

        @Override // p067e.p304t.p305a.p306d.p307v.p308g.PersistentIdentity.AbstractC4794a
        /* renamed from: load  reason: avoid collision after fix types in other method */
        public String load2(String str) {
            return str;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public String mo4455a(String str) {
            return str == null ? create() : str;
        }
    }

    public PersistentAppEndData(Future<SharedPreferences> future) {
        super(future, "app_end_data", new C4791a());
    }
}
