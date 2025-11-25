package com.slzhibo.library.ui.view.divider.decoration;

import android.support.annotation.ColorInt;

/* loaded from: classes3.dex */
public class Y_SideLine {
    public int color;
    public float endPaddingDp;
    public boolean isHave;
    public float startPaddingDp;
    public float widthDp;

    public Y_SideLine(boolean z, @ColorInt int i, float f, float f2, float f3) {
        this.isHave = false;
        this.isHave = z;
        this.color = i;
        this.widthDp = f;
        this.startPaddingDp = f2;
        this.endPaddingDp = f3;
    }

    public float getStartPaddingDp() {
        return this.startPaddingDp;
    }

    public float getEndPaddingDp() {
        return this.endPaddingDp;
    }

    public boolean isHave() {
        return this.isHave;
    }

    public int getColor() {
        return this.color;
    }

    public float getWidthDp() {
        return this.widthDp;
    }
}
