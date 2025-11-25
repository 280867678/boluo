package com.slzhibo.library.ui.view.widget.svga;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.widget.ImageView;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.slzhibo.library.ui.view.widget.svga.drawer.SVGACanvasDrawer;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAAudioEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u000fH\u0016J\u0006\u0010'\u001a\u00020\"J\u0006\u0010(\u001a\u00020\"J\u0010\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u000fH\u0016J\u0012\u0010+\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0006\u0010.\u001a\u00020\"R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGADrawable;", "Landroid/graphics/drawable/Drawable;", "videoItem", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;", "(Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;)V", "dynamicItem", "Lcom/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity;", "(Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;Lcom/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity;)V", "value", "", "cleared", "getCleared", "()Z", "setCleared$TomatoLiveLibrary_zmRelease", "(Z)V", "", "currentFrame", "getCurrentFrame", "()I", "setCurrentFrame$TomatoLiveLibrary_zmRelease", "(I)V", "drawer", "Lcom/slzhibo/library/ui/view/widget/svga/drawer/SVGACanvasDrawer;", "getDynamicItem", "()Lcom/slzhibo/library/ui/view/widget/svga/SVGADynamicEntity;", "scaleType", "Landroid/widget/ImageView$ScaleType;", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "getVideoItem", "()Lcom/slzhibo/library/ui/view/widget/svga/SVGAVideoEntity;", "clear", "", "draw", "canvas", "Landroid/graphics/Canvas;", "getOpacity", PlayRecord.FLOW_TAG_PAUSE, "resume", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "stop", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class SVGADrawable extends Drawable {
    private boolean cleared;
    private int currentFrame;
    private final SVGACanvasDrawer drawer;
    @NotNull
    private final SVGADynamicEntity dynamicItem;
    @NotNull
    private ImageView.ScaleType scaleType;
    @NotNull
    private final SVGAVideoEntity videoItem;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    public SVGADrawable(@NotNull SVGAVideoEntity videoItem, @NotNull SVGADynamicEntity dynamicItem) {
        Intrinsics.checkNotNullParameter(videoItem, "videoItem");
        Intrinsics.checkNotNullParameter(dynamicItem, "dynamicItem");
        this.videoItem = videoItem;
        this.dynamicItem = dynamicItem;
        this.cleared = true;
        this.scaleType = ImageView.ScaleType.MATRIX;
        this.drawer = new SVGACanvasDrawer(this.videoItem, this.dynamicItem);
    }

    @NotNull
    public final SVGADynamicEntity getDynamicItem() {
        return this.dynamicItem;
    }

    @NotNull
    public final SVGAVideoEntity getVideoItem() {
        return this.videoItem;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SVGADrawable(@NotNull SVGAVideoEntity videoItem) {
        this(videoItem, new SVGADynamicEntity());
        Intrinsics.checkNotNullParameter(videoItem, "videoItem");
    }

    public final boolean getCleared() {
        return this.cleared;
    }

    public final void setCleared$TomatoLiveLibrary_zmRelease(boolean z) {
        if (this.cleared != z) {
            this.cleared = z;
            invalidateSelf();
        }
    }

    public final int getCurrentFrame() {
        return this.currentFrame;
    }

    public final void setCurrentFrame$TomatoLiveLibrary_zmRelease(int i) {
        if (this.currentFrame != i) {
            this.currentFrame = i;
            invalidateSelf();
        }
    }

    @NotNull
    public final ImageView.ScaleType getScaleType() {
        return this.scaleType;
    }

    public final void setScaleType(@NotNull ImageView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "<set-?>");
        this.scaleType = scaleType;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.cleared) {
            this.drawer.drawFrame(canvas, this.currentFrame, this.scaleType);
        }
    }

    public final void resume() {
        for (SVGAAudioEntity sVGAAudioEntity : this.videoItem.getAudioList$TomatoLiveLibrary_zmRelease()) {
            Integer playID = sVGAAudioEntity.getPlayID();
            if (playID != null) {
                int intValue = playID.intValue();
                SoundPool soundPool$TomatoLiveLibrary_zmRelease = this.videoItem.getSoundPool$TomatoLiveLibrary_zmRelease();
                if (soundPool$TomatoLiveLibrary_zmRelease != null) {
                    soundPool$TomatoLiveLibrary_zmRelease.resume(intValue);
                }
            }
        }
    }

    public final void pause() {
        for (SVGAAudioEntity sVGAAudioEntity : this.videoItem.getAudioList$TomatoLiveLibrary_zmRelease()) {
            Integer playID = sVGAAudioEntity.getPlayID();
            if (playID != null) {
                int intValue = playID.intValue();
                SoundPool soundPool$TomatoLiveLibrary_zmRelease = this.videoItem.getSoundPool$TomatoLiveLibrary_zmRelease();
                if (soundPool$TomatoLiveLibrary_zmRelease != null) {
                    soundPool$TomatoLiveLibrary_zmRelease.pause(intValue);
                }
            }
        }
    }

    public final void stop() {
        for (SVGAAudioEntity sVGAAudioEntity : this.videoItem.getAudioList$TomatoLiveLibrary_zmRelease()) {
            Integer playID = sVGAAudioEntity.getPlayID();
            if (playID != null) {
                int intValue = playID.intValue();
                SoundPool soundPool$TomatoLiveLibrary_zmRelease = this.videoItem.getSoundPool$TomatoLiveLibrary_zmRelease();
                if (soundPool$TomatoLiveLibrary_zmRelease != null) {
                    soundPool$TomatoLiveLibrary_zmRelease.stop(intValue);
                }
            }
        }
    }

    public final void clear() {
        for (SVGAAudioEntity sVGAAudioEntity : this.videoItem.getAudioList$TomatoLiveLibrary_zmRelease()) {
            Integer playID = sVGAAudioEntity.getPlayID();
            if (playID != null) {
                int intValue = playID.intValue();
                SoundPool soundPool$TomatoLiveLibrary_zmRelease = this.videoItem.getSoundPool$TomatoLiveLibrary_zmRelease();
                if (soundPool$TomatoLiveLibrary_zmRelease != null) {
                    soundPool$TomatoLiveLibrary_zmRelease.stop(intValue);
                }
            }
            sVGAAudioEntity.setPlayID(null);
        }
        this.videoItem.clear();
    }
}
