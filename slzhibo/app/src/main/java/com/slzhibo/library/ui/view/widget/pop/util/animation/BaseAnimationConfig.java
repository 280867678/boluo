package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.animation.Animator;
import android.content.res.Resources;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import androidx.annotation.FloatRange;
import com.amazonaws.services.s3.internal.Constants;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

/* loaded from: classes11.dex */
public abstract class BaseAnimationConfig<T> {
    static final long DEFAULT_DURATION = Resources.getSystem().getInteger(17694721);
    static final Interpolator DEFAULT_INTERPOLATOR = new AccelerateDecelerateInterpolator();
    boolean fillBefore;
    final boolean mResetInternal;
    final boolean mResetParent;
    float pivotX;
    float pivotX2;
    float pivotY;
    float pivotY2;
    protected String TAG = getClass().getSimpleName();
    Interpolator interpolator = DEFAULT_INTERPOLATOR;
    long duration = DEFAULT_DURATION;
    boolean fillAfter = true;

    protected abstract Animation buildAnimation(boolean z);

    protected abstract Animator buildAnimator(boolean z);

    void resetInternal() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseAnimationConfig(boolean z, boolean z2) {
        this.mResetParent = z;
        this.mResetInternal = z2;
    }

    void reset() {
        this.duration = DEFAULT_DURATION;
        this.interpolator = DEFAULT_INTERPOLATOR;
        this.pivotY2 = 0.0f;
        this.pivotY = 0.0f;
        this.pivotX = 0.0f;
        this.fillBefore = false;
        this.fillAfter = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T interpolator(Interpolator interpolator) {
        this.interpolator = interpolator;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T duration(long j) {
        this.duration = j;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T pivot(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.pivotX = f;
        this.pivotY = f2;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public T pivot2(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.pivotX2 = f;
        this.pivotY2 = f2;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T pivotX(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.pivotX = f;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T pivotY(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.pivotY = f;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T fillBefore(boolean z) {
        this.fillBefore = z;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T fillAfter(boolean z) {
        this.fillAfter = z;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void deploy(Animation animation) {
        if (animation != null) {
            animation.setFillBefore(this.fillBefore);
            animation.setFillAfter(this.fillAfter);
            animation.setDuration(this.duration);
            animation.setInterpolator(this.interpolator);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void deploy(Animator animator) {
        if (animator != null) {
            animator.setDuration(this.duration);
            animator.setInterpolator(this.interpolator);
        }
    }

    void log() {
        if (PopupLog.isOpenLog()) {
            PopupLog.i(this.TAG, $toString(), toString());
        }
    }

    public String $toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BaseConfig{interpolator=");
        Interpolator interpolator = this.interpolator;
        sb.append(interpolator == null ? Constants.NULL_VERSION_ID : interpolator.getClass().getSimpleName());
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", pivotX=");
        sb.append(this.pivotX);
        sb.append(", pivotY=");
        sb.append(this.pivotY);
        sb.append(", fillBefore=");
        sb.append(this.fillBefore);
        sb.append(", fillAfter=");
        sb.append(this.fillAfter);
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Animation $buildAnimation(boolean z) {
        log();
        Animation buildAnimation = buildAnimation(z);
        if (this.mResetParent) {
            reset();
        }
        if (this.mResetInternal) {
            resetInternal();
        }
        return buildAnimation;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Animator $buildAnimator(boolean z) {
        log();
        Animator buildAnimator = buildAnimator(z);
        if (this.mResetParent) {
            reset();
        }
        if (this.mResetInternal) {
            resetInternal();
        }
        return buildAnimator;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int key() {
        return String.valueOf(getClass()).hashCode();
    }
}
