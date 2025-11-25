package com.slzhibo.library.ui.view.widget.svga;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.widget.ImageView;
import com.slzhibo.library.ui.view.widget.svga.drawer.SVGACanvasDrawer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SVGADrawable.kt */
public final class SVGADrawable extends Drawable {
    private boolean cleared;
    private int currentFrame;
    private final SVGACanvasDrawer drawer;
    private final SVGADynamicEntity dynamicItem;
    private ImageView.ScaleType scaleType;
    private final SVGAVideoEntity videoItem;

    public int getOpacity() {
        return -2;
    }

    public void setAlpha(int i) {
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }

    public SVGADrawable(SVGAVideoEntity sVGAVideoEntity, SVGADynamicEntity sVGADynamicEntity) {
        Intrinsics.checkParameterIsNotNull(sVGAVideoEntity, "videoItem");
        Intrinsics.checkParameterIsNotNull(sVGADynamicEntity, "dynamicItem");
        this.videoItem = sVGAVideoEntity;
        this.dynamicItem = sVGADynamicEntity;
        this.cleared = true;
        this.scaleType = ImageView.ScaleType.MATRIX;
        this.drawer = new SVGACanvasDrawer(this.videoItem, this.dynamicItem);
    }

    public final SVGADynamicEntity getDynamicItem() {
        return this.dynamicItem;
    }

    public final SVGAVideoEntity getVideoItem() {
        return this.videoItem;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public SVGADrawable(SVGAVideoEntity sVGAVideoEntity) {
        this(sVGAVideoEntity, new SVGADynamicEntity());
        Intrinsics.checkParameterIsNotNull(sVGAVideoEntity, "videoItem");
    }

    public final void setCleared$SLLiveLibrary_release(boolean z) {
        if (this.cleared != z) {
            this.cleared = z;
            invalidateSelf();
        }
    }

    public final int getCurrentFrame() {
        return this.currentFrame;
    }

    public final void setCurrentFrame$SLLiveLibrary_release(int i) {
        if (this.currentFrame != i) {
            this.currentFrame = i;
            invalidateSelf();
        }
    }

    public final void setScaleType(ImageView.ScaleType scaleType2) {
        Intrinsics.checkParameterIsNotNull(scaleType2, "<set-?>");
        this.scaleType = scaleType2;
    }

    public void draw(Canvas canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        if (!this.cleared) {
            this.drawer.drawFrame(canvas, this.currentFrame, this.scaleType);
        }
    }

    public final void clear() {
        for (T t : this.videoItem.getAudioList$SLLiveLibrary_release()) {
            Integer playID = t.getPlayID();
            if (playID != null) {
                int intValue = playID.intValue();
                SoundPool soundPool$SLLiveLibrary_release = this.videoItem.getSoundPool$SLLiveLibrary_release();
                if (soundPool$SLLiveLibrary_release != null) {
                    soundPool$SLLiveLibrary_release.stop(intValue);
                }
            }
            t.setPlayID(null);
        }
        this.videoItem.clear();
    }
}
