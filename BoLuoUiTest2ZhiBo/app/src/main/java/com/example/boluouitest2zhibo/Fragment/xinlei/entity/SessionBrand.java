package com.example.boluouitest2zhibo.Fragment.xinlei.entity;



import android.text.TextUtils;

import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;

import java.util.List;

/* loaded from: classes10.dex */
public class SessionBrand {
    private String actField;
    private String agentDoc;
    private int askVideoMaxPrice;
    private int askVideoMinPrice;
    private String commentMarquee;
    private List<String> gameMarqueeMsg;
    private Boolean giveDepositVipSwitch;
    private String h5DownUrl;
    private String h5Url;
    private String hotSearchKeyWordUrl;

    /* renamed from: id */
    private int f1912id;
    private String logo;
    private String name;
    private int nonVipDays;
    private String payChatUrl;
    private String promotionWordsConfigContent;
    private String ptUrl;
    private Boolean showRank;
    private boolean videoUpFlag;
    private int vipDays;
    private String vipRights;
    private int vodType;
    private boolean walletPasswordSwitch;
    private String watermark;
    private String webUpVideoDomain;

    public boolean isWalletPasswordSwitch() {
        return this.walletPasswordSwitch;
    }

    public void setWalletPasswordSwitch(boolean z) {
        this.walletPasswordSwitch = z;
    }

    public int getAskVideoMaxPrice() {
        return this.askVideoMaxPrice / 100;
    }

    public void setAskVideoMaxPrice(int i) {
        this.askVideoMaxPrice = i;
    }

    public int getAskVideoMinPrice() {
        return this.askVideoMinPrice / 100;
    }

    public void setAskVideoMinPrice(int i) {
        this.askVideoMinPrice = i;
    }

    public Boolean getShowRank() {
        return this.showRank;
    }

    public void setShowRank(Boolean bool) {
        this.showRank = bool;
    }

    public void setVideoUpFlag(boolean z) {
        this.videoUpFlag = z;
    }

    public boolean isVideoUpFlag() {
        return this.videoUpFlag;
    }

    public String getHotSearchKeyWordUrl() {
        return SessionManager.getDefault().getImgHost(this.hotSearchKeyWordUrl);
    }

    public String getHotSearchKeyWordPath() {
        return this.hotSearchKeyWordUrl;
    }

    public void setHotSearchKeyWordUrl(String str) {
        this.hotSearchKeyWordUrl = str;
    }

    public String getVipRights() {
        return this.vipRights;
    }

    public void setVipRights(String str) {
        this.vipRights = str;
    }

    public String getActField() {
        return this.actField;
    }

    public void setActField(String str) {
        this.actField = str;
    }

    public Boolean getGiveDepositVipSwitch() {
        return this.giveDepositVipSwitch;
    }

    public void setGiveDepositVipSwitch(Boolean bool) {
        this.giveDepositVipSwitch = bool;
    }

    public List<String> getGameMarqueeMsg() {
        return this.gameMarqueeMsg;
    }

    public void setGameMarqueeMsg(List<String> list) {
        this.gameMarqueeMsg = list;
    }

    public String getWebUpVideoDomain() {
        return this.webUpVideoDomain;
    }

    public void setWebUpVideoDomain(String str) {
        this.webUpVideoDomain = str;
    }

    public int getNonVipDays() {
        return this.nonVipDays;
    }

    public void setNonVipDays(int i) {
        this.nonVipDays = i;
    }

    public int getVipDays() {
        return this.vipDays;
    }

    public int getTotalDays() {
        return this.vipDays + this.nonVipDays;
    }

    public void setVipDays(int i) {
        this.vipDays = i;
    }

    public String getAgentDoc() {
        return this.agentDoc;
    }

    public void setAgentDoc(String str) {
        this.agentDoc = str;
    }

    public int getId() {
        return this.f1912id;
    }

    public void setId(int i) {
        this.f1912id = i;
    }

    public SessionBrand() {
    }

    public SessionBrand(String str, String str2, String str3, String str4, String str5, String str6) {
        this.h5Url = str;
        this.logo = str2;
        this.name = str3;
        this.ptUrl = str4;
        this.watermark = str5;
        this.payChatUrl = str6;
    }

    public String getH5Url() {
        if (TextUtils.isEmpty(this.h5Url)) {
            return "";
        }
        if (this.h5Url.startsWith("http") || this.h5Url.startsWith("https")) {
            return this.h5Url;
        }
        return "http://" + this.h5Url;
    }

    public String getPayChatUrl() {
        return !TextUtils.isEmpty(this.payChatUrl) ? this.payChatUrl : "";
    }

    public String getH5DownUrl() {
        if (TextUtils.isEmpty(this.h5DownUrl)) {
            return "";
        }
        if (this.h5DownUrl.startsWith("http") || this.h5DownUrl.startsWith("https")) {
            return this.h5DownUrl;
        }
        return "http://" + this.h5DownUrl;
    }

    public void setH5DownUrl(String str) {
        this.h5DownUrl = str;
    }

    public void setPayChatUrl(String str) {
        this.payChatUrl = str;
    }

    public void setH5Url(String str) {
        this.h5Url = str;
    }

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public String getName() {
        return StringUtils.emptyString(this.name);
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getPtUrl() {
        return !TextUtils.isEmpty(this.ptUrl) ? this.ptUrl : "";
    }

    public void setPtUrl(String str) {
        this.ptUrl = str;
    }

    public String getWatermark() {
        return this.watermark;
    }

    public void setWatermark(String str) {
        this.watermark = str;
    }

    public String getPromotionWordsConfigContent() {
        return this.promotionWordsConfigContent;
    }

    public void setPromotionWordsConfigContent(String str) {
        this.promotionWordsConfigContent = str;
    }

    public int getVodType() {
        return this.vodType;
    }

    public void setVodType(int i) {
        this.vodType = i;
    }

    public String getCommentMarquee() {
        return this.commentMarquee;
    }

    public void setCommentMarquee(String str) {
        this.commentMarquee = str;
    }
}

