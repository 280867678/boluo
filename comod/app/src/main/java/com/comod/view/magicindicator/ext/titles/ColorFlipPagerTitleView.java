package com.comod.view.magicindicator.ext.titles;

import android.content.Context;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

/* loaded from: classes.dex */
public class ColorFlipPagerTitleView extends SimplePagerTitleView {

    /* renamed from: d  reason: collision with root package name */
    public float f1204d = 0.5f;

    public ColorFlipPagerTitleView(Context context) {
        super(context);
    }

    @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.f.b.a.e.c.a.d
    public void a(int i2, int i3) {
    }

    @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.f.b.a.e.c.a.d
    public void a(int i2, int i3, float f2, boolean z) {
        if (f2 >= this.f1204d) {
            setTextColor(this.f1173b);
        } else {
            setTextColor(this.f1174c);
        }
    }

    @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.f.b.a.e.c.a.d
    public void b(int i2, int i3) {
    }

    @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.f.b.a.e.c.a.d
    public void b(int i2, int i3, float f2, boolean z) {
        if (f2 >= this.f1204d) {
            setTextColor(this.f1174c);
        } else {
            setTextColor(this.f1173b);
        }
    }

    public float getChangePercent() {
        return this.f1204d;
    }

    public void setChangePercent(float f2) {
        this.f1204d = f2;
    }
}
