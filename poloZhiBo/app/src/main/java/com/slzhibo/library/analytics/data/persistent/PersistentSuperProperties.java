package com.slzhibo.library.analytics.data.persistent;

import android.content.SharedPreferences;
import com.slzhibo.library.analytics.data.persistent.PersistentIdentity;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PersistentSuperProperties extends PersistentIdentity<JSONObject> {
    public PersistentSuperProperties(Future<SharedPreferences> future) {
        super(future, "super_properties", new PersistentIdentity.PersistentSerializer<JSONObject>() { // from class: com.slzhibo.library.analytics.data.persistent.PersistentSuperProperties.1
            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            public JSONObject load(String str) {
                try {
                    return new JSONObject(str);
                } catch (JSONException unused) {
                    return new JSONObject();
                }
            }

            public String save(JSONObject jSONObject) {
                if (jSONObject == null) {
                    jSONObject = create();
                }
                return jSONObject.toString();
            }

            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            public JSONObject create() {
                return new JSONObject();
            }
        });
    }
}
