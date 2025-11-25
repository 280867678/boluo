package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;

/* access modifiers changed from: package-private */
/* compiled from: SVGAParser.kt */
public final class SVGAParser$decodeFromURL$1 implements Runnable {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ SVGAParser.ParseCompletion $callback;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$decodeFromURL$1(SVGAParser sVGAParser, String str, SVGAParser.ParseCompletion parseCompletion) {
        this.this$0 = sVGAParser;
        this.$cacheKey = str;
        this.$callback = parseCompletion;
    }

    public final void run() {
        if (SVGACache.INSTANCE.isDefaultCache()) {
            this.this$0.decodeFromCacheKey(this.$cacheKey, this.$callback);
        } else {
            this.this$0._decodeFromCacheKey(this.$cacheKey, this.$callback);
        }
    }
}
