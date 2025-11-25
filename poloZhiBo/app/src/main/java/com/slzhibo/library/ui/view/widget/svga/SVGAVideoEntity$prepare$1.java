package com.slzhibo.library.ui.view.widget.svga;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SVGAVideoEntity.kt */
/* loaded from: classes3.dex */
final class SVGAVideoEntity$prepare$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0 $callback;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAVideoEntity$prepare$1(Function0 function0) {
        super(0);
        this.$callback = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$callback.invoke();
    }
}
