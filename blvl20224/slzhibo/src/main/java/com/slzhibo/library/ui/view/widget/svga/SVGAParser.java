package com.slzhibo.library.ui.view.widget.svga;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.http.HttpResponseCache;
import android.os.Handler;
import android.os.Looper;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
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
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* compiled from: SVGAParser.kt */
/* loaded from: classes2.dex */
public final class SVGAParser {

    /* renamed from: a  reason: collision with root package name */
    public Context f5596a;

    /* renamed from: b  reason: collision with root package name */
    public volatile int f5597b;

    /* renamed from: c  reason: collision with root package name */
    public volatile int f5598c;

    /* renamed from: d  reason: collision with root package name */
    public FileDownloader f5599d;

    /* renamed from: g  reason: collision with root package name */
    public static final b f5595g = new b(null);

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicInteger f5593e = new AtomicInteger(0);

    /* renamed from: f  reason: collision with root package name */
    public static ExecutorService f5594f = Executors.newCachedThreadPool(a.f5612b);

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes2.dex */
    public static class FileDownloader {

        /* renamed from: a  reason: collision with root package name */
        public boolean f5600a;

        /* compiled from: SVGAParser.kt */
        /* loaded from: classes2.dex */
        public static final class a implements Runnable {

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ URL f5602c;

            /* renamed from: d  reason: collision with root package name */
            public final /* synthetic */ Ref$BooleanRef f5603d;

            /* renamed from: e  reason: collision with root package name */
            public final /* synthetic */ g.i.a.b f5604e;

            /* renamed from: f  reason: collision with root package name */
            public final /* synthetic */ g.i.a.b f5605f;

