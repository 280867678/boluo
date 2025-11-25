package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.content.res.Resources;
//import android.support.annotation.FloatRange;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;

import androidx.annotation.FloatRange;

import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

public abstract class BaseAnimationConfig<T> {
    static final long DEFAULT_DURATION = ((long) Resources.getSystem().getInteger(17694721));
    static final Interpolator DEFAULT_INTERPOLATOR = new AccelerateDecelerateInterpolator();
    protected String TAG = getClass().getSimpleName();
    long duration = DEFAULT_DURATION;
    boolean fillAfter = true;
    boolean fillBefore;
    Interpolator interpolator = DEFAULT_INTERPOLATOR;
    final boolean mResetInternal;
    final boolean mResetParent;
    float pivotX;
    float pivotX2;
    float pivotY;
    float pivotY2;

    /* access modifiers changed from: protected */
    public abstract Animation buildAnimation(boolean z);

    /* access modifiers changed from: package-private */
    public void resetInternal() {
    }

    BaseAnimationConfig(boolean z, boolean z2) {
        this.mResetParent = z;
        this.mResetInternal = z2;
    }

    /* access modifiers changed from: package-private */
    public void reset() {
        this.duration = DEFAULT_DURATION;
        this.interpolator = DEFAULT_INTERPOLATOR;
        this.pivotY2 = 0.0f;
        this.pivotY = 0.0f;
        this.pivotX = 0.0f;
        this.fillBefore = false;
        this.fillAfter = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig<T> */
    /* JADX WARN: Multi-variable type inference failed */
    public T pivot(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.pivotX = f;
        this.pivotY = f2;
        return this;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig<T> */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: package-private */
    public T pivot2(@FloatRange(from = 0.0d, to = 1.0d) float f, @FloatRange(from = 0.0d, to = 1.0d) float f2) {
        this.pivotX2 = f;
        this.pivotY2 = f2;
        return this;
    }

    /* access modifiers changed from: package-private */
    public void deploy(Animation animation) {
        if (animation != null) {
            animation.setFillBefore(this.fillBefore);
            animation.setFillAfter(this.fillAfter);
            animation.setDuration(this.duration);
            animation.setInterpolator(this.interpolator);
        }
    }

    /* access modifiers changed from: package-private */
    public void log() {
        if (PopupLog.isOpenLog()) {
            PopupLog.i(this.TAG, $toString(), toString());
        }
    }

    public String $toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("BaseConfig{interpolator=");
        Interpolator interpolator2 = this.interpolator;
        if (interpolator2 == null) {
            str = "null";
        } else {
            str = interpolator2.getClass().getSimpleName();
        }
        sb.append(str);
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

    /* access modifiers changed from: package-private */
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

    /* access modifiers changed from: protected */
    public int key() {
        return String.valueOf(getClass()).hashCode();
    }
}
