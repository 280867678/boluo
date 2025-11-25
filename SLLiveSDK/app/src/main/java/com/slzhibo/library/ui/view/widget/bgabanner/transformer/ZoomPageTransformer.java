package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

//import android.support.v4.view.ViewCompat;
import android.view.View;

import androidx.core.view.ViewCompat;

public class ZoomPageTransformer extends BGAPageTransformer {
    private final float mMinAlpha = 0.65f;
    private final float mMinScale = 0.85f;

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleInvisiblePage(View view, float f) {
        ViewCompat.setAlpha(view, 0.0f);
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleLeftPage(View view, float f) {
        float max = Math.max(this.mMinScale, f + 1.0f);
        float f2 = 1.0f - max;
        ViewCompat.setTranslationX(view, ((((float) view.getWidth()) * f2) / 2.0f) - (((((float) view.getHeight()) * f2) / 2.0f) / 2.0f));
        ViewCompat.setScaleX(view, max);
        ViewCompat.setScaleY(view, max);
        float f3 = this.mMinAlpha;
        float f4 = this.mMinScale;
        ViewCompat.setAlpha(view, f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleRightPage(View view, float f) {
        float max = Math.max(this.mMinScale, 1.0f - f);
        float f2 = 1.0f - max;
        ViewCompat.setTranslationX(view, (-((((float) view.getWidth()) * f2) / 2.0f)) + (((((float) view.getHeight()) * f2) / 2.0f) / 2.0f));
        ViewCompat.setScaleX(view, max);
        ViewCompat.setScaleY(view, max);
        float f3 = this.mMinAlpha;
        float f4 = this.mMinScale;
        ViewCompat.setAlpha(view, f3 + (((max - f4) / (1.0f - f4)) * (1.0f - f3)));
    }
}
