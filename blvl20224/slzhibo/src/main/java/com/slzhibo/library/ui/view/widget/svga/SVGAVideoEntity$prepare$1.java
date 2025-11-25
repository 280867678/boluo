package com.slzhibo.library.ui.view.widget.svga;

import g.e;
import g.i.a.a;
import kotlin.jvm.internal.Lambda;

/* compiled from: SVGAVideoEntity.kt */
/* loaded from: classes2.dex */
public final class SVGAVideoEntity$prepare$1 extends Lambda implements a<e> {
    public final /* synthetic */ a $callback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAVideoEntity$prepare$1(a aVar) {
        super(0);
        this.$callback = aVar;
    }

    @Override // g.i.a.a
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$callback.invoke();
    }
}
