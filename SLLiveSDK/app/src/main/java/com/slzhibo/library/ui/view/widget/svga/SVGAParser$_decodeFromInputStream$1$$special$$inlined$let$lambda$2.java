package com.slzhibo.library.ui.view.widget.svga;

import java.io.File;
import java.io.FileOutputStream;

/* compiled from: SVGAParser.kt */
final class SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$2 implements Runnable {
    final /* synthetic */ byte[] $bytes;
    final /* synthetic */ SVGAParser$_decodeFromInputStream$1 this$0;

    SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$2(byte[] bArr, SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1) {
        this.$bytes = bArr;
        this.this$0 = sVGAParser$_decodeFromInputStream$1;
    }

    public final void run() {
        File buildSvgaFile = SVGACache.INSTANCE.buildSvgaFile(this.this$0.$cacheKey);
        File file = buildSvgaFile.exists() ^ true ? buildSvgaFile : null;
        if (file != null) {
            file.createNewFile();
        }
        new FileOutputStream(buildSvgaFile).write(this.$bytes);
    }
}
