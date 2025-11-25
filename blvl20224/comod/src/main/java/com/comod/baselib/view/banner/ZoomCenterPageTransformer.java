package com.comod.baselib.view.banner;

import android.support.v4.view.ViewCompat;
import android.view.View;

/* loaded from: classes.dex */
public class ZoomCenterPageTransformer extends BasePageTransformer {
    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void a(View view, float f2) {
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void b(View view, float f2) {
        view.setTranslationX((-view.getWidth()) * f2);
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(view.getHeight() * 0.5f);
        float f3 = f2 + 1.0f;
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (f2 < -0.95f) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(1.0f);
        }
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void c(View view, float f2) {
        view.setTranslationX((-view.getWidth()) * f2);
        view.setPivotX(view.getWidth() * 0.5f);
        view.setPivotY(view.getHeight() * 0.5f);
        float f3 = 1.0f - f2;
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (f2 > 0.95f) {
            ViewCompat.setAlpha(view, 0.0f);
        } else {
            ViewCompat.setAlpha(view, 1.0f);
        }
    }
}
