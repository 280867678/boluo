package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import android.support.v4.view.ViewCompat;
import android.view.View;

/* loaded from: classes2.dex */
public class DepthPageTransformer extends BGAPageTransformer {

    /* renamed from: a  reason: collision with root package name */
    public float f5067a = 0.8f;

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void a(View view, float f2) {
        ViewCompat.setAlpha(view, 0.0f);
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void b(View view, float f2) {
        ViewCompat.setAlpha(view, 1.0f);
        ViewCompat.setTranslationX(view, 0.0f);
        ViewCompat.setScaleX(view, 1.0f);
        ViewCompat.setScaleY(view, 1.0f);
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void c(View view, float f2) {
        float f3 = 1.0f - f2;
        ViewCompat.setAlpha(view, f3);
        ViewCompat.setTranslationX(view, (-view.getWidth()) * f2);
        float f4 = this.f5067a;
        float f5 = f4 + ((1.0f - f4) * f3);
        ViewCompat.setScaleX(view, f5);
        ViewCompat.setScaleY(view, f5);
    }
}
