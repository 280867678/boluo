package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;

/* access modifiers changed from: package-private */
/* compiled from: SVGAParser.kt */
public final class SVGAParser$invokeCompleteCallback$1 implements Runnable {
    final /* synthetic */ SVGAParser.ParseCompletion $callback;
    final /* synthetic */ SVGAVideoEntity $videoItem;

    SVGAParser$invokeCompleteCallback$1(SVGAParser.ParseCompletion parseCompletion, SVGAVideoEntity sVGAVideoEntity) {
        this.$callback = parseCompletion;
        this.$videoItem = sVGAVideoEntity;
    }

    public final void run() {
        LogUtils.INSTANCE.info("SVGAParser", "================ parser complete ================");
        SVGAParser.ParseCompletion parseCompletion = this.$callback;
        if (parseCompletion != null) {
            parseCompletion.onComplete(this.$videoItem);
        }
    }
}
