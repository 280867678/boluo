package com.slzhibo.library.model;

import android.text.TextUtils;

public class PKConfigEntity {
    public String pkAccept;
    public String pkLevelLimit;

    public boolean isPkAccept() {
        return TextUtils.equals("1", this.pkAccept);
    }
}
