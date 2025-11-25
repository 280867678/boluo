package com.slzhibo.library.analytics;

import org.json.JSONObject;

import java.util.LinkedHashMap;

/* renamed from: e.t.a.d.h */
/* loaded from: classes2.dex */
public final class PropertyBuilder {

    /* renamed from: a */
    public final LinkedHashMap<String, Object> f17541a = new LinkedHashMap<>();

    /* renamed from: b */
    public static PropertyBuilder m4561b() {
        return new PropertyBuilder();
    }

    /* renamed from: a */
    public PropertyBuilder m4562a(String str, Object obj) {
        this.f17541a.put(str, obj);
        return this;
    }

    /* renamed from: a */
    public JSONObject m4563a() {
        this.f17541a.remove(null);
        if (this.f17541a.isEmpty()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : this.f17541a.keySet()) {
            try {
                jSONObject.put(str, this.f17541a.get(str));
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }
}
