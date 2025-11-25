package com.slzhibo.library.utils.live.vod.listener;

import android.view.View;
import android.widget.ImageView;

/* loaded from: classes12.dex */
public interface OnPlayVodListener {
    void onLineUrlError();

    void onProgressChange(int i);

    void onShowThumbnail(ImageView imageView);

    void onSubmitReport(View view, String str);
}
