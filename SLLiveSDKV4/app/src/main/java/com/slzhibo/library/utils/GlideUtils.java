package com.slzhibo.library.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.DrawableRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import androidx.core.app.Fragment;
import androidx.core.content.ContextCompat;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.ImageView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.ImageUtils;
import com.blankj.utilcode.util.PathUtils;
import com.blankj.utilcode.util.RegexUtils;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.integration.webp.decoder.WebpDrawable;
import com.bumptech.glide.integration.webp.decoder.WebpDrawableTransformation;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.interfaces.OnGlideDownloadCallback;
import com.slzhibo.library.ui.view.widget.svga.SVGADynamicEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.BlurTransformation;
import com.slzhibo.library.utils.transformations.GrayscaleTransformation;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* loaded from: classes3.dex */
public class GlideUtils {
    private static final int BLUR_RADIUS = 25;
    private static final int BLUR_SAMPLING = 6;
    private static Map<String, String> cacheMap = new HashMap();

    private GlideUtils() {
    }

    public static void loadAvatar(Context context, ImageView imageView, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i)).apply((BaseRequestOptions<?>) getCircleImageOptions()).into(imageView);
        }
    }

    public static void loadAvatar(Fragment fragment, ImageView imageView, String str) {
        loadAvatar(fragment, imageView, str, R$drawable.fq_ic_placeholder_avatar);
    }

    public static void loadAvatar(Context context, ImageView imageView, String str) {
        loadAvatar(context, imageView, str, R$drawable.fq_ic_placeholder_avatar);
    }

    public static void loadAvatar(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        loadAvatar(fragment.getContext(), imageView, str, i);
    }

    public static void loadAvatar(final Context context, final ImageView imageView, String str, @DrawableRes final int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            imageView.setImageResource(i);
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByCircle(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByCircle(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.1
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@Nullable Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@Nullable Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i);
                        }

                        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                            GlideUtils.loadAvatarByObservable(context, imageView, file, i, formatDownUrl);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadAvatar(final Context context, final ImageView imageView, final String str, final int i, final int i2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
            } else if (!isEncryptionAvatarUrl(str)) {
                loadTargetToImageByCircle(context, imageView, str, i, i2, R$drawable.fq_ic_placeholder_avatar_white);
            } else if (isLocalCachePath(str)) {
                loadTargetToImageByCircle(context, imageView, cacheMapGet(str), i, i2, R$drawable.fq_ic_placeholder_avatar_white);
            } else {
                try {
                    Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.2
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@Nullable Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@Nullable Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
                        }

                        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                            GlideUtils.loadAvatarByObservable(context, imageView, file, R$drawable.fq_ic_placeholder_avatar_white, i, i2, str);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
                }
            }
        }
    }

    public static void loadLivingGif(Context context, ImageView imageView) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asGif().load(Integer.valueOf(R$drawable.fq_ic_living_icon_circle_gif_2)).placeholder(R$drawable.fq_ic_living_icon_circle).into(imageView);
        }
    }

    public static void loadLocalImage(Context context, ImageView imageView, Object obj, int i, @DrawableRes int i2) {
        Glide.with(context).load(obj).apply((BaseRequestOptions<?>) getBaseRequestOptions().format(DecodeFormat.PREFER_RGB_565).override(imageView.getWidth()).transform(new CenterCrop(), new RoundedCornersTransformation(ConvertUtils.dp2px(i), 0)).placeholder(i2)).into(imageView);
    }

    public static void loadLocalImage(Context context, ImageView imageView, Object obj) {
        Glide.with(context).load(obj).apply((BaseRequestOptions<?>) getBaseRequestOptions().format(DecodeFormat.PREFER_RGB_565).override(imageView.getWidth()).transform(new CenterCrop())).into(imageView);
    }

    public static void loadImage(Context context, ImageView imageView, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i)).centerCrop().into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        loadImage(context, imageView, str, i, false);
    }

    public static void loadImage(final Fragment fragment, final ImageView imageView, String str, @DrawableRes final int i) {
        if (isValidContextForGlide(fragment)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImage(fragment, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImage(fragment, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(fragment).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.3
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@Nullable Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@Nullable Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i);
                        }

                        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                            GlideUtils.loadImageByObservable(fragment, imageView, file, i, formatDownUrl);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadImage(final Context context, final ImageView imageView, String str, @DrawableRes final int i, final boolean z) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            final String formatDownUrl = formatDownUrl(str);
            if (!z && !isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImage(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImage(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.4
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@Nullable Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i);
                        }

                        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                            GlideUtils.loadImgByObservable(context, imageView, file, i, formatDownUrl, z);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@Nullable Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadImageByGray(final Context context, final ImageView imageView, String str, @DrawableRes final int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByGray(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByGray(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.5
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@Nullable Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i);
                        }

                        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                            GlideUtils.loadGrayImgByObservable(context, imageView, file, i, formatDownUrl);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@Nullable Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadImageNormal(Context context, ImageView imageView, String str) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getBaseRequestOptions()).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getLoadImageOptions()).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str, int i, int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getLoadImageOptions(i, i2)).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, Uri uri, Drawable drawable, int i, int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) getLoadImageOptions(i, i2, drawable)).into(imageView);
        }
    }

    public static void loadImageBlur(final Context context, final ImageView imageView, String str, @DrawableRes final int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByBlur(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByBlur(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.6
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@Nullable Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@Nullable Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i);
                        }

                        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                            GlideUtils.loadImageBlurByObservable(context, imageView, file, i, formatDownUrl);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadImageBlur(Context context, ImageView imageView, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i)).apply((BaseRequestOptions<?>) getLoadImageBlurOptions()).into(imageView);
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType.ALL, i)).into(imageView);
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, File file, int i) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(file).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType.ALL, i)).into(imageView);
        }
    }

    public static void loadRoundCornersImage(Fragment fragment, ImageView imageView, String str, int i, @DrawableRes int i2) {
        loadRoundCornersImage(fragment.getContext(), imageView, str, i, i2);
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i, @DrawableRes int i2) {
        loadRoundCornersImage(context, imageView, str, i, i2, RoundedCornersTransformation.CornerType.ALL, false);
    }

    public static void loadRoundCornersImage(final Context context, final ImageView imageView, String str, final int i, @DrawableRes final int i2, final RoundedCornersTransformation.CornerType cornerType, final boolean z) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            imageView.setImageResource(i2);
            final String formatDownUrl = formatDownUrl(str);
            if (!z && !isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByRoundCorners(context, imageView, formatDownUrl, i, i2, cornerType);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByRoundCorners(context, imageView, cacheMapGet(formatDownUrl), i, i2, cornerType);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.7
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@Nullable Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i2);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@Nullable Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i2);
                        }

                        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                            GlideUtils.loadRoundCornersImgByObservable(context, imageView, file, i, i2, formatDownUrl, cornerType, z);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i2);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i2);
                }
            }
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, @DrawableRes int i, int i2, RoundedCornersTransformation.CornerType cornerType) {
        Glide.with(context).asBitmap().load(Integer.valueOf(i)).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(cornerType, i2)).into(imageView);
    }

    public static void loadGifImage(final Context context, final ImageView imageView, String str, @DrawableRes final int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            final String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToGifImage(context, imageView, formatDownUrl, i);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToGifImage(context, imageView, cacheMapGet(formatDownUrl), i);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.8
                        @Override // com.bumptech.glide.request.target.Target
                        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                            onResourceReady((File) obj, (Transition<? super File>) transition);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@Nullable Drawable drawable) {
                            super.onLoadStarted(drawable);
                            imageView.setImageResource(i);
                        }

                        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                            GlideUtils.loadGifImgByObservable(context, imageView, file, i, formatDownUrl);
                        }

                        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                        public void onLoadFailed(@Nullable Drawable drawable) {
                            super.onLoadFailed(drawable);
                            imageView.setImageResource(i);
                        }
                    });
                } catch (Exception unused) {
                    imageView.setImageResource(i);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i);
                }
            }
        }
    }

    public static void loadGifImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        loadGifImage(fragment.getContext(), imageView, str, i);
    }

    public static void loadWebpImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            Glide.with(context).load(formatDownUrl(str)).apply((BaseRequestOptions<?>) geLoadWebpImageOptions(i)).into(imageView);
        }
    }

    public static void loadWebpImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        if (isValidContextForGlide(fragment)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
                return;
            }
            Glide.with(fragment).load(formatDownUrl(str)).apply((BaseRequestOptions<?>) geLoadWebpImageOptions(i)).into(imageView);
        }
    }

    public static File decodeImage(String str, File file, File file2) {
        if (str.contains("_s1")) {
            return decodeImageS1File(file, file2);
        }
        if (str.contains("_s3") || str.contains("mback")) {
            return decodeImageS3File(file, file2);
        }
        return decodeImageFile(file, file2);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File decodeImageFile(File file, File file2) {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        Exception e;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    try {
                        byte[] bArr = new byte[5000];
                        while (fileInputStream.read(bArr) != -1) {
                            fileOutputStream.write(bArr);
                        }
                        fileOutputStream.flush();
                        try {
                            fileInputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        return file2;
                    } catch (Exception e4) {
                        e = e4;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e6) {
                                e6.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e8) {
                            e8.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e9) {
                e = e9;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                if (fileInputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            fileOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File decodeImageS1File(File file, File file2) {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        Exception e;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Exception e2) {
            e = e2;
            fileOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
            fileInputStream = null;
        }
        try {
            fileOutputStream = new FileOutputStream(file2);
            try {
                try {
                    byte[] bArr = new byte[5000];
                    while (fileInputStream.read(bArr) != -1) {
                        byte b2 = bArr[0];
                        bArr[0] = bArr[1];
                        bArr[1] = b2;
                        fileOutputStream.write(bArr);
                    }
                    fileOutputStream.flush();
                    try {
                        fileInputStream.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    try {
                        fileOutputStream.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                    return file2;
                } catch (Exception e5) {
                    e = e5;
                    e.printStackTrace();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception e8) {
                        e8.printStackTrace();
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception e9) {
                        e9.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            if (fileInputStream != null) {
            }
            if (fileOutputStream != null) {
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File decodeImageS3File(File file, File file2) {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        Exception e;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    try {
                        byte[] bArr = new byte[1];
                        byte b2 = -1;
                        while (true) {
                            int read = fileInputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            if (b2 == -1) {
                                b2 = bArr[0];
                                bArr = new byte[4096];
                            } else {
                                byte[] bArr2 = new byte[read];
                                for (int i = 0; i < read; i++) {
                                    bArr2[i] = (byte) (bArr[i] ^ b2);
                                }
                                fileOutputStream.write(bArr2);
                            }
                        }
                        fileOutputStream.flush();
                        try {
                            fileInputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        return file2;
                    } catch (Exception e4) {
                        e = e4;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e6) {
                                e6.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e8) {
                            e8.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e9) {
                e = e9;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                if (fileInputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            fileOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            fileInputStream = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File decodeVideoFile(File file, File file2) {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        Exception e;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    try {
                        byte[] bArr = new byte[fileInputStream.available()];
                        byte b2 = -1;
                        while (true) {
                            int read = fileInputStream.read(bArr, 0, bArr.length);
                            if (read == -1) {
                                break;
                            } else if (b2 == -1) {
                                int length = bArr.length - 1;
                                byte[] bArr2 = new byte[length];
                                byte b3 = bArr[0];
                                for (int i = 1; i < length; i++) {
                                    bArr2[i - 1] = (byte) (bArr[i] ^ b3);
                                }
                                fileOutputStream.write(bArr2, 0, length);
                                b2 = b3;
                            } else {
                                byte[] bArr3 = new byte[bArr.length];
                                for (int i2 = 0; i2 < bArr.length; i2++) {
                                    bArr3[i2] = (byte) (bArr[i2] ^ b2);
                                }
                                fileOutputStream.write(bArr3, 0, read);
                            }
                        }
                        fileOutputStream.flush();
                        try {
                            fileInputStream.close();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        return file2;
                    } catch (Exception e4) {
                        e = e4;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e6) {
                                e6.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e8) {
                            e8.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Exception e9) {
                e = e9;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                if (fileInputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            fileOutputStream = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            fileInputStream = null;
        }
    }

    public static boolean isEncryptionAvatarUrl(String str) {
        return !TextUtils.isEmpty(str) && (str.contains("_s1") || str.contains("_s3") || str.contains("mback"));
    }

    public static boolean isValidContextForGlide(Context context) {
        if (context == null) {
            return false;
        }
        if (context instanceof Activity) {
            return !((Activity) context).isFinishing();
        }
        return true;
    }

    public static boolean isValidContextForGlide(Fragment fragment) {
        return (fragment == null || fragment.getActivity() == null || fragment.getActivity().isFinishing()) ? false : true;
    }

    public static void loadImageByObservable(final Fragment fragment, final ImageView imageView, final File file, @DrawableRes final int i, final String str) {
        if (isValidContextForGlide(fragment)) {
            Observable.just(true).map(new Function<Boolean, File>() { // from class: com.slzhibo.library.utils.GlideUtils.10
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() { // from class: com.slzhibo.library.utils.GlideUtils.9
                @Override // io.reactivex.Observer
                public void onComplete() {
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImage(fragment, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadImgByObservable(Context context, ImageView imageView, File file, @DrawableRes int i, String str) {
        loadImgByObservable(context, imageView, file, i, str, false);
    }

    public static void loadImgByObservable(final Context context, final ImageView imageView, final File file, @DrawableRes final int i, final String str, final boolean z) {
        if (isValidContextForGlide(context)) {
            Observable.just(true).map(new Function<Boolean, File>() { // from class: com.slzhibo.library.utils.GlideUtils.12
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str, z);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() { // from class: com.slzhibo.library.utils.GlideUtils.11
                @Override // io.reactivex.Observer
                public void onComplete() {
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImage(context, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadGrayImgByObservable(final Context context, final ImageView imageView, final File file, @DrawableRes final int i, final String str) {
        if (isValidContextForGlide(context)) {
            Observable.just(true).map(new Function<Boolean, File>() { // from class: com.slzhibo.library.utils.GlideUtils.14
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() { // from class: com.slzhibo.library.utils.GlideUtils.13
                @Override // io.reactivex.Observer
                public void onComplete() {
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImageByGray(context, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadGifImgByObservable(final Context context, final ImageView imageView, final File file, @DrawableRes final int i, final String str) {
        if (isValidContextForGlide(context)) {
            Observable.just(true).map(new Function<Boolean, File>() { // from class: com.slzhibo.library.utils.GlideUtils.16
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() { // from class: com.slzhibo.library.utils.GlideUtils.15
                @Override // io.reactivex.Observer
                public void onComplete() {
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToGifImage(context, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadAvatarByObservable(final Context context, final ImageView imageView, final File file, @DrawableRes final int i, final String str) {
        if (isValidContextForGlide(context)) {
            Observable.just(true).map(new Function<Boolean, File>() { // from class: com.slzhibo.library.utils.GlideUtils.18
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() { // from class: com.slzhibo.library.utils.GlideUtils.17
                @Override // io.reactivex.Observer
                public void onComplete() {
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImageByCircle(context, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static void loadAvatarByObservable(final Context context, final ImageView imageView, final File file, @DrawableRes final int i, final int i2, final int i3, final String str) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i);
        } else {
            Observable.just(true).map(new Function() { // from class: com.slzhibo.library.utils.-$$Lambda$GlideUtils$0DaIp3fKEATGS26VyjPk9xKCf7Q
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    File formatDecodeImage2File;
                    Boolean bool = (Boolean) obj;
                    formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                    return formatDecodeImage2File;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() { // from class: com.slzhibo.library.utils.GlideUtils.19
                @Override // io.reactivex.Observer
                public void onComplete() {
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImageByCircle(context, imageView, file2.getAbsolutePath(), i2, i3, R$drawable.fq_ic_placeholder_avatar_white);
                }
            });
        }
    }

    public static void loadRoundCornersImgByObservable(Context context, ImageView imageView, File file, int i, @DrawableRes int i2, String str) {
        loadRoundCornersImgByObservable(context, imageView, file, i, i2, str, RoundedCornersTransformation.CornerType.ALL, false);
    }

    public static void loadRoundCornersImgByObservable(final Context context, final ImageView imageView, final File file, final int i, @DrawableRes final int i2, final String str, final RoundedCornersTransformation.CornerType cornerType, final boolean z) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i2);
        } else {
            Observable.just(true).map(new Function<Boolean, File>() { // from class: com.slzhibo.library.utils.GlideUtils.21
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str, z);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() { // from class: com.slzhibo.library.utils.GlideUtils.20
                @Override // io.reactivex.Observer
                public void onComplete() {
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i2);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImageByRoundCorners(context, imageView, file2.getAbsolutePath(), i, i2, cornerType);
                }
            });
        }
    }

    public static void loadImageBlurByObservable(final Context context, final ImageView imageView, final File file, @DrawableRes final int i, final String str) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i);
        } else {
            Observable.just(true).map(new Function<Boolean, File>() { // from class: com.slzhibo.library.utils.GlideUtils.23
                public File apply(Boolean bool) {
                    return GlideUtils.formatDecodeImage2File(file, str);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<File>() { // from class: com.slzhibo.library.utils.GlideUtils.22
                @Override // io.reactivex.Observer
                public void onComplete() {
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                }

                public void onNext(File file2) {
                    if (file2 == null) {
                        imageView.setImageResource(i);
                        return;
                    }
                    GlideUtils.cacheMapPut(str, file2);
                    GlideUtils.loadTargetToImageByBlur(context, imageView, file2.getAbsolutePath(), i);
                }
            });
        }
    }

    public static File formatDecodeImage2File(File file, String str) {
        return formatDecodeImage2File(file, str, false);
    }

    public static File formatDecodeImage2File(File file, String str, boolean z) {
        String str2 = PathUtils.getExternalAppCachePath() + File.separator + "imgCache";
        FileUtils.createOrExistsDir(str2);
        File file2 = new File(str2, formatImageName(str));
        if (file2.exists()) {
            return file2;
        }
        if (z) {
            return decodeVideoFile(file, file2);
        }
        return decodeImage(str, file, file2);
    }

    public static String formatImageName(String str) {
        String str2 = System.currentTimeMillis() + "";
        if (!TextUtils.isEmpty(str)) {
            str2 = MD5Utils.getMd5(str);
        }
        return str2 + ".webp";
    }

    public static String formatDownUrl(String str) {
        if (RegexUtils.isURL(str)) {
            return str;
        }
        return AppUtils.getImgDownloadURl() + str;
    }

    public static boolean isLocalCachePath(String str) {
        Map<String, String> map = cacheMap;
        if (map == null) {
            return false;
        }
        String str2 = map.get(formatImgUrlMD5(str));
        return !TextUtils.isEmpty(str2) && str2.contains(formatImageName(str));
    }

    public static void cacheMapPut(String str, File file) {
        cacheMap.put(formatImgUrlMD5(str), file.getAbsolutePath());
    }

    public static String cacheMapGet(String str) {
        return cacheMap.get(formatImgUrlMD5(str));
    }

    private static String formatImgUrlMD5(String str) {
        return MD5Utils.getMd5(str);
    }

    public static void loadTargetToImage(Context context, ImageView imageView, @DrawableRes int i) {
        try {
            Glide.with(context).asBitmap().load(Integer.valueOf(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageOptions(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(fragment).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageOptions(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToGifImage(Context context, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(context).asGif().load(str).apply((BaseRequestOptions<?>) getBaseRequestOptions().centerCrop().placeholder(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loadTargetToImageByRoundCorners(Context context, final ImageView imageView, String str, int i, @DrawableRes final int i2, RoundedCornersTransformation.CornerType cornerType) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(cornerType, i, i2)).listener(new RequestListener<Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.24
                public boolean onResourceReady(Bitmap bitmap, Object obj, Target<Bitmap> target, DataSource dataSource, boolean z) {
                    return false;
                }

                @Override // com.bumptech.glide.request.RequestListener
                public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Bitmap> target, boolean z) {
                    imageView.setImageResource(i2);
                    return true;
                }
            }).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i2);
        }
    }

    public static void loadTargetToImageByCircle(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i);
            } else {
                Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getCircleImageOptions(i)).into(imageView);
            }
        }
    }

    public static void loadTargetToImageByCircle(Context context, ImageView imageView, String str, int i, int i2, @DrawableRes int i3) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i3);
            } else {
                Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getCircleImageOptions(i, i2, i3)).into(imageView);
            }
        }
    }

    public static void loadTargetToImageByGray(Context context, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getGrayImageOptions(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadTargetToImageByBlur(Context context, ImageView imageView, String str, @DrawableRes int i) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageBlurOptions(i)).into(imageView);
        } catch (Exception e) {
            e.printStackTrace();
            imageView.setImageResource(i);
        }
    }

    public static void loadAdBannerImageForRoundView(Context context, ImageView imageView, String str, @DrawableRes int i) {
        if (!TextUtils.isEmpty(str)) {
            String fileExtension = FileUtils.getFileExtension(str);
            if (fileExtension.contains("gif")) {
                loadGifImage(context, imageView, str, i);
            } else if (fileExtension.contains("webp")) {
                loadWebpImage(context, imageView, str, i);
            } else {
                loadImage(context, imageView, str, i);
            }
        } else {
            imageView.setImageResource(i);
        }
    }

    public static void loadAdBannerImageForRoundView(Fragment fragment, ImageView imageView, String str, @DrawableRes int i) {
        if (!TextUtils.isEmpty(str)) {
            String fileExtension = FileUtils.getFileExtension(str);
            if (fileExtension.contains("gif")) {
                loadGifImage(fragment, imageView, str, i);
            } else if (fileExtension.contains("webp")) {
                loadWebpImage(fragment, imageView, str, i);
            } else {
                loadImage(fragment, imageView, str, i);
            }
        } else {
            imageView.setImageResource(i);
        }
    }

    public static SVGADynamicEntity getGuardSVGADynamicEntity(final Context context, final String str, String str2, String str3, String str4) {
        String str5 = TextUtils.equals(str4, "3") ? "#FFD171" : "#8AEEFF";
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(30.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(Color.parseColor(str5));
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setTextSize(30.0f);
        textPaint2.setColor(-1);
        textPaint2.setFakeBoldText(true);
        final SVGADynamicEntity sVGADynamicEntity = new SVGADynamicEntity();
        Bitmap drawable2Bitmap = ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, AppUtils.getUserGradeBgDrawableRes(str3)));
        Bitmap drawable2Bitmap2 = ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, AppUtils.getUserGradeIconResource(true, NumberUtils.string2int(str3))));
        Bitmap drawable2Bitmap3 = ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, TextUtils.equals(str4, "3") ? R$drawable.fq_ic_live_msg_year_guard : R$drawable.fq_ic_live_msg_mouth_guard));
        sVGADynamicEntity.setDynamicText(StringUtils.formatStrLen(str2, 5), textPaint, "img_1410");
        sVGADynamicEntity.setDynamicText(context.getString(R$string.fq_go_to_index), textPaint2, "img_1409");
        sVGADynamicEntity.setDynamicText(str3, textPaint2, "img_1088");
        sVGADynamicEntity.setDynamicImage(drawable2Bitmap, "img_1076");
        if (TextUtils.equals(str4, "3")) {
            sVGADynamicEntity.setDynamicImage(drawable2Bitmap2, "img_1607");
        } else {
            sVGADynamicEntity.setDynamicImage(drawable2Bitmap2, "img_1474");
        }
        sVGADynamicEntity.setDynamicImage(drawable2Bitmap3, "img_1077");
        if (!isValidContextForGlide(context)) {
            sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "img_68");
            return sVGADynamicEntity;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.25
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
                    Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap);
                    if (formatAnimAvatarImg == null) {
                        SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                    } else {
                        SVGADynamicEntity.this.setDynamicImage(formatAnimAvatarImg, r3);
                    }
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return sVGADynamicEntity;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.26
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                    onResourceReady((File) obj, (Transition<? super File>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@NonNull final File file, @Nullable Transition<? super File> transition) {
                    Observable.just(true).map(new Function<Boolean, Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.26.2
                        public Bitmap apply(Boolean bool) {
                            File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                            if (formatDecodeImage2File == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(ImageUtils.getBitmap(formatDecodeImage2File));
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.26.1
                        @Override // io.reactivex.Observer
                        public void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public void onError(Throwable th) {
                        }

                        @Override // io.reactivex.Observer
                        public void onSubscribe(Disposable disposable) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                AnonymousClass26 r3 = AnonymousClass26.this;
                                SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                                return;
                            }
                            AnonymousClass26 r0 = AnonymousClass26.this;
                            SVGADynamicEntity.this.setDynamicImage(bitmap, r3);
                        }
                    });
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return sVGADynamicEntity;
        }
    }

    public static SVGADynamicEntity getCarSVGADynamicEntity(final Context context, final String str, String str2, String str3, String str4) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(30.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setTextSize(30.0f);
        textPaint2.setColor(-1);
        textPaint2.setFakeBoldText(true);
        final SVGADynamicEntity sVGADynamicEntity = new SVGADynamicEntity();
        Bitmap drawable2Bitmap = ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, AppUtils.getUserGradeBgDrawableRes(str3)));
        Bitmap drawable2Bitmap2 = ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, AppUtils.getUserGradeIconResource(true, NumberUtils.string2int(str3))));
        sVGADynamicEntity.setDynamicText(context.getString(R$string.fq_car_anim_enter_tips, AppUtils.formatUserNickName(str2), str4), textPaint, "img_19");
        sVGADynamicEntity.setDynamicText(str3, textPaint2, "img_146");
        sVGADynamicEntity.setDynamicImage(drawable2Bitmap, "img_144");
        sVGADynamicEntity.setDynamicImage(drawable2Bitmap2, "img_159");
        if (!isValidContextForGlide(context)) {
            sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "img_21");
            return sVGADynamicEntity;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.27
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
                    Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap);
                    if (formatAnimAvatarImg == null) {
                        SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                    } else {
                        SVGADynamicEntity.this.setDynamicImage(formatAnimAvatarImg, r3);
                    }
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return sVGADynamicEntity;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.28
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                    onResourceReady((File) obj, (Transition<? super File>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@NonNull final File file, @Nullable Transition<? super File> transition) {
                    Observable.just(true).map(new Function<Boolean, Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.28.2
                        public Bitmap apply(Boolean bool) {
                            File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                            if (formatDecodeImage2File == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(ImageUtils.getBitmap(formatDecodeImage2File));
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.28.1
                        @Override // io.reactivex.Observer
                        public void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public void onSubscribe(Disposable disposable) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                AnonymousClass28 r3 = AnonymousClass28.this;
                                SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                                return;
                            }
                            AnonymousClass28 r0 = AnonymousClass28.this;
                            SVGADynamicEntity.this.setDynamicImage(bitmap, r3);
                        }

                        @Override // io.reactivex.Observer
                        public void onError(Throwable th) {
                            AnonymousClass28 r3 = AnonymousClass28.this;
                            SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                        }
                    });
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return sVGADynamicEntity;
        }
    }

    public static SVGADynamicEntity getNobilitySVGADynamicEntity(final Context context, final String str, String str2, int i) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(23.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(-1);
        final SVGADynamicEntity sVGADynamicEntity = new SVGADynamicEntity();
        sVGADynamicEntity.setDynamicText(AppUtils.formatUserNickName(str2), textPaint, "name");
        if (!isValidContextForGlide(context)) {
            sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "border2");
            return sVGADynamicEntity;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.29
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
                    Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap, 104, 104);
                    if (formatAnimAvatarImg == null) {
                        SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                    } else {
                        SVGADynamicEntity.this.setDynamicImage(formatAnimAvatarImg, r3);
                    }
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return sVGADynamicEntity;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.30
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                    onResourceReady((File) obj, (Transition<? super File>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@NonNull final File file, @Nullable Transition<? super File> transition) {
                    Observable.just(true).map(new Function<Boolean, Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.30.2
                        public Bitmap apply(Boolean bool) {
                            File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                            if (formatDecodeImage2File == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(ImageUtils.getBitmap(formatDecodeImage2File), 104, 104);
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.30.1
                        @Override // io.reactivex.Observer
                        public void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public void onError(Throwable th) {
                        }

                        @Override // io.reactivex.Observer
                        public void onSubscribe(Disposable disposable) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                AnonymousClass30 r3 = AnonymousClass30.this;
                                SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                                return;
                            }
                            AnonymousClass30 r0 = AnonymousClass30.this;
                            SVGADynamicEntity.this.setDynamicImage(bitmap, r3);
                        }
                    });
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return sVGADynamicEntity;
        }
    }

    public static SVGADynamicEntity getFirstKillSVGADynamicEntity(final Context context, final String str, final boolean z) {
        final SVGADynamicEntity sVGADynamicEntity = new SVGADynamicEntity();
        if (!isValidContextForGlide(context)) {
            sVGADynamicEntity.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "img_14");
            return sVGADynamicEntity;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.31
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
                    Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap, Color.parseColor(z ? "#FF5252" : "#527DFF"));
                    if (formatAnimAvatarImg == null) {
                        SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                    } else {
                        SVGADynamicEntity.this.setDynamicImage(formatAnimAvatarImg, r3);
                    }
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return sVGADynamicEntity;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.32
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                    onResourceReady((File) obj, (Transition<? super File>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }

                public void onResourceReady(@NonNull final File file, @Nullable Transition<? super File> transition) {
                    Observable.just(true).map(new Function<Boolean, Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.32.2
                        public Bitmap apply(Boolean bool) {
                            File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                            if (formatDecodeImage2File == null) {
                                return null;
                            }
                            return GlideUtils.formatAnimAvatarImg(ImageUtils.getBitmap(formatDecodeImage2File), Color.parseColor(z ? "#FF5252" : "#527DFF"));
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Bitmap>() { // from class: com.slzhibo.library.utils.GlideUtils.32.1
                        @Override // io.reactivex.Observer
                        public void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public void onError(Throwable th) {
                        }

                        @Override // io.reactivex.Observer
                        public void onSubscribe(Disposable disposable) {
                        }

                        public void onNext(Bitmap bitmap) {
                            if (bitmap == null) {
                                AnonymousClass32 r3 = AnonymousClass32.this;
                                SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                                return;
                            }
                            AnonymousClass32 r0 = AnonymousClass32.this;
                            SVGADynamicEntity.this.setDynamicImage(bitmap, r3);
                        }
                    });
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    SVGADynamicEntity.this.setDynamicImage(ImageUtils.drawable2Bitmap(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), r3);
                }
            });
            return sVGADynamicEntity;
        }
    }

    public static Bitmap scaleImage(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public static Bitmap getBorderBitmap(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        float f = min;
        RectF rectF = new RectF(0.0f, 0.0f, f, f);
        float f2 = i;
        float f3 = min - i;
        RectF rectF2 = new RectF(f2, f2, f3, f3);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF2, rectF2.centerX(), rectF2.centerY(), paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (Rect) null, rectF2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        paint.setColor(i2);
        canvas.drawRoundRect(rectF, f, f, paint);
        return createBitmap;
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Rect rect = new Rect(0, 0, min, min);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        float f = i;
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    public static void downloadFile2Drawable(Context context, final String str, final OnGlideDownloadCallback<Drawable> onGlideDownloadCallback) {
        if (context != null) {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.slzhibo.library.utils.GlideUtils.33
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                    onResourceReady((File) obj, (Transition<? super File>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@Nullable Drawable drawable) {
                    super.onLoadStarted(drawable);
                    OnGlideDownloadCallback onGlideDownloadCallback2 = OnGlideDownloadCallback.this;
                    if (onGlideDownloadCallback2 != null) {
                        onGlideDownloadCallback2.onLoadStarted(drawable);
                    }
                }

                public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                    GlideUtils.saveFileByLocalCache(str, file, OnGlideDownloadCallback.this);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@Nullable Drawable drawable) {
                    super.onLoadFailed(drawable);
                    OnGlideDownloadCallback onGlideDownloadCallback2 = OnGlideDownloadCallback.this;
                    if (onGlideDownloadCallback2 != null) {
                        onGlideDownloadCallback2.onLoadFailed(drawable);
                    }
                }
            });
        }
    }

    public static Drawable getLocalCacheFile2Drawable(String str) {
        if (TextUtils.isEmpty(str) || !isLocalCachePath(str)) {
            return null;
        }
        String cacheMapGet = cacheMapGet(str);
        if (!FileUtils.isExist(cacheMapGet)) {
            return null;
        }
        return new BitmapDrawable(Utils.getApp().getResources(), cacheMapGet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveFileByLocalCache(final String str, File file, final OnGlideDownloadCallback<Drawable> onGlideDownloadCallback) {
        Observable.just(formatDecodeImage2File(file, str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<File>() { // from class: com.slzhibo.library.utils.GlideUtils.34
            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(File file2) {
                if (file2 == null) {
                    OnGlideDownloadCallback onGlideDownloadCallback2 = OnGlideDownloadCallback.this;
                    if (onGlideDownloadCallback2 != null) {
                        onGlideDownloadCallback2.onLoadFailed(null);
                        return;
                    }
                    return;
                }
                GlideUtils.cacheMapPut(str, file2);
                if (OnGlideDownloadCallback.this != null) {
                    OnGlideDownloadCallback.this.onLoadSuccess(new BitmapDrawable(Utils.getApp().getResources(), file2.getAbsolutePath()));
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
            public void onError(Throwable th) {
                super.onError(th);
                OnGlideDownloadCallback onGlideDownloadCallback2 = OnGlideDownloadCallback.this;
                if (onGlideDownloadCallback2 != null) {
                    onGlideDownloadCallback2.onLoadFailed(null);
                }
            }
        });
    }

    public static Drawable getDrawableByGlide(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Glide.with(context).asDrawable().load(formatDownUrl(str)).submit(80, 80).get();
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        } catch (ExecutionException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Bitmap getBitmapByGlide(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Glide.with(context).asBitmap().load(formatDownUrl(str)).submit(80, 80).get();
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        } catch (ExecutionException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap formatAnimAvatarImg(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return getRoundedCornerBitmap(scaleImage(bitmap, 426, 426), 360);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap formatAnimAvatarImg(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        return getBorderBitmap(scaleImage(bitmap, 426, 426), ConvertUtils.dp2px(12.0f), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap formatAnimAvatarImg(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        return getRoundedCornerBitmap(scaleImage(bitmap, i, i2), 360);
    }

    public static void loadMatisseImage(Context context, ImageView imageView, Uri uri, int i, int i2) {
        Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) getBaseRequestOptions().fitCenter().override(i, i2).priority(Priority.HIGH)).into(imageView);
    }

    public static void loadMatisseGifImage(Context context, ImageView imageView, Uri uri, int i, int i2) {
        Glide.with(context).asGif().load(uri).apply((BaseRequestOptions<?>) getBaseRequestOptions().fitCenter().override(i, i2).priority(Priority.HIGH)).into(imageView);
    }

    private static RequestOptions getBaseRequestOptions() {
        return new RequestOptions().skipMemoryCache(false).diskCacheStrategy(DiskCacheStrategy.ALL);
    }

    private static RequestOptions getCircleImageOptions() {
        return getBaseRequestOptions().centerCrop().circleCrop();
    }

    private static RequestOptions getCircleImageOptions(@DrawableRes int i) {
        return getCircleImageOptions().placeholder(i);
    }

    private static RequestOptions getCircleImageOptions(float f, int i, @DrawableRes int i2) {
        return getCircleImageOptions(i2).transform(new GlideCircleBorderTransform(f, i));
    }

    private static RequestOptions getLoadImageOptions() {
        return getBaseRequestOptions().centerCrop();
    }

    private static RequestOptions getLoadImageOptions(@DrawableRes int i) {
        return getLoadImageOptions().placeholder(i);
    }

    private static RequestOptions getLoadImageOptions(int i, int i2) {
        return getLoadImageOptions().override(i, i2);
    }

    private static RequestOptions getLoadImageOptions(int i, int i2, Drawable drawable) {
        return getLoadImageOptions(i, i2).override(i, i2).placeholder(drawable);
    }

    private static RequestOptions getGrayImageOptions(@DrawableRes int i) {
        return getBaseRequestOptions().transform(new GrayscaleTransformation()).placeholder(i);
    }

    private static RequestOptions getLoadImageBlurOptions() {
        return getBaseRequestOptions().transform(new CenterCrop(), new BlurTransformation(25, 6));
    }

    private static RequestOptions getLoadImageBlurOptions(@DrawableRes int i) {
        return getLoadImageBlurOptions().placeholder(i);
    }

    private static RequestOptions getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType cornerType, int i) {
        return getBaseRequestOptions().transform(new CenterCrop(), new RoundedCornersTransformation(ConvertUtils.dp2px(i), 0, cornerType));
    }

    private static RequestOptions getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType cornerType, int i, @DrawableRes int i2) {
        return getLoadImageRoundedCornersOptions(cornerType, i).placeholder(i2);
    }

    private static RequestOptions geLoadWebpImageOptions(@DrawableRes int i) {
        CenterCrop centerCrop = new CenterCrop();
        return getBaseRequestOptions().optionalTransform(centerCrop).optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(centerCrop)).placeholder(i);
    }
}
