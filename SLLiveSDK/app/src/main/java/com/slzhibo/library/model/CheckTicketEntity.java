package com.slzhibo.library.model;

import android.text.TextUtils;
import com.slzhibo.library.utils.UserInfoManager;

public class CheckTicketEntity {
    public String anchorAppId;
    public String avatar = "";
    public String chargeType;
    public String historyLiveEvaluation = "";
    public String isPrivateAnchor;
    public String liveCoverUrl = "";
    public String liveStatus = "";
    public String needBuyTicket;
    public String payLiveCount = "";
    public String predictTicketEnd;
    public String privateAnchorPrice;
    public String pullStreamUrl = "";
    public String startTotalTime = "";
    public String ticketPrice;

    public boolean isNeedBuyTicket() {
        return TextUtils.equals("1", this.needBuyTicket);
    }

    public String getLiveCoverUrl() {
        return TextUtils.isEmpty(this.liveCoverUrl) ? this.avatar : this.liveCoverUrl;
    }

    public String getPayLivePrice() {
        if (TextUtils.equals(this.chargeType, "1") || isTimePayLive()) {
            return this.ticketPrice;
        }
        if (isPrivateAnchorByAppId()) {
            return this.privateAnchorPrice;
        }
        return "0";
    }

    public boolean isTimePayLive() {
        return TextUtils.equals(this.chargeType, "2");
    }

    public boolean isPrivateAnchorByAppId() {
        return TextUtils.equals(this.isPrivateAnchor, "1") && !TextUtils.equals(this.anchorAppId, UserInfoManager.getInstance().getAppId());
    }
}
