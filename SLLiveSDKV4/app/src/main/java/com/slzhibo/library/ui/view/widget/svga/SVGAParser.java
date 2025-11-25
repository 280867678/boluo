package com.slzhibo.library.ui.view.widget.svga;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.http.HttpResponseCache;
import android.os.Handler;
import android.os.Looper;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* compiled from: SVGAParser.kt */
/* loaded from: classes3.dex */
public final class SVGAParser {
    public static final Companion Companion = new Companion(null);
    private static final AtomicInteger threadNum = new AtomicInteger(0);
    private static ExecutorService threadPoolExecutor = Executors.newCachedThreadPool(SVGAParser$Companion$threadPoolExecutor$1.INSTANCE);
    private FileDownloader fileDownloader;
    private Context mContext;
    private volatile int mFrameHeight;
    private volatile int mFrameWidth;

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes3.dex */
    public interface ParseCompletion {
        void onComplete(SVGAVideoEntity sVGAVideoEntity);

        void onError();
    }

    public SVGAParser(Context context) {
        this.mContext = context != null ? context.getApplicationContext() : null;
        SVGACache.INSTANCE.onCreate(context);
        this.fileDownloader = new FileDownloader();
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes3.dex */
    public static class FileDownloader {
        private boolean noCache;

        public final boolean getNoCache() {
            return this.noCache;
        }

        public Function0<Unit> resume(final URL url, final Function1<? super InputStream, Unit> complete, final Function1<? super Exception, Unit> failure) {
            Intrinsics.checkParameterIsNotNull(url, "url");
            Intrinsics.checkParameterIsNotNull(complete, "complete");
            Intrinsics.checkParameterIsNotNull(failure, "failure");
            final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.element = false;
            SVGAParser$FileDownloader$resume$cancelBlock$1 sVGAParser$FileDownloader$resume$cancelBlock$1 = new SVGAParser$FileDownloader$resume$cancelBlock$1(ref$BooleanRef);
            SVGAParser.Companion.getThreadPoolExecutor$SLLiveLibrary_release().execute(new Runnable() { // from class: com.slzhibo.library.ui.view.widget.svga.SVGAParser$FileDownloader$resume$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Throwable] */
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        LogUtils.INSTANCE.info("SVGAParser", "================ svga file download start ================");
                        if (HttpResponseCache.getInstalled() == null && !SVGAParser.FileDownloader.this.getNoCache()) {
                            LogUtils.INSTANCE.error("SVGAParser", "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache");
                            LogUtils.INSTANCE.error("SVGAParser", "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ");
                        }
                        URLConnection openConnection = url.openConnection();
                        th = 0;
                        if (!(openConnection instanceof HttpURLConnection)) {
                            openConnection = th;
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                        if (httpURLConnection != null) {
                            httpURLConnection.setConnectTimeout(20000);
                            httpURLConnection.setRequestMethod("GET");
                            httpURLConnection.connect();
                            ByteArrayOutputStream inputStream = httpURLConnection.getInputStream();
                            inputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    if (ref$BooleanRef.element) {
                                        LogUtils.INSTANCE.warn("SVGAParser", "================ svga file download canceled ================");
                                        break;
                                    }
                                    int read = inputStream.read(bArr, 0, 4096);
                                    if (read == -1) {
                                        break;
                                    }
                                    inputStream.write(bArr, 0, read);
                                }
                                if (ref$BooleanRef.element) {
                                    LogUtils.INSTANCE.warn("SVGAParser", "================ svga file download canceled ================");
                                    CloseableKt.closeFinally(inputStream, th);
                                    return;
                                }
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(inputStream.toByteArray());
                                LogUtils.INSTANCE.info("SVGAParser", "================ svga file download complete ================");
                                complete.invoke(byteArrayInputStream);
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(byteArrayInputStream, th);
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(inputStream, th);
                                Unit unit3 = Unit.INSTANCE;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } finally {
                                    CloseableKt.closeFinally(inputStream, th);
                                }
                            }
                        }
                    } catch (Exception e) {
                        LogUtils.INSTANCE.error("SVGAParser", "================ svga file download fail ================");
                        LogUtils logUtils = LogUtils.INSTANCE;
                        logUtils.error("SVGAParser", "error: " + e.getMessage());
                        e.printStackTrace();
                        failure.invoke(e);
                    }
                }
            });
            return sVGAParser$FileDownloader$resume$cancelBlock$1;
        }
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ExecutorService getThreadPoolExecutor$SLLiveLibrary_release() {
            return SVGAParser.threadPoolExecutor;
        }
    }

    static {
        new SVGAParser(null);
    }

    public final void decodeFromAssets(final String name, final ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        if (this.mContext == null) {
            LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            LogUtils.INSTANCE.info("SVGAParser", "================ decode from assets ================");
            threadPoolExecutor.execute(new Runnable() { // from class: com.slzhibo.library.ui.view.widget.svga.SVGAParser$decodeFromAssets$1
                @Override // java.lang.Runnable
                public final void run() {
                    Context context;
                    AssetManager assets;
                    InputStream open;
                    context = SVGAParser.this.mContext;
                    if (context != null && (assets = context.getAssets()) != null && (open = assets.open(name)) != null) {
                        SVGAParser sVGAParser = SVGAParser.this;
                        SVGACache sVGACache = SVGACache.INSTANCE;
                        sVGAParser.decodeFromInputStream(open, sVGACache.buildCacheKey("file:///assets/" + name), parseCompletion, true);
                    }
                }
            });
        } catch (Exception e) {
            invokeErrorCallback(e, parseCompletion);
        }
    }

    public final Function0<Unit> decodeFromURL(URL url, final ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        if (this.mContext == null) {
            LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return null;
        }
        LogUtils.INSTANCE.info("SVGAParser", "================ decode from url ================");
        final String buildCacheKey = SVGACache.INSTANCE.buildCacheKey(url);
        if (SVGACache.INSTANCE.isCached(buildCacheKey)) {
            LogUtils.INSTANCE.info("SVGAParser", "this url cached");
            threadPoolExecutor.execute(new Runnable() { // from class: com.slzhibo.library.ui.view.widget.svga.SVGAParser$decodeFromURL$1
                @Override // java.lang.Runnable
                public final void run() {
                    if (SVGACache.INSTANCE.isDefaultCache()) {
                        SVGAParser.this.decodeFromCacheKey(buildCacheKey, parseCompletion);
                    } else {
                        SVGAParser.this._decodeFromCacheKey(buildCacheKey, parseCompletion);
                    }
                }
            });
            return null;
        }
        LogUtils.INSTANCE.info("SVGAParser", "no cached, prepare to download");
        return this.fileDownloader.resume(url, new SVGAParser$decodeFromURL$2(this, buildCacheKey, parseCompletion), new SVGAParser$decodeFromURL$3(this, parseCompletion));
    }

    public final void _decodeFromCacheKey(String cacheKey, ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(cacheKey, "cacheKey");
        File buildSvgaFile = SVGACache.INSTANCE.buildSvgaFile(cacheKey);
        try {
            LogUtils.INSTANCE.info("SVGAParser", "cache.binary change to entity");
            FileInputStream fileInputStream = new FileInputStream(buildSvgaFile);
            try {
                byte[] readAsBytes = readAsBytes(fileInputStream);
                if (readAsBytes != null) {
                    LogUtils.INSTANCE.info("SVGAParser", "cache.inflate start");
                    byte[] inflate = inflate(readAsBytes);
                    if (inflate != null) {
                        LogUtils.INSTANCE.info("SVGAParser", "cache.inflate success");
                        MovieEntity decode = MovieEntity.ADAPTER.decode(inflate);
                        Intrinsics.checkExpressionValueIsNotNull(decode, "MovieEntity.ADAPTER.decode(inflateBytes)");
                        SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, new File(cacheKey), this.mFrameWidth, this.mFrameHeight);
                        sVGAVideoEntity.prepare$SLLiveLibrary_release(new SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1(sVGAVideoEntity, this, cacheKey, parseCompletion));
                    } else {
                        doError("cache.inflate(bytes) cause exception", parseCompletion);
                    }
                } else {
                    doError("cache.readAsBytes(inputStream) cause exception", parseCompletion);
                }
            } catch (Exception e) {
                invokeErrorCallback(e, parseCompletion);
            }
            fileInputStream.close();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileInputStream, null);
        } catch (Exception e2) {
            LogUtils.INSTANCE.error("SVGAParser", "cache.binary change to entity fail", e2);
            if (!buildSvgaFile.exists()) {
                buildSvgaFile = null;
            }
            if (buildSvgaFile != null) {
                buildSvgaFile.delete();
            }
            invokeErrorCallback(e2, parseCompletion);
        }
    }

    public final void doError(String error, ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(error, "error");
        LogUtils.INSTANCE.info("SVGAParser", error);
        invokeErrorCallback(new Exception(error), parseCompletion);
    }

    public final void _decodeFromInputStream(InputStream inputStream, String cacheKey, ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Intrinsics.checkParameterIsNotNull(cacheKey, "cacheKey");
        threadPoolExecutor.execute(new SVGAParser$_decodeFromInputStream$1(this, inputStream, cacheKey, parseCompletion));
    }

    public static /* synthetic */ void decodeFromInputStream$default(SVGAParser sVGAParser, InputStream inputStream, String str, ParseCompletion parseCompletion, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        sVGAParser.decodeFromInputStream(inputStream, str, parseCompletion, z);
    }

    public final void decodeFromInputStream(InputStream inputStream, String cacheKey, ParseCompletion parseCompletion, boolean z) {
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Intrinsics.checkParameterIsNotNull(cacheKey, "cacheKey");
        if (this.mContext == null) {
            LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        LogUtils.INSTANCE.info("SVGAParser", "================ decode from input stream ================");
        threadPoolExecutor.execute(new SVGAParser$decodeFromInputStream$1(this, inputStream, cacheKey, parseCompletion, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeCompleteCallback(final SVGAVideoEntity sVGAVideoEntity, final ParseCompletion parseCompletion) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.slzhibo.library.ui.view.widget.svga.SVGAParser$invokeCompleteCallback$1
            @Override // java.lang.Runnable
            public final void run() {
                LogUtils.INSTANCE.info("SVGAParser", "================ parser complete ================");
                SVGAParser.ParseCompletion parseCompletion2 = SVGAParser.ParseCompletion.this;
                if (parseCompletion2 != null) {
                    parseCompletion2.onComplete(sVGAVideoEntity);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeErrorCallback(Exception exc, final ParseCompletion parseCompletion) {
        exc.printStackTrace();
        LogUtils.INSTANCE.error("SVGAParser", "================ parser error ================");
        LogUtils.INSTANCE.error("SVGAParser", "error", exc);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.slzhibo.library.ui.view.widget.svga.SVGAParser$invokeErrorCallback$1
            @Override // java.lang.Runnable
            public final void run() {
                SVGAParser.ParseCompletion parseCompletion2 = SVGAParser.ParseCompletion.this;
                if (parseCompletion2 != null) {
                    parseCompletion2.onError();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Throwable] */
    public final void decodeFromCacheKey(String str, ParseCompletion parseCompletion) {
        ByteArrayOutputStream fileInputStream;
        File cacheDir;
        LogUtils.INSTANCE.info("SVGAParser", "================ decode from cache ================");
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debug("SVGAParser", "decodeFromCacheKey called with cacheKey : " + str);
        if (this.mContext == null) {
            LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Context context = this.mContext;
            th = 0;
            sb.append((context == null || (cacheDir = context.getCacheDir()) == null) ? th : cacheDir.getAbsolutePath());
            sb.append("/");
            sb.append(str);
            sb.append("/");
            File file = new File(sb.toString());
            File file2 = new File(file, "movie.binary");
            if (!file2.isFile()) {
                file2 = th;
            }
            if (file2 != null) {
                try {
                    LogUtils.INSTANCE.info("SVGAParser", "binary change to entity");
                    fileInputStream = new FileInputStream(file2);
                    LogUtils.INSTANCE.info("SVGAParser", "binary change to entity success");
                    MovieEntity decode = MovieEntity.ADAPTER.decode(fileInputStream);
                    Intrinsics.checkExpressionValueIsNotNull(decode, "MovieEntity.ADAPTER.decode(it)");
                    invokeCompleteCallback(new SVGAVideoEntity(decode, file, this.mFrameWidth, this.mFrameHeight), parseCompletion);
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e) {
                    LogUtils.INSTANCE.error("SVGAParser", "binary change to entity fail", e);
                    file.delete();
                    file2.delete();
                    throw e;
                }
            }
            File file3 = new File(file, "movie.spec");
            if (!file3.isFile()) {
                file3 = th;
            }
            if (file3 != null) {
                try {
                    LogUtils.INSTANCE.info("SVGAParser", "spec change to entity");
                    fileInputStream = new FileInputStream(file3);
                    fileInputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int read = fileInputStream.read(bArr, 0, bArr.length);
                            if (read == -1) {
                                JSONObject jSONObject = new JSONObject(fileInputStream.toString());
                                LogUtils.INSTANCE.info("SVGAParser", "spec change to entity success");
                                invokeCompleteCallback(new SVGAVideoEntity(jSONObject, file, this.mFrameWidth, this.mFrameHeight), parseCompletion);
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(fileInputStream, th);
                                Unit unit3 = Unit.INSTANCE;
                                return;
                            }
                            fileInputStream.write(bArr, 0, read);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            CloseableKt.closeFinally(fileInputStream, th);
                        }
                    }
                } catch (Exception e2) {
                    LogUtils.INSTANCE.error("SVGAParser", "spec change to entity fail", e2);
                    file.delete();
                    file3.delete();
                    throw e2;
                }
            }
        } catch (Exception e3) {
            invokeErrorCallback(e3, parseCompletion);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] readAsBytes(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int read = inputStream.read(bArr, 0, 2048);
                if (read <= 0) {
                    th = null;
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] inflate(byte[] bArr) {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[2048];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int inflate = inflater.inflate(bArr2, 0, 2048);
                if (inflate <= 0) {
                    inflater.end();
                    th = null;
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, inflate);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Finally extract failed */
    public final void unzip(InputStream inputStream, String str) {
        boolean contains$default;
        boolean contains$default2;
        LogUtils.INSTANCE.info("SVGAParser", "================ unzip prepare ================");
        File buildCacheDir = SVGACache.INSTANCE.buildCacheDir(str);
        buildCacheDir.mkdirs();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    String name = nextEntry.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "zipItem.name");
                    contains$default = StringsKt__StringsKt.contains$default(name, "../", false, 2, null);
                    if (!contains$default) {
                        String name2 = nextEntry.getName();
                        Intrinsics.checkExpressionValueIsNotNull(name2, "zipItem.name");
                        contains$default2 = StringsKt__StringsKt.contains$default(name2, "/", false, 2, null);
                        if (!contains$default2) {
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(buildCacheDir, nextEntry.getName()));
                            try {
                                byte[] bArr = new byte[2048];
                                while (true) {
                                    int read = zipInputStream.read(bArr);
                                    if (read <= 0) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, read);
                                }
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(fileOutputStream, null);
                                LogUtils.INSTANCE.error("SVGAParser", "================ unzip complete ================");
                                zipInputStream.closeEntry();
                            } finally {
                                try {
                                    throw th;
                                } catch (Throwable th) {
                                }
                            }
                        }
                    }
                } else {
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, null);
                    Unit unit3 = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedInputStream, null);
                    return;
                }
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.error("SVGAParser", "================ unzip error ================");
            LogUtils.INSTANCE.error("SVGAParser", "error", e);
            buildCacheDir.delete();
            throw e;
        }
    }
}
