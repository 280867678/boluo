package com.slzhibo.library.analytics.data.persistent;

import android.content.SharedPreferences;
import com.slzhibo.library.analytics.data.persistent.PersistentIdentity;
import java.util.concurrent.Future;

/* loaded from: classes2.dex */
public class PersistentAppPaused extends PersistentIdentity<Long> {
    public PersistentAppPaused(Future<SharedPreferences> future) {
        super(future, "app_end_time", new PersistentIdentity.PersistentSerializer<Long>() { // from class: com.slzhibo.library.analytics.data.persistent.PersistentAppPaused.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            public Long load(String str) {
                return Long.valueOf(str);
            }

            public String save(Long l2) {
                return l2 == null ? create().toString() : String.valueOf(l2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            public Long create() {
                return 0L;
            }
        });
    }
}
