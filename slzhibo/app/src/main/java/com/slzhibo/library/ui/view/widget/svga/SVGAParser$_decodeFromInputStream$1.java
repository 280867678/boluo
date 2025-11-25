package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class SVGAParser$_decodeFromInputStream$1 implements Runnable {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ SVGAParser.ParseCompletion $callback;
    final /* synthetic */ InputStream $inputStream;
    final /* synthetic */ SVGAParser this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SVGAParser$_decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser.ParseCompletion parseCompletion) {
        this.this$0 = sVGAParser;
        this.$inputStream = inputStream;
        this.$cacheKey = str;
        this.$callback = parseCompletion;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final byte[] readAsBytes;
        byte[] inflate;
        int i;
        int i2;
        try {
            try {
                LogUtils.INSTANCE.info("SVGAParser", "Input.binary change to entity");
                readAsBytes = this.this$0.readAsBytes(this.$inputStream);
                if (readAsBytes != null) {
                    SVGAParser.Companion.getThreadPoolExecutor$TomatoLiveLibrary_zmRelease().execute(new Runnable() { // from class: com.slzhibo.library.ui.view.widget.svga.SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$2
                        @Override // java.lang.Runnable
                        public final void run() {
                            File buildSvgaFile = SVGACache.INSTANCE.buildSvgaFile(this.$cacheKey);
                            File file = buildSvgaFile.exists() ^ true ? buildSvgaFile : null;
                            if (file != null) {
                                file.createNewFile();
                            }
                            new FileOutputStream(buildSvgaFile).write(readAsBytes);
                        }
                    });
                    LogUtils.INSTANCE.info("SVGAParser", "Input.inflate start");
                    inflate = this.this$0.inflate(readAsBytes);
                    if (inflate != null) {
                        LogUtils.INSTANCE.info("SVGAParser", "Input.inflate success");
                        MovieEntity decode = MovieEntity.ADAPTER.decode(inflate);
                        Intrinsics.checkNotNullExpressionValue(decode, "MovieEntity.ADAPTER.decode(inflateBytes)");
                        File file = new File(this.$cacheKey);
                        i = this.this$0.mFrameWidth;
                        i2 = this.this$0.mFrameHeight;
                        SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, file, i, i2);
                        sVGAVideoEntity.prepare$TomatoLiveLibrary_zmRelease(new SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$3(sVGAVideoEntity, this));
                    } else {
                        this.this$0.doError("Input.inflate(bytes) cause exception", this.$callback);
                    }
                } else {
                    this.this$0.doError("Input.readAsBytes(inputStream) cause exception", this.$callback);
                }
            } catch (Exception e) {
                this.this$0.invokeErrorCallback(e, this.$callback);
            }
        } finally {
            this.$inputStream.close();
        }
    }
}
