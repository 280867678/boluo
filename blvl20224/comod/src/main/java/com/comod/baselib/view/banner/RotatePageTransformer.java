package com.comod.baselib.view.banner;

import android.view.View;

/* loaded from: classes.dex */
public class RotatePageTransformer extends BasePageTransformer {

    /* renamed from: a  reason: collision with root package name */
    public float f1001a = 15.0f;

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void a(View view, float f2) {
        view.setPivotX(view.getMeasuredWidth() * 0.5f);
        view.setPivotY(view.getMeasuredHeight());
        view.setRotation(0.0f);
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void b(View view, float f2) {
        float f3 = this.f1001a * f2;
        view.setPivotX(view.getMeasuredWidth() * 0.5f);
        view.setPivotY(view.getMeasuredHeight());
        view.setRotation(f3);
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void c(View view, float f2) {
        b(view, f2);
    }
}
