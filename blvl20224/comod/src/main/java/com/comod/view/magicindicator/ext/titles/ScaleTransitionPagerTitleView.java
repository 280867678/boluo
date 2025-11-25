package com.comod.view.magicindicator.ext.titles;

import android.content.Context;
import android.graphics.Typeface;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;

/* loaded from: classes.dex */
public class ScaleTransitionPagerTitleView extends ColorTransitionPagerTitleView {

    /* renamed from: d  reason: collision with root package name */
    public float f1205d = 0.9f;

    public ScaleTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.f.b.a.e.c.a.d
    public void a(int i2, int i3, float f2, boolean z) {
        super.a(i2, i3, f2, z);
        float f3 = this.f1205d;
        setScaleX(f3 + ((1.0f - f3) * f2));
        float f4 = this.f1205d;
        setScaleY(f4 + ((1.0f - f4) * f2));
        setTypeface(Typeface.defaultFromStyle(1));
    }

    @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.f.b.a.e.c.a.d
    public void b(int i2, int i3, float f2, boolean z) {
        super.b(i2, i3, f2, z);
        setScaleX(((this.f1205d - 1.0f) * f2) + 1.0f);
        setScaleY(((this.f1205d - 1.0f) * f2) + 1.0f);
        setTypeface(Typeface.defaultFromStyle(0));
    }

    public float getMinScale() {
        return this.f1205d;
    }

    public void setMinScale(float f2) {
        this.f1205d = f2;
    }
}
