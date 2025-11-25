package com.slzhibo.library.ui.interfaces;

import com.slzhibo.library.model.GiftDownloadItemEntity;

/* loaded from: classes10.dex */
public interface OnHdLotteryCallback {
    void onBackLotteryVerifyListener();

    void onFloatingWindowClickListener();

    void onFloatingWindowCloseListener();

    void onJoinLotteryListener(GiftDownloadItemEntity giftDownloadItemEntity, String str);

    void onLotteryEndListener();

    void onOpenLotteryListener();

    void onOpenLotterySuccess(String str, String str2, String str3);

    void onStartLotteryVerifySuccess(String str);
}
