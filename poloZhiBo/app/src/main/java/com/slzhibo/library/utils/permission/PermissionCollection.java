package com.slzhibo.library.utils.permission;

import android.os.Build;
import androidx.core.app.Fragment;
import androidx.core.app.FragmentActivity;
import com.slzhibo.library.utils.permission.request.PermissionBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes3.dex */
public class PermissionCollection {
    private FragmentActivity activity;
    private Fragment fragment;

    public PermissionCollection(FragmentActivity fragmentActivity) {
        this.activity = fragmentActivity;
    }

    public PermissionBuilder permissions(String... strArr) {
        return permissions(new ArrayList(Arrays.asList(strArr)));
    }

    public PermissionBuilder permissions(List<String> list) {
        boolean z;
        int i;
        HashSet hashSet = new HashSet(list);
        HashSet hashSet2 = new HashSet();
        if (hashSet.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
            int i2 = Build.VERSION.SDK_INT;
            Fragment fragment = this.fragment;
            if (fragment == null || fragment.getContext() == null) {
                i = this.activity.getApplicationInfo().targetSdkVersion;
            } else {
                i = this.fragment.getContext().getApplicationInfo().targetSdkVersion;
            }
            if (i2 >= 30 && i >= 30) {
                hashSet.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                z = true;
                return new PermissionBuilder(this.activity, this.fragment, hashSet, z, hashSet2);
            } else if (i2 < 29) {
                hashSet.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                hashSet2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }
        }
        z = false;
        return new PermissionBuilder(this.activity, this.fragment, hashSet, z, hashSet2);
    }
}
