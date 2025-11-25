package com.slzhibo.library.ui.view.widget.svga;

import android.content.Context;
import android.content.res.AssetManager;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import java.io.InputStream;

/* access modifiers changed from: package-private */
/* compiled from: SVGAParser.kt */
public final class SVGAParser$decodeFromAssets$1 implements Runnable {
    final /* synthetic */ SVGAParser.ParseCompletion $callback;
    final /* synthetic */ String $name;
    final /* synthetic */ SVGAParser this$0;

    SVGAParser$decodeFromAssets$1(SVGAParser sVGAParser, String str, SVGAParser.ParseCompletion parseCompletion) {
        this.this$0 = sVGAParser;
        this.$name = str;
        this.$callback = parseCompletion;
    }

    public final void run() {
        AssetManager assets;
        InputStream open;
        Context context = this.this$0.mContext;
        if (context != null && (assets = context.getAssets()) != null && (open = assets.open(this.$name)) != null) {
            SVGAParser sVGAParser = this.this$0;
            SVGACache sVGACache = SVGACache.INSTANCE;
            sVGAParser.decodeFromInputStream(open, sVGACache.buildCacheKey("file:///assets/" + this.$name), this.$callback, true);
        }
    }
}
