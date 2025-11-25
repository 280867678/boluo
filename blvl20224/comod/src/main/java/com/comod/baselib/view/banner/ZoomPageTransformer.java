package com.comod.baselib.view.banner;

import android.support.v4.view.ViewCompat;
import android.view.View;

/* loaded from: classes.dex */
public class ZoomPageTransformer extends BasePageTransformer {

    /* renamed from: a  reason: collision with root package name */
    public float f1016a = 0.85f;

    /* renamed from: b  reason: collision with root package name */
    public float f1017b = 0.65f;

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void a(View view, float f2) {
        ViewCompat.setAlpha(view, 0.0f);
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void b(View view, float f2) {
        float max = Math.max(this.f1016a, f2 + 1.0f);
        float f3 = 1.0f - max;
        view.setTranslationX(((view.getWidth() * f3) / 2.0f) - (((view.getHeight() * f3) / 2.0f) / 2.0f));
        view.setScaleX(max);
        view.setScaleY(max);
        float f4 = this.f1017b;
        float f5 = this.f1016a;
        view.setAlpha(f4 + (((max - f5) / (1.0f - f5)) * (1.0f - f4)));
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void c(View view, float f2) {
        float max = Math.max(this.f1016a, 1.0f - f2);
        float f3 = 1.0f - max;
        view.setTranslationX((-((view.getWidth() * f3) / 2.0f)) + (((view.getHeight() * f3) / 2.0f) / 2.0f));
        view.setScaleX(max);
        view.setScaleY(max);
        float f4 = this.f1017b;
        float f5 = this.f1016a;
        view.setAlpha(f4 + (((max - f5) / (1.0f - f5)) * (1.0f - f4)));
    }
}
