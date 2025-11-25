package com.slzhibo.library.ui.view.widget.luban;

import java.io.File;

/* loaded from: classes11.dex */
public interface OnCompressListener {
    void onError(Throwable th);

    void onStart();

    void onSuccess(File file);
}
