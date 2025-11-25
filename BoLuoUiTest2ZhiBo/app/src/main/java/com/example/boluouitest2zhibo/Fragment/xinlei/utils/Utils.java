package com.example.boluouitest2zhibo.Fragment.xinlei.utils;

//package com.seven.movie.commonsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.alibaba.android.arouter.launcher.ARouter;
//import com.blankj.utilcode.util.ToastUtils;
//import com.common.use.util.ToastUtils;
//import com.jess.arms.utils.PermissionUtil;
//import java.util.List;

/* loaded from: classes10.dex */
public class Utils {
    private Utils() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static void navigation(String str) {
        ARouter.getInstance().build(str).navigation();
    }

    public static void navigation(Context context, String str) {
        ARouter.getInstance().build(str).navigation(context);
    }

    public static void navigation(Context context, String str, Bundle bundle) {
        ARouter.getInstance().build(str).with(bundle).navigation(context);
    }

    public static void navigation(Activity activity, String str, Bundle bundle, int i) {
        ARouter.getInstance().build(str).with(bundle).navigation(activity, i);
    }

//    public static void navigation(final Context context, final String str, final Bundle bundle, String... strArr) {
//        PermissionUtil.requestPermission(context, new PermissionUtil.RequestPermission() { // from class: com.seven.movie.commonsdk.utils.Utils.1
//            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
//            public void onRequestPermissionSuccess() {
//                ARouter.getInstance().build(str).with(bundle).navigation(context);
//            }
//
//            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
//            public void onRequestPermissionFailure(List<String> list) {
//                ToastUtils.showShort("请开启对应权限");
//            }
//        }, strArr);
//    }
}

