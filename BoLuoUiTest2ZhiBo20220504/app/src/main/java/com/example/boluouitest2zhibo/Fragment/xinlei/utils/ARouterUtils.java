package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import android.content.Context;
import android.os.Bundle;
import com.alibaba.android.arouter.core.LogisticsCenter;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.blankj.utilcode.util.ToastUtils;

import com.jess.arms.utils.PermissionUtil;
import java.util.List;

/* loaded from: classes10.dex */
public class ARouterUtils {
    private ARouterUtils() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static <T> T convertServiceForUri(String str) {
        return (T) ARouter.getInstance().build(str).navigation();
    }

    public static Class convertClazzForUri(String str) {
        Postcard build = ARouter.getInstance().build(str);
        try {
            LogisticsCenter.completion(build);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return build.getDestination();
    }

    public static String convertClazzStrForUri(String str) {
        Class convertClazzForUri = convertClazzForUri(str);
        return convertClazzForUri == null ? "" : convertClazzForUri.getName();
    }

    public static void navigation(String str) {
        ARouter.getInstance().build(str).navigation();
    }

    public static void navigation(String str, Bundle bundle) {
        ARouter.getInstance().build(str).with(bundle).navigation();
    }

    public static void navigation(Context context, String str) {
        ARouter.getInstance().build(str).navigation(context);
    }

    public static void navigation(Context context, String str, Bundle bundle) {
        ARouter.getInstance().build(str).with(bundle).navigation(context);
    }

    public static void navigation(final Context context, final String str, final Bundle bundle, String... strArr) {
//        PermissionUtil.requestPermission(context, new PermissionUtil.RequestPermission() { // from class: com.seven.movie.commonservice.utils.ARouterUtils.1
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
        ToastUtils.showShort("请开启对应权限ArouterUtil 68");
    }
}

