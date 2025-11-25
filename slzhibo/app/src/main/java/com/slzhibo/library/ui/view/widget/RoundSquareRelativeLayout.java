package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes11.dex */
public class RoundSquareRelativeLayout extends RoundRelativeLayout {
    public RoundSquareRelativeLayout(Context context) {
        this(context, null);
    }

    public RoundSquareRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundSquareRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.RoundRelativeLayout, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i);
    }
}
