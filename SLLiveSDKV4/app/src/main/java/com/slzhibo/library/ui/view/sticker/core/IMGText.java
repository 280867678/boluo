package com.slzhibo.library.ui.view.sticker.core;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public class IMGText {
    private int color;
    private String text;

    public IMGText(String str, int i) {
        this.color = -1;
        this.text = str;
        this.color = i;
    }

    public String getText() {
        return this.text;
    }

    public int getColor() {
        return this.color;
    }

    public boolean isEmpty() {
        return TextUtils.isEmpty(this.text);
    }

    public String toString() {
        return "IMGText{text='" + this.text + "', color=" + this.color + '}';
    }
}
