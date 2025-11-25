package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import com.blankj.utilcode.util.ToastUtils;

//import com.jess.arms.integration.AppManager;

/* loaded from: classes10.dex */
public class ShowToast {
    private static boolean isShowTip = true;

    public static void showShort(CharSequence charSequence) {
        if (isShowTip) {
            ToastUtils.showShort(charSequence.toString(), AppManager.getAppManager().getApp());
        }
    }

    public static void showLong(CharSequence charSequence) {
        if (isShowTip) {
            ToastUtils.showLong(charSequence);
        }
    }

    public static void disableShowTip() {
        isShowTip = false;
    }

    public static void enableShowTip() {
        isShowTip = true;
    }
}

