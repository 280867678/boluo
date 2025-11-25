package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

/* loaded from: classes2.dex */
public class DrawableTransitionPagerTitleView extends SimplePagerTitleView {
    public DrawableTransitionPagerTitleView(Context context) {
        super(context);
    }

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.t.a.h.f.k.u.e.c.a.d
    public void a(int i2, int i3) {
        super.a(i2, i3);
        setBackground(null);
    }

    @Override // com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, e.t.a.h.f.k.u.e.c.a.d
    public void b(int i2, int i3) {
        super.b(i2, i3);
        setBackground(ContextCompat.getDrawable(getContext(), R$drawable.fq_achieve_shape_bg_wear_center_btn));
    }
}
