package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* loaded from: classes2.dex */
public class CustomVerticalViewPager extends VerticalViewPager {
    public boolean j0 = true;
    public boolean k0 = false;

    public CustomVerticalViewPager(Context context) {
        super(context);
    }

    @Override // com.slzhibo.library.ui.view.widget.VerticalViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.k0 && this.j0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.slzhibo.library.ui.view.widget.VerticalViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.j0 && super.onTouchEvent(motionEvent);
    }

    public void setScroll(boolean z) {
        this.j0 = z;
    }

    public CustomVerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
