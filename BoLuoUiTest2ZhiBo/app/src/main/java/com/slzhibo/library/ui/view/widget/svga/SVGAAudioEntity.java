package com.slzhibo.library.ui.view.widget.svga;


import com.slzhibo.library.ui.view.widget.svga.proto.AudioEntity;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;


public final class SVGAAudioEntity {
    @Nullable
    private final String audioKey;
    private final int endFrame;
    @Nullable
    private Integer playID;
    @Nullable
    private Integer soundID;
    private final int startFrame;
    private final int startTime;
    private final int totalTime;

    @Nullable
    public final String getAudioKey() {
        return this.audioKey;
    }

    public final int getStartFrame() {
        return this.startFrame;
    }

    public final int getEndFrame() {
        return this.endFrame;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final int getTotalTime() {
        return this.totalTime;
    }

    @Nullable
    public final Integer getSoundID() {
        return this.soundID;
    }

    public final void setSoundID(@Nullable Integer num) {
        this.soundID = num;
    }

    @Nullable
    public final Integer getPlayID() {
        return this.playID;
    }

    public final void setPlayID(@Nullable Integer num) {
        this.playID = num;
    }

    public SVGAAudioEntity(@NotNull AudioEntity audioItem) {
        Intrinsics.checkParameterIsNotNull(audioItem, "audioItem");
        this.audioKey = audioItem.audioKey;
        Integer num = audioItem.startFrame;
        int i = 0;
        this.startFrame = num != null ? num.intValue() : 0;
        Integer num2 = audioItem.endFrame;
        this.endFrame = num2 != null ? num2.intValue() : 0;
        Integer num3 = audioItem.startTime;
        this.startTime = num3 != null ? num3.intValue() : 0;
        Integer num4 = audioItem.totalTime;
        this.totalTime = num4 != null ? num4.intValue() : i;
    }
}

