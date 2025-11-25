package com.slzhibo.library.ui.view.widget.pop.blur;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

public class PopupBlurOption {
    private final boolean mBlurAsync = true;
    private long mBlurInDuration = 500;
    private long mBlurOutDuration = 500;
    private final float mBlurPreScaleRatio = 0.15f;
    private final float mBlurRadius = 10.0f;
    private WeakReference<View> mBlurView;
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
            boolean equals = parent != null && TextUtils.equals(parent.getClass().getName(), "com.android.internal.policy.DecorView");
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

    public float getBlurPreScaleRatio() {
        return this.mBlurPreScaleRatio;
    }

    public long getBlurInDuration() {
        long j = this.mBlurInDuration;
        if (j < 0) {
            return 500;
        }
        return j;
    }

    public PopupBlurOption setBlurInDuration(long j) {
        this.mBlurInDuration = j;
        return this;
    }

    public long getBlurOutDuration() {
        long j = this.mBlurOutDuration;
        if (j < 0) {
            return 500;
        }
        return j;
    }

    public PopupBlurOption setBlurOutDuration(long j) {
        this.mBlurOutDuration = j;
        return this;
    }

    public boolean isBlurAsync() {
        return this.mBlurAsync;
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
