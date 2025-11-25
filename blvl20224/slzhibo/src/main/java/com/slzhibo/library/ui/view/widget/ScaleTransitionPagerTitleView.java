package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;

/* loaded from: classes2.dex */
public class ScaleTransitionPagerTitleView extends ColorTransitionPagerTitleView {

    /* renamed from: d  reason: collision with root package name */
    public float f4952d = 0.85f;

    public ScaleTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.t.a.h.f.k.u.e.c.a.d
    public void a(int i2, int i3, float f2, boolean z) {
        super.a(i2, i3, f2, z);
        float f3 = this.f4952d;
        setScaleX(f3 + ((1.0f - f3) * f2));
        float f4 = this.f4952d;
        setScaleY(f4 + ((1.0f - f4) * f2));
    }

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.t.a.h.f.k.u.e.c.a.d
    public void b(int i2, int i3, float f2, boolean z) {
        super.b(i2, i3, f2, z);
        setScaleX(((this.f4952d - 1.0f) * f2) + 1.0f);
        setScaleY(((this.f4952d - 1.0f) * f2) + 1.0f);
    }

    public float getMinScale() {
        return this.f4952d;
    }

    public void setMinScale(float f2) {
        this.f4952d = f2;
    }
}
