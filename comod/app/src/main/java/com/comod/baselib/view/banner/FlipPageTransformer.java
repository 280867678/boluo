package com.comod.baselib.view.banner;

import android.view.View;

/* loaded from: classes.dex */
public class FlipPageTransformer extends BasePageTransformer {
    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void a(View view, float f2) {
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void b(View view, float f2) {
        view.setTranslationX((-view.getWidth()) * f2);
        view.setRotationY(180.0f * f2);
        if (f2 > -0.5d) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void c(View view, float f2) {
        view.setTranslationX((-view.getWidth()) * f2);
        view.setRotationY(180.0f * f2);
        if (f2 < 0.5d) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
    }
}
