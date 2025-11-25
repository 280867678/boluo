package com.slzhibo.library.analytics.data.persistent;

import android.content.SharedPreferences;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.concurrent.Future;

/* renamed from: e.t.a.d.v.g.g */
/* loaded from: classes2.dex */
public class PersistentSuperProperties extends PersistentIdentity<JSONObject> {

    /* compiled from: PersistentSuperProperties.java */
    /* renamed from: e.t.a.d.v.g.g$a */
    /* loaded from: classes2.dex */
    public class C4797a implements AbstractC4794a<JSONObject> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public String mo4455a(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = create();
            }
            return jSONObject.toString();
        }

        @Override // p067e.p304t.p305a.p306d.p307v.p308g.PersistentIdentity.AbstractC4794a
        public JSONObject create() {
            return new JSONObject();
        }

        @Override // p067e.p304t.p305a.p306d.p307v.p308g.PersistentIdentity.AbstractC4794a
        public JSONObject load(String str) {
            try {
                return new JSONObject(str);
            } catch (JSONException unused) {
                return new JSONObject();
            }
        }
    }

    public PersistentSuperProperties(Future<SharedPreferences> future) {
        super(future, "super_properties", new C4797a());
    }
}
