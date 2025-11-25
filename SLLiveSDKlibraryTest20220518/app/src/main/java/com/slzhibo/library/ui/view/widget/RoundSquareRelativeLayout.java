package com.slzhibo.library.ui.view.widget;



import android.content.Context;
import android.util.AttributeSet;

/* renamed from: com.slzhibo.library.ui.view.widget.RoundSquareRelativeLayout */
/* loaded from: classes2.dex */
public class RoundSquareRelativeLayout extends RoundRelativeLayout {
    public RoundSquareRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.RoundRelativeLayout, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i);
    }

    public RoundSquareRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundSquareRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

