package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.UpdateOrDeleteCallback;

/* loaded from: classes2.dex */
public class UpdateOrDeleteExecutor extends AsyncExecutor {

    /* renamed from: cb */
    public UpdateOrDeleteCallback f9753cb;

    public UpdateOrDeleteCallback getListener() {
        return this.f9753cb;
    }

    public void listen(UpdateOrDeleteCallback updateOrDeleteCallback) {
        this.f9753cb = updateOrDeleteCallback;
        execute();
    }
}
