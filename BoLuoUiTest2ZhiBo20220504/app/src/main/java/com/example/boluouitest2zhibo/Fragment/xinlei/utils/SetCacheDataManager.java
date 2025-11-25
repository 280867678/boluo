package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;


public final class SetCacheDataManager {
    @NotNull
    public static final String PAY_PASSWORD_SET = "pay_password_set";
    @NotNull
    public static final String PAY_PASSWORD_SET_TIME = "pay_password_set_time";
    public static final SetCacheDataManager INSTANCE = new SetCacheDataManager();
    @NotNull
    private static String[] qualityDatas = {"标清", "高清", "超清", "蓝光", "取消"};

    private SetCacheDataManager() {
    }

    @NotNull
    public final String[] getQualityDatas() {
        return qualityDatas;
    }

    public final void setQualityDatas(@NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        qualityDatas = strArr;
    }

//    public final int getLineSelectPosition(@Nullable List<PlayerUserLine> list) {
//        if (list == null || list.isEmpty()) {
//            return 0;
//        }
//        int size = list.size();
//        for (int i = 0; i < size; i++) {
//            if (list.get(i).getItemSelect()) {
//                return i;
//            }
//        }
//        return 0;
//    }
//
//    @NotNull
//    public final String[] getLineDatas(@NotNull List<PlayerUserLine> datas) {
//        String str;
//        Intrinsics.checkNotNullParameter(datas, "datas");
//        ArrayList arrayList = new ArrayList();
//        int size = datas.size();
//        for (int i = 0; i < size; i++) {
//            PlayerUserLine playerUserLine = datas.get(i);
//            if (playerUserLine == null || (str = playerUserLine.getItemName()) == null) {
//                str = "";
//            }
//            arrayList.add(str);
//        }
//        arrayList.add("取消");
//        Object[] array = arrayList.toArray(new String[0]);
//        if (array != null) {
//            return (String[]) array;
//        }
//        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
//    }
//
//    @NotNull
//    public final String getLineSelectData(@NotNull List<PlayerUserLine> datas) {
//        String itemName;
//        Intrinsics.checkNotNullParameter(datas, "datas");
//        if (datas.isEmpty()) {
//            return "普通";
//        }
//        int size = datas.size();
//        for (int i = 0; i < size; i++) {
//            PlayerUserLine playerUserLine = datas.get(i);
//            if (playerUserLine != null && playerUserLine.getItemSelect()) {
//                PlayerUserLine playerUserLine2 = datas.get(i);
//                return (playerUserLine2 == null || (itemName = playerUserLine2.getItemName()) == null) ? "普通" : itemName;
//            }
//        }
//        return "普通";
//    }

    public final void saveSetPassword(boolean z) {
        SessionManager.getDefault().putCommonCache(PAY_PASSWORD_SET_TIME, System.currentTimeMillis());
        SessionManager.getDefault().putCommonCache(PAY_PASSWORD_SET, z);
    }

    public final boolean getIsSetPassword() {
        return SessionManager.getDefault().getCommonBoolCache(PAY_PASSWORD_SET, false) && System.currentTimeMillis() - SessionManager.getDefault().getCommonLongCache(PAY_PASSWORD_SET_TIME) < ((long) 43200000);
    }

    public final void clearSetPassword() {
        SessionManager.getDefault().clearCommonKey(PAY_PASSWORD_SET);
        SessionManager.getDefault().clearCommonKey(PAY_PASSWORD_SET_TIME);
    }
}

