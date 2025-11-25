package com.slzhibo.library.ui.view.widget.pop.blur;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public class PopupBlurOption {
    private static final long DEFAULT_ANIMATION_DURATION = 500;
    private static final boolean DEFAULT_BLUR_ASYNC = true;
    private static final float DEFAULT_BLUR_RADIUS = 10.0f;
    private static final float DEFAULT_PRE_SCALE_RATIO = 0.15f;
    private WeakReference<View> mBlurView;
    private float mBlurRadius = 10.0f;
    private float mBlurPreScaleRatio = DEFAULT_PRE_SCALE_RATIO;
    private long mBlurInDuration = DEFAULT_ANIMATION_DURATION;
    private long mBlurOutDuration = DEFAULT_ANIMATION_DURATION;
    private boolean mBlurAsync = true;
    private boolean mFullScreen = true;

    public View getBlurView() {
        WeakReference<View> weakReference = this.mBlurView;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public PopupBlurOption setBlurView(View view) {
        this.mBlurView = new WeakReference<>(view);
        boolean z = false;
        if (view != null) {
            ViewParent parent = view.getParent();
            boolean equals = parent != null ? TextUtils.equals(parent.getClass().getName(), "com.android.internal.policy.DecorView") : false;
            if (equals) {
                z = equals;
            } else if (view.getId() == 16908290) {
                z = true;
            }
            if (!z) {
                z = TextUtils.equals(view.getClass().getName(), "com.android.internal.policy.DecorView");
            }
        }
        setFullScreen(z);
        return this;
    }

    public float getBlurRadius() {
        return this.mBlurRadius;
    }

    public PopupBlurOption setBlurRadius(float f) {
        if (f <= 0.0f) {
            f = 0.1f;
        } else if (f > 25.0f) {
            f = 25.0f;
        }
        this.mBlurRadius = f;
        return this;
    }

    public float getBlurPreScaleRatio() {
        return this.mBlurPreScaleRatio;
    }

    public PopupBlurOption setBlurPreScaleRatio(float f) {
        this.mBlurPreScaleRatio = f;
        return this;
    }

    public long getBlurInDuration() {
        long j = this.mBlurInDuration;
        return j < 0 ? DEFAULT_ANIMATION_DURATION : j;
    }

    public PopupBlurOption setBlurInDuration(long j) {
        this.mBlurInDuration = j;
        return this;
    }

    public long getBlurOutDuration() {
        long j = this.mBlurOutDuration;
        return j < 0 ? DEFAULT_ANIMATION_DURATION : j;
    }

    public PopupBlurOption setBlurOutDuration(long j) {
        this.mBlurOutDuration = j;
        return this;
    }

    public boolean isBlurAsync() {
        return this.mBlurAsync;
    }

    public PopupBlurOption setBlurAsync(boolean z) {
        this.mBlurAsync = z;
        return this;
    }

    public boolean isFullScreen() {
        return this.mFullScreen;
    }

    public PopupBlurOption setFullScreen(boolean z) {
        this.mFullScreen = z;
        return this;
    }

    public boolean isAllowToBlur() {
        return getBlurView() != null;
    }

    public final void clear() {
        WeakReference<View> weakReference = this.mBlurView;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.mBlurView = null;
    }
}
