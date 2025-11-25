package com.slzhibo.library.ui.view.divider.decoration;

import android.content.Context;
import com.blankj.utilcode.util.ConvertUtils;

public class Dp2Px {
    public static int convert(Context context, float f) {
        return ConvertUtils.dp2px(f);
    }
}
