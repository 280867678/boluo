package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;

public class ScaleConfig extends BaseAnimationConfig<ScaleConfig> {
    public static final ScaleConfig CENTER = new ScaleConfig(true, true) {
        /* class com.slzhibo.library.ui.view.widget.pop.util.animation.ScaleConfig.AnonymousClass7 */

        /* access modifiers changed from: package-private */
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.ScaleConfig
        public void resetInternal() {
            ScaleConfig.super.resetInternal();
            from(Direction.CENTER);
            to(Direction.CENTER);
        }
    };
    boolean changeFrom;
    boolean changeTo;
    float scaleFromX = 0.0f;
    float scaleFromY = 0.0f;
    float scaleToX = 1.0f;
    float scaleToY = 1.0f;

    /* access modifiers changed from: package-private */
    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    public void resetInternal() {
        this.scaleFromX = 0.0f;
        this.scaleFromY = 0.0f;
        this.scaleToX = 1.0f;
        this.scaleToY = 1.0f;
        this.changeFrom = false;
        this.changeTo = false;
        pivot(0.5f, 0.5f);
        pivot2(0.5f, 0.5f);
    }

    ScaleConfig(boolean z, boolean z2) {
        super(z, z2);
        resetInternal();
    }

    public ScaleConfig from(Direction... directionArr) {
        if (directionArr != null) {
            if (!this.changeFrom) {
                this.scaleFromY = 1.0f;
                this.scaleFromX = 1.0f;
            }
            int i = 0;
            for (Direction direction : directionArr) {
                i |= direction.flag;
            }
            float f = 0.0f;
            if (Direction.isDirectionFlag(Direction.LEFT, i)) {
                this.pivotX = 0.0f;
                this.scaleFromX = this.changeFrom ? this.scaleFromX : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i)) {
                this.pivotX = 1.0f;
                this.scaleFromX = this.changeFrom ? this.scaleFromX : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i)) {
                this.pivotX = 0.5f;
                this.scaleFromX = this.changeFrom ? this.scaleFromX : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.TOP, i)) {
                this.pivotY = 0.0f;
                this.scaleFromY = this.changeFrom ? this.scaleFromY : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i)) {
                this.pivotY = 1.0f;
                this.scaleFromY = this.changeFrom ? this.scaleFromY : 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i)) {
                this.pivotY = 0.5f;
                if (this.changeFrom) {
                    f = this.scaleFromY;
                }
                this.scaleFromY = f;
            }
        }
        return this;
    }

    public ScaleConfig to(Direction... directionArr) {
        if (directionArr != null) {
            if (!this.changeTo) {
                this.scaleToY = 1.0f;
                this.scaleToX = 1.0f;
            }
            int i = 0;
            for (Direction direction : directionArr) {
                i |= direction.flag;
            }
            if (Direction.isDirectionFlag(Direction.LEFT, i)) {
                this.pivotX2 = 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i)) {
                this.pivotX2 = 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i)) {
                this.pivotX2 = 0.5f;
            }
            if (Direction.isDirectionFlag(Direction.TOP, i)) {
                this.pivotY2 = 0.0f;
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i)) {
                this.pivotY2 = 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i)) {
                this.pivotY2 = 0.5f;
            }
        }
        return this;
    }

    public String toString() {
        return "ScaleConfig{scaleFromX=" + this.scaleFromX + ", scaleFromY=" + this.scaleFromY + ", scaleToX=" + this.scaleToX + ", scaleToY=" + this.scaleToY + '}';
    }

    /* access modifiers changed from: package-private */
    public float[] values(boolean z) {
        float[] fArr = new float[6];
        fArr[0] = z ? this.scaleToX : this.scaleFromX;
        fArr[1] = z ? this.scaleFromX : this.scaleToX;
        fArr[2] = z ? this.scaleToY : this.scaleFromY;
        fArr[3] = z ? this.scaleFromY : this.scaleToY;
        fArr[4] = z ? this.pivotX2 : this.pivotX;
        fArr[5] = z ? this.pivotY2 : this.pivotY;
        return fArr;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    public Animation buildAnimation(boolean z) {
        float[] values = values(z);
        ScaleAnimation scaleAnimation = new ScaleAnimation(values[0], values[1], values[2], values[3], 1, values[4], 1, values[5]);
        deploy(scaleAnimation);
        return scaleAnimation;
    }

    static {
        new ScaleConfig(true, true) {
            /* class com.slzhibo.library.ui.view.widget.pop.util.animation.ScaleConfig.AnonymousClass3 */

            /* access modifiers changed from: package-private */
            @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.ScaleConfig
            public void resetInternal() {
                ScaleConfig.super.resetInternal();
                from(Direction.LEFT);
                to(Direction.RIGHT);
            }
        };
        new ScaleConfig(true, true) {
            /* class com.slzhibo.library.ui.view.widget.pop.util.animation.ScaleConfig.AnonymousClass4 */

            /* access modifiers changed from: package-private */
            @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.ScaleConfig
            public void resetInternal() {
                ScaleConfig.super.resetInternal();
                from(Direction.RIGHT);
                to(Direction.LEFT);
            }
        };
        new ScaleConfig(true, true) {
            /* class com.slzhibo.library.ui.view.widget.pop.util.animation.ScaleConfig.AnonymousClass5 */

            /* access modifiers changed from: package-private */
            @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.ScaleConfig
            public void resetInternal() {
                ScaleConfig.super.resetInternal();
                from(Direction.TOP);
                to(Direction.BOTTOM);
            }
        };
        new ScaleConfig(true, true) {
            /* class com.slzhibo.library.ui.view.widget.pop.util.animation.ScaleConfig.AnonymousClass6 */

            /* access modifiers changed from: package-private */
            @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.ScaleConfig
            public void resetInternal() {
                ScaleConfig.super.resetInternal();
                from(Direction.BOTTOM);
                to(Direction.TOP);
            }
        };
    }
}
