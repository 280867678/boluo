package com.slzhibo.library.utils.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.support.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public class RoundedCornersTransformation extends e.t.a.i.p0.a {

    /* renamed from: a  reason: collision with root package name */
    public int f5889a;

    /* renamed from: b  reason: collision with root package name */
    public int f5890b;

    /* renamed from: c  reason: collision with root package name */
    public int f5891c;

    /* renamed from: d  reason: collision with root package name */
    public CornerType f5892d;

    /* loaded from: classes2.dex */
    public enum CornerType {
        ALL,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT,
        OTHER_TOP_LEFT,
        OTHER_TOP_RIGHT,
        OTHER_BOTTOM_LEFT,
        OTHER_BOTTOM_RIGHT,
        DIAGONAL_FROM_TOP_LEFT,
        DIAGONAL_FROM_TOP_RIGHT
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5893a = new int[CornerType.values().length];

        static {
            try {
                f5893a[CornerType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5893a[CornerType.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5893a[CornerType.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5893a[CornerType.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5893a[CornerType.BOTTOM_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5893a[CornerType.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5893a[CornerType.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5893a[CornerType.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5893a[CornerType.RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5893a[CornerType.OTHER_TOP_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5893a[CornerType.OTHER_TOP_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5893a[CornerType.OTHER_BOTTOM_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f5893a[CornerType.OTHER_BOTTOM_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f5893a[CornerType.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f5893a[CornerType.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public RoundedCornersTransformation(int i2, int i3) {
        this(i2, i3, CornerType.ALL);
    }

    @Override // e.t.a.i.p0.a
    public Bitmap a(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i2, int i3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmap2 = bitmapPool.get(width, height, Bitmap.Config.ARGB_8888);
        bitmap2.setHasAlpha(true);
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        l(canvas, paint, width, height);
        return bitmap2;
    }

    public final void b(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5890b;
        RectF rectF = new RectF(f2 - i2, f3 - i2, f2, f3);
        int i3 = this.f5889a;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f5891c;
        canvas.drawRect(new RectF(i4, i4, f2 - this.f5889a, f3), paint);
        int i5 = this.f5889a;
        canvas.drawRect(new RectF(f2 - i5, this.f5891c, f2, f3 - i5), paint);
    }

    public final void c(Canvas canvas, Paint paint, float f2, float f3) {
        RectF rectF = new RectF(this.f5891c, f3 - this.f5890b, f2, f3);
        int i2 = this.f5889a;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f5891c;
        canvas.drawRect(new RectF(i3, i3, f2, f3 - this.f5889a), paint);
    }

    public final void d(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5891c;
        int i3 = this.f5890b;
        RectF rectF = new RectF(i2, i2, i2 + i3, i2 + i3);
        int i4 = this.f5889a;
        canvas.drawRoundRect(rectF, i4, i4, paint);
        int i5 = this.f5890b;
        RectF rectF2 = new RectF(f2 - i5, f3 - i5, f2, f3);
        int i6 = this.f5889a;
        canvas.drawRoundRect(rectF2, i6, i6, paint);
        int i7 = this.f5891c;
        canvas.drawRect(new RectF(i7, i7 + this.f5889a, f2 - this.f5890b, f3), paint);
        int i8 = this.f5891c;
        canvas.drawRect(new RectF(this.f5890b + i8, i8, f2, f3 - this.f5889a), paint);
    }

    public final void e(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5890b;
        int i3 = this.f5891c;
        RectF rectF = new RectF(f2 - i2, i3, f2, i3 + i2);
        int i4 = this.f5889a;
        canvas.drawRoundRect(rectF, i4, i4, paint);
        int i5 = this.f5891c;
        int i6 = this.f5890b;
        RectF rectF2 = new RectF(i5, f3 - i6, i5 + i6, f3);
        int i7 = this.f5889a;
        canvas.drawRoundRect(rectF2, i7, i7, paint);
        int i8 = this.f5891c;
        int i9 = this.f5889a;
        canvas.drawRect(new RectF(i8, i8, f2 - i9, f3 - i9), paint);
        int i10 = this.f5891c;
        int i11 = this.f5889a;
        canvas.drawRect(new RectF(i10 + i11, i10 + i11, f2, f3), paint);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof RoundedCornersTransformation) {
            RoundedCornersTransformation roundedCornersTransformation = (RoundedCornersTransformation) obj;
            if (roundedCornersTransformation.f5889a == this.f5889a && roundedCornersTransformation.f5890b == this.f5890b && roundedCornersTransformation.f5891c == this.f5891c && roundedCornersTransformation.f5892d == this.f5892d) {
                return true;
            }
        }
        return false;
    }

    public final void f(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5891c;
        RectF rectF = new RectF(i2, i2, i2 + this.f5890b, f3);
        int i3 = this.f5889a;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f5891c;
        canvas.drawRect(new RectF(this.f5889a + i4, i4, f2, f3), paint);
    }

    public final void g(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5891c;
        RectF rectF = new RectF(i2, i2, f2, i2 + this.f5890b);
        int i3 = this.f5889a;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        RectF rectF2 = new RectF(f2 - this.f5890b, this.f5891c, f2, f3);
        int i4 = this.f5889a;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.f5891c;
        int i6 = this.f5889a;
        canvas.drawRect(new RectF(i5, i5 + i6, f2 - i6, f3), paint);
    }

    public final void h(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5891c;
        RectF rectF = new RectF(i2, i2, f2, i2 + this.f5890b);
        int i3 = this.f5889a;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f5891c;
        RectF rectF2 = new RectF(i4, i4, i4 + this.f5890b, f3);
        int i5 = this.f5889a;
        canvas.drawRoundRect(rectF2, i5, i5, paint);
        int i6 = this.f5891c;
        int i7 = this.f5889a;
        canvas.drawRect(new RectF(i6 + i7, i6 + i7, f2, f3), paint);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return "com.slzhibo.library.utils.transformations.RoundedCornersTransformation.1".hashCode() + (this.f5889a * 10000) + (this.f5890b * 1000) + (this.f5891c * 100) + (this.f5892d.ordinal() * 10);
    }

    public final void i(Canvas canvas, Paint paint, float f2, float f3) {
        RectF rectF = new RectF(this.f5891c, f3 - this.f5890b, f2, f3);
        int i2 = this.f5889a;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(f2 - this.f5890b, this.f5891c, f2, f3);
        int i3 = this.f5889a;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.f5891c;
        int i5 = this.f5889a;
        canvas.drawRect(new RectF(i4, i4, f2 - i5, f3 - i5), paint);
    }

    public final void j(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5891c;
        RectF rectF = new RectF(i2, i2, i2 + this.f5890b, f3);
        int i3 = this.f5889a;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        RectF rectF2 = new RectF(this.f5891c, f3 - this.f5890b, f2, f3);
        int i4 = this.f5889a;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.f5891c;
        int i6 = this.f5889a;
        canvas.drawRect(new RectF(i5 + i6, i5, f2, f3 - i6), paint);
    }

    public final void k(Canvas canvas, Paint paint, float f2, float f3) {
        RectF rectF = new RectF(f2 - this.f5890b, this.f5891c, f2, f3);
        int i2 = this.f5889a;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.f5891c;
        canvas.drawRect(new RectF(i3, i3, f2 - this.f5889a, f3), paint);
    }

    public final void l(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5891c;
        float f4 = f2 - i2;
        float f5 = f3 - i2;
        switch (a.f5893a[this.f5892d.ordinal()]) {
            case 1:
                int i3 = this.f5891c;
                RectF rectF = new RectF(i3, i3, f4, f5);
                int i4 = this.f5889a;
                canvas.drawRoundRect(rectF, i4, i4, paint);
                return;
            case 2:
                m(canvas, paint, f4, f5);
                return;
            case 3:
                n(canvas, paint, f4, f5);
                return;
            case 4:
                a(canvas, paint, f4, f5);
                return;
            case 5:
                b(canvas, paint, f4, f5);
                return;
            case 6:
                o(canvas, paint, f4, f5);
                return;
            case 7:
                c(canvas, paint, f4, f5);
                return;
            case 8:
                f(canvas, paint, f4, f5);
                return;
            case 9:
                k(canvas, paint, f4, f5);
                return;
            case 10:
                i(canvas, paint, f4, f5);
                return;
            case 11:
                j(canvas, paint, f4, f5);
                return;
            case 12:
                g(canvas, paint, f4, f5);
                return;
            case 13:
                h(canvas, paint, f4, f5);
                return;
            case 14:
                d(canvas, paint, f4, f5);
                return;
            case 15:
                e(canvas, paint, f4, f5);
                return;
            default:
                int i5 = this.f5891c;
                RectF rectF2 = new RectF(i5, i5, f4, f5);
                int i6 = this.f5889a;
                canvas.drawRoundRect(rectF2, i6, i6, paint);
                return;
        }
    }

    public final void m(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5891c;
        int i3 = this.f5890b;
        RectF rectF = new RectF(i2, i2, i2 + i3, i2 + i3);
        int i4 = this.f5889a;
        canvas.drawRoundRect(rectF, i4, i4, paint);
        int i5 = this.f5891c;
        int i6 = this.f5889a;
        canvas.drawRect(new RectF(i5, i5 + i6, i5 + i6, f3), paint);
        int i7 = this.f5891c;
        canvas.drawRect(new RectF(this.f5889a + i7, i7, f2, f3), paint);
    }

    public final void n(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5890b;
        int i3 = this.f5891c;
        RectF rectF = new RectF(f2 - i2, i3, f2, i3 + i2);
        int i4 = this.f5889a;
        canvas.drawRoundRect(rectF, i4, i4, paint);
        int i5 = this.f5891c;
        canvas.drawRect(new RectF(i5, i5, f2 - this.f5889a, f3), paint);
        int i6 = this.f5889a;
        canvas.drawRect(new RectF(f2 - i6, this.f5891c + i6, f2, f3), paint);
    }

    public final void o(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5891c;
        RectF rectF = new RectF(i2, i2, f2, i2 + this.f5890b);
        int i3 = this.f5889a;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.f5891c;
        canvas.drawRect(new RectF(i4, i4 + this.f5889a, f2, f3), paint);
    }

    public String toString() {
        return "RoundedTransformation(radius=" + this.f5889a + ", margin=" + this.f5891c + ", diameter=" + this.f5890b + ", cornerType=" + this.f5892d.name() + ")";
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(("com.slzhibo.library.utils.transformations.RoundedCornersTransformation.1" + this.f5889a + this.f5890b + this.f5891c + this.f5892d).getBytes(Key.CHARSET));
    }

    public RoundedCornersTransformation(int i2, int i3, CornerType cornerType) {
        this.f5889a = i2;
        this.f5890b = this.f5889a * 2;
        this.f5891c = i3;
        this.f5892d = cornerType;
    }

    public final void a(Canvas canvas, Paint paint, float f2, float f3) {
        int i2 = this.f5891c;
        int i3 = this.f5890b;
        RectF rectF = new RectF(i2, f3 - i3, i2 + i3, f3);
        int i4 = this.f5889a;
        canvas.drawRoundRect(rectF, i4, i4, paint);
        int i5 = this.f5891c;
        canvas.drawRect(new RectF(i5, i5, i5 + this.f5890b, f3 - this.f5889a), paint);
        int i6 = this.f5891c;
        canvas.drawRect(new RectF(this.f5889a + i6, i6, f2, f3), paint);
    }
}
