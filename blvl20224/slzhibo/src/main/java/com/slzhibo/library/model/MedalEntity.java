package com.slzhibo.library.model;

import android.text.TextUtils;
import com.slzhibo.library.R$string;
import e.b.a.b.r;
import e.t.a.i.e0;

/* loaded from: classes2.dex */
public class MedalEntity {
    public String desc;
    public long endTime;
    public String markId;
    public String markUrl;
    public int pos = -1;

    public long getEndTime() {
        return this.endTime * 1000;
    }

    public String getEndTimeStr() {
        String a2 = r.a(getEndTime(), 1);
        if (TextUtils.isEmpty(a2)) {
            return e0.a(R$string.fq_1_day);
        }
        if (a2.contains("-")) {
            return null;
        }
        return a2;
    }
}
