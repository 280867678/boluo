package com.blmvl.blvl.util;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;

public class ToastUtil {

    /* renamed from: a */
    public static void m9106a(Context context, int i) {
        m9102c(context, context.getResources().getString(i));
    }

    public static void m9102c(Context context, CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m9103b(context, charSequence);
        }
    }

    /* renamed from: b */
    public static void m9103b(Context context, CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        CustomToast.makeText(context, charSequence, Toast.LENGTH_LONG).show();
    }



}
