package com.slzhibo.library.ui.view.widget.svga.entities;

import com.slzhibo.library.ui.view.widget.svga.proto.AudioEntity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SVGAAudioEntity.kt */
public final class SVGAAudioEntity {
    private final int endFrame;
    private Integer playID;
    private Integer soundID;
    private final int startFrame;

    public final int getStartFrame() {
        return this.startFrame;
    }

    public final int getEndFrame() {
        return this.endFrame;
    }

    public final Integer getSoundID() {
        return this.soundID;
    }

    public final void setSoundID(Integer num) {
        this.soundID = num;
    }

    public final Integer getPlayID() {
        return this.playID;
    }

    public final void setPlayID(Integer num) {
        this.playID = num;
    }

    public SVGAAudioEntity(AudioEntity audioEntity) {
        Intrinsics.checkParameterIsNotNull(audioEntity, "audioItem");
        String str = audioEntity.audioKey;
        Integer num = audioEntity.startFrame;
        int i = 0;
        this.startFrame = num != null ? num.intValue() : 0;
        Integer num2 = audioEntity.endFrame;
        this.endFrame = num2 != null ? num2.intValue() : i;
        Integer num3 = audioEntity.startTime;
        if (num3 != null) {
            num3.intValue();
        }
        Integer num4 = audioEntity.totalTime;
        if (num4 != null) {
            num4.intValue();
        }
    }
}
