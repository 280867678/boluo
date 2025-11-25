package com.slzhibo.library.utils.live.vod.listener;

import android.view.View;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public interface OnPlayVodListener {
    void onLineUrlError();

    void onProgressChange(int i2);

    void onShowThumbnail(ImageView imageView);

    void onSubmitReport(View view, String str);
}
