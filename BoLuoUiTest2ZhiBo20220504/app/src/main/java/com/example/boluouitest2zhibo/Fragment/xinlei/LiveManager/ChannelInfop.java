package com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager;



import android.text.TextUtils;

import com.example.boluouitest2zhibo.Fragment.xinlei.bean.AppletsBean;
import com.example.boluouitest2zhibo.Fragment.xinlei.bean.NavBean;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;

import java.util.List;

/* loaded from: classes10.dex */
public class ChannelInfop {
    public static final String CODE_LOU_FENG = "10000";
    public static final int SHOW_CENTER_BTN_CREATOR = 3;
    public static final int SHOW_CENTER_BTN_GAME = 1;
    public static final int SHOW_CENTER_BTN_NO = 0;
    public static final int SHOW_CENTER_BTN_PROMOTION = 2;
    public static final int SHOW_HOME_GAME = 3;
    public static final int SHOW_HOME_HOME = 1;
    public static final int SHOW_HOME_LITTLE_VIDEO = 4;
    public static final int SHOW_HOME_LIVE = 2;
    private int advChannel;
    private String agentCustomerAppletAlias;
    private String agentPayAppletAlias;
    private String agentPayControl;
//    private HotfixPatch androidPatch;
    private String appletAppID;
    private String appletAppKey;
    private String appletDomain;
    private int audit;
    private String bagDownloadUrl;
    private String bagVersion;
    private int banScreenshot;
    private int bottomFunction;
    private NavBean bottomProgramVo;
    private int branchChannelId;
    private String cdnKey;
    private String desc;
    private String descRich;
    private String downPotatoAndroid;
    private String downPotatoIos;
    private int invitationWatchMax;
    private String ipfsDomain;
    private String ipfsToken;
    private boolean isFetchData;
    private int isLiveToll;
    private int isOpenAgent;
    private int isOpenCustomGame;
    private int isOpenGamecenter;
    private int isOpenLive;
    private boolean isOpenUpdateWebsite;
    private int isSwitchMode;
    private int isUpdate;
    private boolean isUploadSwitch;
    private String liveApiDomain;
    private String liveDownloadDomain;
    private String liveUploadDomain;
    private int loufengSwitch;
    private String merchantId;
    private String merchantToken;
    private boolean onlyVipComment;
    private boolean openDebug;
    private int paySwitch;
    private String privilegePT;
//    private PrivilegeToadConfig privilegeToadConfigVo;
    private String proxyCustomerUrl;
    private String reportDomain;
//    private RewardConfigp rewardConfigVo;
    private int showPlayNum;
    private int streamAdSpacing;
    private List<AppletsBean> thirdPayApplet;
    private String toadAgentDomain;
    private String toadAgentImDomain;
    private String toadApiKey;
    private String toadAppFlag;
//    private JcConfigp toadFeedbackConfig;
//    private JcConfigp toadPushCusConfig;
    private String toadSecretKey;
    private String uploadDomain;
    private int walletPaySwitch;
    private int withdrawPaySwitch;
    private int isAdult = 1;
    private int showHome = 2;

//    public HotfixPatch getAndroidPatch() {
//        return this.androidPatch;
//    }
//
//    public void setAndroidPatch(HotfixPatch hotfixPatch) {
//        this.androidPatch = hotfixPatch;
//    }

    public boolean isOpenDebug() {
        return this.openDebug;
    }

    public void setOpenDebug(boolean z) {
        this.openDebug = z;
    }

    public String getCdnKey() {
        return this.cdnKey;
    }

    public void setCdnKey(String str) {
        this.cdnKey = str;
    }

    public int getWalletPaySwitch() {
        return this.walletPaySwitch;
    }

    public void setWalletPaySwitch(int i) {
        this.walletPaySwitch = i;
    }

    public int getWithdrawPaySwitch() {
        return this.withdrawPaySwitch;
    }

    public void setWithdrawPaySwitch(int i) {
        this.withdrawPaySwitch = i;
    }

//    public RewardConfigp getRewardConfigVo() {
//        return this.rewardConfigVo;
//    }
//
//    public void setRewardConfigVo(RewardConfigp rewardConfigp) {
//        this.rewardConfigVo = rewardConfigp;
//    }

