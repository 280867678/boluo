package com.slzhibo.library.model;

import android.text.TextUtils;
import com.slzhibo.library.utils.UserInfoManager;

public class LeftAnimEntity {
    public String avatar;
    public String guardType = "0";
    public int leftAnimType;
    public int nobilityType = -1;
    public String tips;
    public String userId;
    public String userName = "";

    public boolean isLocalAnim() {
        return TextUtils.equals(this.userId, UserInfoManager.getInstance().getUserId());
    }
}
