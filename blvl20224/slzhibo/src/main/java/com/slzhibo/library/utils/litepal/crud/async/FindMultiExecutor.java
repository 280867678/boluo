package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.FindMultiCallback;

/* loaded from: classes2.dex */
public class FindMultiExecutor<T> extends AsyncExecutor {
    public FindMultiCallback<T> cb;

    public FindMultiCallback<T> getListener() {
        return this.cb;
    }

    public void listen(FindMultiCallback<T> findMultiCallback) {
        this.cb = findMultiCallback;
        execute();
    }
}
