package com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch;

/* loaded from: classes2.dex */
public class PreviewViewPager extends ViewPager {
    public PreviewViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.v4.view.ViewPager
    public boolean canScroll(View view, boolean z, int i2, int i3, int i4) {
        if (view instanceof ImageViewTouch) {
            return ((ImageViewTouch) view).a(i2) || super.canScroll(view, z, i2, i3, i4);
        }
        return super.canScroll(view, z, i2, i3, i4);
    }
}
