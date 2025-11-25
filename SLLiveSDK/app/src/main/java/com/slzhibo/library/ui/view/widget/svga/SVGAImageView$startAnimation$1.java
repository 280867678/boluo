package com.slzhibo.library.ui.view.widget.svga;

import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* compiled from: SVGAImageView.kt */
public final class SVGAImageView$startAnimation$1 implements Runnable {
    final /* synthetic */ SVGAVideoEntity $videoItem;
    final /* synthetic */ SVGAImageView this$0;

    SVGAImageView$startAnimation$1(SVGAImageView sVGAImageView, SVGAVideoEntity sVGAVideoEntity) {
        this.this$0 = sVGAImageView;
        this.$videoItem = sVGAVideoEntity;
    }

    public final void run() {
        this.$videoItem.setAntiAlias(this.this$0.mAntiAlias);
        this.this$0.setVideoItem(this.$videoItem);
        SVGADrawable sVGADrawable = this.this$0.getSVGADrawable();
        if (sVGADrawable != null) {
            ImageView.ScaleType scaleType = this.this$0.getScaleType();
            Intrinsics.checkExpressionValueIsNotNull(scaleType, "scaleType");
            sVGADrawable.setScaleType(scaleType);
        }
        if (this.this$0.mAutoPlay) {
            this.this$0.startAnimation();
        }
    }
}
