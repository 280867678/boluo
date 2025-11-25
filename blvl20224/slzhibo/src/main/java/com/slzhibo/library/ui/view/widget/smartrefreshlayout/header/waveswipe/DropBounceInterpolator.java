package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waveswipe;

import android.view.animation.Interpolator;

/* loaded from: classes2.dex */
public class DropBounceInterpolator implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f2) {
        if (f2 < 0.25f) {
            double d2 = f2;
            Double.isNaN(d2);
            return (((float) Math.pow(d2 - 0.125d, 2.0d)) * (-38.4f)) + 0.6f;
        }
        double d3 = f2;
        if (d3 < 0.5d || d3 >= 0.75d) {
            return 0.0f;
        }
        Double.isNaN(d3);
        return (((float) Math.pow(d3 - 0.625d, 2.0d)) * (-19.2f)) + 0.3f;
    }
}
