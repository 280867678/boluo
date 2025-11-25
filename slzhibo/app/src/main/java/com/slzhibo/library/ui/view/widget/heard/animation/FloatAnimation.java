package com.slzhibo.library.ui.view.widget.heard.animation;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* loaded from: classes11.dex */
public class FloatAnimation extends Animation {
    private float mDistance;
    private PathMeasure mPm;
    private float mRotation;
    private View mView;

    private static float scale(double d, double d2, double d3, double d4, double d5) {
        return (float) ((((d - d2) / (d3 - d2)) * (d5 - d4)) + d4);
    }

    public FloatAnimation(boolean z, Path path, float f, View view, View view2) {
        this.mPm = new PathMeasure(path, false);
        this.mDistance = this.mPm.getLength();
        this.mView = view2;
        this.mRotation = f;
        if (z) {
            view.setLayerType(1, null);
        } else {
            view.setLayerType(2, null);
        }
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        float f2;
        this.mPm.getMatrix(this.mDistance * f, transformation.getMatrix(), 1);
        this.mView.setRotation(this.mRotation * f);
        float f3 = 3000.0f * f;
        if (f3 < 200.0f) {
            f2 = scale(f, 0.0d, 0.06666667014360428d, 0.20000000298023224d, 1.100000023841858d);
        } else {
            f2 = f3 < 300.0f ? scale(f, 0.06666667014360428d, 0.10000000149011612d, 1.100000023841858d, 1.0d) : 1.0f;
        }
        this.mView.setScaleX(f2);
        this.mView.setScaleY(f2);
        transformation.setAlpha(1.0f - f);
    }
}
