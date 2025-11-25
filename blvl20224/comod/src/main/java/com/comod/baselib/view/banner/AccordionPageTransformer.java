package com.comod.baselib.view.banner;

import android.view.View;

/* loaded from: classes.dex */
public class AccordionPageTransformer extends BasePageTransformer {
    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void a(View view, float f2) {
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void b(View view, float f2) {
        view.setPivotX(view.getWidth());
        view.setScaleX(f2 + 1.0f);
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void c(View view, float f2) {
        view.setPivotX(0.0f);
        view.setScaleX(1.0f - f2);
        view.setAlpha(1.0f);
    }
}
