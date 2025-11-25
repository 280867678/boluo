package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.CountCallback;

/* loaded from: classes2.dex */
public class CountExecutor extends AsyncExecutor {

    /* renamed from: cb */
    public CountCallback f9749cb;

    public CountCallback getListener() {
        return this.f9749cb;
    }

    public void listen(CountCallback countCallback) {
        this.f9749cb = countCallback;
        execute();
    }
}