    public String getDescRich() {
        return StringUtils.emptyString(this.descRich);
    }

    public void setDescRich(String str) {
        this.descRich = str;
    }

    public boolean disableScreenRecord() {
        return this.banScreenshot == 1;
    }

    public String getRandomPrivilegePT() {
        if (TextUtils.isEmpty(this.privilegePT)) {
            return "";
        }
        String[] split = this.privilegePT.split(",");
        double random = Math.random();
        double length = split.length;
        Double.isNaN(length);
        return split[(int) (random * length)];
    }

//    public boolean isShowDedicatedService() {
//        if (SessionManager.getDefault().getSessionUser().getHasBigCustomer().booleanValue()) {
//            return this.privilegeToadConfigVo != null || !TextUtils.isEmpty(this.privilegePT);
//        }
//        return false;
//    }

//    public PrivilegeToadConfig getPrivilegeToadConfigVo() {
//        return this.privilegeToadConfigVo;
//    }
//
//    public void setPrivilegeToadConfigVo(PrivilegeToadConfig privilegeToadConfig) {
//        this.privilegeToadConfigVo = privilegeToadConfig;
//    }

    public String getPrivilegePT() {
        return this.privilegePT;
    }

    public void setPrivilegePT(String str) {
        this.privilegePT = str;
    }

    public List<AppletsBean> getThirdPayApplet() {
        return this.thirdPayApplet;
    }

    public void setThirdPayApplet(List<AppletsBean> list) {
        this.thirdPayApplet = list;
    }

    public int getBottomFunction() {
        return this.bottomFunction;
    }

    public void setBottomFunction(int i) {
        this.bottomFunction = i;
    }

    public int getIsOpenGamecenter() {
        return this.isOpenGamecenter;
    }

    public void setIsOpenGamecenter(int i) {
        this.isOpenGamecenter = i;
    }

    public boolean isOpenGamecenter() {
        return this.isOpenGamecenter == 1;
    }

    public String getAgentCustomerAppletAlias() {
        return this.agentCustomerAppletAlias;
    }

    public void setAgentCustomerAppletAlias(String str) {
        this.agentCustomerAppletAlias = str;
    }

    public boolean isOnlyVipComment() {
        return this.onlyVipComment;
    }

    public void setOnlyVipComment(boolean z) {
        this.onlyVipComment = z;
    }

//    public JcConfigp getToadFeedbackConfig() {
//        return this.toadFeedbackConfig;
//    }
//
//    public void setToadFeedbackConfig(JcConfigp jcConfigp) {
//        this.toadFeedbackConfig = jcConfigp;
//    }
//
//    public JcConfigp getToadPushCusConfig() {
//        return this.toadPushCusConfig;
//    }
//
//    public void setToadPushCusConfig(JcConfigp jcConfigp) {
//        this.toadPushCusConfig = jcConfigp;
//    }

    public boolean isUploadSwitch() {
        return this.isUploadSwitch;
    }

    public void setUploadSwitch(boolean z) {
        this.isUploadSwitch = z;
    }

    public String getUploadDomain() {
        return this.uploadDomain;
    }

    public void setUploadDomain(String str) {
        this.uploadDomain = str;
    }

    public String getIpfsDomain() {
        return this.ipfsDomain;
    }

    public void setIpfsDomain(String str) {
        this.ipfsDomain = str;
    }

    public int getShowPlayNum() {
        return this.showPlayNum;
    }

    public void setShowPlayNum(int i) {
        this.showPlayNum = i;
    }

    public int getInvitationWatchMax() {
        return this.invitationWatchMax;
    }

    public void setInvitationWatchMax(int i) {
        this.invitationWatchMax = i;
    }

    public boolean getPaySwitch() {
        return this.paySwitch == 1;
    }

    public void setPaySwitch(int i) {
        this.paySwitch = i;
    }

    public int getStreamAdSpacing() {
        return this.streamAdSpacing;
    }

    public void setStreamAdSpacing(int i) {
        this.streamAdSpacing = i;
    }

