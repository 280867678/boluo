package com.slzhibo.library.ui.view.widget.svga;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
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
public final class SVGAParser {
    public static final Companion Companion = new Companion(null);
    private static final AtomicInteger threadNum = new AtomicInteger(0);
    private static final ExecutorService threadPoolExecutor = Executors.newCachedThreadPool(SVGAParser$Companion$threadPoolExecutor$1.INSTANCE);
    private final FileDownloader fileDownloader;
    private final Context mContext;
    private volatile int mFrameHeight;
    private volatile int mFrameWidth;

    /* compiled from: SVGAParser.kt */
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
    public static class FileDownloader {
        private boolean noCache;

        public final boolean getNoCache() {
            return this.noCache;
        }

        public Function0<Unit> resume(URL url, Function1<? super InputStream, Unit> function1, Function1<? super Exception, Unit> function12) {
            Intrinsics.checkParameterIsNotNull(url, "url");
            Intrinsics.checkParameterIsNotNull(function1, "complete");
            Intrinsics.checkParameterIsNotNull(function12, "failure");
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.element = false;
            SVGAParser$FileDownloader$resume$cancelBlock$1 sVGAParser$FileDownloader$resume$cancelBlock$1 = new SVGAParser$FileDownloader$resume$cancelBlock$1(ref$BooleanRef);
            SVGAParser.Companion.getThreadPoolExecutor$SLLiveLibrary_release().execute(new SVGAParser$FileDownloader$resume$1(this, url, ref$BooleanRef, function1, function12));
            return sVGAParser$FileDownloader$resume$cancelBlock$1;
        }
    }

    /* compiled from: SVGAParser.kt */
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

    public final void decodeFromAssets(String str, ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        if (this.mContext == null) {
            LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            LogUtils.INSTANCE.info("SVGAParser", "================ decode from assets ================");
            threadPoolExecutor.execute(new SVGAParser$decodeFromAssets$1(this, str, parseCompletion));
        } catch (Exception e) {
            invokeErrorCallback(e, parseCompletion);
        }
    }

