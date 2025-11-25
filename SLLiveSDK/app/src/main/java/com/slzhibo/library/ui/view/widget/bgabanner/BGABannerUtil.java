package com.slzhibo.library.ui.view.widget.bgabanner;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
//import android.support.annotation.DrawableRes;
//import android.support.annotation.NonNull;
//import android.support.annotation.Nullable;
//import android.support.v4.util.Pair;
//import android.support.v4.view.ViewCompat;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import androidx.core.view.ViewCompat;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.List;

public class BGABannerUtil {
    public static int getResizedDimension(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (i == 0) {
            return (int) (((double) i3) * (((double) i2) / ((double) i4)));
        } else if (i2 == 0) {
            return i;
        } else {
            double d = ((double) i4) / ((double) i3);
            double d2 = (double) i2;
            return ((double) i) * d > d2 ? (int) (d2 / d) : i;
        }
    }

    public static int dp2px(Context context, float f) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, f, context.getResources().getDisplayMetrics());
    }

    public static int sp2px(Context context, float f) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, f, context.getResources().getDisplayMetrics());
    }

    public static ImageView getItemImageView(Context context, @DrawableRes int i, BGALocalImageSize bGALocalImageSize, ImageView.ScaleType scaleType) {
        ImageView imageView = new ImageView(context);
        imageView.setImageBitmap(getScaledImageFromResource(context, i, bGALocalImageSize.getMaxWidth(), bGALocalImageSize.getMaxHeight(), bGALocalImageSize.getMinWidth(), bGALocalImageSize.getMinHeight()));
        imageView.setClickable(true);
        imageView.setScaleType(scaleType);
        return imageView;
    }

    public static void resetPageTransformer(List<? extends View> list) {
        if (list != null) {
            for (View view : list) {
                view.setVisibility(View.VISIBLE);
                ViewCompat.setAlpha(view, 1.0f);
                ViewCompat.setPivotX(view, ((float) view.getMeasuredWidth()) * 0.5f);
                ViewCompat.setPivotY(view, ((float) view.getMeasuredHeight()) * 0.5f);
                ViewCompat.setTranslationX(view, 0.0f);
                ViewCompat.setTranslationY(view, 0.0f);
                ViewCompat.setScaleX(view, 1.0f);
                ViewCompat.setScaleY(view, 1.0f);
                ViewCompat.setRotationX(view, 0.0f);
                ViewCompat.setRotationY(view, 0.0f);
                ViewCompat.setRotation(view, 0.0f);
            }
        }
    }

    public static boolean isIndexNotOutOfBounds(int i, Collection collection) {
        return isCollectionNotEmpty(collection) && i < collection.size();
    }

    public static boolean isCollectionEmpty(Collection collection, Collection... collectionArr) {
        if (collection == null || collection.isEmpty()) {
            return true;
        }
        for (Collection collection2 : collectionArr) {
            if (collection2 == null || collection2.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static boolean isCollectionNotEmpty(Collection collection, Collection... collectionArr) {
        return !isCollectionEmpty(collection, collectionArr);
    }

    @Nullable
    public static Bitmap getScaledImageFromResource(@NonNull Context context, int i, int i2, int i3, float f, float f2) {
        LoadBitmapPair<Throwable> imageFromResource;
        do {
            imageFromResource = getImageFromResource(context, i, i2, i3);
            if (imageFromResource != null && imageFromResource.first != null) {
                break;
            }
            i2 /= 2;
            i3 /= 2;
            if (imageFromResource == null || !(imageFromResource.second instanceof OutOfMemoryError) || ((float) i2) <= f) {
                break;
            }
        } while (((float) i3) > f2);
        if (imageFromResource == null) {
            return null;
        }
        return imageFromResource.first;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ab A[SYNTHETIC, Splitter:B:39:0x00ab] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00c7 A[SYNTHETIC, Splitter:B:50:0x00c7] */
    /* JADX WARNING: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    public static LoadBitmapPair<Throwable> getImageFromResource(@NonNull Context context, int i, int i2, int i3) {
        Throwable th;
        InputStream inputStream;
        OutOfMemoryError e;
        Exception e2;
        LoadBitmapPair<Throwable> loadBitmapPair;
        BitmapFactory.Options options = new BitmapFactory.Options();
        Bitmap.Config config = Bitmap.Config.RGB_565;
        if (i2 == 0 && i3 == 0) {
            try {
                options.inPreferredConfig = config;
                inputStream = context.getResources().openRawResource(i);
            } catch (OutOfMemoryError e3) {
                e = e3;
                inputStream = null;
                e.printStackTrace();
                LoadBitmapPair<Throwable> loadBitmapPair2 = new LoadBitmapPair<>(null, e);
                if (inputStream != null) {
                    return loadBitmapPair2;
                }
                inputStream.close();
                return loadBitmapPair2;
            } catch (Exception e4) {
                e2 = e4;
                inputStream = null;
                e2.printStackTrace();
                LoadBitmapPair<Throwable> loadBitmapPair3 = new LoadBitmapPair<>(null, e2);
                if (inputStream == null) {
                    return loadBitmapPair3;
                }
                try {
                    inputStream.close();
                    return loadBitmapPair3;
                } catch (IOException e5) {
                    e5.printStackTrace();
                    return loadBitmapPair3;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
                if (inputStream != null) {
                }
                throw th;
            }
            try {
                loadBitmapPair = new LoadBitmapPair<>(BitmapFactory.decodeStream(inputStream, null, options), null);
                inputStream.close();
            } catch (OutOfMemoryError e6) {
                e = e6;
            } catch (Exception e7) {
                e2 = e7;
                e2.printStackTrace();
                LoadBitmapPair<Throwable> loadBitmapPair32 = new LoadBitmapPair<>(null, e2);
                if (inputStream == null) {
                }
            }
        } else {
            options.inJustDecodeBounds = true;
            options.inPreferredConfig = config;
            InputStream openRawResource = context.getResources().openRawResource(i);
            try {
                BitmapFactory.decodeStream(openRawResource, null, options);
                openRawResource.reset();
                openRawResource.close();
                int i4 = options.outWidth;
                int i5 = options.outHeight;
                int resizedDimension = getResizedDimension(i2, i3, i4, i5);
                int resizedDimension2 = getResizedDimension(i3, i2, i5, i4);
                options.inJustDecodeBounds = false;
                options.inSampleSize = calculateInSampleSize(options, resizedDimension, resizedDimension2);
                options.inPreferredConfig = config;
                inputStream = context.getResources().openRawResource(i);
                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                inputStream.close();
                if (decodeStream == null || (decodeStream.getWidth() <= resizedDimension && decodeStream.getHeight() <= resizedDimension2)) {
                    loadBitmapPair = new LoadBitmapPair<>(decodeStream, null);
                } else {
                    LoadBitmapPair<Throwable> loadBitmapPair4 = new LoadBitmapPair<>(Bitmap.createScaledBitmap(decodeStream, resizedDimension, resizedDimension2, true), null);
                    decodeStream.recycle();
                    loadBitmapPair = loadBitmapPair4;
                }
            } catch (OutOfMemoryError e8) {
                e = e8;
                inputStream = openRawResource;
                e.printStackTrace();
                LoadBitmapPair<Throwable> loadBitmapPair22 = new LoadBitmapPair<>(null, e);
                if (inputStream != null) {
                }
            } catch (Exception e9) {
                e2 = e9;
                inputStream = openRawResource;
                try {
                    e2.printStackTrace();
                    LoadBitmapPair<Throwable> loadBitmapPair322 = new LoadBitmapPair<>(null, e2);
                    if (inputStream == null) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = openRawResource;
                if (inputStream != null) {
                }
                throw th;
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return loadBitmapPair;
    }

    /* access modifiers changed from: private */
    public static class LoadBitmapPair<S extends Throwable> extends Pair<Bitmap, S> {
        LoadBitmapPair(@Nullable Bitmap bitmap, @Nullable S s) {
            super(bitmap, s);
        }
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = 1;
        if (!(i == 0 || i2 == 0)) {
            int i4 = options.outHeight;
            int i5 = options.outWidth;
            if (i4 > i2 || i5 > i) {
                int i6 = i4 / 2;
                int i7 = i5 / 2;
                while (i6 / i3 >= i2 && i7 / i3 >= i) {
                    i3 *= 2;
                }
            }
        }
        return i3;
    }
}
