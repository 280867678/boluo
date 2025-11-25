package com.comod.baselib.view.banner;

import android.view.View;

/* loaded from: classes.dex */
public class CubePageTransformer extends BasePageTransformer {

    /* renamed from: a  reason: collision with root package name */
    public float f999a = 90.0f;

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void a(View view, float f2) {
        view.setPivotX(view.getMeasuredWidth());
        view.setPivotY(view.getMeasuredHeight() * 0.5f);
        view.setRotationY(0.0f);
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void b(View view, float f2) {
        view.setPivotX(view.getMeasuredWidth());
        view.setPivotY(view.getMeasuredHeight() * 0.5f);
        view.setRotationY(this.f999a * f2);
    }

    @Override // com.comod.baselib.view.banner.BasePageTransformer
    public void c(View view, float f2) {
        view.setPivotX(0.0f);
        view.setPivotY(view.getMeasuredHeight() * 0.5f);
        view.setRotationY(this.f999a * f2);
    }
}
