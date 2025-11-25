package com.example.boluouitest2zhibo.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public class WebViewUtil {
    /* renamed from: a */
    public static void m9087a(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        context.startActivity(intent);
    }
}
