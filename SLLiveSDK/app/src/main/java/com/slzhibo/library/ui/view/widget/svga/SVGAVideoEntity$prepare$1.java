package com.slzhibo.library.ui.view.widget.svga;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* access modifiers changed from: package-private */
/* compiled from: SVGAVideoEntity.kt */
public final class SVGAVideoEntity$prepare$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0 $callback;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SVGAVideoEntity$prepare$1(Function0 function0) {
        super(0);
        this.$callback = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$callback.invoke();
    }
}
