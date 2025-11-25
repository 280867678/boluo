package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import android.support.v4.view.ViewCompat;
import android.view.View;

/* loaded from: classes2.dex */
public class AlphaPageTransformer extends BGAPageTransformer {

    /* renamed from: a  reason: collision with root package name */
    public float f5064a = 0.4f;

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void a(View view, float f2) {
        ViewCompat.setAlpha(view, 0.0f);
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void b(View view, float f2) {
        float f3 = this.f5064a;
        ViewCompat.setAlpha(view, f3 + ((1.0f - f3) * (f2 + 1.0f)));
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void c(View view, float f2) {
        float f3 = this.f5064a;
        ViewCompat.setAlpha(view, f3 + ((1.0f - f3) * (1.0f - f2)));
    }
}
