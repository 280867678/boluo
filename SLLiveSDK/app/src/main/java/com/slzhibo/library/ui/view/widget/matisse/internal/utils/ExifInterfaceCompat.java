package com.slzhibo.library.ui.view.widget.matisse.internal.utils;

import android.media.ExifInterface;
import java.io.IOException;

/* access modifiers changed from: package-private */
public final class ExifInterfaceCompat {
    public static ExifInterface newInstance(String str) throws IOException {
        if (str != null) {
            return new ExifInterface(str);
        }
        throw new NullPointerException("filename should not be null");
    }
}
