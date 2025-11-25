package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import android.support.v4.view.ViewCompat;
import android.view.View;

/* loaded from: classes2.dex */
public class RotatePageTransformer extends BGAPageTransformer {

    /* renamed from: a  reason: collision with root package name */
    public float f5068a = 15.0f;

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void a(View view, float f2) {
        ViewCompat.setPivotX(view, view.getMeasuredWidth() * 0.5f);
        ViewCompat.setPivotY(view, view.getMeasuredHeight());
        ViewCompat.setRotation(view, 0.0f);
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void b(View view, float f2) {
        float f3 = this.f5068a * f2;
        ViewCompat.setPivotX(view, view.getMeasuredWidth() * 0.5f);
        ViewCompat.setPivotY(view, view.getMeasuredHeight());
        ViewCompat.setRotation(view, f3);
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void c(View view, float f2) {
        b(view, f2);
    }
}
