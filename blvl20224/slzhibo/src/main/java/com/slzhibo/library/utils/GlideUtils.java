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
import android.support.v4.app.Fragment;
import android.support.v4.content.ContextCompat;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.ImageView;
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
import com.slzhibo.library.ui.view.widget.luban.Checker;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public class GlideUtils {
    public static final int BLUR_RADIUS = 25;
    public static final int BLUR_SAMPLING = 6;
    public static Map<String, String> cacheMap = new HashMap();

    /* loaded from: classes2.dex */
    public static class a implements f.a.a0.h<Boolean, File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ File f5711b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5712c;

        public a(File file, String str) {
            this.f5711b = file;
            this.f5712c = str;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f5711b, this.f5712c);
        }
    }

    /* loaded from: classes2.dex */
    public static class a0 extends SimpleRxObserver<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.d.c f5713b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5714c;

        public a0(e.t.a.h.d.c cVar, String str) {
            this.f5713b = cVar;
            this.f5714c = str;
        }

        /* renamed from: a */
        public void accept(File file) {
            if (file == null) {
                e.t.a.h.d.c cVar = this.f5713b;
                if (cVar != null) {
                    cVar.onLoadFailed(null);
                    return;
                }
                return;
            }
            GlideUtils.cacheMapPut(this.f5714c, file);
            if (this.f5713b != null) {
                this.f5713b.a(new BitmapDrawable(Utils.c().getResources(), file.getAbsolutePath()));
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            e.t.a.h.d.c cVar = this.f5713b;
            if (cVar != null) {
                cVar.onLoadFailed(null);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public static class b implements f.a.r<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5715b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5716c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5717d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Context f5718e;

        public b(ImageView imageView, int i2, String str, Context context) {
            this.f5715b = imageView;
            this.f5716c = i2;
            this.f5717d = str;
            this.f5718e = context;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f5715b.setImageResource(this.f5716c);
                return;
            }
            GlideUtils.cacheMapPut(this.f5717d, file);
            GlideUtils.loadTargetToImage(this.f5718e, this.f5715b, file.getAbsolutePath(), this.f5716c);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public static class b0 extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5719b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5720c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Fragment f5721d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f5722e;

        public b0(ImageView imageView, int i2, Fragment fragment, String str) {
            this.f5719b = imageView;
            this.f5720c = i2;
            this.f5721d = fragment;
            this.f5722e = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadImageByObservable(this.f5721d, this.f5719b, file, this.f5720c, this.f5722e);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5719b.setImageResource(this.f5720c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5719b.setImageResource(this.f5720c);
        }
    }

    /* loaded from: classes2.dex */
    public static class c implements f.a.a0.h<Boolean, File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ File f5723b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5724c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ boolean f5725d;

        public c(File file, String str, boolean z) {
            this.f5723b = file;
            this.f5724c = str;
            this.f5725d = z;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f5723b, this.f5724c, this.f5725d);
        }
    }

    /* loaded from: classes2.dex */
    public static class c0 extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5726b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5727c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Context f5728d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f5729e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ boolean f5730f;

        public c0(ImageView imageView, int i2, Context context, String str, boolean z) {
            this.f5726b = imageView;
            this.f5727c = i2;
            this.f5728d = context;
            this.f5729e = str;
            this.f5730f = z;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadImgByObservable(this.f5728d, this.f5726b, file, this.f5727c, this.f5729e, this.f5730f);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5726b.setImageResource(this.f5727c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5726b.setImageResource(this.f5727c);
        }
    }

    /* loaded from: classes2.dex */
    public static class d implements f.a.r<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5731b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5732c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5733d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Context f5734e;

        public d(ImageView imageView, int i2, String str, Context context) {
            this.f5731b = imageView;
            this.f5732c = i2;
            this.f5733d = str;
            this.f5734e = context;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f5731b.setImageResource(this.f5732c);
                return;
            }
            GlideUtils.cacheMapPut(this.f5733d, file);
            GlideUtils.loadTargetToImageByGray(this.f5734e, this.f5731b, file.getAbsolutePath(), this.f5732c);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public static class d0 extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5735b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5736c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Context f5737d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f5738e;

        public d0(ImageView imageView, int i2, Context context, String str) {
            this.f5735b = imageView;
            this.f5736c = i2;
            this.f5737d = context;
            this.f5738e = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadGrayImgByObservable(this.f5737d, this.f5735b, file, this.f5736c, this.f5738e);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5735b.setImageResource(this.f5736c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5735b.setImageResource(this.f5736c);
        }
    }

    /* loaded from: classes2.dex */
    public static class e implements f.a.a0.h<Boolean, File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ File f5739b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5740c;

        public e(File file, String str) {
            this.f5739b = file;
            this.f5740c = str;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f5739b, this.f5740c);
        }
    }

    /* loaded from: classes2.dex */
    public static class e0 extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5741b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5742c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Context f5743d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f5744e;

        public e0(ImageView imageView, int i2, Context context, String str) {
            this.f5741b = imageView;
            this.f5742c = i2;
            this.f5743d = context;
            this.f5744e = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadImageBlurByObservable(this.f5743d, this.f5741b, file, this.f5742c, this.f5744e);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5741b.setImageResource(this.f5742c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5741b.setImageResource(this.f5742c);
        }
    }

    /* loaded from: classes2.dex */
    public static class f implements f.a.r<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5745b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5746c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5747d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Context f5748e;

        public f(ImageView imageView, int i2, String str, Context context) {
            this.f5745b = imageView;
            this.f5746c = i2;
            this.f5747d = str;
            this.f5748e = context;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f5745b.setImageResource(this.f5746c);
                return;
            }
            GlideUtils.cacheMapPut(this.f5747d, file);
            GlideUtils.loadTargetToGifImage(this.f5748e, this.f5745b, file.getAbsolutePath(), this.f5746c);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public static class f0 extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5749b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5750c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Context f5751d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ int f5752e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ String f5753f;

        /* renamed from: g  reason: collision with root package name */
        public final /* synthetic */ RoundedCornersTransformation.CornerType f5754g;

        /* renamed from: h  reason: collision with root package name */
        public final /* synthetic */ boolean f5755h;

        public f0(ImageView imageView, int i2, Context context, int i3, String str, RoundedCornersTransformation.CornerType cornerType, boolean z) {
            this.f5749b = imageView;
            this.f5750c = i2;
            this.f5751d = context;
            this.f5752e = i3;
            this.f5753f = str;
            this.f5754g = cornerType;
            this.f5755h = z;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadRoundCornersImgByObservable(this.f5751d, this.f5749b, file, this.f5752e, this.f5750c, this.f5753f, this.f5754g, this.f5755h);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5749b.setImageResource(this.f5750c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5749b.setImageResource(this.f5750c);
        }
    }

    /* loaded from: classes2.dex */
    public static class g implements f.a.a0.h<Boolean, File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ File f5756b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5757c;

        public g(File file, String str) {
            this.f5756b = file;
            this.f5757c = str;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f5756b, this.f5757c);
        }
    }

    /* loaded from: classes2.dex */
    public static class g0 extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5758b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5759c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Context f5760d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f5761e;

        public g0(ImageView imageView, int i2, Context context, String str) {
            this.f5758b = imageView;
            this.f5759c = i2;
            this.f5760d = context;
            this.f5761e = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadGifImgByObservable(this.f5760d, this.f5758b, file, this.f5759c, this.f5761e);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5758b.setImageResource(this.f5759c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5758b.setImageResource(this.f5759c);
        }
    }

    /* loaded from: classes2.dex */
    public static class h implements f.a.r<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5762b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5763c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5764d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Context f5765e;

        public h(ImageView imageView, int i2, String str, Context context) {
            this.f5762b = imageView;
            this.f5763c = i2;
            this.f5764d = str;
            this.f5765e = context;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f5762b.setImageResource(this.f5763c);
                return;
            }
            GlideUtils.cacheMapPut(this.f5764d, file);
            GlideUtils.loadTargetToImageByCircle(this.f5765e, this.f5762b, file.getAbsolutePath(), this.f5763c);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public static class h0 implements f.a.r<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5766b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5767c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5768d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Fragment f5769e;

        public h0(ImageView imageView, int i2, String str, Fragment fragment) {
            this.f5766b = imageView;
            this.f5767c = i2;
            this.f5768d = str;
            this.f5769e = fragment;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f5766b.setImageResource(this.f5767c);
                return;
            }
            GlideUtils.cacheMapPut(this.f5768d, file);
            GlideUtils.loadTargetToImage(this.f5769e, this.f5766b, file.getAbsolutePath(), this.f5767c);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public static class i implements f.a.a0.h<Boolean, File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ File f5770b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5771c;

        public i(File file, String str) {
            this.f5770b = file;
            this.f5771c = str;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f5770b, this.f5771c);
        }
    }

    /* loaded from: classes2.dex */
    public static class j implements f.a.r<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5772b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5773c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5774d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Context f5775e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ int f5776f;

        /* renamed from: g  reason: collision with root package name */
        public final /* synthetic */ int f5777g;

        public j(ImageView imageView, int i2, String str, Context context, int i3, int i4) {
            this.f5772b = imageView;
            this.f5773c = i2;
            this.f5774d = str;
            this.f5775e = context;
            this.f5776f = i3;
            this.f5777g = i4;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f5772b.setImageResource(this.f5773c);
                return;
            }
            GlideUtils.cacheMapPut(this.f5774d, file);
            GlideUtils.loadTargetToImageByCircle(this.f5775e, this.f5772b, file.getAbsolutePath(), this.f5776f, this.f5777g, R$drawable.fq_ic_placeholder_avatar_white);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public static class k extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5778b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5779c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ Context f5780d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f5781e;

        public k(ImageView imageView, int i2, Context context, String str) {
            this.f5778b = imageView;
            this.f5779c = i2;
            this.f5780d = context;
            this.f5781e = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadAvatarByObservable(this.f5780d, this.f5778b, file, this.f5779c, this.f5781e);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5778b.setImageResource(this.f5779c);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5778b.setImageResource(this.f5779c);
        }
    }

    /* loaded from: classes2.dex */
    public static class l implements f.a.r<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5782b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5783c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5784d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Context f5785e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ int f5786f;

        /* renamed from: g  reason: collision with root package name */
        public final /* synthetic */ RoundedCornersTransformation.CornerType f5787g;

        public l(ImageView imageView, int i2, String str, Context context, int i3, RoundedCornersTransformation.CornerType cornerType) {
            this.f5782b = imageView;
            this.f5783c = i2;
            this.f5784d = str;
            this.f5785e = context;
            this.f5786f = i3;
            this.f5787g = cornerType;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f5782b.setImageResource(this.f5783c);
                return;
            }
            GlideUtils.cacheMapPut(this.f5784d, file);
            GlideUtils.loadTargetToImageByRoundCorners(this.f5785e, this.f5782b, file.getAbsolutePath(), this.f5786f, this.f5783c, this.f5787g);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public static class m implements f.a.a0.h<Boolean, File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ File f5788b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5789c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ boolean f5790d;

        public m(File file, String str, boolean z) {
            this.f5788b = file;
            this.f5789c = str;
            this.f5790d = z;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f5788b, this.f5789c, this.f5790d);
        }
    }

    /* loaded from: classes2.dex */
    public static class n implements f.a.r<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5791b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5792c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5793d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Context f5794e;

        public n(ImageView imageView, int i2, String str, Context context) {
            this.f5791b = imageView;
            this.f5792c = i2;
            this.f5793d = str;
            this.f5794e = context;
        }

        /* renamed from: a */
        public void onNext(File file) {
            if (file == null) {
                this.f5791b.setImageResource(this.f5792c);
                return;
            }
            GlideUtils.cacheMapPut(this.f5793d, file);
            GlideUtils.loadTargetToImageByBlur(this.f5794e, this.f5791b, file.getAbsolutePath(), this.f5792c);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public static class o implements f.a.a0.h<Boolean, File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ File f5795b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5796c;

        public o(File file, String str) {
            this.f5795b = file;
            this.f5796c = str;
        }

        /* renamed from: a */
        public File apply(Boolean bool) {
            return GlideUtils.formatDecodeImage2File(this.f5795b, this.f5796c);
        }
    }

    /* loaded from: classes2.dex */
    public static class p implements RequestListener<Bitmap> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5797b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f5798c;

        public p(ImageView imageView, int i2) {
            this.f5797b = imageView;
            this.f5798c = i2;
        }

        /* renamed from: a */
        public boolean onResourceReady(Bitmap bitmap, Object obj, Target<Bitmap> target, DataSource dataSource, boolean z) {
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public boolean onLoadFailed(@Nullable GlideException glideException, Object obj, Target<Bitmap> target, boolean z) {
            this.f5797b.setImageResource(this.f5798c);
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static class q extends SimpleTarget<Bitmap> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.f.k.b0.e f5799b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Context f5800c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5801d;

        public q(e.t.a.h.f.k.b0.e eVar, Context context, String str) {
            this.f5799b = eVar;
            this.f5800c = context;
            this.f5801d = str;
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5799b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5800c, R$drawable.fq_ic_placeholder_avatar)), this.f5801d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5799b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5800c, R$drawable.fq_ic_placeholder_avatar)), this.f5801d);
        }

        @Override // com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
            onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
        }

        public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
            Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap);
            if (formatAnimAvatarImg == null) {
                this.f5799b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5800c, R$drawable.fq_ic_placeholder_avatar)), this.f5801d);
            } else {
                this.f5799b.a(formatAnimAvatarImg, this.f5801d);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class r extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.f.k.b0.e f5802b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Context f5803c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5804d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f5805e;

        /* loaded from: classes2.dex */
        public class a implements f.a.r<Bitmap> {
            public a() {
            }

            /* renamed from: a */
            public void onNext(Bitmap bitmap) {
                if (bitmap == null) {
                    r rVar = r.this;
                    rVar.f5802b.a(e.b.a.b.g.a(ContextCompat.getDrawable(rVar.f5803c, R$drawable.fq_ic_placeholder_avatar)), r.this.f5804d);
                    return;
                }
                r rVar2 = r.this;
                rVar2.f5802b.a(bitmap, rVar2.f5804d);
            }

            @Override // f.a.r
            public void onComplete() {
            }

            @Override // f.a.r
            public void onError(Throwable th) {
            }

            @Override // f.a.r
            public void onSubscribe(f.a.y.b bVar) {
            }
        }

        /* loaded from: classes2.dex */
        public class b implements f.a.a0.h<Boolean, Bitmap> {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ File f5807b;

            public b(File file) {
                this.f5807b = file;
            }

            /* renamed from: a */
            public Bitmap apply(Boolean bool) {
                File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(this.f5807b, r.this.f5805e);
                if (formatDecodeImage2File == null) {
                    return null;
                }
                return GlideUtils.formatAnimAvatarImg(e.b.a.b.g.c(formatDecodeImage2File));
            }
        }

        public r(e.t.a.h.f.k.b0.e eVar, Context context, String str, String str2) {
            this.f5802b = eVar;
            this.f5803c = context;
            this.f5804d = str;
            this.f5805e = str2;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            f.a.m.a(true).c(new b(file)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a());
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5802b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5803c, R$drawable.fq_ic_placeholder_avatar)), this.f5804d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5802b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5803c, R$drawable.fq_ic_placeholder_avatar)), this.f5804d);
        }
    }

    /* loaded from: classes2.dex */
    public static class s extends SimpleTarget<Bitmap> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.f.k.b0.e f5809b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Context f5810c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5811d;

        public s(e.t.a.h.f.k.b0.e eVar, Context context, String str) {
            this.f5809b = eVar;
            this.f5810c = context;
            this.f5811d = str;
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5809b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5810c, R$drawable.fq_ic_placeholder_avatar)), this.f5811d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5809b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5810c, R$drawable.fq_ic_placeholder_avatar)), this.f5811d);
        }

        @Override // com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
            onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
        }

        public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
            Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap);
            if (formatAnimAvatarImg == null) {
                this.f5809b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5810c, R$drawable.fq_ic_placeholder_avatar)), this.f5811d);
            } else {
                this.f5809b.a(formatAnimAvatarImg, this.f5811d);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class t extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.f.k.b0.e f5812b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Context f5813c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5814d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f5815e;

        /* loaded from: classes2.dex */
        public class a implements f.a.r<Bitmap> {
            public a() {
            }

            /* renamed from: a */
            public void onNext(Bitmap bitmap) {
                if (bitmap == null) {
                    t tVar = t.this;
                    tVar.f5812b.a(e.b.a.b.g.a(ContextCompat.getDrawable(tVar.f5813c, R$drawable.fq_ic_placeholder_avatar)), t.this.f5814d);
                    return;
                }
                t tVar2 = t.this;
                tVar2.f5812b.a(bitmap, tVar2.f5814d);
            }

            @Override // f.a.r
            public void onComplete() {
            }

            @Override // f.a.r
            public void onError(Throwable th) {
                t tVar = t.this;
                tVar.f5812b.a(e.b.a.b.g.a(ContextCompat.getDrawable(tVar.f5813c, R$drawable.fq_ic_placeholder_avatar)), t.this.f5814d);
            }

            @Override // f.a.r
            public void onSubscribe(f.a.y.b bVar) {
            }
        }

        /* loaded from: classes2.dex */
        public class b implements f.a.a0.h<Boolean, Bitmap> {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ File f5817b;

            public b(File file) {
                this.f5817b = file;
            }

            /* renamed from: a */
            public Bitmap apply(Boolean bool) {
                File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(this.f5817b, t.this.f5815e);
                if (formatDecodeImage2File == null) {
                    return null;
                }
                return GlideUtils.formatAnimAvatarImg(e.b.a.b.g.c(formatDecodeImage2File));
            }
        }

        public t(e.t.a.h.f.k.b0.e eVar, Context context, String str, String str2) {
            this.f5812b = eVar;
            this.f5813c = context;
            this.f5814d = str;
            this.f5815e = str2;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            f.a.m.a(true).c(new b(file)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a());
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5812b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5813c, R$drawable.fq_ic_placeholder_avatar)), this.f5814d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5812b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5813c, R$drawable.fq_ic_placeholder_avatar)), this.f5814d);
        }
    }

    /* loaded from: classes2.dex */
    public static class u extends SimpleTarget<Bitmap> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.f.k.b0.e f5819b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Context f5820c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5821d;

        public u(e.t.a.h.f.k.b0.e eVar, Context context, String str) {
            this.f5819b = eVar;
            this.f5820c = context;
            this.f5821d = str;
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5819b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5820c, R$drawable.fq_ic_placeholder_avatar)), this.f5821d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5819b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5820c, R$drawable.fq_ic_placeholder_avatar)), this.f5821d);
        }

        @Override // com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
            onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
        }

        public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
            Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap, 104, 104);
            if (formatAnimAvatarImg == null) {
                this.f5819b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5820c, R$drawable.fq_ic_placeholder_avatar)), this.f5821d);
            } else {
                this.f5819b.a(formatAnimAvatarImg, this.f5821d);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class v extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ImageView f5822b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Context f5823c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ int f5824d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ int f5825e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ String f5826f;

        public v(ImageView imageView, Context context, int i2, int i3, String str) {
            this.f5822b = imageView;
            this.f5823c = context;
            this.f5824d = i2;
            this.f5825e = i3;
            this.f5826f = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.loadAvatarByObservable(this.f5823c, this.f5822b, file, R$drawable.fq_ic_placeholder_avatar_white, this.f5824d, this.f5825e, this.f5826f);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5822b.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5822b.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
        }
    }

    /* loaded from: classes2.dex */
    public static class w extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.f.k.b0.e f5827b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Context f5828c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5829d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f5830e;

        /* loaded from: classes2.dex */
        public class a implements f.a.r<Bitmap> {
            public a() {
            }

            /* renamed from: a */
            public void onNext(Bitmap bitmap) {
                if (bitmap == null) {
                    w wVar = w.this;
                    wVar.f5827b.a(e.b.a.b.g.a(ContextCompat.getDrawable(wVar.f5828c, R$drawable.fq_ic_placeholder_avatar)), w.this.f5829d);
                    return;
                }
                w wVar2 = w.this;
                wVar2.f5827b.a(bitmap, wVar2.f5829d);
            }

            @Override // f.a.r
            public void onComplete() {
            }

            @Override // f.a.r
            public void onError(Throwable th) {
            }

            @Override // f.a.r
            public void onSubscribe(f.a.y.b bVar) {
            }
        }

        /* loaded from: classes2.dex */
        public class b implements f.a.a0.h<Boolean, Bitmap> {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ File f5832b;

            public b(File file) {
                this.f5832b = file;
            }

            /* renamed from: a */
            public Bitmap apply(Boolean bool) {
                File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(this.f5832b, w.this.f5830e);
                if (formatDecodeImage2File == null) {
                    return null;
                }
                return GlideUtils.formatAnimAvatarImg(e.b.a.b.g.c(formatDecodeImage2File), 104, 104);
            }
        }

        public w(e.t.a.h.f.k.b0.e eVar, Context context, String str, String str2) {
            this.f5827b = eVar;
            this.f5828c = context;
            this.f5829d = str;
            this.f5830e = str2;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            f.a.m.a(true).c(new b(file)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a());
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5827b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5828c, R$drawable.fq_ic_placeholder_avatar)), this.f5829d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5827b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5828c, R$drawable.fq_ic_placeholder_avatar)), this.f5829d);
        }
    }

    /* loaded from: classes2.dex */
    public static class x extends SimpleTarget<Bitmap> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.f.k.b0.e f5834b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Context f5835c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5836d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ boolean f5837e;

        public x(e.t.a.h.f.k.b0.e eVar, Context context, String str, boolean z) {
            this.f5834b = eVar;
            this.f5835c = context;
            this.f5836d = str;
            this.f5837e = z;
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5834b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5835c, R$drawable.fq_ic_placeholder_avatar)), this.f5836d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5834b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5835c, R$drawable.fq_ic_placeholder_avatar)), this.f5836d);
        }

        @Override // com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
            onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
        }

        public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
            Bitmap formatAnimAvatarImg = GlideUtils.formatAnimAvatarImg(bitmap, Color.parseColor(this.f5837e ? "#FF5252" : "#527DFF"));
            if (formatAnimAvatarImg == null) {
                this.f5834b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5835c, R$drawable.fq_ic_placeholder_avatar)), this.f5836d);
            } else {
                this.f5834b.a(formatAnimAvatarImg, this.f5836d);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class y extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.f.k.b0.e f5838b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Context f5839c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f5840d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f5841e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ boolean f5842f;

        /* loaded from: classes2.dex */
        public class a implements f.a.r<Bitmap> {
            public a() {
            }

            /* renamed from: a */
            public void onNext(Bitmap bitmap) {
                if (bitmap == null) {
                    y yVar = y.this;
                    yVar.f5838b.a(e.b.a.b.g.a(ContextCompat.getDrawable(yVar.f5839c, R$drawable.fq_ic_placeholder_avatar)), y.this.f5840d);
                    return;
                }
                y yVar2 = y.this;
                yVar2.f5838b.a(bitmap, yVar2.f5840d);
            }

            @Override // f.a.r
            public void onComplete() {
            }

            @Override // f.a.r
            public void onError(Throwable th) {
            }

            @Override // f.a.r
            public void onSubscribe(f.a.y.b bVar) {
            }
        }

        /* loaded from: classes2.dex */
        public class b implements f.a.a0.h<Boolean, Bitmap> {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ File f5844b;

            public b(File file) {
                this.f5844b = file;
            }

            /* renamed from: a */
            public Bitmap apply(Boolean bool) {
                File formatDecodeImage2File = GlideUtils.formatDecodeImage2File(this.f5844b, y.this.f5841e);
                if (formatDecodeImage2File == null) {
                    return null;
                }
                return GlideUtils.formatAnimAvatarImg(e.b.a.b.g.c(formatDecodeImage2File), Color.parseColor(y.this.f5842f ? "#FF5252" : "#527DFF"));
            }
        }

        public y(e.t.a.h.f.k.b0.e eVar, Context context, String str, String str2, boolean z) {
            this.f5838b = eVar;
            this.f5839c = context;
            this.f5840d = str;
            this.f5841e = str2;
            this.f5842f = z;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            f.a.m.a(true).c(new b(file)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a());
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            this.f5838b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5839c, R$drawable.fq_ic_placeholder_avatar)), this.f5840d);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            this.f5838b.a(e.b.a.b.g.a(ContextCompat.getDrawable(this.f5839c, R$drawable.fq_ic_placeholder_avatar)), this.f5840d);
        }
    }

    /* loaded from: classes2.dex */
    public static class z extends SimpleTarget<File> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.d.c f5846b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5847c;

        public z(e.t.a.h.d.c cVar, String str) {
            this.f5846b = cVar;
            this.f5847c = str;
        }

        /* renamed from: a */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            GlideUtils.saveFileByLocalCache(this.f5847c, file, this.f5846b);
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            e.t.a.h.d.c cVar = this.f5846b;
            if (cVar != null) {
                cVar.onLoadFailed(drawable);
            }
        }

        @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
        public void onLoadStarted(@Nullable Drawable drawable) {
            super.onLoadStarted(drawable);
            e.t.a.h.d.c cVar = this.f5846b;
            if (cVar != null) {
                cVar.onLoadStarted(drawable);
            }
        }
    }

    public static String cacheMapGet(String str) {
        return cacheMap.get(formatImgUrlMD5(str));
    }

    public static void cacheMapPut(String str, File file) {
        cacheMap.put(formatImgUrlMD5(str), file.getAbsolutePath());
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static File decodeImageFile(File r5, File r6) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x0036, Exception -> 0x003a
            r1.<init>(r5)     // Catch: all -> 0x0036, Exception -> 0x003a
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: all -> 0x0030, Exception -> 0x0033
            r5.<init>(r6)     // Catch: all -> 0x0030, Exception -> 0x0033
            r2 = 5000(0x1388, float:7.006E-42)
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x002e, all -> 0x0055
        L_0x000f:
            int r3 = r1.read(r2)     // Catch: Exception -> 0x002e, all -> 0x0055
            r4 = -1
            if (r3 == r4) goto L_0x001a
            r5.write(r2)     // Catch: Exception -> 0x002e, all -> 0x0055
            goto L_0x000f
        L_0x001a:
            r5.flush()     // Catch: Exception -> 0x002e, all -> 0x0055
            r1.close()     // Catch: Exception -> 0x0021
            goto L_0x0025
        L_0x0021:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0025:
            r5.close()     // Catch: Exception -> 0x0029
            goto L_0x002d
        L_0x0029:
            r5 = move-exception
            r5.printStackTrace()
        L_0x002d:
            return r6
        L_0x002e:
            r6 = move-exception
            goto L_0x003d
        L_0x0030:
            r6 = move-exception
            r5 = r0
            goto L_0x0056
        L_0x0033:
            r6 = move-exception
            r5 = r0
            goto L_0x003d
        L_0x0036:
            r6 = move-exception
            r5 = r0
            r1 = r5
            goto L_0x0056
        L_0x003a:
            r6 = move-exception
            r5 = r0
            r1 = r5
        L_0x003d:
            r6.printStackTrace()     // Catch: all -> 0x0055
            if (r1 == 0) goto L_0x004a
            r1.close()     // Catch: Exception -> 0x0046
            goto L_0x004a
        L_0x0046:
            r6 = move-exception
            r6.printStackTrace()
        L_0x004a:
            if (r5 == 0) goto L_0x0054
            r5.close()     // Catch: Exception -> 0x0050
            goto L_0x0054
        L_0x0050:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0054:
            return r0
        L_0x0055:
            r6 = move-exception
        L_0x0056:
            if (r1 == 0) goto L_0x0060
            r1.close()     // Catch: Exception -> 0x005c
            goto L_0x0060
        L_0x005c:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0060:
            if (r5 == 0) goto L_0x006a
            r5.close()     // Catch: Exception -> 0x0066
            goto L_0x006a
        L_0x0066:
            r5 = move-exception
            r5.printStackTrace()
        L_0x006a:
            goto L_0x006c
        L_0x006b:
            throw r6
        L_0x006c:
            goto L_0x006b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.decodeImageFile(java.io.File, java.io.File):java.io.File");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static File decodeImageS1File(File r7, File r8) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x0040, Exception -> 0x0044
            r1.<init>(r7)     // Catch: all -> 0x0040, Exception -> 0x0044
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: all -> 0x003a, Exception -> 0x003d
            r7.<init>(r8)     // Catch: all -> 0x003a, Exception -> 0x003d
            r2 = 5000(0x1388, float:7.006E-42)
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x0038, all -> 0x005f
        L_0x000f:
            int r3 = r1.read(r2)     // Catch: Exception -> 0x0038, all -> 0x005f
            r4 = -1
            if (r3 == r4) goto L_0x0024
            r3 = 0
            r4 = r2[r3]     // Catch: Exception -> 0x0038, all -> 0x005f
            r5 = 1
            r6 = r2[r5]     // Catch: Exception -> 0x0038, all -> 0x005f
            r2[r3] = r6     // Catch: Exception -> 0x0038, all -> 0x005f
            r2[r5] = r4     // Catch: Exception -> 0x0038, all -> 0x005f
            r7.write(r2)     // Catch: Exception -> 0x0038, all -> 0x005f
            goto L_0x000f
        L_0x0024:
            r7.flush()     // Catch: Exception -> 0x0038, all -> 0x005f
            r1.close()     // Catch: Exception -> 0x002b
            goto L_0x002f
        L_0x002b:
            r0 = move-exception
            r0.printStackTrace()
        L_0x002f:
            r7.close()     // Catch: Exception -> 0x0033
            goto L_0x0037
        L_0x0033:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0037:
            return r8
        L_0x0038:
            r8 = move-exception
            goto L_0x0047
        L_0x003a:
            r8 = move-exception
            r7 = r0
            goto L_0x0060
        L_0x003d:
            r8 = move-exception
            r7 = r0
            goto L_0x0047
        L_0x0040:
            r8 = move-exception
            r7 = r0
            r1 = r7
            goto L_0x0060
        L_0x0044:
            r8 = move-exception
            r7 = r0
            r1 = r7
        L_0x0047:
            r8.printStackTrace()     // Catch: all -> 0x005f
            if (r1 == 0) goto L_0x0054
            r1.close()     // Catch: Exception -> 0x0050
            goto L_0x0054
        L_0x0050:
            r8 = move-exception
            r8.printStackTrace()
        L_0x0054:
            if (r7 == 0) goto L_0x005e
            r7.close()     // Catch: Exception -> 0x005a
            goto L_0x005e
        L_0x005a:
            r7 = move-exception
            r7.printStackTrace()
        L_0x005e:
            return r0
        L_0x005f:
            r8 = move-exception
        L_0x0060:
            if (r1 == 0) goto L_0x006a
            r1.close()     // Catch: Exception -> 0x0066
            goto L_0x006a
        L_0x0066:
            r0 = move-exception
            r0.printStackTrace()
        L_0x006a:
            if (r7 == 0) goto L_0x0074
            r7.close()     // Catch: Exception -> 0x0070
            goto L_0x0074
        L_0x0070:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0074:
            goto L_0x0076
        L_0x0075:
            throw r8
        L_0x0076:
            goto L_0x0075
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.decodeImageS1File(java.io.File, java.io.File):java.io.File");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static File decodeImageS3File(File r9, File r10) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x004d, Exception -> 0x0051
            r1.<init>(r9)     // Catch: all -> 0x004d, Exception -> 0x0051
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: all -> 0x0047, Exception -> 0x004a
            r9.<init>(r10)     // Catch: all -> 0x0047, Exception -> 0x004a
            r2 = 1
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x0045, all -> 0x006c
            r3 = -1
            r4 = -1
        L_0x0010:
            int r5 = r1.read(r2)     // Catch: Exception -> 0x0045, all -> 0x006c
            if (r5 == r3) goto L_0x0031
            r6 = 0
            if (r4 != r3) goto L_0x0020
            r4 = r2[r6]     // Catch: Exception -> 0x0045, all -> 0x006c
            r2 = 4096(0x1000, float:5.74E-42)
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x0045, all -> 0x006c
            goto L_0x0010
        L_0x0020:
            byte[] r7 = new byte[r5]     // Catch: Exception -> 0x0045, all -> 0x006c
        L_0x0022:
            if (r6 >= r5) goto L_0x002d
            r8 = r2[r6]     // Catch: Exception -> 0x0045, all -> 0x006c
            r8 = r8 ^ r4
            byte r8 = (byte) r8     // Catch: Exception -> 0x0045, all -> 0x006c
            r7[r6] = r8     // Catch: Exception -> 0x0045, all -> 0x006c
            int r6 = r6 + 1
            goto L_0x0022
        L_0x002d:
            r9.write(r7)     // Catch: Exception -> 0x0045, all -> 0x006c
            goto L_0x0010
        L_0x0031:
            r9.flush()     // Catch: Exception -> 0x0045, all -> 0x006c
            r1.close()     // Catch: Exception -> 0x0038
            goto L_0x003c
        L_0x0038:
            r0 = move-exception
            r0.printStackTrace()
        L_0x003c:
            r9.close()     // Catch: Exception -> 0x0040
            goto L_0x0044
        L_0x0040:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0044:
            return r10
        L_0x0045:
            r10 = move-exception
            goto L_0x0054
        L_0x0047:
            r10 = move-exception
            r9 = r0
            goto L_0x006d
        L_0x004a:
            r10 = move-exception
            r9 = r0
            goto L_0x0054
        L_0x004d:
            r10 = move-exception
            r9 = r0
            r1 = r9
            goto L_0x006d
        L_0x0051:
            r10 = move-exception
            r9 = r0
            r1 = r9
        L_0x0054:
            r10.printStackTrace()     // Catch: all -> 0x006c
            if (r1 == 0) goto L_0x0061
            r1.close()     // Catch: Exception -> 0x005d
            goto L_0x0061
        L_0x005d:
            r10 = move-exception
            r10.printStackTrace()
        L_0x0061:
            if (r9 == 0) goto L_0x006b
            r9.close()     // Catch: Exception -> 0x0067
            goto L_0x006b
        L_0x0067:
            r9 = move-exception
            r9.printStackTrace()
        L_0x006b:
            return r0
        L_0x006c:
            r10 = move-exception
        L_0x006d:
            if (r1 == 0) goto L_0x0077
            r1.close()     // Catch: Exception -> 0x0073
            goto L_0x0077
        L_0x0073:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0077:
            if (r9 == 0) goto L_0x0081
            r9.close()     // Catch: Exception -> 0x007d
            goto L_0x0081
        L_0x007d:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0081:
            goto L_0x0083
        L_0x0082:
            throw r10
        L_0x0083:
            goto L_0x0082
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.decodeImageS3File(java.io.File, java.io.File):java.io.File");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0088 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static File decodeVideoFile(File r11, File r12) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x0066, Exception -> 0x006a
            r1.<init>(r11)     // Catch: all -> 0x0066, Exception -> 0x006a
            java.io.FileOutputStream r11 = new java.io.FileOutputStream     // Catch: all -> 0x0060, Exception -> 0x0063
            r11.<init>(r12)     // Catch: all -> 0x0060, Exception -> 0x0063
            int r2 = r1.available()     // Catch: Exception -> 0x005e, all -> 0x0085
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x005e, all -> 0x0085
            r3 = -1
            r4 = -1
        L_0x0013:
            int r5 = r2.length     // Catch: Exception -> 0x005e, all -> 0x0085
            r6 = 0
            int r5 = r1.read(r2, r6, r5)     // Catch: Exception -> 0x005e, all -> 0x0085
            if (r5 == r3) goto L_0x004a
            if (r4 != r3) goto L_0x0036
            int r4 = r2.length     // Catch: Exception -> 0x005e, all -> 0x0085
            r5 = 1
            int r4 = r4 - r5
            byte[] r7 = new byte[r4]     // Catch: Exception -> 0x005e, all -> 0x0085
            r8 = r2[r6]     // Catch: Exception -> 0x005e, all -> 0x0085
        L_0x0024:
            if (r5 >= r4) goto L_0x0031
            int r9 = r5 + (-1)
            r10 = r2[r5]     // Catch: Exception -> 0x005e, all -> 0x0085
            r10 = r10 ^ r8
            byte r10 = (byte) r10     // Catch: Exception -> 0x005e, all -> 0x0085
            r7[r9] = r10     // Catch: Exception -> 0x005e, all -> 0x0085
            int r5 = r5 + 1
            goto L_0x0024
        L_0x0031:
            r11.write(r7, r6, r4)     // Catch: Exception -> 0x005e, all -> 0x0085
            r4 = r8
            goto L_0x0013
        L_0x0036:
            int r7 = r2.length     // Catch: Exception -> 0x005e, all -> 0x0085
            byte[] r7 = new byte[r7]     // Catch: Exception -> 0x005e, all -> 0x0085
            r8 = 0
        L_0x003a:
            int r9 = r2.length     // Catch: Exception -> 0x005e, all -> 0x0085
            if (r8 >= r9) goto L_0x0046
            r9 = r2[r8]     // Catch: Exception -> 0x005e, all -> 0x0085
            r9 = r9 ^ r4
            byte r9 = (byte) r9     // Catch: Exception -> 0x005e, all -> 0x0085
            r7[r8] = r9     // Catch: Exception -> 0x005e, all -> 0x0085
            int r8 = r8 + 1
            goto L_0x003a
        L_0x0046:
            r11.write(r7, r6, r5)     // Catch: Exception -> 0x005e, all -> 0x0085
            goto L_0x0013
        L_0x004a:
            r11.flush()     // Catch: Exception -> 0x005e, all -> 0x0085
            r1.close()     // Catch: Exception -> 0x0051
            goto L_0x0055
        L_0x0051:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0055:
            r11.close()     // Catch: Exception -> 0x0059
            goto L_0x005d
        L_0x0059:
            r11 = move-exception
            r11.printStackTrace()
        L_0x005d:
            return r12
        L_0x005e:
            r12 = move-exception
            goto L_0x006d
        L_0x0060:
            r12 = move-exception
            r11 = r0
            goto L_0x0086
        L_0x0063:
            r12 = move-exception
            r11 = r0
            goto L_0x006d
        L_0x0066:
            r12 = move-exception
            r11 = r0
            r1 = r11
            goto L_0x0086
        L_0x006a:
            r12 = move-exception
            r11 = r0
            r1 = r11
        L_0x006d:
            r12.printStackTrace()     // Catch: all -> 0x0085
            if (r1 == 0) goto L_0x007a
            r1.close()     // Catch: Exception -> 0x0076
            goto L_0x007a
        L_0x0076:
            r12 = move-exception
            r12.printStackTrace()
        L_0x007a:
            if (r11 == 0) goto L_0x0084
            r11.close()     // Catch: Exception -> 0x0080
            goto L_0x0084
        L_0x0080:
            r11 = move-exception
            r11.printStackTrace()
        L_0x0084:
            return r0
        L_0x0085:
            r12 = move-exception
        L_0x0086:
            if (r1 == 0) goto L_0x0090
            r1.close()     // Catch: Exception -> 0x008c
            goto L_0x0090
        L_0x008c:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0090:
            if (r11 == 0) goto L_0x009a
            r11.close()     // Catch: Exception -> 0x0096
            goto L_0x009a
        L_0x0096:
            r11 = move-exception
            r11.printStackTrace()
        L_0x009a:
            goto L_0x009c
        L_0x009b:
            throw r12
        L_0x009c:
            goto L_0x009b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.GlideUtils.decodeVideoFile(java.io.File, java.io.File):java.io.File");
    }

    public static void downloadFile2Drawable(Context context, String str, e.t.a.h.d.c<Drawable> cVar) {
        if (context != null) {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new z(cVar, str));
        }
    }

    public static Bitmap formatAnimAvatarImg(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return getRoundedCornerBitmap(scaleImage(bitmap, 426, 426), 360);
    }

    public static File formatDecodeImage2File(File file, String str) {
        return formatDecodeImage2File(file, str, false);
    }

    public static String formatDownUrl(String str) {
        if (e.b.a.b.l.a(str)) {
            return str;
        }
        return AppUtils.getImgDownloadURl() + str;
    }

    public static String formatImageName(String str) {
        String str2 = System.currentTimeMillis() + "";
        if (!TextUtils.isEmpty(str)) {
            str2 = e.t.a.i.q.a(str);
        }
        return str2 + Checker.WEBP;
    }

    public static String formatImgUrlMD5(String str) {
        return e.t.a.i.q.a(str);
    }

    public static RequestOptions geLoadWebpImageOptions(@DrawableRes int i2) {
        CenterCrop centerCrop = new CenterCrop();
        return getBaseRequestOptions().optionalTransform(centerCrop).optionalTransform(WebpDrawable.class, new WebpDrawableTransformation(centerCrop)).placeholder(i2);
    }

    public static RequestOptions getBaseRequestOptions() {
        return new RequestOptions().skipMemoryCache(false).diskCacheStrategy(DiskCacheStrategy.ALL);
    }

    public static Bitmap getBitmapByGlide(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Glide.with(context).asBitmap().load(formatDownUrl(str)).submit(80, 80).get();
        } catch (InterruptedException e2) {
            e2.printStackTrace();
            return null;
        } catch (ExecutionException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static Bitmap getBorderBitmap(Bitmap bitmap, int i2, int i3) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        float f2 = min;
        RectF rectF = new RectF(0.0f, 0.0f, f2, f2);
        float f3 = i2;
        float f4 = min - i2;
        RectF rectF2 = new RectF(f3, f3, f4, f4);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF2, rectF2.centerX(), rectF2.centerY(), paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (Rect) null, rectF2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        paint.setColor(i3);
        canvas.drawRoundRect(rectF, f2, f2, paint);
        return createBitmap;
    }

    public static e.t.a.h.f.k.b0.e getCarSVGADynamicEntity(Context context, String str, String str2, String str3, String str4) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(30.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(-1);
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setTextSize(30.0f);
        textPaint2.setColor(-1);
        textPaint2.setFakeBoldText(true);
        e.t.a.h.f.k.b0.e eVar = new e.t.a.h.f.k.b0.e();
        Bitmap a2 = e.b.a.b.g.a(ContextCompat.getDrawable(context, AppUtils.getUserGradeBgDrawableRes(str3)));
        Bitmap a3 = e.b.a.b.g.a(ContextCompat.getDrawable(context, AppUtils.getUserGradeIconResource(true, NumberUtils.string2int(str3))));
        eVar.a(context.getString(R$string.fq_car_anim_enter_tips, AppUtils.formatUserNickName(str2), str4), textPaint, "img_19");
        eVar.a(str3, textPaint2, "img_146");
        eVar.a(a2, "img_144");
        eVar.a(a3, "img_159");
        if (!isValidContextForGlide(context)) {
            eVar.a(e.b.a.b.g.a(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "img_21");
            return eVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new s(eVar, context, "img_21"));
            return eVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new t(eVar, context, "img_21", str));
            return eVar;
        }
    }

    public static RequestOptions getCircleImageOptions() {
        return getBaseRequestOptions().centerCrop().circleCrop();
    }

    public static Drawable getDrawableByGlide(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Glide.with(context).asDrawable().load(formatDownUrl(str)).submit(80, 80).get();
        } catch (InterruptedException e2) {
            e2.printStackTrace();
            return null;
        } catch (ExecutionException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static e.t.a.h.f.k.b0.e getFirstKillSVGADynamicEntity(Context context, String str, boolean z2) {
        e.t.a.h.f.k.b0.e eVar = new e.t.a.h.f.k.b0.e();
        if (!isValidContextForGlide(context)) {
            eVar.a(e.b.a.b.g.a(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "img_14");
            return eVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new x(eVar, context, "img_14", z2));
            return eVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new y(eVar, context, "img_14", str, z2));
            return eVar;
        }
    }

    public static RequestOptions getGrayImageOptions(@DrawableRes int i2) {
        return getBaseRequestOptions().transform(new e.t.a.i.p0.c()).placeholder(i2);
    }

    public static e.t.a.h.f.k.b0.e getGuardSVGADynamicEntity(Context context, String str, String str2, String str3, String str4) {
        String str5 = TextUtils.equals(str4, "3") ? "#FFD171" : "#8AEEFF";
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(30.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(Color.parseColor(str5));
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setTextSize(30.0f);
        textPaint2.setColor(-1);
        textPaint2.setFakeBoldText(true);
        e.t.a.h.f.k.b0.e eVar = new e.t.a.h.f.k.b0.e();
        Bitmap a2 = e.b.a.b.g.a(ContextCompat.getDrawable(context, AppUtils.getUserGradeBgDrawableRes(str3)));
        Bitmap a3 = e.b.a.b.g.a(ContextCompat.getDrawable(context, AppUtils.getUserGradeIconResource(true, NumberUtils.string2int(str3))));
        Bitmap a4 = e.b.a.b.g.a(ContextCompat.getDrawable(context, TextUtils.equals(str4, "3") ? R$drawable.fq_ic_live_msg_year_guard : R$drawable.fq_ic_live_msg_mouth_guard));
        eVar.a(e.t.a.i.b0.a(str2, 5), textPaint, "img_1410");
        eVar.a(context.getString(R$string.fq_go_to_index), textPaint2, "img_1409");
        eVar.a(str3, textPaint2, "img_1088");
        eVar.a(a2, "img_1076");
        if (TextUtils.equals(str4, "3")) {
            eVar.a(a3, "img_1607");
        } else {
            eVar.a(a3, "img_1474");
        }
        eVar.a(a4, "img_1077");
        if (!isValidContextForGlide(context)) {
            eVar.a(e.b.a.b.g.a(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "img_68");
            return eVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new q(eVar, context, "img_68"));
            return eVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new r(eVar, context, "img_68", str));
            return eVar;
        }
    }

    public static RequestOptions getLoadImageBlurOptions() {
        return getBaseRequestOptions().transform(new CenterCrop(), new e.t.a.i.p0.b(25, 6));
    }

    public static RequestOptions getLoadImageOptions() {
        return getBaseRequestOptions().centerCrop();
    }

    public static RequestOptions getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType cornerType, int i2) {
        return getBaseRequestOptions().transform(new CenterCrop(), new RoundedCornersTransformation(e.b.a.b.d.a(i2), 0, cornerType));
    }

    public static Drawable getLocalCacheFile2Drawable(String str) {
        if (TextUtils.isEmpty(str) || !isLocalCachePath(str)) {
            return null;
        }
        String cacheMapGet = cacheMapGet(str);
        if (!e.t.a.i.k.h(cacheMapGet)) {
            return null;
        }
        return new BitmapDrawable(Utils.c().getResources(), cacheMapGet);
    }

    public static e.t.a.h.f.k.b0.e getNobilitySVGADynamicEntity(Context context, String str, String str2, int i2) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(23.0f);
        textPaint.setFakeBoldText(true);
        textPaint.setColor(-1);
        e.t.a.h.f.k.b0.e eVar = new e.t.a.h.f.k.b0.e();
        eVar.a(AppUtils.formatUserNickName(str2), textPaint, "name");
        if (!isValidContextForGlide(context)) {
            eVar.a(e.b.a.b.g.a(ContextCompat.getDrawable(context, R$drawable.fq_ic_placeholder_avatar)), "border2");
            return eVar;
        } else if (!isEncryptionAvatarUrl(str)) {
            Glide.with(context).asBitmap().load(str).into((RequestBuilder<Bitmap>) new u(eVar, context, "border2"));
            return eVar;
        } else {
            Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new w(eVar, context, "border2", str));
            return eVar;
        }
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap, int i2) {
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
        float f2 = i2;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    public static boolean isEncryptionAvatarUrl(String str) {
        return !TextUtils.isEmpty(str) && (str.contains("_s1") || str.contains("_s3") || str.contains("mback"));
    }

    public static boolean isLocalCachePath(String str) {
        Map<String, String> map = cacheMap;
        if (map == null) {
            return false;
        }
        String str2 = map.get(formatImgUrlMD5(str));
        return !TextUtils.isEmpty(str2) && str2.contains(formatImageName(str));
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

    public static void loadAdBannerImageForRoundView(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        if (!TextUtils.isEmpty(str)) {
            String f2 = e.t.a.i.k.f(str);
            if (f2.contains("gif")) {
                loadGifImage(context, imageView, str, i2);
            } else if (f2.contains("webp")) {
                loadWebpImage(context, imageView, str, i2);
            } else {
                loadImage(context, imageView, str, i2);
            }
        } else {
            imageView.setImageResource(i2);
        }
    }

    public static void loadAvatar(Context context, ImageView imageView, @DrawableRes int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i2)).apply((BaseRequestOptions<?>) getCircleImageOptions()).into(imageView);
        }
    }

    public static void loadAvatarByObservable(Context context, ImageView imageView, File file, @DrawableRes int i2, String str) {
        if (isValidContextForGlide(context)) {
            f.a.m.a(true).c(new i(file, str)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new h(imageView, i2, str, context));
        }
    }

    public static void loadGifImage(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToGifImage(context, imageView, formatDownUrl, i2);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToGifImage(context, imageView, cacheMapGet(formatDownUrl), i2);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new g0(imageView, i2, context, formatDownUrl));
                } catch (Exception unused) {
                    imageView.setImageResource(i2);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i2);
                }
            }
        }
    }

    public static void loadGifImgByObservable(Context context, ImageView imageView, File file, @DrawableRes int i2, String str) {
        if (isValidContextForGlide(context)) {
            f.a.m.a(true).c(new g(file, str)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new f(imageView, i2, str, context));
        }
    }

    public static void loadGrayImgByObservable(Context context, ImageView imageView, File file, @DrawableRes int i2, String str) {
        if (isValidContextForGlide(context)) {
            f.a.m.a(true).c(new e(file, str)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new d(imageView, i2, str, context));
        }
    }

    public static void loadImage(Context context, ImageView imageView, @DrawableRes int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i2)).centerCrop().into(imageView);
        }
    }

    public static void loadImageBlur(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByBlur(context, imageView, formatDownUrl, i2);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByBlur(context, imageView, cacheMapGet(formatDownUrl), i2);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new e0(imageView, i2, context, formatDownUrl));
                } catch (Exception unused) {
                    imageView.setImageResource(i2);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i2);
                }
            }
        }
    }

    public static void loadImageBlurByObservable(Context context, ImageView imageView, File file, @DrawableRes int i2, String str) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i2);
        } else {
            f.a.m.a(true).c(new o(file, str)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new n(imageView, i2, str, context));
        }
    }

    public static void loadImageByGray(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByGray(context, imageView, formatDownUrl, i2);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByGray(context, imageView, cacheMapGet(formatDownUrl), i2);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new d0(imageView, i2, context, formatDownUrl));
                } catch (Exception unused) {
                    imageView.setImageResource(i2);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i2);
                }
            }
        }
    }

    public static void loadImageByObservable(Fragment fragment, ImageView imageView, File file, @DrawableRes int i2, String str) {
        if (isValidContextForGlide(fragment)) {
            f.a.m.a(true).c(new a(file, str)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new h0(imageView, i2, str, fragment));
        }
    }

    public static void loadImageNormal(Context context, ImageView imageView, String str) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getBaseRequestOptions()).into(imageView);
        }
    }

    public static void loadImgByObservable(Context context, ImageView imageView, File file, @DrawableRes int i2, String str) {
        loadImgByObservable(context, imageView, file, i2, str, false);
    }

    public static void loadLivingGif(Context context, ImageView imageView) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asGif().load(Integer.valueOf(R$drawable.fq_ic_living_icon_circle_gif_2)).placeholder(R$drawable.fq_ic_living_icon_circle).into(imageView);
        }
    }

    public static void loadLocalImage(Context context, ImageView imageView, Object obj, int i2, @DrawableRes int i3) {
        Glide.with(context).load(obj).apply((BaseRequestOptions<?>) getBaseRequestOptions().format(DecodeFormat.PREFER_RGB_565).override(imageView.getWidth()).transform(new CenterCrop(), new RoundedCornersTransformation(e.b.a.b.d.a(i2), 0)).placeholder(i3)).into(imageView);
    }

    public static void loadMatisseGifImage(Context context, ImageView imageView, Uri uri, int i2, int i3) {
        Glide.with(context).asGif().load(uri).apply((BaseRequestOptions<?>) getBaseRequestOptions().fitCenter().override(i2, i3).priority(Priority.HIGH)).into(imageView);
    }

    public static void loadMatisseImage(Context context, ImageView imageView, Uri uri, int i2, int i3) {
        Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) getBaseRequestOptions().fitCenter().override(i2, i3).priority(Priority.HIGH)).into(imageView);
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType.ALL, i2)).into(imageView);
        }
    }

    public static void loadRoundCornersImgByObservable(Context context, ImageView imageView, File file, int i2, @DrawableRes int i3, String str) {
        loadRoundCornersImgByObservable(context, imageView, file, i2, i3, str, RoundedCornersTransformation.CornerType.ALL, false);
    }

    public static void loadTargetToGifImage(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        try {
            Glide.with(context).asGif().load(str).apply((BaseRequestOptions<?>) getBaseRequestOptions().centerCrop().placeholder(i2)).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
            imageView.setImageResource(i2);
        }
    }

    public static void loadTargetToImage(Context context, ImageView imageView, @DrawableRes int i2) {
        try {
            Glide.with(context).asBitmap().load(Integer.valueOf(i2)).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
            imageView.setImageResource(i2);
        }
    }

    public static void loadTargetToImageByBlur(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageBlurOptions(i2)).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
            imageView.setImageResource(i2);
        }
    }

    public static void loadTargetToImageByCircle(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
            } else {
                Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getCircleImageOptions(i2)).into(imageView);
            }
        }
    }

    public static void loadTargetToImageByGray(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getGrayImageOptions(i2)).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
            imageView.setImageResource(i2);
        }
    }

    public static void loadTargetToImageByRoundCorners(Context context, ImageView imageView, String str, int i2, @DrawableRes int i3, RoundedCornersTransformation.CornerType cornerType) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(cornerType, i2, i3)).listener(new p(imageView, i3)).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
            imageView.setImageResource(i3);
        }
    }

    public static void loadWebpImage(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            Glide.with(context).load(formatDownUrl(str)).apply((BaseRequestOptions<?>) geLoadWebpImageOptions(i2)).into(imageView);
        }
    }

    public static void saveFileByLocalCache(String str, File file, e.t.a.h.d.c<Drawable> cVar) {
        f.a.m.a(formatDecodeImage2File(file, str)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a0(cVar, str));
    }

    public static Bitmap scaleImage(Bitmap bitmap, int i2, int i3) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i2 / width, i3 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public static File formatDecodeImage2File(File file, String str, boolean z2) {
        String str2 = e.b.a.b.k.a() + File.separator + "imgCache";
        e.b.a.b.f.a(str2);
        File file2 = new File(str2, formatImageName(str));
        if (file2.exists()) {
            return file2;
        }
        if (z2) {
            return decodeVideoFile(file, file2);
        }
        return decodeImage(str, file, file2);
    }

    public static RequestOptions getCircleImageOptions(@DrawableRes int i2) {
        return getCircleImageOptions().placeholder(i2);
    }

    public static void loadImgByObservable(Context context, ImageView imageView, File file, @DrawableRes int i2, String str, boolean z2) {
        if (isValidContextForGlide(context)) {
            f.a.m.a(true).c(new c(file, str, z2)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new b(imageView, i2, str, context));
        }
    }

    public static void loadRoundCornersImgByObservable(Context context, ImageView imageView, File file, int i2, @DrawableRes int i3, String str, RoundedCornersTransformation.CornerType cornerType, boolean z2) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i3);
        } else {
            f.a.m.a(true).c(new m(file, str, z2)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new l(imageView, i3, str, context, i2, cornerType));
        }
    }

    public static Bitmap formatAnimAvatarImg(Bitmap bitmap, int i2) {
        if (bitmap == null) {
            return null;
        }
        return getBorderBitmap(scaleImage(bitmap, 426, 426), e.b.a.b.d.a(12.0f), i2);
    }

    public static RequestOptions getCircleImageOptions(float f2, int i2, @DrawableRes int i3) {
        return getCircleImageOptions(i3).transform(new e.t.a.i.l(f2, i2));
    }

    public static RequestOptions getLoadImageBlurOptions(@DrawableRes int i2) {
        return getLoadImageBlurOptions().placeholder(i2);
    }

    public static RequestOptions getLoadImageOptions(@DrawableRes int i2) {
        return getLoadImageOptions().placeholder(i2);
    }

    public static RequestOptions getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType cornerType, int i2, @DrawableRes int i3) {
        return getLoadImageRoundedCornersOptions(cornerType, i2).placeholder(i3);
    }

    public static boolean isValidContextForGlide(Fragment fragment) {
        return (fragment == null || fragment.getActivity() == null || fragment.getActivity().isFinishing()) ? false : true;
    }

    public static Bitmap formatAnimAvatarImg(Bitmap bitmap, int i2, int i3) {
        if (bitmap == null) {
            return null;
        }
        return getRoundedCornerBitmap(scaleImage(bitmap, i2, i3), 360);
    }

    public static RequestOptions getLoadImageOptions(int i2, int i3) {
        return getLoadImageOptions().override(i2, i3);
    }

    public static void loadAvatar(Fragment fragment, ImageView imageView, String str) {
        loadAvatar(fragment, imageView, str, R$drawable.fq_ic_placeholder_avatar);
    }

    public static void loadAvatarByObservable(Context context, ImageView imageView, final File file, @DrawableRes int i2, int i3, int i4, final String str) {
        if (!isValidContextForGlide(context)) {
            imageView.setImageResource(i2);
        } else {
            f.a.m.a(true).c(new f.a.a0.h() { // from class: e.t.a.i.a
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    File formatDecodeImage2File;
                    Boolean bool = (Boolean) obj;
                    formatDecodeImage2File = GlideUtils.formatDecodeImage2File(file, str);
                    return formatDecodeImage2File;
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new j(imageView, i2, str, context, i3, i4));
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        loadImage(context, imageView, str, i2, false);
    }

    public static RequestOptions getLoadImageOptions(int i2, int i3, Drawable drawable) {
        return getLoadImageOptions(i2, i3).override(i2, i3).placeholder(drawable);
    }

    public static void loadAvatar(Context context, ImageView imageView, String str) {
        loadAvatar(context, imageView, str, R$drawable.fq_ic_placeholder_avatar);
    }

    public static void loadImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i2) {
        if (isValidContextForGlide(fragment)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImage(fragment, imageView, formatDownUrl, i2);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImage(fragment, imageView, cacheMapGet(formatDownUrl), i2);
            } else {
                try {
                    Glide.with(fragment).asFile().load(formatDownUrl).into((RequestBuilder<File>) new b0(imageView, i2, fragment, formatDownUrl));
                } catch (Exception unused) {
                    imageView.setImageResource(i2);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i2);
                }
            }
        }
    }

    public static void loadTargetToImage(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        try {
            Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageOptions(i2)).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
            imageView.setImageResource(i2);
        }
    }

    public static void loadAvatar(Fragment fragment, ImageView imageView, String str, @DrawableRes int i2) {
        loadAvatar(fragment.getContext(), imageView, str, i2);
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, File file, int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(file).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(RoundedCornersTransformation.CornerType.ALL, i2)).into(imageView);
        }
    }

    public static void loadAdBannerImageForRoundView(Fragment fragment, ImageView imageView, String str, @DrawableRes int i2) {
        if (!TextUtils.isEmpty(str)) {
            String f2 = e.t.a.i.k.f(str);
            if (f2.contains("gif")) {
                loadGifImage(fragment, imageView, str, i2);
            } else if (f2.contains("webp")) {
                loadWebpImage(fragment, imageView, str, i2);
            } else {
                loadImage(fragment, imageView, str, i2);
            }
        } else {
            imageView.setImageResource(i2);
        }
    }

    public static void loadAvatar(Context context, ImageView imageView, String str, @DrawableRes int i2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            imageView.setImageResource(i2);
            String formatDownUrl = formatDownUrl(str);
            if (!isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByCircle(context, imageView, formatDownUrl, i2);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByCircle(context, imageView, cacheMapGet(formatDownUrl), i2);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new k(imageView, i2, context, formatDownUrl));
                } catch (Exception unused) {
                    imageView.setImageResource(i2);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i2);
                }
            }
        }
    }

    public static void loadTargetToImageByCircle(Context context, ImageView imageView, String str, int i2, int i3, @DrawableRes int i4) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i4);
            } else {
                Glide.with(context).asBitmap().load(str).apply((BaseRequestOptions<?>) getCircleImageOptions(i2, i3, i4)).into(imageView);
            }
        }
    }

    public static void loadWebpImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i2) {
        if (isValidContextForGlide(fragment)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            Glide.with(fragment).load(formatDownUrl(str)).apply((BaseRequestOptions<?>) geLoadWebpImageOptions(i2)).into(imageView);
        }
    }

    public static void loadLocalImage(Context context, ImageView imageView, Object obj) {
        Glide.with(context).load(obj).apply((BaseRequestOptions<?>) getBaseRequestOptions().format(DecodeFormat.PREFER_RGB_565).override(imageView.getWidth()).transform(new CenterCrop())).into(imageView);
    }

    public static void loadRoundCornersImage(Fragment fragment, ImageView imageView, String str, int i2, @DrawableRes int i3) {
        loadRoundCornersImage(fragment.getContext(), imageView, str, i2, i3);
    }

    public static void loadTargetToImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i2) {
        try {
            Glide.with(fragment).asBitmap().load(str).apply((BaseRequestOptions<?>) getLoadImageOptions(i2)).into(imageView);
        } catch (Exception e2) {
            e2.printStackTrace();
            imageView.setImageResource(i2);
        }
    }

    public static void loadGifImage(Fragment fragment, ImageView imageView, String str, @DrawableRes int i2) {
        loadGifImage(fragment.getContext(), imageView, str, i2);
    }

    public static void loadImageBlur(Context context, ImageView imageView, @DrawableRes int i2) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).load(Integer.valueOf(i2)).apply((BaseRequestOptions<?>) getLoadImageBlurOptions()).into(imageView);
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i2, @DrawableRes int i3) {
        loadRoundCornersImage(context, imageView, str, i2, i3, RoundedCornersTransformation.CornerType.ALL, false);
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, String str, int i2, @DrawableRes int i3, RoundedCornersTransformation.CornerType cornerType, boolean z2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i3);
                return;
            }
            imageView.setImageResource(i3);
            String formatDownUrl = formatDownUrl(str);
            if (!z2 && !isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImageByRoundCorners(context, imageView, formatDownUrl, i2, i3, cornerType);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImageByRoundCorners(context, imageView, cacheMapGet(formatDownUrl), i2, i3, cornerType);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new f0(imageView, i3, context, i2, formatDownUrl, cornerType, z2));
                } catch (Exception unused) {
                    imageView.setImageResource(i3);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i3);
                }
            }
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str, @DrawableRes int i2, boolean z2) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(i2);
                return;
            }
            String formatDownUrl = formatDownUrl(str);
            if (!z2 && !isEncryptionAvatarUrl(formatDownUrl)) {
                loadTargetToImage(context, imageView, formatDownUrl, i2);
            } else if (isLocalCachePath(formatDownUrl)) {
                loadTargetToImage(context, imageView, cacheMapGet(formatDownUrl), i2);
            } else {
                try {
                    Glide.with(context).asFile().load(formatDownUrl).into((RequestBuilder<File>) new c0(imageView, i2, context, formatDownUrl, z2));
                } catch (Exception unused) {
                    imageView.setImageResource(i2);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(i2);
                }
            }
        }
    }

    public static void loadAvatar(Context context, ImageView imageView, String str, int i2, int i3) {
        if (isValidContextForGlide(context)) {
            if (TextUtils.isEmpty(str)) {
                imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
            } else if (!isEncryptionAvatarUrl(str)) {
                loadTargetToImageByCircle(context, imageView, str, i2, i3, R$drawable.fq_ic_placeholder_avatar_white);
            } else if (isLocalCachePath(str)) {
                loadTargetToImageByCircle(context, imageView, cacheMapGet(str), i2, i3, R$drawable.fq_ic_placeholder_avatar_white);
            } else {
                try {
                    Glide.with(context).asFile().load(str).into((RequestBuilder<File>) new v(imageView, context, i2, i3, str));
                } catch (Exception unused) {
                    imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
                } catch (OutOfMemoryError unused2) {
                    imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
                }
            }
        }
    }

    public static void loadRoundCornersImage(Context context, ImageView imageView, @DrawableRes int i2, int i3, RoundedCornersTransformation.CornerType cornerType) {
        Glide.with(context).asBitmap().load(Integer.valueOf(i2)).apply((BaseRequestOptions<?>) getLoadImageRoundedCornersOptions(cornerType, i3)).into(imageView);
    }

    public static void loadImage(Context context, ImageView imageView, String str) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getLoadImageOptions()).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, String str, int i2, int i3) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(formatDownUrl(str)).apply((BaseRequestOptions<?>) getLoadImageOptions(i2, i3)).into(imageView);
        }
    }

    public static void loadImage(Context context, ImageView imageView, Uri uri, Drawable drawable, int i2, int i3) {
        if (isValidContextForGlide(context)) {
            Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) getLoadImageOptions(i2, i3, drawable)).into(imageView);
        }
    }
}
