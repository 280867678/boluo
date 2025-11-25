package com.slzhibo.library.analytics.data.persistent;

import android.content.SharedPreferences;
import com.slzhibo.library.analytics.data.persistent.PersistentIdentity;
import java.util.concurrent.Future;

/* loaded from: classes2.dex */
public class PersistentRemoteSDKConfig extends PersistentIdentity<String> {
    public PersistentRemoteSDKConfig(Future<SharedPreferences> future) {
        super(future, "sensorsdata_sdk_configuration", new PersistentIdentity.PersistentSerializer<String>() { // from class: com.slzhibo.library.analytics.data.persistent.PersistentRemoteSDKConfig.1
            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            public String create() {
                return null;
            }

            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            /* renamed from: load  reason: avoid collision after fix types in other method */
            public String load2(String str) {
                return str;
            }

            /* renamed from: save  reason: avoid collision after fix types in other method */
            public String save2(String str) {
                return str;
            }

            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            public /* bridge */ /* synthetic */ String save(String str) {
                String str2 = str;
                save2(str2);
                return str2;
            }
        });
    }
}
