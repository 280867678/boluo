package com.slzhibo.library.ui.view.widget.tagview;

import android.graphics.Color;

/* loaded from: classes3.dex */
public class ColorFactory {
    public static final int SHARP666666 = Color.parseColor("#FF666666");
    public static final int SHARP727272 = Color.parseColor("#FF727272");
    private static final String[] COLORS = {"F44336", "03A9F4", "FFC107", "FF9800", "FFEB3B", "CDDC39", "2196F3", "3F51B5", "8BC34A", "9E9E9E", "673AB7", "009688", "00BCD4"};

    /* loaded from: classes3.dex */
    public enum PURE_COLOR {
        CYAN,
        TEAL
    }

    public static int[] onRandomBuild() {
        int random = (int) (Math.random() * COLORS.length);
        int parseColor = Color.parseColor("#33" + COLORS[random]);
        return new int[]{parseColor, Color.parseColor("#88" + COLORS[random]), SHARP666666, SHARP727272};
    }

    public static int[] onPureBuild(PURE_COLOR pure_color) {
        String str = pure_color == PURE_COLOR.CYAN ? "00BCD4" : "009688";
        int parseColor = Color.parseColor("#33" + str);
        return new int[]{parseColor, Color.parseColor("#88" + str), SHARP727272, SHARP666666};
    }
}
