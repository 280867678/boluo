package com.tomato.ijk.media.player.misc;

/* loaded from: classes3.dex */
public interface IMediaFormat {
    String KEY_HEIGHT = "height";
    String KEY_MIME = "mime";
    String KEY_WIDTH = "width";

    int getInteger(String str);

    String getString(String str);
}
