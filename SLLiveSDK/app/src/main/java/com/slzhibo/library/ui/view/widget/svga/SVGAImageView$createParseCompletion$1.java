package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SVGAImageView.kt */
public final class SVGAImageView$createParseCompletion$1 implements SVGAParser.ParseCompletion {
    final /* synthetic */ WeakReference $ref;

    @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.ParseCompletion
    public void onError() {
    }

    SVGAImageView$createParseCompletion$1(WeakReference weakReference) {
        this.$ref = weakReference;
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.ParseCompletion
    public void onComplete(SVGAVideoEntity sVGAVideoEntity) {
        Intrinsics.checkParameterIsNotNull(sVGAVideoEntity, "videoItem");
        SVGAImageView sVGAImageView = (SVGAImageView) this.$ref.get();
        if (sVGAImageView != null) {
            sVGAImageView.startAnimation(sVGAVideoEntity);
        }
    }
}
