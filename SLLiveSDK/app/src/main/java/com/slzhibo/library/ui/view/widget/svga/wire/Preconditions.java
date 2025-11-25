package com.slzhibo.library.ui.view.widget.svga.wire;

/* access modifiers changed from: package-private */
public final class Preconditions {
    private Preconditions() {
    }

    static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }
}
