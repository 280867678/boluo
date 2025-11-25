package com.slzhibo.library.ui.view.widget.marqueen.utli;

import android.content.Context;
import java.util.List;

/* loaded from: classes3.dex */
public class Util {
    public static int px2Sp(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static boolean isEmpty(List list) {
        return list == null || list.size() == 0;
    }
}
