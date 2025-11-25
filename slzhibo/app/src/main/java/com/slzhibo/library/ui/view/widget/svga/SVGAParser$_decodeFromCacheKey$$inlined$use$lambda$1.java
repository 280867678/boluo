package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.utils.log.LogUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0005"}, d2 = {"<anonymous>", "", "invoke", "com/slzhibo/library/ui/view/widget/svga/SVGAParser$_decodeFromCacheKey$1$1$1$1", "com/slzhibo/library/ui/view/widget/svga/SVGAParser$$special$$inlined$let$lambda$1", "com/slzhibo/library/ui/view/widget/svga/SVGAParser$$special$$inlined$let$lambda$2"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $cacheKey$inlined;
    final /* synthetic */ SVGAParser.ParseCompletion $callback$inlined;
    final /* synthetic */ SVGAVideoEntity $videoItem;
    final /* synthetic */ SVGAParser this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAParser$_decodeFromCacheKey$$inlined$use$lambda$1(SVGAVideoEntity sVGAVideoEntity, SVGAParser sVGAParser, String str, SVGAParser.ParseCompletion parseCompletion) {
        super(0);
        this.$videoItem = sVGAVideoEntity;
        this.this$0 = sVGAParser;
        this.$cacheKey$inlined = str;
        this.$callback$inlined = parseCompletion;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        LogUtils.INSTANCE.info("SVGAParser", "cache.prepare success");
        this.this$0.invokeCompleteCallback(this.$videoItem, this.$callback$inlined);
    }
}
