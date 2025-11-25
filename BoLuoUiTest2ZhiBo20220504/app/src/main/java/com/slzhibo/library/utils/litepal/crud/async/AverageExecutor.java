package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.AverageCallback;

/* loaded from: classes2.dex */
public class AverageExecutor extends AsyncExecutor {

    /* renamed from: cb */
    public AverageCallback f9748cb;

    public AverageCallback getListener() {
        return this.f9748cb;
    }

    public void listen(AverageCallback averageCallback) {
        this.f9748cb = averageCallback;
        execute();
    }
}
