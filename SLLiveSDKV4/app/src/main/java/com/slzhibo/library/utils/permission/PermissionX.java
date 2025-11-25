package com.slzhibo.library.utils.permission;

import android.content.Context;
import androidx.core.app.FragmentActivity;
import androidx.core.content.ContextCompat;

/* loaded from: classes3.dex */
public class PermissionX {
    public static PermissionCollection init(FragmentActivity fragmentActivity) {
        return new PermissionCollection(fragmentActivity);
    }

    public static boolean isGranted(Context context, String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }
}
