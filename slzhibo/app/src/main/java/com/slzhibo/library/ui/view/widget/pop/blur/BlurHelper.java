package com.slzhibo.library.ui.view.widget.pop.blur;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSIllegalArgumentException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;
import android.widget.Toast;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

/* loaded from: classes11.dex */
public class BlurHelper {
    private static final String TAG = "BlurHelper";
    private static long startTime;

    public static boolean renderScriptSupported() {
        return Build.VERSION.SDK_INT > 17;
    }

    public static Bitmap blur(Context context, View view, float f, float f2) {
        return blur(context, view, f, f2, true);
    }

    public static Bitmap blur(Context context, View view, float f, float f2, boolean z) {
        return blur(context, view, f, f2, z, 0, 0);
    }

    public static Bitmap blur(Context context, View view, float f, float f2, boolean z, int i, int i2) {
        return blur(context, getViewBitmap(view, f, z, i, i2), view.getWidth(), view.getHeight(), f2);
    }

    public static Bitmap blur(Context context, Bitmap bitmap, int i, int i2, float f) {
        startTime = System.currentTimeMillis();
        if (renderScriptSupported()) {
            PopupLog.i(TAG, "脚本模糊");
            return scriptBlur(context, bitmap, i, i2, f);
        }
        PopupLog.i(TAG, "快速模糊");
        return fastBlur(context, bitmap, i, i2, f);
    }

    @TargetApi(17)
    public static Bitmap scriptBlur(Context context, Bitmap bitmap, int i, int i2, float f) {
        ScriptIntrinsicBlur scriptIntrinsicBlur = null;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        RenderScript create = RenderScript.create(context.getApplicationContext());
        Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap);
        Allocation createTyped = Allocation.createTyped(create, createFromBitmap.getType());
        try {
            scriptIntrinsicBlur = ScriptIntrinsicBlur.create(create, createFromBitmap.getElement());
        } catch (RSIllegalArgumentException e) {
            if (e.getMessage().contains("Unsuported element type")) {
                scriptIntrinsicBlur = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            }
        }
        if (scriptIntrinsicBlur == null) {
            PopupLog.e(TAG, "脚本模糊失败，转fastBlur");
            return fastBlur(context, bitmap, i, i2, f);
        }
        scriptIntrinsicBlur.setRadius(range(f, 0.0f, 20.0f));
        scriptIntrinsicBlur.setInput(createFromBitmap);
        scriptIntrinsicBlur.forEach(createTyped);
        createTyped.copyTo(bitmap);
        create.destroy();
        createFromBitmap.destroy();
        createTyped.destroy();
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        long currentTimeMillis = System.currentTimeMillis() - startTime;
        if (PopupLog.isOpenLog()) {
            toast(context, "模糊用时：【" + currentTimeMillis + "ms】");
        }
        PopupLog.i(TAG, "模糊用时：【" + currentTimeMillis + "ms】");
        return createScaledBitmap;
    }

    public static Bitmap fastBlur(Context context, Bitmap bitmap, int i, int i2, float f) {
        Bitmap doBlur;
        if (bitmap == null || bitmap.isRecycled() || (doBlur = FastBlur.doBlur(bitmap, (int) range(f, 0.0f, 20.0f), false)) == null || doBlur.isRecycled()) {
            return null;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(doBlur, i, i2, true);
        long currentTimeMillis = System.currentTimeMillis() - startTime;
        if (PopupLog.isOpenLog()) {
            toast(context, "模糊用时：【" + currentTimeMillis + "ms】");
        }
        PopupLog.i(TAG, "模糊用时：【" + currentTimeMillis + "ms】");
        return createScaledBitmap;
    }

    public static Bitmap getViewBitmap(View view, boolean z) {
        return getViewBitmap(view, 1.0f, z, 0, 0);
    }

    public static Bitmap getViewBitmap(View view, float f, boolean z, int i, int i2) {
        Bitmap bitmap;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            PopupLog.e("getViewBitmap  >>  宽或者高为空", new Object[0]);
            return null;
        }
        int statusBarHeight = PopupUiUtils.getStatusBarHeight();
        PopupLog.i("模糊原始图像分辨率 [" + view.getWidth() + " x " + view.getHeight() + "]");
        try {
            Bitmap createBitmap = Bitmap.createBitmap((int) (view.getWidth() * f), (int) (view.getHeight() * f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Matrix matrix = new Matrix();
            matrix.preScale(f, f);
            canvas.setMatrix(matrix);
            Drawable background = view.getBackground();
            if (background == null) {
                canvas.drawColor(Color.parseColor("#FAFAFA"));
            } else {
                background.draw(canvas);
            }
            if (z && statusBarHeight > 0 && Build.VERSION.SDK_INT >= 21 && (view.getContext() instanceof Activity)) {
                int statusBarColor = ((Activity) view.getContext()).getWindow().getStatusBarColor();
                Paint paint = new Paint(1);
                paint.setColor(statusBarColor);
                canvas.drawRect(new Rect(0, 0, view.getWidth(), statusBarHeight), paint);
            }
            view.draw(canvas);
            PopupLog.i("模糊缩放图像分辨率 [" + createBitmap.getWidth() + " x " + createBitmap.getHeight() + "]");
            if (i <= 0 && i2 <= 0) {
                return createBitmap;
            }
            int i3 = (int) (i * f);
            int i4 = (int) (i2 * f);
            try {
                return Bitmap.createBitmap(createBitmap, i3, i4, createBitmap.getWidth() - i3, createBitmap.getHeight() - i4, (Matrix) null, false);
            } catch (Exception unused) {
                System.gc();
                return bitmap;
            }
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    public static float range(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void toast(final Context context, final String str) {
        if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
            Toast.makeText(context.getApplicationContext(), str, 0).show();
        } else if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(new Runnable() { // from class: com.slzhibo.library.ui.view.widget.pop.blur.BlurHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    BlurHelper.toast(context, str);
                }
            });
        }
    }
}
