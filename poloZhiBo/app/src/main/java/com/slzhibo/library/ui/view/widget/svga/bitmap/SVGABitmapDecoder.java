package com.slzhibo.library.ui.view.widget.svga.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* compiled from: SVGABitmapDecoder.kt */
/* loaded from: classes3.dex */
public abstract class SVGABitmapDecoder<T> {
    public abstract Bitmap onDecode(T t, BitmapFactory.Options options);

    public final Bitmap decodeBitmapFrom(T t, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = i > 0 && i2 > 0;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap onDecode = onDecode(t, options);
        if (!options.inJustDecodeBounds) {
            return onDecode;
        }
        options.inSampleSize = BitmapSampleSizeCalculator.INSTANCE.calculate(options, i, i2);
        options.inJustDecodeBounds = false;
        return onDecode(t, options);
    }
}
