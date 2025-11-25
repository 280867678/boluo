package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import android.support.v4.view.ViewCompat;
import android.view.View;

/* loaded from: classes2.dex */
public class ZoomCenterPageTransformer extends BGAPageTransformer {
    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void a(View view, float f2) {
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void b(View view, float f2) {
        ViewCompat.setTranslationX(view, (-view.getWidth()) * f2);
        ViewCompat.setPivotX(view, view.getWidth() * 0.5f);
        ViewCompat.setPivotY(view, view.getHeight() * 0.5f);
        float f3 = f2 + 1.0f;
        ViewCompat.setScaleX(view, f3);
        ViewCompat.setScaleY(view, f3);
        if (f2 < -0.95f) {
            ViewCompat.setAlpha(view, 0.0f);
        } else {
            ViewCompat.setAlpha(view, 1.0f);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void c(View view, float f2) {
        ViewCompat.setTranslationX(view, (-view.getWidth()) * f2);
        ViewCompat.setPivotX(view, view.getWidth() * 0.5f);
        ViewCompat.setPivotY(view, view.getHeight() * 0.5f);
        float f3 = 1.0f - f2;
        ViewCompat.setScaleX(view, f3);
        ViewCompat.setScaleY(view, f3);
        if (f2 > 0.95f) {
            ViewCompat.setAlpha(view, 0.0f);
        } else {
            ViewCompat.setAlpha(view, 1.0f);
        }
    }
}
