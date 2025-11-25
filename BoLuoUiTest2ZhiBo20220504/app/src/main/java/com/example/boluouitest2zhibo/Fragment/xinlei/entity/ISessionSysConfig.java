package com.example.boluouitest2zhibo.Fragment.xinlei.entity;



import android.os.Parcelable;
import androidx.annotation.Nullable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public interface ISessionSysConfig {
    void clearAllCommonKey(String str);

    void clearAllCommonKey(Set<String> set);

    void clearApiCache();

    void clearCommonKey(String str);

    void deleteAdress(String str, String str2);

    Set<String> fetchCommonKey(String str);

    Set<String> fetchFiftyCommonKey(String str);

    long getAdLastTime();

    Map<String, List<String>> getAddressList();

    String getAgentApiDomain();

    String getAgentMerchantId();

    String getAgentMerchantToken();

    boolean getAgentPayControl();

    String getApiCache(String str);

    String getApiUrl();

    boolean getClearCache();

    boolean getCommonBoolCache(String str);

    boolean getCommonBoolCache(String str, boolean z);

    <T extends Parcelable> T getCommonCache(String str, Class<T> cls);

    <T extends Parcelable> T getCommonCache(String str, Class<T> cls, T t);

    String getCommonCache(String str);

    double getCommonDoubleCache(String str);

    int getCommonIntegerCache(String str);

    int getCommonIntegerCache(String str, int i);

    long getCommonLongCache(String str);

    long getDiffServerTime();

    String getDomainPosition();

    String getDomainStr();

    long getFeedBackLastTime();

    String getFileHost(String str);

    int getId();

    String getImgHost(String str);

    long getLastDomainTime();

    String getOAID();

    String getOpenInstallData();

    long getPopLastTime();

    ResourceDomain getResourceDomain();

    @Nullable
    SessionSysConfig getSessionSysConfig();

    long getSystemLastTime();

    long getTopLastTime();

    String getUUId();

    long getUniversalPromotionTime();

    long getUserMessageLastTime();

    String getVideoHost(String str);

    void initUUID();

    void putApiCache(String str, String str2);

    void putCommonCache(String str, double d);

    void putCommonCache(String str, int i);

    void putCommonCache(String str, long j);

    void putCommonCache(String str, String str2);

    void putCommonCache(String str, boolean z);

    boolean putCommonCache(String str, Parcelable parcelable);

    void putDomainPosition(String str);

    void setAdLastTime(long j);

    void setAddressList(String str, String str2);

    void setApiUrl(String str);

    void setClearCache(boolean z);

    void setDomainStr(String str);

    void setFeedBackLastTime(long j);

    void setId(int i);

    void setLastDomainTime(long j);

    void setModifyPayPasswordStatus(int i);

    void setOAID(String str);

    void setOpenInstallData(String str);

    void setPopLastTime(long j);

    void setResourceDomain(ResourceDomain resourceDomain);

    void setServerTime(long j);

    void setSessionSysConfig(SessionSysConfig sessionSysConfig);

    void setSystemLastTime(long j);

    void setTopLastTime(long j);

    void setUUID(String str);

    void setUniversalPromotionTime(long j);

    void setUserMessageLastTime(long j);
}

