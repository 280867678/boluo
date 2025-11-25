package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;

/* access modifiers changed from: package-private */
/* compiled from: SVGAParser.kt */
public final class SVGAParser$invokeErrorCallback$1 implements Runnable {
    final /* synthetic */ SVGAParser.ParseCompletion $callback;

    SVGAParser$invokeErrorCallback$1(SVGAParser.ParseCompletion parseCompletion) {
        this.$callback = parseCompletion;
    }

    public final void run() {
        SVGAParser.ParseCompletion parseCompletion = this.$callback;
        if (parseCompletion != null) {
            parseCompletion.onError();
        }
    }
}
