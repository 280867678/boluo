package com.slzhibo.library.ui.view.widget.svga.wire;

/* loaded from: classes2.dex */
public final class Preconditions {
    public static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }
}
