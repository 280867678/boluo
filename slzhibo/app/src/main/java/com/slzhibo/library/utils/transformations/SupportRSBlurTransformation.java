package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.slzhibo.library.utils.transformations.internal.FastBlur;
import com.slzhibo.library.utils.transformations.internal.RSBlur;
import com.slzhibo.library.utils.transformations.internal.SupportRSBlur;
import java.security.MessageDigest;

/* loaded from: classes12.dex */
public class SupportRSBlurTransformation extends BitmapTransformation {
    private static int DEFAULT_DOWN_SAMPLING = 1;
    private static final String ID = "com.slzhibo.library.utils.transformations.SupportRSBlurTransformation.1";
    private static int MAX_RADIUS = 25;
    private static final int VERSION = 1;
    private int radius;
    private int sampling;

    public SupportRSBlurTransformation() {
        this(MAX_RADIUS, DEFAULT_DOWN_SAMPLING);
    }

    public SupportRSBlurTransformation(int i) {
        this(i, DEFAULT_DOWN_SAMPLING);
    }

    public SupportRSBlurTransformation(int i, int i2) {
        this.radius = i;
        this.sampling = i2;
    }

    @Override // com.slzhibo.library.utils.transformations.BitmapTransformation
    protected Bitmap transform(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.sampling;
        Bitmap bitmap2 = bitmapPool.get(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap2);
        int i4 = this.sampling;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (Build.VERSION.SDK_INT < 18) {
            return FastBlur.blur(bitmap2, this.radius, true);
        }
        try {
            return SupportRSBlur.blur(context, bitmap2, this.radius);
        } catch (NoClassDefFoundError unused) {
            return RSBlur.blur(context, bitmap2, this.radius);
        } catch (RuntimeException unused2) {
            return FastBlur.blur(bitmap2, this.radius, true);
        }
    }

    public String toString() {
        return "SupportRSBlurTransformation(radius=" + this.radius + ", sampling=" + this.sampling + ")";
    }

    @Override // com.slzhibo.library.utils.transformations.BitmapTransformation, com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof SupportRSBlurTransformation) {
            SupportRSBlurTransformation supportRSBlurTransformation = (SupportRSBlurTransformation) obj;
            if (supportRSBlurTransformation.radius == this.radius && supportRSBlurTransformation.sampling == this.sampling) {
                return true;
            }
        }
        return false;
    }

    @Override // com.slzhibo.library.utils.transformations.BitmapTransformation, com.bumptech.glide.load.Key
    public int hashCode() {
        return ID.hashCode() + (this.radius * 1000) + (this.sampling * 10);
    }

    @Override // com.slzhibo.library.utils.transformations.BitmapTransformation, com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((ID + this.radius + this.sampling).getBytes(Key.CHARSET));
    }
}
