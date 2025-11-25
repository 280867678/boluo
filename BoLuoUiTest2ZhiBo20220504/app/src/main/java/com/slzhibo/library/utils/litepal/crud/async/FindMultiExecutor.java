package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.FindMultiCallback;

/* loaded from: classes2.dex */
public class FindMultiExecutor<T> extends AsyncExecutor {

    /* renamed from: cb */
    public FindMultiCallback<T> f9751cb;

    public FindMultiCallback<T> getListener() {
        return this.f9751cb;
    }

    public void listen(FindMultiCallback<T> findMultiCallback) {
        this.f9751cb = findMultiCallback;
        execute();
    }
}
