package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

/* loaded from: classes11.dex */
public class TranslationConfig extends BaseAnimationConfig<TranslationConfig> {
    private static final String TAG = "TranslationConfig";
    float fromX;
    float fromY;
    boolean isPercentageFromX;
    boolean isPercentageFromY;
    boolean isPercentageToX;
    boolean isPercentageToY;
    float toX;
    float toY;
    public static final TranslationConfig FROM_LEFT = new TranslationConfig(true, true) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.3
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        void resetInternal() {
            TranslationConfig.super.resetInternal();
            from(Direction.LEFT);
        }
    };
    public static final TranslationConfig FROM_TOP = new TranslationConfig(true, true) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.4
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        void resetInternal() {
            TranslationConfig.super.resetInternal();
            from(Direction.TOP);
        }
    };
    public static final TranslationConfig FROM_RIGHT = new TranslationConfig(true, true) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.5
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        void resetInternal() {
            TranslationConfig.super.resetInternal();
            from(Direction.RIGHT);
        }
    };
    public static final TranslationConfig FROM_BOTTOM = new TranslationConfig(true, true) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.6
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        void resetInternal() {
            TranslationConfig.super.resetInternal();
            from(Direction.BOTTOM);
        }
    };
    public static final TranslationConfig TO_LEFT = new TranslationConfig(true, true) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.7
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        void resetInternal() {
            TranslationConfig.super.resetInternal();
            to(Direction.LEFT);
        }
    };
    public static final TranslationConfig TO_TOP = new TranslationConfig(true, true) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.8
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        void resetInternal() {
            TranslationConfig.super.resetInternal();
            to(Direction.TOP);
        }
    };
    public static final TranslationConfig TO_RIGHT = new TranslationConfig(true, true) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.9
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        void resetInternal() {
            TranslationConfig.super.resetInternal();
            to(Direction.RIGHT);
        }
    };
    public static final TranslationConfig TO_BOTTOM = new TranslationConfig(true, true) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.10
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        void resetInternal() {
            TranslationConfig.super.resetInternal();
            to(Direction.BOTTOM);
        }
    };

    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    void resetInternal() {
        this.toY = 0.0f;
        this.fromY = 0.0f;
        this.toX = 0.0f;
        this.fromX = 0.0f;
        this.isPercentageToY = false;
        this.isPercentageFromY = false;
        this.isPercentageToX = false;
        this.isPercentageFromX = false;
    }

    public TranslationConfig() {
        super(false, false);
        resetInternal();
    }

    TranslationConfig(boolean z, boolean z2) {
        super(z, z2);
        resetInternal();
    }

    public TranslationConfig from(Direction... directionArr) {
        if (directionArr != null) {
            this.fromY = 0.0f;
            this.fromX = 0.0f;
            int i = 0;
            for (Direction direction : directionArr) {
                i |= direction.flag;
            }
            PopupLog.i(TAG, ApiConstant.FROM, PopupUtils.gravityToString(i));
            if (Direction.isDirectionFlag(Direction.LEFT, i)) {
                fromX(this.fromX - 1.0f, true);
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i)) {
                fromX(this.fromX + 1.0f, true);
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i)) {
                fromX(this.fromX + 0.5f, true);
            }
            if (Direction.isDirectionFlag(Direction.TOP, i)) {
                fromY(this.fromY - 1.0f, true);
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i)) {
                fromY(this.fromY + 1.0f, true);
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i)) {
                fromY(this.fromY + 0.5f, true);
            }
            this.isPercentageToY = true;
            this.isPercentageToX = true;
            this.isPercentageFromY = true;
            this.isPercentageFromX = true;
        }
        return this;
    }

    public TranslationConfig to(Direction... directionArr) {
        if (directionArr != null) {
            this.toY = 0.0f;
            this.toX = 0.0f;
            int i = 0;
            for (Direction direction : directionArr) {
                i |= direction.flag;
            }
            PopupLog.i(TAG, "to", PopupUtils.gravityToString(i));
            if (Direction.isDirectionFlag(Direction.LEFT, i)) {
                this.toX -= 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.RIGHT, i)) {
                this.toX += 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_HORIZONTAL, i)) {
                this.toX += 0.5f;
            }
            if (Direction.isDirectionFlag(Direction.TOP, i)) {
                this.toY -= 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.BOTTOM, i)) {
                this.toY += 1.0f;
            }
            if (Direction.isDirectionFlag(Direction.CENTER_VERTICAL, i)) {
                this.toY += 0.5f;
            }
            this.isPercentageToY = true;
            this.isPercentageToX = true;
            this.isPercentageFromY = true;
            this.isPercentageFromX = true;
        }
        return this;
    }

    public TranslationConfig fromX(float f) {
        fromX(f, true);
        return this;
    }

    public TranslationConfig toX(float f) {
        toX(f, true);
        return this;
    }

    public TranslationConfig fromY(float f) {
        fromY(f, true);
        return this;
    }

    public TranslationConfig toY(float f) {
        toY(f, true);
        return this;
    }

    public TranslationConfig fromX(int i) {
        fromX(i, false);
        return this;
    }

    public TranslationConfig toX(int i) {
        toX(i, false);
        return this;
    }

    public TranslationConfig fromY(int i) {
        fromY(i, false);
        return this;
    }

    public TranslationConfig toY(int i) {
        toY(i, false);
        return this;
    }

    TranslationConfig fromX(float f, boolean z) {
        this.isPercentageFromX = z;
        this.fromX = f;
        return this;
    }

    TranslationConfig toX(float f, boolean z) {
        this.isPercentageToX = z;
        this.toX = f;
        return this;
    }

    TranslationConfig fromY(float f, boolean z) {
        this.isPercentageFromY = z;
        this.fromY = f;
        return this;
    }

    TranslationConfig toY(float f, boolean z) {
        this.isPercentageToY = z;
        this.toY = f;
        return this;
    }

    public String toString() {
        return "TranslationConfig{fromX=" + this.fromX + ", toX=" + this.toX + ", fromY=" + this.fromY + ", toY=" + this.toY + ", isPercentageFromX=" + this.isPercentageFromX + ", isPercentageToX=" + this.isPercentageToX + ", isPercentageFromY=" + this.isPercentageFromY + ", isPercentageToY=" + this.isPercentageToY + '}';
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    protected Animation buildAnimation(boolean z) {
        boolean z2 = this.isPercentageFromX;
        float f = this.fromX;
        boolean z3 = this.isPercentageToX;
        float f2 = this.toX;
        boolean z4 = this.isPercentageFromY;
        float f3 = this.fromY;
        boolean z5 = this.isPercentageToY;
        TranslateAnimation translateAnimation = new TranslateAnimation(z2 ? 1 : 0, f, z3 ? 1 : 0, f2, z4 ? 1 : 0, f3, z5 ? 1 : 0, this.toY);
        deploy(translateAnimation);
        return translateAnimation;
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    protected Animator buildAnimator(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat((Object) null, (!this.isPercentageFromX || !this.isPercentageToY) ? View.TRANSLATION_X : new FloatPropertyCompat<View>(View.TRANSLATION_X.getName()) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.1
            public void setValue(View view, float f) {
                view.setTranslationX(view.getWidth() * f);
            }

            public Float get(View view) {
                return Float.valueOf(view.getTranslationX());
            }
        }, this.fromX, this.toX), ObjectAnimator.ofFloat((Object) null, (!this.isPercentageFromY || !this.isPercentageToY) ? View.TRANSLATION_Y : new FloatPropertyCompat<View>(View.TRANSLATION_Y.getName()) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.TranslationConfig.2
            public void setValue(View view, float f) {
                view.setTranslationY(view.getHeight() * f);
            }

            public Float get(View view) {
                return Float.valueOf(view.getTranslationY());
            }
        }, this.fromY, this.toY));
        deploy(animatorSet);
        return animatorSet;
    }
}
