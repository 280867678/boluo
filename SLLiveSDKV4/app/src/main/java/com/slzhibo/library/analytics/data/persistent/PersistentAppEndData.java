package com.slzhibo.library.analytics.data.persistent;

import android.content.SharedPreferences;
import com.slzhibo.library.analytics.data.persistent.PersistentIdentity;
import java.util.concurrent.Future;

/* loaded from: classes3.dex */
public class PersistentAppEndData extends PersistentIdentity<String> {
    public PersistentAppEndData(Future<SharedPreferences> future) {
        super(future, "app_end_data", new PersistentIdentity.PersistentSerializer<String>() { // from class: com.slzhibo.library.analytics.data.persistent.PersistentAppEndData.1
            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            public String create() {
                return "";
            }

            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            /* renamed from: load  reason: avoid collision after fix types in other method */
            public String load2(String str) {
                return str;
            }

            public String save(String str) {
                return str == null ? create() : str;
            }
        });
    }
}
