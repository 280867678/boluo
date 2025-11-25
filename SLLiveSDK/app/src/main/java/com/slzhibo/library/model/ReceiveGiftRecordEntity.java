package com.slzhibo.library.model;

import android.text.TextUtils;

public class ReceiveGiftRecordEntity extends AnchorEntity {
    public String createTime;
    public String description;
    public String liveAdminStatus = "";

    public String getRole() {
        if (TextUtils.equals(this.liveAdminStatus, "1")) {
            return "5";
        }
        return this.role;
    }
}
