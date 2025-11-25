package com.slzhibo.library.utils.live.vod.widget;

import android.view.View;
import android.widget.MediaController;

/* loaded from: classes12.dex */
public interface IMediaController {
    void hide();

    boolean isShowing();

    void setAnchorView(View view);

    void setEnabled(boolean z);

    void setMediaPlayer(MediaController.MediaPlayerControl mediaPlayerControl);

    void show();

    void show(int i);

    void showOnce(View view);
}
