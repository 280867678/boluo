package com.slzhibo.library.ui.view.widget.luban;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public interface InputStreamProvider {
    String getPath();

    InputStream open() throws IOException;
}
