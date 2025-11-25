package com.example.boluouitest2zhibo.Fragment.xinlei.app;

//package com.seven.movie.commonservice.net.transfer;

import android.text.TextUtils;
//import com.common.use.util.StringUtils;
//import com.example.boluouitest2zhibo.BuildConfig;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ApiConstant;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;
//import com.seven.movie.commonsdk.BuildConfig;
//import com.seven.movie.commonservice.api.ApiConstant;
//import com.seven.movie.commonservice.cache.session.SessionManager;
//import com.seven.movie.commonservice.net.domain.SubPackage;

/* loaded from: classes10.dex */
public class ServiceTransfer {
    public static final String APP_KEY_PACKAGE_CODE = "app_key_package_code";
    public static final int APP_KEY_USE_TYPE_OPEN_INSTALL = 1;
    public static final int APP_KEY_USE_TYPE_SYSTEM_SETTING = 2;
    private static ServiceTransfer instance;
    private String appKey;
    private String app_domain;
    private int brandId;
    private String channel;
    private Integer merchantId;
    private boolean openDomain;
    private String openInstallAppKey;
    private String packageCode;
    private String promotionKey;
    private String downloadDomain = "";

    /* renamed from: pt */
    private String f1952pt = "";
    private String potatoDownloadUrl = "";
    private int appKeyUseType = 1;

    public static ServiceTransfer getInstance() {
        if (instance == null) {
            instance = new ServiceTransfer();
        }
        return instance;
    }

    public String getApp_domain() {
        return this.app_domain;
    }

    public void setApp_domain(String str) {
        this.app_domain = str;
    }

    public String getChannel() {
        return !TextUtils.isEmpty(this.channel) ? this.channel : "";
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public String getPackageCode() {
        if (TextUtils.isEmpty(this.packageCode)) {
            this.packageCode = SessionManager.getDefault().getCommonCache(APP_KEY_PACKAGE_CODE);
        }
        return this.packageCode;
    }

    public void setPackageCode(String str) {
        SessionManager.getDefault().putCommonCache(APP_KEY_PACKAGE_CODE, str);
        this.packageCode = str;
    }

    public String getAppKey() {
        String packageCode = getPackageCode();
        if (!TextUtils.isEmpty(packageCode)) {
            return packageCode;
        }
        if (getInstance().getAppKeyUseType() == 1) {
            String openInstallAppKey = getInstance().getOpenInstallAppKey();
            if (!StringUtils.isEmpty(openInstallAppKey)) {
                return openInstallAppKey;
            }
            getInstance().setAppKeyUseType(2);
        }
        return this.appKey;
    }

    public String appKey() {
        return this.appKey;
    }

    public void setAppKey(String str) {
        this.appKey = str;
    }

    public String getPromotionKey() {
        return this.promotionKey;
    }

    public void setPromotionKey(String str) {
        this.promotionKey = str;
    }

    public Integer getMerchantId() {
        return this.merchantId;
    }

    public void setMerchantId(Integer num) {
        this.merchantId = num;
    }

    public boolean isOpenDomain() {
        return this.openDomain;
    }

    public void setOpenDomain(boolean z) {
        this.openDomain = z;
    }

    public int getAppKeyUseType() {
        return this.appKeyUseType;
    }

    public void setAppKeyUseType(int i) {
        this.appKeyUseType = i;
    }

    public String getOpenInstallAppKey() {
        return this.openInstallAppKey;
    }

    public void setOpenInstallAppKey(String str) {
        this.openInstallAppKey = str;
    }

    public int getBrandId() {
        return this.brandId;
    }

    public void setBrandId(int i) {
        this.brandId = i;
    }

    public void init() {
        initLocalSetting();
        initChannelSetting();
    }

    public void initLocalSetting() {
//        setApp_domain(BuildConfig.API);
//        setChannel(BuildConfig.CHNNEL);
//        setAppKey(BuildConfig.APPKEY);
//        setPromotionKey(BuildConfig.PROMOTION_KEY);
//        setMerchantId(BuildConfig.MERCHANT_ID);
//        setOpenDomain(true);
    }

    public boolean initChannelSetting() {
//        SubPackage subPackage = new SubPackage();
//        subPackage.loadRes();
//        if (!TextUtils.isEmpty(subPackage.getDownloadDomain())) {
//            this.downloadDomain = subPackage.getDownloadDomain();
//        }
//        if (!TextUtils.isEmpty(subPackage.getPt())) {
//            this.f1952pt = subPackage.getPt();
//        }
//        if (!TextUtils.isEmpty(subPackage.getPotatoDownloadUrl())) {
//            this.potatoDownloadUrl = subPackage.getPotatoDownloadUrl();
//        }
//        if (TextUtils.isEmpty(subPackage.getAppKey()) || TextUtils.isEmpty(subPackage.getAppId())) {
//            return false;
//        }
//        try {
//            Integer.valueOf(subPackage.getAppId()).intValue();
//        } catch (Exception unused) {
//        }
//        setChannel(subPackage.getAppId());
//        setAppKey(subPackage.getAppKey());
//        setBrandId(subPackage.getBrandId());
        return true;
    }

    public boolean isPromotion() {
        Integer num;
        return !StringUtils.isEmpty(this.promotionKey) && !StringUtils.equalsIgnoreCase(this.promotionKey, "-1") && (num = this.merchantId) != null && num.intValue() != 0;
    }

    public boolean isPromotion(String str) {
        return !StringUtils.isEmpty(str) && isPromotion() && !StringUtils.isEmpty(ApiConstant.PROMOTION_URL) && ApiConstant.PROMOTION_URL.trim().toLowerCase().equals(str.trim().toLowerCase());
    }

    public boolean isJC(String str) {
        return !StringUtils.isEmpty(str) && !StringUtils.isEmpty(ApiConstant.JC_URL) && ApiConstant.JC_URL.trim().toLowerCase().equals(str.trim().toLowerCase());
    }

    public boolean isUpload(String str) {
        return !StringUtils.isEmpty(str) && !StringUtils.isEmpty(ApiConstant.STS_URL) && ApiConstant.STS_URL.trim().toLowerCase().equals(str.trim().toLowerCase());
    }

    public String getDownloadDomain() {
        return this.downloadDomain;
    }

    public String getPt() {
        return this.f1952pt;
    }

    public String getPotatoDownloadUrl() {
        return this.potatoDownloadUrl;
    }
}

