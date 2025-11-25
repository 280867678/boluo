package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import g.e;
import g.i.a.b;
import g.i.b.d;
import kotlin.jvm.internal.Lambda;

/* compiled from: SVGAParser.kt */
/* loaded from: classes2.dex */
public final class SVGAParser$decodeFromURL$3 extends Lambda implements b<Exception, e> {
    public final /* synthetic */ SVGAParser.c $callback;
    public final /* synthetic */ SVGAParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$decodeFromURL$3(SVGAParser sVGAParser, SVGAParser.c cVar) {
        super(1);
        this.this$0 = sVGAParser;
        this.$callback = cVar;
    }

    @Override // g.i.a.b
    public /* bridge */ /* synthetic */ e invoke(Exception exc) {
        invoke2(exc);
        return e.f14583a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(Exception exc) {
        d.b(exc, "it");
        this.this$0.a(exc, this.$callback);
    }
}