            public a(URL url, Ref$BooleanRef ref$BooleanRef, g.i.a.b bVar, g.i.a.b bVar2) {
                this.f5602c = url;
                this.f5603d = ref$BooleanRef;
                this.f5604e = bVar;
                this.f5605f = bVar2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Throwable] */
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "================ svga file download start ================");
                    if (HttpResponseCache.getInstalled() == null && !FileDownloader.this.a()) {
                        e.t.a.h.f.k.b0.j.f.c.f13219a.b("SVGAParser", "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache");
                        e.t.a.h.f.k.b0.j.f.c.f13219a.b("SVGAParser", "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ");
                    }
                    URLConnection openConnection = this.f5602c.openConnection();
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
                                if (this.f5603d.element) {
                                    e.t.a.h.f.k.b0.j.f.c.f13219a.d("SVGAParser", "================ svga file download canceled ================");
                                    break;
                                }
                                int read = inputStream.read(bArr, 0, 4096);
                                if (read == -1) {
                                    break;
                                }
                                inputStream.write(bArr, 0, read);
                            }
                            if (this.f5603d.element) {
                                e.t.a.h.f.k.b0.j.f.c.f13219a.d("SVGAParser", "================ svga file download canceled ================");
                                g.h.a.a(inputStream, th);
                                return;
                            }
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(inputStream.toByteArray());
                            e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "================ svga file download complete ================");
                            this.f5604e.invoke(byteArrayInputStream);
                            g.e eVar = g.e.f14583a;
                            g.h.a.a(byteArrayInputStream, th);
                            g.e eVar2 = g.e.f14583a;
                            g.h.a.a(inputStream, th);
                            g.e eVar3 = g.e.f14583a;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } finally {
                                g.h.a.a(inputStream, th);
                            }
                        }
                    }
                } catch (Exception e2) {
                    e.t.a.h.f.k.b0.j.f.c.f13219a.b("SVGAParser", "================ svga file download fail ================");
                    e.t.a.h.f.k.b0.j.f.c cVar = e.t.a.h.f.k.b0.j.f.c.f13219a;
                    cVar.b("SVGAParser", "error: " + e2.getMessage());
                    e2.printStackTrace();
                    this.f5605f.invoke(e2);
                }
            }
        }

        public final boolean a() {
            return this.f5600a;
        }

        public g.i.a.a<g.e> a(URL url, g.i.a.b<? super InputStream, g.e> bVar, g.i.a.b<? super Exception, g.e> bVar2) {
            g.i.b.d.b(url, "url");
            g.i.b.d.b(bVar, "complete");
            g.i.b.d.b(bVar2, "failure");
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.element = false;
            SVGAParser$FileDownloader$resume$cancelBlock$1 sVGAParser$FileDownloader$resume$cancelBlock$1 = new SVGAParser$FileDownloader$resume$cancelBlock$1(ref$BooleanRef);
            SVGAParser.f5595g.a().execute(new a(url, ref$BooleanRef, bVar, bVar2));
            return sVGAParser$FileDownloader$resume$cancelBlock$1;
        }
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes2.dex */
    public static final class a implements ThreadFactory {

        /* renamed from: b  reason: collision with root package name */
        public static final a f5612b = new a();

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SVGAParser-Thread-" + SVGAParser.f5593e.getAndIncrement());
        }
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes2.dex */
    public static final class b {
        public b() {
        }

        public final ExecutorService a() {
            return SVGAParser.f5594f;
        }

        public /* synthetic */ b(g.i.b.b bVar) {
            this();
        }
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes2.dex */
    public interface c {
        void a();

        void a(SVGAVideoEntity sVGAVideoEntity);
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes2.dex */
    public static final class d implements Runnable {

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5614c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ c f5615d;

        public d(String str, c cVar) {
            this.f5614c = str;
            this.f5615d = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AssetManager assets;
            InputStream open;
            Context context = SVGAParser.this.f5596a;
            if (context != null && (assets = context.getAssets()) != null && (open = assets.open(this.f5614c)) != null) {
                SVGAParser sVGAParser = SVGAParser.this;
                g.i.b.d.a((Object) open, "it");
                SVGACache sVGACache = SVGACache.f5579c;
                sVGAParser.a(open, sVGACache.c("file:///assets/" + this.f5614c), this.f5615d, true);
            }
        }
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes2.dex */
    public static final class e implements Runnable {

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f5622c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ c f5623d;

        public e(String str, c cVar) {
            this.f5622c = str;
            this.f5623d = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (SVGACache.f5579c.a()) {
                SVGAParser.this.c(this.f5622c, this.f5623d);
            } else {
                SVGAParser.this.a(this.f5622c, this.f5623d);
            }
        }
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes2.dex */
    public static final class f implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c f5624b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ SVGAVideoEntity f5625c;

        public f(c cVar, SVGAVideoEntity sVGAVideoEntity) {
            this.f5624b = cVar;
            this.f5625c = sVGAVideoEntity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "================ parser complete ================");
            c cVar = this.f5624b;
            if (cVar != null) {
                cVar.a(this.f5625c);
            }
        }
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes2.dex */
    public static final class g implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c f5626b;

        public g(c cVar) {
            this.f5626b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = this.f5626b;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    static {
        new SVGAParser(null);
    }

    public SVGAParser(Context context) {
        this.f5596a = context != null ? context.getApplicationContext() : null;
        SVGACache.f5579c.a(context);
        this.f5599d = new FileDownloader();
    }

    public final void d(String str, c cVar) {
        g.i.b.d.b(str, "error");
        e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", str);
        a(new Exception(str), cVar);
    }

    public final void c(String str, c cVar) {
        File cacheDir;
        e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "================ decode from cache ================");
        e.t.a.h.f.k.b0.j.f.c.f13219a.a("SVGAParser", "decodeFromCacheKey called with cacheKey : " + str);
        if (this.f5596a == null) {
            e.t.a.h.f.k.b0.j.f.c.f13219a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            Context context = this.f5596a;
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
                    e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "binary change to entity");
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "binary change to entity success");
                    MovieEntity decode = MovieEntity.ADAPTER.decode(fileInputStream);
                    g.i.b.d.a((Object) decode, "MovieEntity.ADAPTER.decode(it)");
                    a(new SVGAVideoEntity(decode, file, this.f5597b, this.f5598c), cVar);
                    g.e eVar = g.e.f14583a;
                    g.h.a.a(fileInputStream, null);
                } catch (Exception e2) {
                    e.t.a.h.f.k.b0.j.f.c.f13219a.a("SVGAParser", "binary change to entity fail", e2);
                    file.delete();
                    file2.delete();
                    throw e2;
                }
            }
            File file3 = new File(file, "movie.spec");
            if (!file3.isFile()) {
                file3 = null;
            }
            if (file3 != null) {
                try {
                    e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "spec change to entity");
                    FileInputStream fileInputStream2 = new FileInputStream(file3);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int read = fileInputStream2.read(bArr, 0, bArr.length);
                        if (read == -1) {
                            JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                            e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "spec change to entity success");
                            a(new SVGAVideoEntity(jSONObject, file, this.f5597b, this.f5598c), cVar);
                            g.e eVar2 = g.e.f14583a;
                            g.h.a.a(byteArrayOutputStream, null);
                            g.e eVar3 = g.e.f14583a;
                            g.h.a.a(fileInputStream2, null);
                            return;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                } catch (Exception e3) {
                    e.t.a.h.f.k.b0.j.f.c.f13219a.a("SVGAParser", "spec change to entity fail", e3);
                    file.delete();
                    file3.delete();
                    throw e3;
                }
            }
        } catch (Exception e4) {
            a(e4, cVar);
        }
    }

    public final void b(String str, c cVar) {
        g.i.b.d.b(str, "name");
        if (this.f5596a == null) {
            e.t.a.h.f.k.b0.j.f.c.f13219a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "================ decode from assets ================");
            f5594f.execute(new d(str, cVar));
        } catch (Exception e2) {
            a(e2, cVar);
        }
    }

    public final g.i.a.a<g.e> a(URL url, c cVar) {
        g.i.b.d.b(url, "url");
        if (this.f5596a == null) {
            e.t.a.h.f.k.b0.j.f.c.f13219a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return null;
        }
        e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "================ decode from url ================");
        String a2 = SVGACache.f5579c.a(url);
        if (SVGACache.f5579c.e(a2)) {
            e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "this url cached");
            f5594f.execute(new e(a2, cVar));
            return null;
        }
        e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "no cached, prepare to download");
        return this.f5599d.a(url, new SVGAParser$decodeFromURL$2(this, a2, cVar), new SVGAParser$decodeFromURL$3(this, cVar));
    }

    public final void a(String str, c cVar) {
        g.i.b.d.b(str, "cacheKey");
        File d2 = SVGACache.f5579c.d(str);
        try {
            e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "cache.binary change to entity");
            FileInputStream fileInputStream = new FileInputStream(d2);
            try {
                try {
                    byte[] a2 = a(fileInputStream);
                    if (a2 != null) {
                        e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "cache.inflate start");
                        byte[] a3 = a(a2);
                        if (a3 != null) {
                            e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "cache.inflate success");
                            MovieEntity decode = MovieEntity.ADAPTER.decode(a3);
                            g.i.b.d.a((Object) decode, "MovieEntity.ADAPTER.decode(inflateBytes)");
                            SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, new File(str), this.f5597b, this.f5598c);
                            sVGAVideoEntity.a(new SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1(sVGAVideoEntity, this, str, cVar));
                        } else {
                            d("cache.inflate(bytes) cause exception", cVar);
                        }
                    } else {
                        d("cache.readAsBytes(inputStream) cause exception", cVar);
                    }
                } catch (Exception e2) {
                    a(e2, cVar);
                }
                g.e eVar = g.e.f14583a;
                g.h.a.a(fileInputStream, null);
            } finally {
                fileInputStream.close();
            }
        } catch (Exception e3) {
            e.t.a.h.f.k.b0.j.f.c.f13219a.a("SVGAParser", "cache.binary change to entity fail", e3);
            if (!d2.exists()) {
                d2 = null;
            }
            if (d2 != null) {
                d2.delete();
            }
            a(e3, cVar);
        }
    }

    public final void a(InputStream inputStream, String str, c cVar) {
        g.i.b.d.b(inputStream, "inputStream");
        g.i.b.d.b(str, "cacheKey");
        f5594f.execute(new SVGAParser$_decodeFromInputStream$1(this, inputStream, str, cVar));
    }

    public static /* synthetic */ void a(SVGAParser sVGAParser, InputStream inputStream, String str, c cVar, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        sVGAParser.a(inputStream, str, cVar, z);
    }

    public final void a(InputStream inputStream, String str, c cVar, boolean z) {
        g.i.b.d.b(inputStream, "inputStream");
        g.i.b.d.b(str, "cacheKey");
        if (this.f5596a == null) {
            e.t.a.h.f.k.b0.j.f.c.f13219a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "================ decode from input stream ================");
        f5594f.execute(new SVGAParser$decodeFromInputStream$1(this, inputStream, str, cVar, z));
    }

    public final void a(SVGAVideoEntity sVGAVideoEntity, c cVar) {
        new Handler(Looper.getMainLooper()).post(new f(cVar, sVGAVideoEntity));
    }

    public final void a(Exception exc, c cVar) {
        exc.printStackTrace();
        e.t.a.h.f.k.b0.j.f.c.f13219a.b("SVGAParser", "================ parser error ================");
        e.t.a.h.f.k.b0.j.f.c.f13219a.a("SVGAParser", "error", exc);
        new Handler(Looper.getMainLooper()).post(new g(cVar));
    }

    public final byte[] a(InputStream inputStream) {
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

    public final byte[] a(byte[] bArr) {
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

    public final void a(InputStream inputStream, String str) {
        e.t.a.h.f.k.b0.j.f.c.f13219a.c("SVGAParser", "================ unzip prepare ================");
        File b2 = SVGACache.f5579c.b(str);
        b2.mkdirs();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    String name = nextEntry.getName();
                    g.i.b.d.a((Object) name, "zipItem.name");
                    if (!StringsKt__StringsKt.a((CharSequence) name, (CharSequence) "../", false, 2, (Object) null)) {
                        String name2 = nextEntry.getName();
                        g.i.b.d.a((Object) name2, "zipItem.name");
                        if (!StringsKt__StringsKt.a((CharSequence) name2, (CharSequence) "/", false, 2, (Object) null)) {
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(b2, nextEntry.getName()));
                            byte[] bArr = new byte[2048];
                            while (true) {
                                int read = zipInputStream.read(bArr);
                                if (read <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                            g.e eVar = g.e.f14583a;
                            g.h.a.a(fileOutputStream, null);
                            e.t.a.h.f.k.b0.j.f.c.f13219a.b("SVGAParser", "================ unzip complete ================");
                            zipInputStream.closeEntry();
                        }
                    }
                } else {
                    g.e eVar2 = g.e.f14583a;
                    g.h.a.a(zipInputStream, null);
                    g.e eVar3 = g.e.f14583a;
                    g.h.a.a(bufferedInputStream, null);
                    return;
                }
            }
        } catch (Exception e2) {
            e.t.a.h.f.k.b0.j.f.c.f13219a.b("SVGAParser", "================ unzip error ================");
            e.t.a.h.f.k.b0.j.f.c.f13219a.a("SVGAParser", "error", e2);
            b2.delete();
            throw e2;
        }
    }
}
