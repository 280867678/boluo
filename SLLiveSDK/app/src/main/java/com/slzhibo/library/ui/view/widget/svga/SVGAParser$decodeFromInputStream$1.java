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

/* access modifiers changed from: package-private */
/* compiled from: SVGAParser.kt */
public final class SVGAParser$decodeFromInputStream$1 implements Runnable {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ SVGAParser.ParseCompletion $callback;
    final /* synthetic */ boolean $closeInputStream;
    final /* synthetic */ InputStream $inputStream;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser.ParseCompletion parseCompletion, boolean z) {
        this.this$0 = sVGAParser;
        this.$inputStream = inputStream;
        this.$cacheKey = str;
        this.$callback = parseCompletion;
        this.$closeInputStream = z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x008d, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008e, code lost:
        kotlin.io.CloseableKt.closeFinally(r3, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0091, code lost:
        throw r1;
     */
    public final void run() {
        try {
            byte[] bArr = this.this$0.readAsBytes(this.$inputStream);
            if (bArr == null) {
                this.this$0.invokeErrorCallback(new Exception("readAsBytes(inputStream) cause exception"), this.$callback);
            } else if (bArr.length > 4 && bArr[0] == 80 && bArr[1] == 75 && bArr[2] == 3 && bArr[3] == 4) {
                LogUtils.INSTANCE.info("SVGAParser", "decode from zip file");
                if (!SVGACache.INSTANCE.buildCacheDir(this.$cacheKey).exists() || SVGAParserKt.access$isUnzipping$p()) {
                    synchronized (Integer.valueOf(SVGAParserKt.access$getFileLock$p())) {
                        if (!SVGACache.INSTANCE.buildCacheDir(this.$cacheKey).exists()) {
                            SVGAParserKt.access$setUnzipping$p(true);
                            LogUtils.INSTANCE.info("SVGAParser", "no cached, prepare to unzip");
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                            this.this$0.unzip(byteArrayInputStream, this.$cacheKey);
                            SVGAParserKt.access$setUnzipping$p(false);
                            LogUtils.INSTANCE.info("SVGAParser", "unzip success");
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(byteArrayInputStream, null);
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                this.this$0.decodeFromCacheKey(this.$cacheKey, this.$callback);
            } else {
                LogUtils.INSTANCE.info("SVGAParser", "decode from input stream, inflate start");
                byte[] bArr2 = this.this$0.inflate(bArr);
                if (bArr2 != null) {
                    MovieEntity decode = MovieEntity.ADAPTER.decode(bArr2);
                    Intrinsics.checkExpressionValueIsNotNull(decode, "MovieEntity.ADAPTER.decode(it)");
                    SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, new File(this.$cacheKey), this.this$0.mFrameWidth, this.this$0.mFrameHeight);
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
        } catch (Throwable th) {
            if (this.$closeInputStream) {
                this.$inputStream.close();
            }
            throw th;
        }
        this.$inputStream.close();
    }
}
