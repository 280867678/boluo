package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.FindCallback;

/* loaded from: classes2.dex */
public class FindExecutor<T> extends AsyncExecutor {

    /* renamed from: cb */
    public FindCallback<T> f9750cb;

    public FindCallback<T> getListener() {
        return this.f9750cb;
    }

    public void listen(FindCallback<T> findCallback) {
        this.f9750cb = findCallback;
        execute();
    }
}
