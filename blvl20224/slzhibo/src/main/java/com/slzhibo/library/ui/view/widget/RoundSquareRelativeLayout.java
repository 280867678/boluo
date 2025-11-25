package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class RoundSquareRelativeLayout extends RoundRelativeLayout {
    public RoundSquareRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // com.slzhibo.library.ui.view.widget.RoundRelativeLayout, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i2);
    }

    public RoundSquareRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundSquareRelativeLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
