package com.comod.baselib.view.banner;

import android.support.v4.view.ViewCompat;
import android.view.View;

/* loaded from: classes.dex */
public class AlphaPageTransformer extends BasePageTransformer {

    /* renamed from: a  reason: collision with root package name */
    public float f997a = 0.4f;

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void a(View view, float f2) {
        ViewCompat.setAlpha(view, 0.0f);
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void b(View view, float f2) {
        float f3 = this.f997a;
        view.setAlpha(f3 + ((1.0f - f3) * (f2 + 1.0f)));
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void c(View view, float f2) {
        float f3 = this.f997a;
        view.setAlpha(f3 + ((1.0f - f3) * (1.0f - f2)));
    }
}
