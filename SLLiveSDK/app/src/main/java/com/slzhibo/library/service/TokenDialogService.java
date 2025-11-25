package com.slzhibo.library.service;

import android.app.IntentService;
import android.content.Intent;
//import android.support.annotation.Nullable;
import androidx.annotation.Nullable;

import com.slzhibo.library.utils.ConstantUtils;

public class TokenDialogService extends IntentService {
    public TokenDialogService() {
        super("TokenDialogService");
    }

    /* access modifiers changed from: protected */
    public void onHandleIntent(@Nullable Intent intent) {
        try {
            Thread.sleep(500);
            sendBroadcast(new Intent(ConstantUtils.LIVE_TOKEN_INVALID_ACTION));
        } catch (InterruptedException e) {
            e.printStackTrace();
            Thread.currentThread().interrupt();
        }
    }
}