    public final Function0<Unit> decodeFromURL(URL url, ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        if (this.mContext == null) {
            LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return null;
        }
        LogUtils.INSTANCE.info("SVGAParser", "================ decode from url ================");
        String buildCacheKey = SVGACache.INSTANCE.buildCacheKey(url);
        if (SVGACache.INSTANCE.isCached(buildCacheKey)) {
            LogUtils.INSTANCE.info("SVGAParser", "this url cached");
            threadPoolExecutor.execute(new SVGAParser$decodeFromURL$1(this, buildCacheKey, parseCompletion));
            return null;
        }
        LogUtils.INSTANCE.info("SVGAParser", "no cached, prepare to download");
        return this.fileDownloader.resume(url, new SVGAParser$decodeFromURL$2(this, buildCacheKey, parseCompletion), new SVGAParser$decodeFromURL$3(this, parseCompletion));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0082, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0083, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0086, code lost:
        throw r4;
     */
    public final void _decodeFromCacheKey(String str, ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(str, "cacheKey");
        File buildSvgaFile = SVGACache.INSTANCE.buildSvgaFile(str);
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
                        SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, new File(str), this.mFrameWidth, this.mFrameHeight);
                        sVGAVideoEntity.prepare$SLLiveLibrary_release(new SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1(sVGAVideoEntity, this, str, parseCompletion));
                    } else {
                        doError("cache.inflate(bytes) cause exception", parseCompletion);
                    }
                } else {
                    doError("cache.readAsBytes(inputStream) cause exception", parseCompletion);
                }
            } catch (Exception e) {
                invokeErrorCallback(e, parseCompletion);
            } catch (Throwable th) {
                fileInputStream.close();
                throw th;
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

    public final void doError(String str, ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(str, "error");
        LogUtils.INSTANCE.info("SVGAParser", str);
        invokeErrorCallback(new Exception(str), parseCompletion);
    }

    public final void _decodeFromInputStream(InputStream inputStream, String str, ParseCompletion parseCompletion) {
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Intrinsics.checkParameterIsNotNull(str, "cacheKey");
        threadPoolExecutor.execute(new SVGAParser$_decodeFromInputStream$1(this, inputStream, str, parseCompletion));
    }

    public static /* synthetic */ void decodeFromInputStream$default(SVGAParser sVGAParser, InputStream inputStream, String str, ParseCompletion parseCompletion, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        sVGAParser.decodeFromInputStream(inputStream, str, parseCompletion, z);
    }

    public final void decodeFromInputStream(InputStream inputStream, String str, ParseCompletion parseCompletion, boolean z) {
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        Intrinsics.checkParameterIsNotNull(str, "cacheKey");
        if (this.mContext == null) {
            LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        LogUtils.INSTANCE.info("SVGAParser", "================ decode from input stream ================");
        threadPoolExecutor.execute(new SVGAParser$decodeFromInputStream$1(this, inputStream, str, parseCompletion, z));
    }

    /* access modifiers changed from: private */
    public final void invokeCompleteCallback(SVGAVideoEntity sVGAVideoEntity, ParseCompletion parseCompletion) {
        new Handler(Looper.getMainLooper()).post(new SVGAParser$invokeCompleteCallback$1(parseCompletion, sVGAVideoEntity));
    }

    /* access modifiers changed from: private */
    public final void invokeErrorCallback(Exception exc, ParseCompletion parseCompletion) {
        exc.printStackTrace();
        LogUtils.INSTANCE.error("SVGAParser", "================ parser error ================");
        LogUtils.INSTANCE.error("SVGAParser", "error", exc);
        new Handler(Looper.getMainLooper()).post(new SVGAParser$invokeErrorCallback$1(parseCompletion));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00a6, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00a7, code lost:
        kotlin.io.CloseableKt.closeFinally(r0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00aa, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x011a, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x011b, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x011e, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0121, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0122, code lost:
        kotlin.io.CloseableKt.closeFinally(r0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0125, code lost:
        throw r4;
     */
    public final void decodeFromCacheKey(String str, ParseCompletion parseCompletion) {
        File cacheDir;
        LogUtils.INSTANCE.info("SVGAParser", "================ decode from cache ================");
        LogUtils.INSTANCE.debug("SVGAParser", "decodeFromCacheKey called with cacheKey : " + str);
        if (this.mContext == null) {
            LogUtils.INSTANCE.error("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Context context = this.mContext;
            sb.append((context == null || (cacheDir = context.getCacheDir()) == null) ? null : cacheDir.getAbsolutePath());
            sb.append("/");
            sb.append(str);
            sb.append("/");
            File file = new File(sb.toString());
            File file2 = new File(file, "movie.binary");
            if (!file2.isFile()) {
                file2 = null;
            }
            if (file2 != null) {
                try {
                    LogUtils.INSTANCE.info("SVGAParser", "binary change to entity");
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    LogUtils.INSTANCE.info("SVGAParser", "binary change to entity success");
                    MovieEntity decode = MovieEntity.ADAPTER.decode(fileInputStream);
                    Intrinsics.checkExpressionValueIsNotNull(decode, "MovieEntity.ADAPTER.decode(it)");
                    invokeCompleteCallback(new SVGAVideoEntity(decode, file, this.mFrameWidth, this.mFrameHeight), parseCompletion);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                } catch (Exception e) {
                    LogUtils.INSTANCE.error("SVGAParser", "binary change to entity fail", e);
                    file.delete();
                    file2.delete();
                    throw e;
                }
            }
            File file3 = new File(file, "movie.spec");
            if (!file3.isFile()) {
                file3 = null;
            }
            if (file3 != null) {
                try {
                    LogUtils.INSTANCE.info("SVGAParser", "spec change to entity");
                    FileInputStream fileInputStream2 = new FileInputStream(file3);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int read = fileInputStream2.read(bArr, 0, bArr.length);
                        if (read == -1) {
                            JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                            LogUtils.INSTANCE.info("SVGAParser", "spec change to entity success");
                            invokeCompleteCallback(new SVGAVideoEntity(jSONObject, file, this.mFrameWidth, this.mFrameHeight), parseCompletion);
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(byteArrayOutputStream, null);
                            Unit unit3 = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileInputStream2, null);
                            return;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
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

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001f, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        kotlin.io.CloseableKt.closeFinally(r0, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0023, code lost:
        throw r1;
     */
    public final byte[] readAsBytes(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            int read = inputStream.read(bArr, 0, 2048);
            if (read <= 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                return byteArray;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002c, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002f, code lost:
        throw r0;
     */
    public final byte[] inflate(byte[] bArr) {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[2048];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int inflate = inflater.inflate(bArr2, 0, 2048);
            if (inflate <= 0) {
                inflater.end();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                return byteArray;
            }
            byteArrayOutputStream.write(bArr2, 0, inflate);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x007b, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007c, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007f, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x008d, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x008e, code lost:
        kotlin.io.CloseableKt.closeFinally(r10, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0091, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0094, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0095, code lost:
        kotlin.io.CloseableKt.closeFinally(r1, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0098, code lost:
        throw r0;
     */
    public final void unzip(InputStream inputStream, String str) {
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
                    if (!(StringsKt__StringsKt.contains$default(name, "../", false, 2, null))) {
                        String name2 = nextEntry.getName();
                        Intrinsics.checkExpressionValueIsNotNull(name2, "zipItem.name");
                        if (!(StringsKt__StringsKt.contains$default(name2, "/", false, 2, null))) {
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(buildCacheDir, nextEntry.getName()));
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
