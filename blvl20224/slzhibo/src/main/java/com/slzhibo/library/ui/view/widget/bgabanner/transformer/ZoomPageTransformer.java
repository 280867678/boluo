package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import android.support.v4.view.ViewCompat;
import android.view.View;

/* loaded from: classes2.dex */
public class ZoomPageTransformer extends BGAPageTransformer {

    /* renamed from: a  reason: collision with root package name */
    public float f5069a = 0.85f;

    /* renamed from: b  reason: collision with root package name */
    public float f5070b = 0.65f;

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void a(View view, float f2) {
        ViewCompat.setAlpha(view, 0.0f);
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void b(View view, float f2) {
        float max = Math.max(this.f5069a, f2 + 1.0f);
        float f3 = 1.0f - max;
        ViewCompat.setTranslationX(view, ((view.getWidth() * f3) / 2.0f) - (((view.getHeight() * f3) / 2.0f) / 2.0f));
        ViewCompat.setScaleX(view, max);
        ViewCompat.setScaleY(view, max);
        float f4 = this.f5070b;
        float f5 = this.f5069a;
        ViewCompat.setAlpha(view, f4 + (((max - f5) / (1.0f - f5)) * (1.0f - f4)));
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void c(View view, float f2) {
        float max = Math.max(this.f5069a, 1.0f - f2);
        float f3 = 1.0f - max;
        ViewCompat.setTranslationX(view, (-((view.getWidth() * f3) / 2.0f)) + (((view.getHeight() * f3) / 2.0f) / 2.0f));
        ViewCompat.setScaleX(view, max);
        ViewCompat.setScaleY(view, max);
        float f4 = this.f5070b;
        float f5 = this.f5069a;
        ViewCompat.setAlpha(view, f4 + (((max - f5) / (1.0f - f5)) * (1.0f - f4)));
    }
}
