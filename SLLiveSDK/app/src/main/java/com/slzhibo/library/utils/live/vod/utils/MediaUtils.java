package com.slzhibo.library.utils.live.vod.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;

public class MediaUtils {
    private MediaUtils() {
        throw new UnsupportedOperationException("cannot be instantiated");
    }

    /* JADX WARNING: Removed duplicated region for block: B:4:0x0016 A[RETURN, SYNTHETIC] */
    @TargetApi(8)
    public static boolean muteAudioFocus(Context context, boolean z) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (z) {
            return audioManager.requestAudioFocus(null, 3, 2) == 1;
        } else return audioManager.abandonAudioFocus(null) == 1;
    }
}
