package com.slzhibo.library.ui.view.widget.pickView.utils;

import com.slzhibo.library.R;

/* loaded from: classes11.dex */
public class PickerViewAnimateUtil {
    private static final int INVALID = -1;

    public static int getAnimationResource(int i, boolean z) {
        if (i != 80) {
            return -1;
        }
        return z ? R.anim.base_pickerview_slide_in_bottom : R.anim.base_pickerview_slide_out_bottom;
    }
}
