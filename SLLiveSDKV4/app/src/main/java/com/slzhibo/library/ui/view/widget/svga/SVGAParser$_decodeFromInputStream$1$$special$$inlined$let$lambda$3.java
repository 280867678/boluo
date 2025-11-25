package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SVGAParser.kt */
/* loaded from: classes3.dex */
final class SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SVGAVideoEntity $videoItem;
    final /* synthetic */ SVGAParser$_decodeFromInputStream$1 this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$3(SVGAVideoEntity sVGAVideoEntity, SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1) {
        super(0);
        this.$videoItem = sVGAVideoEntity;
        this.this$0 = sVGAParser$_decodeFromInputStream$1;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        LogUtils.INSTANCE.info("SVGAParser", "Input.prepare success");
        SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1 = this.this$0;
        sVGAParser$_decodeFromInputStream$1.this$0.invokeCompleteCallback(this.$videoItem, sVGAParser$_decodeFromInputStream$1.$callback);
    }
}
