package com.slzhibo.library.utils.litepal.crud.async;

import com.slzhibo.library.utils.litepal.crud.callback.SaveCallback;

/* loaded from: classes2.dex */
public class SaveExecutor extends AsyncExecutor {

    /* renamed from: cb */
    public SaveCallback f9752cb;

    public SaveCallback getListener() {
        return this.f9752cb;
    }

    public void listen(SaveCallback saveCallback) {
        this.f9752cb = saveCallback;
        execute();
    }
}
