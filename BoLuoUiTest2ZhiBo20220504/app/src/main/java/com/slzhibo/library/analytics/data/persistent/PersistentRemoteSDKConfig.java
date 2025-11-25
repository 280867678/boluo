package com.slzhibo.library.analytics.data.persistent;

import android.content.SharedPreferences;

import java.util.concurrent.Future;

/* renamed from: e.t.a.d.v.g.e */
/* loaded from: classes2.dex */
public class PersistentRemoteSDKConfig extends PersistentIdentity<String> {

    /* compiled from: PersistentRemoteSDKConfig.java */
    /* renamed from: e.t.a.d.v.g.e$a */
    /* loaded from: classes2.dex */
    public class C4795a implements AbstractC4794a<String> {
        @Override // p067e.p304t.p305a.p306d.p307v.p308g.PersistentIdentity.AbstractC4794a
        /* renamed from: a */
        public /* bridge */ /* synthetic */ String mo4455a(String str) {
            String str2 = str;
            m4457a(str2);
            return str2;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public String m4457a(String str) {
            return str;
        }

        @Override // p067e.p304t.p305a.p306d.p307v.p308g.PersistentIdentity.AbstractC4794a
        public String create() {
            return null;
        }

        @Override // p067e.p304t.p305a.p306d.p307v.p308g.PersistentIdentity.AbstractC4794a
        /* renamed from: load  reason: avoid collision after fix types in other method */
        public String load2(String str) {
            return str;
        }
    }

    public PersistentRemoteSDKConfig(Future<SharedPreferences> future) {
        super(future, "sensorsdata_sdk_configuration", new C4795a());
    }
}
