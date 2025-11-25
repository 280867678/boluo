package com.slzhibo.library.ui.view.widget.svga;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* access modifiers changed from: package-private */
/* compiled from: SVGAParser.kt */
public final class SVGAParser$FileDownloader$resume$cancelBlock$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref$BooleanRef $cancelled;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SVGAParser$FileDownloader$resume$cancelBlock$1(Ref$BooleanRef ref$BooleanRef) {
        super(0);
        this.$cancelled = ref$BooleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$cancelled.element = true;
    }
}
