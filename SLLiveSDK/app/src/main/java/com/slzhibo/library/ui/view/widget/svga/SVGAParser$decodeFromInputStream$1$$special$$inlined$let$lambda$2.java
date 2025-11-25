package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SVGAParser.kt */
final class SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SVGAVideoEntity $videoItem;
    final /* synthetic */ SVGAParser$decodeFromInputStream$1 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$2(SVGAVideoEntity sVGAVideoEntity, SVGAParser$decodeFromInputStream$1 sVGAParser$decodeFromInputStream$1) {
        super(0);
        this.$videoItem = sVGAVideoEntity;
        this.this$0 = sVGAParser$decodeFromInputStream$1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        LogUtils.INSTANCE.info("SVGAParser", "decode from input stream, inflate end");
        SVGAParser$decodeFromInputStream$1 sVGAParser$decodeFromInputStream$1 = this.this$0;
        sVGAParser$decodeFromInputStream$1.this$0.invokeCompleteCallback(this.$videoItem, sVGAParser$decodeFromInputStream$1.$callback);
    }
}
