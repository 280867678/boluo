package com.example.boluouitest2zhibo.util;

import android.content.Context;

import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;

public class ScreenUtil {


    /* renamed from: b */
    public static int m9202b(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: d */
    public static int m9200d(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
    }

}
