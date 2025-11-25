package com.cdme.boluo.GlideApp;

import android.content.Context;
import android.os.Environment;

import androidx.annotation.NonNull;

import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool;
import com.bumptech.glide.load.engine.cache.DiskLruCacheFactory;
import com.bumptech.glide.load.engine.cache.InternalCacheDiskCacheFactory;
import com.bumptech.glide.load.engine.cache.LruResourceCache;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.load.model.FileLoader;
import com.bumptech.glide.module.AppGlideModule;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

@GlideModule
public class CGlideApp extends AppGlideModule {

    /* renamed from: com.ibase.glide.CGlideApp$a */
    public class C1628a implements GlideExecutor.UncaughtThrowableStrategy {
        public C1628a(CGlideApp cGlideApp) {
        }

        @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
        public void handle(Throwable th) {
        }
    }

    /* renamed from: com.ibase.glide.CGlideApp$b */
    public class C1629b implements FileLoader.FileOpener<InputStream> {
        public C1629b(CGlideApp cGlideApp) {
        }

        /* renamed from: a */
        public void close(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // com.bumptech.glide.load.model.FileLoader.FileOpener
        public Class<InputStream> getDataClass() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.model.FileLoader.FileOpener
        public InputStream open(File file) throws FileNotFoundException {
            String str;
            if (file == null) {
                return null;
            }
            if (C4712a.m20991a(file.getAbsolutePath())) {
                try {
                    str = C4712a.m20993b().mo38282a(file);
                    if (str == null) {
                        str = file.getAbsolutePath();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    str = file.getAbsolutePath();
                }
            } else {
                str = file.getAbsolutePath();
            }
            if (str == null) {
                return null;
            }
            return new FileInputStream(new File(str));
        }
    }

    @Override // com.bumptech.glide.module.AppliesOptions, com.bumptech.glide.module.AppGlideModule
    public void applyOptions(@NonNull Context context, @NonNull GlideBuilder glideBuilder) {
        C1628a aVar = new C1628a(this);
        long j = (long) 524288000;
        glideBuilder.setMemoryCache(new LruResourceCache(j)).setBitmapPool(new LruBitmapPool(j)).setDiskCacheExecutor(GlideExecutor.newDiskCacheExecutor(aVar)).setSourceExecutor(GlideExecutor.newSourceExecutor(aVar));
        if ("mounted".equals(Environment.getExternalStorageState())) {
            glideBuilder.setDiskCache(new DiskLruCacheFactory(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "boluovl/cache/img_cache", (long) 629145600));
            return;
        }
        glideBuilder.setDiskCache(new InternalCacheDiskCacheFactory(context, "boluovl/cache/img_cache", (long) 629145600));
    }

    @Override // com.bumptech.glide.module.AppGlideModule
    public boolean isManifestParsingEnabled() {
        return false;
    }

    @Override // com.bumptech.glide.module.RegistersComponents, com.bumptech.glide.module.LibraryGlideModule
    public void registerComponents(@NonNull Context context, @NonNull Glide glide, @NonNull Registry registry) {
        super.registerComponents(context, glide, registry);
//        registry.replace(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.Factory(ProgressManager.m21008a()));
        registry.append(IPicture.class, InputStream.class, new MyModelLoader.C4713a(context));
        registry.append(File.class, InputStream.class, new FileLoader.Factory(new C1629b(this)));
    }
}
