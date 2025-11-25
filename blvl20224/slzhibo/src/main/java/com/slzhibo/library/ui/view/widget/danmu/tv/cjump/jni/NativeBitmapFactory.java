package com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Field;

/* loaded from: classes2.dex */
public class NativeBitmapFactory {

    /* renamed from: a  reason: collision with root package name */
    public static Field f5120a = null;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f5121b = false;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f5122c = false;

    public static void a() {
        try {
            f5120a = Bitmap.Config.class.getDeclaredField("nativeInt");
            f5120a.setAccessible(true);
        } catch (NoSuchFieldException e2) {
            f5120a = null;
            e2.printStackTrace();
        }
    }

    public static void b() {
        if (!f5122c) {
            if (!DeviceUtils.g() && !DeviceUtils.h()) {
                f5122c = true;
                f5121b = false;
            } else if (!f5121b) {
                try {
                    if (Build.VERSION.SDK_INT < 11 || Build.VERSION.SDK_INT >= 23) {
                        f5122c = true;
                        f5121b = false;
                    } else {
                        System.loadLibrary("ndkbitmap");
                        f5121b = true;
                    }
                } catch (Error e2) {
                    e2.printStackTrace();
                    f5122c = true;
                    f5121b = false;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    f5122c = true;
                    f5121b = false;
                }
                if (f5121b) {
                    if (!init()) {
                        release();
                        f5122c = true;
                        f5121b = false;
                    } else {
                        a();
                        if (!d()) {
                            release();
                            f5122c = true;
                            f5121b = false;
                        }
                    }
                }
                Log.e("NativeBitmapFactory", "loaded" + f5121b);
            }
        }
    }

    public static synchronized void c() {
        synchronized (NativeBitmapFactory.class) {
            boolean z = f5121b;
            f5120a = null;
            f5121b = false;
            if (z) {
                release();
            }
        }
    }

    public static native Bitmap createBitmap(int i2, int i3, int i4, boolean z);

    public static native Bitmap createBitmap19(int i2, int i3, int i4, boolean z);

    @SuppressLint({"NewApi"})
    public static boolean d() {
        if (f5120a == null) {
            return false;
        }
        Bitmap bitmap = null;
        try {
            try {
                bitmap = b(2, 2, Bitmap.Config.ARGB_8888, true);
                boolean z = bitmap != null && bitmap.getWidth() == 2 && bitmap.getHeight() == 2;
                if (z) {
                    if (Build.VERSION.SDK_INT >= 17 && !bitmap.isPremultiplied()) {
                        bitmap.setPremultiplied(true);
                    }
                    Canvas canvas = new Canvas(bitmap);
                    Paint paint = new Paint();
                    paint.setColor(-65536);
                    paint.setTextSize(20.0f);
                    canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), paint);
                    canvas.drawText("TestLib", 0.0f, 0.0f, paint);
                    if (Build.VERSION.SDK_INT >= 17) {
                        z = bitmap.isPremultiplied();
                    }
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
                return z;
            } catch (Error unused) {
                if (bitmap != null) {
                    bitmap.recycle();
                }
                return false;
            } catch (Exception e2) {
                Log.e("NativeBitmapFactory", "exception:" + e2.toString());
                if (bitmap != null) {
                    bitmap.recycle();
                }
                return false;
            }
        } catch (Throwable th) {
            if (bitmap != null) {
                bitmap.recycle();
            }
            throw th;
        }
    }

    public static native boolean init();

    public static native boolean release();

    public static int a(Bitmap.Config config) {
        try {
            if (f5120a == null) {
                return 0;
            }
            return f5120a.getInt(config);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return 0;
        } catch (IllegalArgumentException e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    public static Bitmap a(int i2, int i3, Bitmap.Config config) {
        return a(i2, i3, config, config.equals(Bitmap.Config.ARGB_4444) || config.equals(Bitmap.Config.ARGB_8888));
    }

    public static synchronized Bitmap a(int i2, int i3, Bitmap.Config config, boolean z) {
        synchronized (NativeBitmapFactory.class) {
            if (f5121b && f5120a != null) {
                return b(i2, i3, config, z);
            }
            return Bitmap.createBitmap(i2, i3, config);
        }
    }

    public static Bitmap b(int i2, int i3, Bitmap.Config config, boolean z) {
        int a2 = a(config);
        return Build.VERSION.SDK_INT == 19 ? createBitmap19(i2, i3, a2, z) : createBitmap(i2, i3, a2, z);
    }
}
