package com.slzhibo.library.ui.view.sticker.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public class IMGStickerContainer extends ViewGroup {
    public IMGStickerContainer(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        View childAt;
        if (getChildCount() == 1 && (childAt = getChildAt(0)) != null) {
            int i6 = i2 + i4;
            int i7 = i3 + i5;
            childAt.layout(i6 >> (1 - (childAt.getMeasuredWidth() >> 1)), i7 >> (1 - (childAt.getMeasuredHeight() >> 1)), i6 >> ((childAt.getMeasuredWidth() >> 1) + 1), i7 >> ((childAt.getMeasuredHeight() >> 1) + 1));
        }
    }
}
