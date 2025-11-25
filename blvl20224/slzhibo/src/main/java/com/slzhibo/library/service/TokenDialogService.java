package com.slzhibo.library.service;

import android.app.IntentService;
import android.content.Intent;
import android.support.annotation.Nullable;
import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes2.dex */
public class TokenDialogService extends IntentService {
    public TokenDialogService() {
        super("TokenDialogService");
    }

    @Override // android.app.IntentService
    public void onHandleIntent(@Nullable Intent intent) {
        try {
            Thread.sleep(500L);
            sendBroadcast(new Intent(ConstantUtils.LIVE_TOKEN_INVALID_ACTION));
        } catch (InterruptedException e2) {
            e2.printStackTrace();
            Thread.currentThread().interrupt();
        }
    }
}
