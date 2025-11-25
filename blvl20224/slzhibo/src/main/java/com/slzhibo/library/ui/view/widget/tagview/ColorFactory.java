package com.slzhibo.library.ui.view.widget.tagview;

import android.graphics.Color;

/* loaded from: classes2.dex */
public class ColorFactory {

    /* renamed from: a  reason: collision with root package name */
    public static final int f5675a = Color.parseColor("#FF666666");

    /* renamed from: b  reason: collision with root package name */
    public static final int f5676b = Color.parseColor("#FF727272");

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f5677c = {"F44336", "03A9F4", "FFC107", "FF9800", "FFEB3B", "CDDC39", "2196F3", "3F51B5", "8BC34A", "9E9E9E", "673AB7", "009688", "00BCD4"};

    /* loaded from: classes2.dex */
    public enum PURE_COLOR {
        CYAN,
        TEAL
    }

    public static int[] a() {
        double random = Math.random();
        double length = f5677c.length;
        Double.isNaN(length);
        int i2 = (int) (random * length);
        return new int[]{Color.parseColor("#33" + f5677c[i2]), Color.parseColor("#88" + f5677c[i2]), f5675a, f5676b};
    }

    public static int[] a(PURE_COLOR pure_color) {
        String str = pure_color == PURE_COLOR.CYAN ? "00BCD4" : "009688";
        int parseColor = Color.parseColor("#33" + str);
        return new int[]{parseColor, Color.parseColor("#88" + str), f5676b, f5675a};
    }
}
