package com.slzhibo.library.utils.live.vod.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;

/* loaded from: classes2.dex */
public class MediaUtils {
    public MediaUtils() {
        throw new UnsupportedOperationException("cannot be instantiated");
    }

    @TargetApi(8)
    public static boolean muteAudioFocus(Context context, boolean z) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (z) {
            if (audioManager.requestAudioFocus(null, 3, 2) != 1) {
                return false;
            }
        } else if (audioManager.abandonAudioFocus(null) != 1) {
            return false;
        }
        return true;
    }
}
