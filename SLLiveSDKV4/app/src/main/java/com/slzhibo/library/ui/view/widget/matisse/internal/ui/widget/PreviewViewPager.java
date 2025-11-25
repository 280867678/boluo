package com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.content.Context;
import androidx.core.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch;

/* loaded from: classes3.dex */
public class PreviewViewPager extends ViewPager {
    public PreviewViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.view.ViewPager
    public boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        if (view instanceof ImageViewTouch) {
            return ((ImageViewTouch) view).canScroll(i) || super.canScroll(view, z, i, i2, i3);
        }
        return super.canScroll(view, z, i, i2, i3);
    }
}
