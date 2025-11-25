package com.slzhibo.library.service;

import android.app.IntentService;
import android.content.Intent;
//import android.support.annotation.Nullable;
import androidx.annotation.Nullable;

import com.slzhibo.library.utils.ConstantUtils;

public class KickDialogService extends IntentService {
    public KickDialogService() {
        super("KickDialogService");
    }

    /* access modifiers changed from: protected */
    public void onHandleIntent(@Nullable Intent intent) {
        try {
            Thread.sleep(500);
            Intent intent2 = new Intent(ConstantUtils.LIVE_KICK_OUT_ACTION);
            intent2.putExtra(ConstantUtils.RESULT_ITEM, intent.getStringExtra(ConstantUtils.RESULT_ITEM));
            sendBroadcast(intent2);
        } catch (InterruptedException e) {
            e.printStackTrace();
            Thread.currentThread().interrupt();
        }
    }
}
