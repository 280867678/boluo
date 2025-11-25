package com.example.boluouitest2zhibo.Fragment.xinlei.entity;



import android.annotation.SuppressLint;


import com.example.boluouitest2zhibo.Fragment.xinlei.utils.AppManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.UCodeUtil;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class SessionSysConfig {
    private String adJson;
    private long adLastTime;
    private Map<String, List<String>> addressMap;
    private String agentApiDomain;
    private String agentMerchantId;
    private String agentMerchantToken;
    private double allTotalSettlement;
    private String apiUrl;
    private long appletsTime;
    private double balance;
    private int baseTimesMoney;
    private String blockChainWalletAndroid;
    private String blockChainWhiteUrl;
    private int brandId;
    private String coin;
    private String coinIconUrl;
    private long diffLocalTimeAndServerTime;
    private String domainStr;
    private long feedBackLastTime;
    private boolean groupPayType;
    private String imgHost;
    private boolean isClearCache;
    private boolean isLiveOpen;
    private long lastDomainTime;
    private String lastLiveOrder;
    private String lastVipOrder;
    private float levelRateFive;
    private float levelRateFour;
    private float levelRateOne;
    private float levelRateThree;
    private float levelRateTotal;
    private float levelRateTwo;
    private String mOTCTAppId;
    private String mOTCTtoken;
    private int maxExchangeMoney;
    private int minExchangeMoney;
    private int modifyPayPasswordStatus;
    private String openInstallData;
    private double payFee;
    private long personalGenderTime;
    private long popLastTime;
    private long prmotionLastShowTime;
    private String proIncomeAddress;
    private int promotionNumber;
    private String promotionPlatformUrl;
    private int showIndex;
    private long systemLastTime;
    private long topLastTime;
    private long universalPromotionTime;
    private long userMessageLastTime;
    private double userSettlement;
    private String videoHost;
    private String uuid = "";
    private int alipaySwitch = 1;
    private int bankSwitch = 1;
    private boolean isFirstApp = true;
    private int collectType = -1;

    public long getPersonalGenderTime() {
        return this.personalGenderTime;
    }

    public void setPersonalGenderTime(long j) {
        this.personalGenderTime = j;
    }

    public long getUniversalPromotionTime() {
        return this.universalPromotionTime;
    }

    public void setUniversalPromotionTime(long j) {
        this.universalPromotionTime = j;
    }

    public long getAppletsTime() {
        return this.appletsTime;
    }

    public void setAppletsTime(long j) {
        this.appletsTime = j;
    }

    public long getAdLastTime() {
        return this.adLastTime;
    }

    public void setAdLastTime(long j) {
        this.adLastTime = j;
    }

    public double getUserSettlement() {
        return this.userSettlement;
    }

    public void setUserSettlement(double d) {
        this.userSettlement = d;
    }

    public String getProIncomeAddress() {
        return this.proIncomeAddress;
    }

    public void setProIncomeAddress(String str) {
        this.proIncomeAddress = str;
    }

    public boolean isGroupPayType() {
        return this.groupPayType;
    }

    public void setGroupPayType(boolean z) {
        this.groupPayType = z;
    }

    public String getOTCTAppId() {
        return this.mOTCTAppId;
    }

    public void setOTCTAppId(String str) {
        this.mOTCTAppId = str;
    }

    public String getOTCTtoken() {
        return this.mOTCTtoken;
    }

    public void setOTCTtoken(String str) {
        this.mOTCTtoken = str;
    }

    public boolean isLiveOpen() {
        return this.isLiveOpen;
    }

    public void setLiveOpen(boolean z) {
        this.isLiveOpen = z;
    }

    public int getId() {
        return this.brandId;
    }

    public void setId(int i) {
        this.brandId = i;
    }

    public long getPrmotionLastShowTime() {
        return this.prmotionLastShowTime;
    }

    public void setPrmotionLastShowTime(long j) {
        this.prmotionLastShowTime = j;
    }

    public int getCollectType() {
        return this.collectType;
    }

    public void setCollectType(int i) {
        this.collectType = i;
    }

    public String getOpenInstallData() {
        return this.openInstallData;
    }

    public void setOpenInstallData(String str) {
        this.openInstallData = str;
    }

    public String getBlockChainWalletAndroid() {
        return this.blockChainWalletAndroid;
    }

    public void setBlockChainWalletAndroid(String str) {
        this.blockChainWalletAndroid = str;
    }

    public String getBlockChainWhiteUrl() {
        return this.blockChainWhiteUrl;
    }

    public void setBlockChainWhiteUrl(String str) {
        this.blockChainWhiteUrl = str;
    }

    public String getCoinIconUrl() {
        return this.coinIconUrl;
    }

    public void setCoinIconUrl(String str) {
        this.coinIconUrl = str;
    }

    public int getModifyPayPasswordStatus() {
        return this.modifyPayPasswordStatus;
    }

    public void setModifyPayPasswordStatus(int i) {
        this.modifyPayPasswordStatus = i;
    }

    public Map<String, List<String>> getAddressList() {
        Map<String, List<String>> map = this.addressMap;
        return map == null ? new HashMap() : map;
    }

    public void setAddressList(Map<String, List<String>> map) {
        this.addressMap = map;
    }

    public String getPromotionPlatformUrl() {
        return this.promotionPlatformUrl;
    }

    public void setPromotionPlatformUrl(String str) {
        this.promotionPlatformUrl = str;
    }

    public float getLevelRateTotal() {
        return this.levelRateTotal;
    }

    public void setLevelRateTotal(float f) {
        this.levelRateTotal = f;
    }

    public float getLevelRateFive() {
        return this.levelRateFive;
    }

    public void setLevelRateFive(float f) {
        this.levelRateFive = f;
    }

    public float getLevelRateFour() {
        return this.levelRateFour;
    }

    public void setLevelRateFour(float f) {
        this.levelRateFour = f;
    }

    public float getLevelRateThree() {
        return this.levelRateThree;
    }

    public void setLevelRateThree(float f) {
        this.levelRateThree = f;
    }

    public float getLevelRateTwo() {
        return this.levelRateTwo;
    }

    public void setLevelRateTwo(float f) {
        this.levelRateTwo = f;
    }

    public float getLevelRateOne() {
        return this.levelRateOne;
    }

    public void setLevelRateOne(float f) {
        this.levelRateOne = f;
    }

    public double getAllTotalSettlement() {
        return this.allTotalSettlement;
    }

    public void setAllTotalSettlement(double d) {
        this.allTotalSettlement = d;
    }

    public double getBalance() {
        return this.balance;
    }

    public void setBalance(double d) {
        this.balance = d;
    }

    public String getCoin() {
        return this.coin;
    }

    public void setCoin(String str) {
        this.coin = str;
    }

    public int getPromotionNumber() {
        return this.promotionNumber;
    }

    public void setPromotionNumber(int i) {
        this.promotionNumber = i;
    }

    public long getUserMessageLastTime() {
        return this.userMessageLastTime;
    }

    public void setUserMessageLastTime(long j) {
        this.userMessageLastTime = j;
    }

    public long getPopLastTime() {
        return this.popLastTime;
    }

    public void setPopLastTime(long j) {
        this.popLastTime = j;
    }

    public long getTopLastTime() {
        return this.topLastTime;
    }

    public void setTopLastTime(long j) {
        this.topLastTime = j;
    }

    public boolean isAliPaySwich() {
        return this.alipaySwitch == 1;
    }

    public boolean isBankSwich() {
        return this.bankSwitch == 1;
    }

    public boolean isBaseTimesMoney(int i) {
        return (getBaseTimesMoney() == 0 || i % getBaseTimesMoney() == 0) ? false : true;
    }

    public boolean isMinMoney(int i) {
        return i < getMinExchangeMoney();
    }

    public int getAlipaySwitch() {
        return this.alipaySwitch;
    }

    public void setAlipaySwitch(int i) {
        this.alipaySwitch = i;
    }

    public int getBankSwitch() {
        return this.bankSwitch;
    }

    public void setBankSwitch(int i) {
        this.bankSwitch = i;
    }

    public int getBaseTimesMoney() {
        return this.baseTimesMoney;
    }

    public void setBaseTimesMoney(int i) {
        this.baseTimesMoney = i;
    }

    public int getMaxExchangeMoney() {
        return this.maxExchangeMoney;
    }

    public void setMaxExchangeMoney(int i) {
        this.maxExchangeMoney = i;
    }

    public int getMinExchangeMoney() {
        return this.minExchangeMoney;
    }

    public void setMinExchangeMoney(int i) {
        this.minExchangeMoney = i;
    }

    public double getPayFee() {
        return this.payFee;
    }

    public String getStringPayFee() {
        return "手续费 " + (this.payFee * 100.0d) + "%";
    }

    public void setPayFee(double d) {
        this.payFee = d;
    }

    public long getSystemLastTime() {
        return this.systemLastTime;
    }

    public void setSystemLastTime(long j) {
        this.systemLastTime = j;
    }

    public long getFeedBackLastTime() {
        return this.feedBackLastTime;
    }

    public void setFeedBackLastTime(long j) {
        this.feedBackLastTime = j;
    }

    public boolean isClearCache() {
        return this.isClearCache;
    }

    public void setClearCache(boolean z) {
        this.isClearCache = z;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String generationUUID() {
        return UCodeUtil.getLocalUUID(AppManager.getAppManager().getApp());
    }

    public void setUuid(@NotNull String str) {
        this.uuid = str;
    }

    @SuppressLint("TimberArgCount")
    public long getDiffLocalTimeAndServerTime() {
        Timber.Tree tag = Timber.tag("TTT");
        tag.i("DiffLocalTimeAndServerTime:" + this.diffLocalTimeAndServerTime, new Object[0]);
        return (System.currentTimeMillis() / 1000) + this.diffLocalTimeAndServerTime;
    }

    public void setDiffLocalTimeAndServerTime(long j) {
        this.diffLocalTimeAndServerTime = j;
    }

    public String getImgHost() {
        return this.imgHost;
    }

    public void setImgHost(String str) {
        this.imgHost = str;
    }

    public String getVideoHost() {
        return this.videoHost;
    }

    public void setVideoHost(String str) {
        this.videoHost = str;
    }

    public String getAdJson() {
        return this.adJson;
    }

    public void setAdJson(String str) {
        this.adJson = str;
    }

    public int getShowIndex() {
        return this.showIndex;
    }

    public void setShowIndex(int i) {
        this.showIndex = i;
    }

    public String getApiUrl() {
        return this.apiUrl;
    }

    public void setApiUrl(String str) {
        this.apiUrl = str;
    }

    public String getDomainStr() {
        return this.domainStr;
    }

    public void setDomainStr(String str) {
        this.domainStr = str;
    }

    public long getLastDomainTime() {
        return this.lastDomainTime;
    }

    public void setLastDomainTime(long j) {
        this.lastDomainTime = j;
    }

    public String getAgentApiDomain() {
        return this.agentApiDomain;
    }

    public void setAgentApiDomain(String str) {
        this.agentApiDomain = str;
    }

    public String getAgentMerchantId() {
        return this.agentMerchantId;
    }

    public void setAgentMerchantId(String str) {
        this.agentMerchantId = str;
    }

    public String getAgentMerchantToken() {
        return this.agentMerchantToken;
    }

    public void setAgentMerchantToken(String str) {
        this.agentMerchantToken = str;
    }

    public String getLastVipOrder() {
        return this.lastVipOrder;
    }

    public void setLastVipOrder(String str) {
        this.lastVipOrder = str;
    }

    public String getLastLiveOrder() {
        return this.lastLiveOrder;
    }

    public void setLastLiveOrder(String str) {
        this.lastLiveOrder = str;
    }
}