    public int getIsAdult() {
        return this.isAdult;
    }

    public void setIsAdult(int i) {
        this.isAdult = i;
    }

    public int getIsSwitchMode() {
        return this.isSwitchMode;
    }

    public void setIsSwitchMode(int i) {
        this.isSwitchMode = i;
    }

    public int getIsLiveToll() {
        return this.isLiveToll;
    }

    public void setIsLiveToll(int i) {
        this.isLiveToll = i;
    }

    public String getLiveApiDomain() {
        return this.liveApiDomain;
    }

    public void setLiveApiDomain(String str) {
        this.liveApiDomain = str;
    }

    public String getLiveDownloadDomain() {
        return this.liveDownloadDomain;
    }

    public void setLiveDownloadDomain(String str) {
        this.liveDownloadDomain = str;
    }

    public String getLiveUploadDomain() {
        return this.liveUploadDomain;
    }

    public void setLiveUploadDomain(String str) {
        this.liveUploadDomain = str;
    }

    public String getIsOpenCustomGame() {
        return this.isOpenCustomGame == 1 ? "1" : "2";
    }

    public void setIsOpenCustomGame(int i) {
        this.isOpenCustomGame = i;
    }

    public String getToadAgentDomain() {
        return this.toadAgentDomain;
    }

    public void setToadAgentDomain(String str) {
        this.toadAgentDomain = str;
    }

    public String getToadAgentImDomain() {
        return this.toadAgentImDomain;
    }

    public void setToadAgentImDomain(String str) {
        this.toadAgentImDomain = str;
    }

    public String getToadApiKey() {
        return this.toadApiKey;
    }

    public void setToadApiKey(String str) {
        this.toadApiKey = str;
    }

    public String getToadAppFlag() {
        return this.toadAppFlag;
    }

    public void setToadAppFlag(String str) {
        this.toadAppFlag = str;
    }

    public String getToadSecretKey() {
        return this.toadSecretKey;
    }

    public void setToadSecretKey(String str) {
        this.toadSecretKey = str;
    }

    public String getAgentPayAppletAlias() {
        return this.agentPayAppletAlias;
    }

    public void setAgentPayAppletAlias(String str) {
        this.agentPayAppletAlias = str;
    }

    public String getAppletAppID() {
        return this.appletAppID;
    }

    public void setAppletAppID(String str) {
        this.appletAppID = str;
    }

    public String getAppletAppKey() {
        return this.appletAppKey;
    }

    public void setAppletAppKey(String str) {
        this.appletAppKey = str;
    }

    public String getAppletDomain() {
        return this.appletDomain;
    }

    public void setAppletDomain(String str) {
        this.appletDomain = str;
    }

    public int getIsOpenAgent() {
        return this.isOpenAgent;
    }

    public void setIsOpenAgent(int i) {
        this.isOpenAgent = i;
    }

    public String getAgentPayControl() {
        return this.agentPayControl;
    }

    public void setAgentPayControl(String str) {
        this.agentPayControl = str;
    }

    public int getAudit() {
        return this.audit;
    }

    public void setAudit(int i) {
        this.audit = i;
    }

    public String getBagDownloadUrl() {
        return this.bagDownloadUrl;
    }

    public void setBagDownloadUrl(String str) {
        this.bagDownloadUrl = str;
    }

    public String getBagVersion() {
        return TextUtils.isEmpty(this.bagVersion) ? "version" : this.bagVersion;
    }

