package com.slzhibo.library.ui.view.divider.decoration;

import android.content.Context;
import com.blankj.utilcode.util.ConvertUtils;

/* loaded from: classes11.dex */
public class Dp2Px {
    private Dp2Px() {
        throw new UnsupportedOperationException("cannot be instantiated");
    }

    public static int convert(Context context, float f) {
        return ConvertUtils.dp2px(f);
    }
}
