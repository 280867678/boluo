package com.slzhibo.library.ui.view.widget.magicindicator.buildins;

import android.content.Context;

/* loaded from: classes3.dex */
public final class UIUtil {
    public static int dip2px(Context context, double d) {
        return (int) ((d * context.getResources().getDisplayMetrics().density) + 0.5d);
    }
}
