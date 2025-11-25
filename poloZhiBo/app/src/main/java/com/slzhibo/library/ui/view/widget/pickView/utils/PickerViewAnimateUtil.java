package com.slzhibo.library.ui.view.widget.pickView.utils;

import com.slzhibo.library.R$anim;

/* loaded from: classes3.dex */
public class PickerViewAnimateUtil {
    public static int getAnimationResource(int i, boolean z) {
        if (i != 80) {
            return -1;
        }
        return z ? R$anim.base_pickerview_slide_in_bottom : R$anim.base_pickerview_slide_out_bottom;
    }
}
