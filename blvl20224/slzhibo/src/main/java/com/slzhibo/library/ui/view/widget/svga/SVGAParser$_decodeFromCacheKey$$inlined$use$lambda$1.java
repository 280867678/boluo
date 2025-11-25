package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import e.t.a.h.f.k.b0.j.f.c;
import g.e;
import g.i.a.a;
import kotlin.jvm.internal.Lambda;

/* compiled from: SVGAParser.kt */
/* loaded from: classes2.dex */
public final class SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1 extends Lambda implements a<e> {
    public final /* synthetic */ String $cacheKey$inlined;
    public final /* synthetic */ SVGAParser.c $callback$inlined;
    public final /* synthetic */ SVGAVideoEntity $videoItem;
    public final /* synthetic */ SVGAParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1(SVGAVideoEntity sVGAVideoEntity, SVGAParser sVGAParser, String str, SVGAParser.c cVar) {
        super(0);
        this.$videoItem = sVGAVideoEntity;
        this.this$0 = sVGAParser;
        this.$cacheKey$inlined = str;
        this.$callback$inlined = cVar;
    }

    @Override // g.i.a.a
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        c.f13219a.c("SVGAParser", "cache.prepare success");
        this.this$0.a(this.$videoItem, this.$callback$inlined);
    }
}
