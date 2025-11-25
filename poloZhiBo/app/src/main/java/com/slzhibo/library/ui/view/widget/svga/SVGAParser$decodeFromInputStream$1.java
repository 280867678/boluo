package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SVGAParser.kt */
/* loaded from: classes3.dex */
public final class SVGAParser$decodeFromInputStream$1 implements Runnable {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ SVGAParser.ParseCompletion $callback;
    final /* synthetic */ boolean $closeInputStream;
    final /* synthetic */ InputStream $inputStream;
    final /* synthetic */ SVGAParser this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SVGAParser$decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser.ParseCompletion parseCompletion, boolean z) {
        this.this$0 = sVGAParser;
        this.$inputStream = inputStream;
        this.$cacheKey = str;
        this.$callback = parseCompletion;
        this.$closeInputStream = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
        if (r2 != false) goto L_0x0043;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte[] readAsBytes;
        byte[] inflate;
        int i;
        int i2;
        int i3;
        boolean z;
        try {
            try {
                readAsBytes = this.this$0.readAsBytes(this.$inputStream);
                if (readAsBytes == null) {
                    this.this$0.invokeErrorCallback(new Exception("readAsBytes(inputStream) cause exception"), this.$callback);
                } else if (readAsBytes.length > 4 && readAsBytes[0] == 80 && readAsBytes[1] == 75 && readAsBytes[2] == 3 && readAsBytes[3] == 4) {
                    LogUtils.INSTANCE.info("SVGAParser", "decode from zip file");
                    if (SVGACache.INSTANCE.buildCacheDir(this.$cacheKey).exists()) {
                        z = SVGAParserKt.isUnzipping;
                    }
                    i3 = SVGAParserKt.fileLock;
                    synchronized (Integer.valueOf(i3)) {
                        if (!SVGACache.INSTANCE.buildCacheDir(this.$cacheKey).exists()) {
                            SVGAParserKt.isUnzipping = true;
                            LogUtils.INSTANCE.info("SVGAParser", "no cached, prepare to unzip");
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(readAsBytes);
                            this.this$0.unzip(byteArrayInputStream, this.$cacheKey);
                            SVGAParserKt.isUnzipping = false;
                            LogUtils.INSTANCE.info("SVGAParser", "unzip success");
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(byteArrayInputStream, null);
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                    this.this$0.decodeFromCacheKey(this.$cacheKey, this.$callback);
                } else {
                    LogUtils.INSTANCE.info("SVGAParser", "decode from input stream, inflate start");
                    inflate = this.this$0.inflate(readAsBytes);
                    if (inflate != null) {
                        MovieEntity decode = MovieEntity.ADAPTER.decode(inflate);
                        Intrinsics.checkExpressionValueIsNotNull(decode, "MovieEntity.ADAPTER.decode(it)");
                        File file = new File(this.$cacheKey);
                        i = this.this$0.mFrameWidth;
                        i2 = this.this$0.mFrameHeight;
                        SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, file, i, i2);
                        sVGAVideoEntity.prepare$SLLiveLibrary_release(new SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$2(sVGAVideoEntity, this));
                    } else {
                        this.this$0.invokeErrorCallback(new Exception("inflate(bytes) cause exception"), this.$callback);
                    }
                }
                if (!this.$closeInputStream) {
                    return;
                }
            } catch (Exception e) {
                this.this$0.invokeErrorCallback(e, this.$callback);
                if (!this.$closeInputStream) {
                    return;
                }
            }
            this.$inputStream.close();
        } catch (Throwable th) {
            if (this.$closeInputStream) {
                this.$inputStream.close();
            }
            throw th;
        }
    }
}
