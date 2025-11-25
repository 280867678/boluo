package com.comod.baselib.view.banner;

import android.view.View;

/* loaded from: classes.dex */
public class ScalePageTransformer extends BasePageTransformer {
    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void a(View view, float f2) {
        view.setScaleY(0.9f);
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void b(View view, float f2) {
        view.setScaleY(Math.max(0.9f, 1.0f - Math.abs(f2)));
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void c(View view, float f2) {
        view.setScaleY(Math.max(0.9f, 1.0f - Math.abs(f2)));
    }
}
