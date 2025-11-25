package com.slzhibo.library.ui.view.widget.svga;

import android.net.http.HttpResponseCache;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* access modifiers changed from: package-private */
/* compiled from: SVGAParser.kt */
public final class SVGAParser$FileDownloader$resume$1 implements Runnable {
    final /* synthetic */ Ref$BooleanRef $cancelled;
    final /* synthetic */ Function1 $complete;
    final /* synthetic */ Function1 $failure;
    final /* synthetic */ URL $url;
    final /* synthetic */ SVGAParser.FileDownloader this$0;

    SVGAParser$FileDownloader$resume$1(SVGAParser.FileDownloader fileDownloader, URL url, Ref$BooleanRef ref$BooleanRef, Function1 function1, Function1 function12) {
        this.this$0 = fileDownloader;
        this.$url = url;
        this.$cancelled = ref$BooleanRef;
        this.$complete = function1;
        this.$failure = function12;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a5, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a6, code lost:
        kotlin.io.CloseableKt.closeFinally(r4, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a9, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00b0, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00b1, code lost:
        kotlin.io.CloseableKt.closeFinally(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b4, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b7, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b8, code lost:
        kotlin.io.CloseableKt.closeFinally(r1, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00bb, code lost:
        throw r3;
     */
    public final void run() {
        try {
            LogUtils.INSTANCE.info("SVGAParser", "================ svga file download start ================");
            if (HttpResponseCache.getInstalled() == null && !this.this$0.getNoCache()) {
                LogUtils.INSTANCE.error("SVGAParser", "SVGAParser can not handle cache before install HttpResponseCache. see https://github.com/yyued/SVGAPlayer-Android#cache");
                LogUtils.INSTANCE.error("SVGAParser", "在配置 HttpResponseCache 前 SVGAParser 无法缓存. 查看 https://github.com/yyued/SVGAPlayer-Android#cache ");
            }
            URLConnection openConnection = this.$url.openConnection();
            if (!(openConnection instanceof HttpURLConnection)) {
                openConnection = null;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            if (httpURLConnection != null) {
                httpURLConnection.setConnectTimeout(20000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.connect();
                InputStream inputStream = httpURLConnection.getInputStream();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[4096];
                while (true) {
                    if (this.$cancelled.element) {
                        LogUtils.INSTANCE.warn("SVGAParser", "================ svga file download canceled ================");
                        break;
                    }
                    int read = inputStream.read(bArr, 0, 4096);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                if (this.$cancelled.element) {
                    LogUtils.INSTANCE.warn("SVGAParser", "================ svga file download canceled ================");
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    CloseableKt.closeFinally(inputStream, null);
                    return;
                }
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                LogUtils.INSTANCE.info("SVGAParser", "================ svga file download complete ================");
                this.$complete.invoke(byteArrayInputStream);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(byteArrayInputStream, null);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(inputStream, null);
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.error("SVGAParser", "================ svga file download fail ================");
            LogUtils.INSTANCE.error("SVGAParser", "error: " + e.getMessage());
            e.printStackTrace();
            this.$failure.invoke(e);
        }
    }
}
