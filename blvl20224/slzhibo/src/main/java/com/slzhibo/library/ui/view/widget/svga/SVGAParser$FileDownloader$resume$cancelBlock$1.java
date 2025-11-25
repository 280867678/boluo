package com.slzhibo.library.ui.view.widget.svga;

import g.e;
import g.i.a.a;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: SVGAParser.kt */
/* loaded from: classes2.dex */
public final class SVGAParser$FileDownloader$resume$cancelBlock$1 extends Lambda implements a<e> {
    public final /* synthetic */ Ref$BooleanRef $cancelled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$FileDownloader$resume$cancelBlock$1(Ref$BooleanRef ref$BooleanRef) {
        super(0);
        this.$cancelled = ref$BooleanRef;
    }

    @Override // g.i.a.a
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$cancelled.element = true;
    }
}
