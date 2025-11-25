package com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager;



import android.annotation.SuppressLint;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;

import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.PathUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.Domain;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.ResourceDomain;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.SessionBrand;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.SessionNotice;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.SessionSysConfig;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.SessionToken;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.SessionUser;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.UrlParse;
import com.google.gson.reflect.TypeToken;

import com.tencent.mmkv.MMKV;
import com.tencent.mmkv.MMKVHandler;
import com.tencent.mmkv.MMKVLogLevel;
import com.tencent.mmkv.MMKVRecoverStrategic;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class MMKVSessionManager extends SessionManager implements MMKVHandler {
    private static final String CRYPT_KEY = "a468ac2f233345";
    private static final String DATA_KEY_SYSTEM_SETTING_DOMAIN = "data_key_system_setting_domain";
    private static final String MMKV_ID = "mhl_mmkv_id";
    private static final String SESSION_KEY_BRAND = "session_key_brand";
    private static final String SESSION_KEY_HTTP = "SESSION_KEY_HTTP";
    private static final String SESSION_KEY_NOTICE = "session_key_notice";
    private static final String SESSION_KEY_RED = "session_key_red";
    private static final String SESSION_KEY_SYS_CONFIG = "session_key_sys_config";
    private static final String SESSION_KEY_TOKEN = "session_key_token";
    private static final String SESSION_KEY_USER = "session_key_user";
    private String domainPosition = "";
    protected final SessionConfig mConfig;
    private String mOAID;
    private MMKV mmkv;
    private String promotionToken;
    private ResourceDomain resourceDomain;

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public boolean getAgentPayControl() {
        return true;
    }

    @Override // com.tencent.mmkv.MMKVHandler
    public void mmkvLog(MMKVLogLevel mMKVLogLevel, String str, int i, String str2, String str3) {
    }

    @Override // com.tencent.mmkv.MMKVHandler
    public MMKVRecoverStrategic onMMKVCRCCheckFail(String str) {
        return null;
    }

    @Override // com.tencent.mmkv.MMKVHandler
    public MMKVRecoverStrategic onMMKVFileLengthError(String str) {
        return null;
    }

    @Override // com.tencent.mmkv.MMKVHandler
    public boolean wantLogRedirecting() {
        return false;
    }

    public MMKVSessionManager(SessionConfig sessionConfig) {
        this.mConfig = sessionConfig;
        if (sessionConfig.getApplication() != null) {
            String configName = sessionConfig.getConfigName();
            configName = TextUtils.isEmpty(configName) ? "sys_manager.session" : configName;
            MMKV.initialize(PathUtils.getInternalAppCachePath() + File.separator + configName);
            this.mmkv = MMKV.mmkvWithID(MMKV_ID, 1, CRYPT_KEY);
            MMKV.setLogLevel(MMKVLogLevel.LevelDebug);
            MMKV.registerHandler(this);
            return;
        }
        throw new NullPointerException("默认使用的SessionManger为偏好，请初始化Context");
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    @Nullable
    public SessionSysConfig getSessionSysConfig() {
        String decodeString = this.mmkv.decodeString(SESSION_KEY_SYS_CONFIG);
        if (StringUtils.isEmpty(decodeString)) {
            SessionSysConfig sessionSysConfig = new SessionSysConfig();
            String generationUUID = sessionSysConfig.generationUUID();
            if (StringUtils.isNotEmpty(generationUUID)) {
                sessionSysConfig.setUuid(generationUUID);
            }
            setSessionSysConfig(sessionSysConfig);
        }
        try {
            SessionSysConfig sessionSysConfig2 = (SessionSysConfig) GsonUtils.fromJson(decodeString,  SessionSysConfig.class);
            if (sessionSysConfig2 == null) {
                return new SessionSysConfig();
            }
            if (!StringUtils.isEmpty(sessionSysConfig2.getUuid())) {
                return sessionSysConfig2;
            }
            String generationUUID2 = sessionSysConfig2.generationUUID();
            if (StringUtils.isNotEmpty(generationUUID2)) {
                sessionSysConfig2.setUuid(generationUUID2);
            }
            setSessionSysConfig(sessionSysConfig2);
            return sessionSysConfig2;
        } catch (Exception e) {
            e.printStackTrace();
            return new SessionSysConfig();
        }
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setSessionSysConfig(@NotNull SessionSysConfig sessionSysConfig) {
        this.mmkv.encode(SESSION_KEY_SYS_CONFIG, GsonUtils.toJson(sessionSysConfig));
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getUUId() {
        return getSessionSysConfig() == null ? "" : getSessionSysConfig().getUuid();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setUUID(@NotNull String str) {
        if (StringUtils.isEmpty(this.mmkv.decodeString(SESSION_KEY_SYS_CONFIG))) {
            SessionSysConfig sessionSysConfig = new SessionSysConfig();
            sessionSysConfig.setUuid(str);
            setSessionSysConfig(sessionSysConfig);
        }
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setServerTime(long j) {
        long currentTimeMillis = j - (System.currentTimeMillis() / 1000);
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setDiffLocalTimeAndServerTime(currentTimeMillis);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public long getDiffServerTime() {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        if (sessionSysConfig.getDiffLocalTimeAndServerTime() == 0) {
            return System.currentTimeMillis() / 1000;
        }
        return sessionSysConfig.getDiffLocalTimeAndServerTime();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void initUUID() {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setUuid(sessionSysConfig.getUuid());
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public ResourceDomain getResourceDomain() {
        ResourceDomain resourceDomain = this.resourceDomain;
        if (resourceDomain != null) {
            return resourceDomain;
        }
        String commonCache = SessionManager.getDefault().getCommonCache(DATA_KEY_SYSTEM_SETTING_DOMAIN);
        if (StringUtils.isEmpty(commonCache)) {
            return new ResourceDomain();
        }
        ResourceDomain resourceDomain2 = (ResourceDomain) GsonUtils.fromJson(commonCache,  ResourceDomain.class);
        return resourceDomain2 == null ? new ResourceDomain() : resourceDomain2;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setResourceDomain(ResourceDomain resourceDomain) {
        Map<String, Domain> map;
        this.resourceDomain = resourceDomain;
        if (resourceDomain != null && (map = resourceDomain.domainMap) != null && !map.isEmpty()) {
            SessionManager.getDefault().putCommonCache(DATA_KEY_SYSTEM_SETTING_DOMAIN, GsonUtils.toJson(resourceDomain));
        }
    }

    @SuppressLint("TimberArgCount")
    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getImgHost(String str) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        ResourceDomain resourceDomain = getResourceDomain();
        if (resourceDomain != null && !resourceDomain.domainMap.isEmpty()) {
            return resourceDomain.getFullImgUrl(str);
        }
        Timber.Tree tag = Timber.tag("ResUrl");
        tag.i("domain size == 0,domainMap:" + resourceDomain.domainMap.toString(), new Object[0]);
        return str;
    }

    @SuppressLint("TimberArgCount")
    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getFileHost(String str) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        String replace = getImgHost(str).replace("/mback/", "/");
        Timber.Tree tag = Timber.tag("ResUrl");
        tag.i("fileUrl:" + str + " -> fileUrlNoBack:" + replace, new Object[0]);
        return replace;
    }

    @SuppressLint("TimberArgCount")
    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getVideoHost(String str) {
        String str2;
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        if (!UrlParse.fetchUrlNoParam(str).toLowerCase().endsWith("m3u8")) {
            Timber.Tree tag = Timber.tag("Video");
            tag.e("origin:" + str, new Object[0]);
            return "";
        }
        ResourceDomain resourceDomain = getResourceDomain();
        if (resourceDomain == null || resourceDomain.domainMap.size() == 0) {
            Timber.Tree tag2 = Timber.tag("Video");
            tag2.i("domain size == 0,domainMap:" + resourceDomain.domainMap.toString(), new Object[0]);
            str2 = str;
        } else {
            str2 = resourceDomain.getFullVideoUrl(str);
        }
        Timber.Tree tag3 = Timber.tag("Video");
        tag3.i("origin:" + str + " -> playVideoUrl:" + str2, new Object[0]);
        return str2;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setClearCache(boolean z) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setClearCache(z);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public boolean getClearCache() {
        return getSessionSysConfig().isClearCache();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void putDomainPosition(String str) {
        this.domainPosition = str;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getDomainPosition() {
        if (StringUtils.isEmpty(this.domainPosition)) {
            this.domainPosition = getResourceDomain().get100DomainPosition();
        }
        return this.domainPosition;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setOAID(String str) {
        this.mOAID = str;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getOAID() {
        return this.mOAID;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getApiUrl() {
        return getSessionSysConfig().getApiUrl();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setApiUrl(String str) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setApiUrl(str);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getDomainStr() {
        return getSessionSysConfig().getDomainStr();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setDomainStr(String str) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setDomainStr(str);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public long getLastDomainTime() {
        return getSessionSysConfig().getLastDomainTime();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setLastDomainTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setLastDomainTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public long getSystemLastTime() {
        return getSessionSysConfig().getSystemLastTime();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setSystemLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setSystemLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public long getFeedBackLastTime() {
        return getSessionSysConfig().getFeedBackLastTime();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setFeedBackLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setFeedBackLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public long getUserMessageLastTime() {
        return getSessionSysConfig().getUserMessageLastTime();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setUserMessageLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setUserMessageLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void putApiCache(@NotNull String str, @NotNull String str2) {
        this.mmkv.encode(str, str2);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getApiCache(@NotNull String str) {
        return this.mmkv.decodeString(str);
    }

    @SuppressLint("TimberArgCount")
    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void clearApiCache() {
        String[] allKeys;
        for (String str : this.mmkv.allKeys()) {
            Timber.tag("TTT").i("cacheKey:" + str, new Object[0]);
            if (StringUtils.isNotEmpty(str) && str.startsWith("api_")) {
                this.mmkv.remove(str);
            }
        }
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void putCommonCache(String str, String str2) {
        this.mmkv.encode(str, str2);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void putCommonCache(String str, int i) {
        this.mmkv.encode(str, i);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void putCommonCache(String str, boolean z) {
        this.mmkv.encode(str, z);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void putCommonCache(String str, double d) {
        this.mmkv.encode(str, d);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void putCommonCache(String str, long j) {
        this.mmkv.encode(str, j);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public boolean putCommonCache(String str, Parcelable parcelable) {
        return this.mmkv.encode(str, parcelable);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getCommonCache(String str) {
        return this.mmkv.decodeString(str);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public <T extends Parcelable> T getCommonCache(String str, Class<T> cls) {
        return (T) this.mmkv.decodeParcelable(str, cls);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public <T extends Parcelable> T getCommonCache(String str, Class<T> cls, T t) {
        return (T) this.mmkv.decodeParcelable(str, cls, t);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public int getCommonIntegerCache(String str) {
        return this.mmkv.decodeInt(str);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public int getCommonIntegerCache(String str, int i) {
        return this.mmkv.decodeInt(str, i);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public boolean getCommonBoolCache(String str) {
        return this.mmkv.decodeBool(str);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public boolean getCommonBoolCache(String str, boolean z) {
        return this.mmkv.decodeBool(str, z);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public double getCommonDoubleCache(String str) {
        return this.mmkv.decodeDouble(str);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public long getCommonLongCache(String str) {
        return this.mmkv.decodeLong(str);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public Set<String> fetchCommonKey(String str) {
        String[] allKeys;
        HashSet hashSet = new HashSet();
        if (StringUtils.isEmpty(str)) {
            return hashSet;
        }
        for (String str2 : this.mmkv.allKeys()) {
            if (StringUtils.isNotEmpty(str2) && str2.startsWith(str)) {
                hashSet.add(str2);
            }
        }
        return hashSet;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public Set<String> fetchFiftyCommonKey(String str) {
        HashSet hashSet = new HashSet();
        if (StringUtils.isEmpty(str)) {
            return hashSet;
        }
        String[] allKeys = this.mmkv.allKeys();
        for (int i = 0; i < allKeys.length; i++) {
            if (StringUtils.isNotEmpty(allKeys[i]) && allKeys[i].startsWith(str)) {
                hashSet.add(allKeys[i]);
            }
            if (hashSet.size() >= 50) {
                break;
            }
        }
        return hashSet;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void clearCommonKey(String str) {
        if (!StringUtils.isEmpty(str)) {
            this.mmkv.remove(str);
        }
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void clearAllCommonKey(String str) {
        Set<String> fetchCommonKey;
        if (!StringUtils.isEmpty(str) && (fetchCommonKey = SessionManager.getDefault().fetchCommonKey(str)) != null) {
            for (String str2 : fetchCommonKey) {
                clearCommonKey(str2);
            }
        }
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void clearAllCommonKey(Set<String> set) {
        if (!(set == null || set.size() == 0)) {
            for (String str : set) {
                clearCommonKey(str);
            }
        }
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public long getPopLastTime() {
        return getSessionSysConfig().getPopLastTime();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setPopLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setPopLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public long getUniversalPromotionTime() {
        return getSessionSysConfig().getUniversalPromotionTime();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setUniversalPromotionTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setUniversalPromotionTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public long getTopLastTime() {
        return getSessionSysConfig().getTopLastTime();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setTopLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setTopLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public long getAdLastTime() {
        return getSessionSysConfig().getAdLastTime();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setAdLastTime(long j) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setAdLastTime(j);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public Map<String, List<String>> getAddressList() {
        return getSessionSysConfig().getAddressList();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setAddressList(String str, String str2) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        Map<String, List<String>> addressList = sessionSysConfig.getAddressList();
        List<String> list = addressList.get(str);
        if (list == null || list.size() <= 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str2);
            addressList.put(str, arrayList);
        } else {
            list.remove(str2);
            list.add(0, str2);
            addressList.put(str, list);
        }
        sessionSysConfig.setAddressList(addressList);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void deleteAdress(String str, String str2) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        Map<String, List<String>> addressList = sessionSysConfig.getAddressList();
        List<String> list = addressList.get(str);
        if (list != null && list.size() > 0) {
            list.remove(str2);
            addressList.put(str, list);
        }
        sessionSysConfig.setAddressList(addressList);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setModifyPayPasswordStatus(int i) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setModifyPayPasswordStatus(i);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getAgentMerchantId() {
        return getSessionSysConfig().getAgentMerchantId();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getAgentMerchantToken() {
        return getSessionSysConfig().getAgentMerchantToken();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getAgentApiDomain() {
        return getSessionSysConfig().getAgentApiDomain();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionToken
    @Nullable
    public SessionToken getSessionToken() {
        SessionToken sessionToken = (SessionToken) this.mmkv.decodeParcelable(SESSION_KEY_TOKEN, SessionToken.class);
        return sessionToken == null ? new SessionToken() : sessionToken;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionToken
    public void setSessionToken(@NotNull SessionToken sessionToken) {
        if (sessionToken != null && !StringUtils.isEmpty(sessionToken.getAccessToken()) && !StringUtils.isEmpty(sessionToken.getRefreshToken())) {
            this.mmkv.encode(SESSION_KEY_TOKEN, sessionToken);
        }
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionToken
    public void clearToken() {
        this.mmkv.encode(SESSION_KEY_TOKEN, new SessionToken());
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionToken
    public String getPromotionToken() {
        return StringUtils.isEmpty(this.promotionToken) ? "" : this.promotionToken;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionToken
    public void setPromotionToken(String str) {
        this.promotionToken = str;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isLogin() {
        return getSessionUser().isLogin();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public void setUserId(int i) {
        SessionUser sessionUser = getSessionUser();
        if (sessionUser != null) {
            sessionUser.setUserId(i);
        } else {
            sessionUser = new SessionUser();
            sessionUser.setUserId(i);
        }
        setSessionUser(sessionUser);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public int getUserId() {
        return getSessionUser().getUserId();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isNormalTouristUser() {
        return getSessionUser().getStatus() == 0;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isTouristUser() {
        return getSessionUser().getUserType() == 0;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isNomalUser() {
        return getSessionUser().getStatus() == 1;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isTouristAndVipUser() {
        return getSessionUser().getStatus() == 4;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isTouristAndSVipUser() {
        return getSessionUser().getStatus() == 5;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isTouristAndSSVipUser() {
        return getSessionUser().getStatus() == 7;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isSVipUser() {
        return getSessionUser().getStatus() == 6;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isVipUser() {
        return getSessionUser().getStatus() == 2;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isSSVipUser() {
        return getSessionUser().getStatus() == 8;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isPromotion() {
        return getSessionUser().getStatus() == 3;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isVipPermissions() {
        SessionUser sessionUser = getSessionUser();
        return sessionUser.getStatus() == 2 || sessionUser.getStatus() == 4;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isMoneyVipPermissions() {
        return getSessionUser().isMoneyVip();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isSVIP() {
        return getSessionUser().isSvip();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isForeverSVIP() {
        return getSessionUser().isForeverSVIP();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isSSVIP() {
        return getSessionUser().isSSVIP();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isFreePlayPermissions() {
        return isSSVIP() || isSVIP() || isVipPermissions() || isPromotion();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public int getVipType(Integer num) {
        if (num == null) {
            return 0;
        }
        switch (num.intValue()) {
            case 1:
            case 2:
            case 3:
            case 6:
                return 1;
            case 4:
            case 5:
            default:
                return 0;
            case 7:
            case 8:
                return 2;
            case 9:
            case 10:
                return 3;
        }
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isYearCardVipUser() {
        return getSessionUser().isYearCardVip();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public boolean isSVIPUP() {
        return isSSVIP() || isSVIP();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    @Nullable
    public SessionUser getSessionUser() {
        String decodeString = this.mmkv.decodeString(SESSION_KEY_USER);
        if (StringUtils.isEmpty(decodeString)) {
            setSessionUser(new SessionUser());
        }
        SessionUser sessionUser = (SessionUser) GsonUtils.fromJson(decodeString,  SessionUser.class);
        return sessionUser == null ? new SessionUser() : sessionUser;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public void setSessionUser(SessionUser sessionUser) {
        this.mmkv.encode(SESSION_KEY_USER, GsonUtils.toJson(sessionUser));
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public void setInvitationCode(String str) {
        if (!StringUtils.isEmpty(str)) {
            SessionUser sessionUser = getSessionUser();
            sessionUser.setInvitationCode(str);
            setSessionUser(sessionUser);
        }
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public void cleanSessionUser() {
        this.mmkv.encode(SESSION_KEY_USER, "");
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public String getInvitationCode() {
        return getSessionUser().getInvitationCode();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public void setShortVideoCount(int i) {
        SessionUser sessionUser = getSessionUser();
        sessionUser.setShortLastPlaySize(i);
        setSessionUser(sessionUser);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public void setLongVideoCount(int i) {
        SessionUser sessionUser = getSessionUser();
        sessionUser.setViewElse(i);
        setSessionUser(sessionUser);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionUser
    public void clearWalletData() {
        SessionManager.getDefault().clearCommonKey("find_wallet");
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public String getOpenInstallData() {
        return getSessionSysConfig().getOpenInstallData();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setOpenInstallData(String str) {
        if (!StringUtils.isEmpty(str)) {
            SessionSysConfig sessionSysConfig = getSessionSysConfig();
            sessionSysConfig.setOpenInstallData(str);
            setSessionSysConfig(sessionSysConfig);
        }
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public void setId(int i) {
        SessionSysConfig sessionSysConfig = getSessionSysConfig();
        sessionSysConfig.setId(i);
        setSessionSysConfig(sessionSysConfig);
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionSysConfig
    public int getId() {
        return getSessionSysConfig().getId();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionBrand
    @Nullable
    public SessionBrand getSessionBrand() {
        String decodeString = this.mmkv.decodeString(SESSION_KEY_BRAND);
        if (StringUtils.isEmpty(decodeString)) {
            setSessionBrand(new SessionBrand());
        }
        SessionBrand sessionBrand = (SessionBrand) GsonUtils.fromJson(decodeString,  SessionBrand.class);
        return sessionBrand == null ? new SessionBrand() : sessionBrand;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionBrand
    public void setSessionBrand(SessionBrand sessionBrand) {
        this.mmkv.encode(SESSION_KEY_BRAND, GsonUtils.toJson(sessionBrand));
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionBrand
    public String getDownloadUrl() {
        return getSessionBrand().getH5Url();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionBrand
    public String getPtUrl() {
        return getSessionBrand().getPtUrl();
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionNotice
    @Nullable
    public List<SessionNotice> getSessionNotice() {
        String decodeString = this.mmkv.decodeString(SESSION_KEY_NOTICE);
        if (StringUtils.isEmpty(decodeString)) {
            setSessionNotice(new ArrayList());
        }
        List<SessionNotice> list = (List) GsonUtils.fromJson(decodeString, new TypeToken<List<SessionNotice>>() { // from class: com.seven.movie.commonservice.cache.MMKVSessionManager.1
        }.getType());
        return list == null ? new ArrayList() : list;
    }

    @Override // com.seven.movie.commonservice.cache.entity.ISessionNotice
    public void setSessionNotice(List<SessionNotice> list) {
        this.mmkv.encode(SESSION_KEY_NOTICE, GsonUtils.toJson(list));
    }


}

