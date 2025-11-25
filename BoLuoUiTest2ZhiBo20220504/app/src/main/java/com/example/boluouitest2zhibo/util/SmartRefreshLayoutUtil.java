package com.example.boluouitest2zhibo.util;

import android.content.Context;

import com.example.boluouitest2zhibo.R;
import com.scwang.smartrefresh.layout.header.ClassicsHeader;

public class SmartRefreshLayoutUtil {


    /* renamed from: c */
    public static ClassicsHeader m9578c(Context context) {
        return m9580a(context, R.mipmap.icon_down_arrow_white, R.color.white, R.color.transparent);
    }

    /* renamed from: a */
    public static ClassicsHeader m9580a(Context context, int i, int i2, int i3) {
        ClassicsHeader classicsHeader = new ClassicsHeader(context);
//        classicsHeader.m18494b(i);
//        classicsHeader.mo18496a(context.getResources().getColor(i2));
        classicsHeader.setBackgroundColor(context.getResources().getColor(i3));
//        classicsHeader.m18503a(true);
//        classicsHeader.m18493c(12.0f);
//        classicsHeader.m18502d(11.0f);
//        classicsHeader.m18497a(15.0f);
//        classicsHeader.m18495b(15.0f);
        return classicsHeader;
    }



}