    public void setBagVersion(String str) {
        this.bagVersion = str;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public String getDownPotatoAndroid() {
        return this.downPotatoAndroid;
    }

    public void setDownPotatoAndroid(String str) {
        this.downPotatoAndroid = str;
    }

    public String getDownPotatoIos() {
        return this.downPotatoIos;
    }

    public void setDownPotatoIos(String str) {
        this.downPotatoIos = str;
    }

    public int getIsUpdate() {
        return this.isUpdate;
    }

    public void setIsUpdate(int i) {
        this.isUpdate = i;
    }

    public String getMerchantId() {
        return this.merchantId;
    }

    public void setMerchantId(String str) {
        this.merchantId = str;
    }

    public String getMerchantToken() {
        return this.merchantToken;
    }

    public void setMerchantToken(String str) {
        this.merchantToken = str;
    }

    public String getProxyCustomerUrl() {
        return this.proxyCustomerUrl;
    }

    public void setProxyCustomerUrl(String str) {
        this.proxyCustomerUrl = str;
    }

    public int getIsOpenLive() {
        return this.isOpenLive;
    }

    public void setIsOpenLive(int i) {
        this.isOpenLive = i;
    }

    public int getBranchChannelId() {
        return this.branchChannelId;
    }

    public void setBranchChannelId(int i) {
        this.branchChannelId = i;
    }

    public int getAdvChannel() {
        return this.advChannel;
    }

    public void setAdvChannel(int i) {
        this.advChannel = i;
    }

    public String getIpfsToken() {
        return this.ipfsToken;
    }

    public void setIpfsToken(String str) {
        this.ipfsToken = str;
    }

    public boolean isFetchData() {
        return this.isFetchData;
    }

    public void setFetchData(boolean z) {
        this.isFetchData = z;
    }

    public boolean isOpenUpdateWebsite() {
        return this.isOpenUpdateWebsite;
    }

    public void setOpenUpdateWebsite(boolean z) {
        this.isOpenUpdateWebsite = z;
    }

    public int getShowHome() {
        return this.showHome;
    }

    public void setShowHome(int i) {
        this.showHome = i;
    }

    public boolean isOpenLive() {
        return this.isOpenLive != 0;
    }

    public boolean isForceUpdate() {
        return this.isUpdate == 1;
    }

    public boolean isLoufeng() {
        return this.loufengSwitch == 1;
    }

    public void setLoufeng(int i) {
        this.loufengSwitch = i;
    }

    public int getBanScreenshot() {
        return this.banScreenshot;
    }

    public void setBanScreenshot(int i) {
        this.banScreenshot = i;
    }

    public String getReportDomain() {
        return this.reportDomain;
    }

    public void setReportDomain(String str) {
        this.reportDomain = str;
    }

    public NavBean getBottomProgramVo() {
        return this.bottomProgramVo;
    }

    public void setBottomProgramVo(NavBean navBean) {
        this.bottomProgramVo = navBean;
    }

//    public boolean isUpgrade() {
//        if (StringUtils.isEmpty(this.bagDownloadUrl) || StringUtils.isEmpty(this.bagVersion) || this.isAdult != 1) {
//            return false;
//        }
//        return checkVersion(this.bagVersion, ClientIdentity.getDefault().getVersioinId());
//    }

    public boolean checkVersion(String str, String str2) {
        try {
            String[] split = str.split("\\.");
            String[] split2 = str2.split("\\.");
            int length = split.length >= split2.length ? split2.length : split.length;
            for (int i = 0; i < length; i++) {
                int intValue = Integer.valueOf(split[i]).intValue();
                int intValue2 = Integer.valueOf(split2[i]).intValue();
                if (intValue > intValue2) {
                    return true;
                }
                if (intValue < intValue2) {
                    return false;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public AppletsBean getLouFengBean() {
        List<AppletsBean> list = this.thirdPayApplet;
        if (list == null || list.size() == 0) {
            return new AppletsBean();
        }
        for (int i = 0; i < this.thirdPayApplet.size(); i++) {
            if (CODE_LOU_FENG.equals(StringUtils.emptyString(this.thirdPayApplet.get(i).getCode()))) {
                return this.thirdPayApplet.get(i);
            }
        }
        return new AppletsBean();
    }

    public AppletsBean getThirdBean() {
        List<AppletsBean> list = this.thirdPayApplet;
        if (list == null || list.size() == 0) {
            return new AppletsBean();
        }
        int commonIntegerCache = SessionManager.getDefault().getCommonIntegerCache("third_app_id");
        for (int i = 0; i < this.thirdPayApplet.size(); i++) {
            if (commonIntegerCache == this.thirdPayApplet.get(i).getId()) {
                return this.thirdPayApplet.get(i);
            }
        }
        return new AppletsBean();
    }
}

