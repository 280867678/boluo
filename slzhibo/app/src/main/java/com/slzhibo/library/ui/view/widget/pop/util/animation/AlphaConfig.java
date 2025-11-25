package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import androidx.annotation.FloatRange;

/* loaded from: classes11.dex */
public class AlphaConfig extends BaseAnimationConfig<AlphaConfig> {
    public static final AlphaConfig IN = new AlphaConfig(true, true) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.AlphaConfig.1
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.AlphaConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        void resetInternal() {
            AlphaConfig.super.resetInternal();
            from(0.0f);
            to(1.0f);
        }
    };
    public static final AlphaConfig OUT = new AlphaConfig(true, true) { // from class: com.slzhibo.library.ui.view.widget.pop.util.animation.AlphaConfig.2
        @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.AlphaConfig, com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
        void resetInternal() {
            AlphaConfig.super.resetInternal();
            from(1.0f);
            to(0.0f);
        }
    };
    float alphaFrom;
    float alphaTo;
    boolean changed;

    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    void resetInternal() {
        this.alphaFrom = 0.0f;
        this.alphaTo = 1.0f;
        this.changed = false;
    }

    public AlphaConfig() {
        super(false, false);
        resetInternal();
    }

    AlphaConfig(boolean z, boolean z2) {
        super(z, z2);
        resetInternal();
    }

    public AlphaConfig from(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.alphaFrom = f;
        this.changed = true;
        return this;
    }

    public AlphaConfig to(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.alphaTo = f;
        this.changed = true;
        return this;
    }

    public AlphaConfig from(int i) {
        this.alphaFrom = (Math.max(0, Math.min(255, i)) / 255) + 0.5f;
        this.changed = true;
        return this;
    }

    public AlphaConfig to(int i) {
        this.alphaFrom = (Math.max(0, Math.min(255, i)) / 255) + 0.5f;
        this.changed = true;
        return this;
    }

    public String toString() {
        return "AlphaConfig{alphaFrom=" + this.alphaFrom + ", alphaTo=" + this.alphaTo + '}';
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    protected Animation buildAnimation(boolean z) {
        AlphaAnimation alphaAnimation = new AlphaAnimation((!z || this.changed) ? this.alphaFrom : this.alphaTo, (!z || this.changed) ? this.alphaTo : this.alphaFrom);
        deploy(alphaAnimation);
        return alphaAnimation;
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    protected Animator buildAnimator(boolean z) {
        Property property = View.ALPHA;
        float[] fArr = new float[2];
        fArr[0] = (!z || this.changed) ? this.alphaFrom : this.alphaTo;
        fArr[1] = (!z || this.changed) ? this.alphaTo : this.alphaFrom;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((Object) null, property, fArr);
        deploy(ofFloat);
        return ofFloat;
    }
}
