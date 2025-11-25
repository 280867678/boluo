package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import g.e;
import g.i.a.b;
import g.i.b.d;
import java.io.InputStream;
import kotlin.jvm.internal.Lambda;

/* compiled from: SVGAParser.kt */
/* loaded from: classes2.dex */
public final class SVGAParser$decodeFromURL$2 extends Lambda implements b<InputStream, e> {
    public final /* synthetic */ String $cacheKey;
    public final /* synthetic */ SVGAParser.c $callback;
    public final /* synthetic */ SVGAParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$decodeFromURL$2(SVGAParser sVGAParser, String str, SVGAParser.c cVar) {
        super(1);
        this.this$0 = sVGAParser;
        this.$cacheKey = str;
        this.$callback = cVar;
    }

    @Override // g.i.a.b
    public /* bridge */ /* synthetic */ e invoke(InputStream inputStream) {
        invoke2(inputStream);
        return e.f14583a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(InputStream inputStream) {
        d.b(inputStream, "it");
        if (SVGACache.f5579c.a()) {
            SVGAParser.a(this.this$0, inputStream, this.$cacheKey, this.$callback, false, 8, null);
        } else {
            this.this$0.a(inputStream, this.$cacheKey, this.$callback);
        }
    }
}
