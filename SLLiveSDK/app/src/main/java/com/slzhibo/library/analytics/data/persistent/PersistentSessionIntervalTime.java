package com.slzhibo.library.analytics.data.persistent;

import android.content.SharedPreferences;
import com.slzhibo.library.analytics.data.persistent.PersistentIdentity;
import java.util.concurrent.Future;

public class PersistentSessionIntervalTime extends PersistentIdentity<Integer> {
    public PersistentSessionIntervalTime(Future<SharedPreferences> future) {
        super(future, "session_interval_time", new PersistentIdentity.PersistentSerializer<Integer>() {
            /* class com.slzhibo.library.analytics.data.persistent.PersistentSessionIntervalTime.AnonymousClass1 */

            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            public Integer load(String str) {
                return Integer.valueOf(str);
            }

            public String save(Integer num) {
                return num == null ? "" : num.toString();
            }

            @Override // com.slzhibo.library.analytics.data.persistent.PersistentIdentity.PersistentSerializer
            public Integer create() {
                return 30000;
            }
        });
    }
}
