package com.slzhibo.library.utils;

//package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.slzhibo.library.model.UserEntity;
import com.blankj.utilcode.util.SPUtils;

/* loaded from: classes2.dex */
public class UserInfoManager {
    public final String APP_ID;
    public final String APP_OPEN_ID;
    public final String CHANNEL_TOKEN;
    public final String EXP_GRADE;
    public final String IS_ENTER_HIDE;
    public final String IS_ENTER_LIVE_PERMISSION;
    public final String IS_INBANGROUP;
    public final String IS_LOGIN;
    public final String IS_RISK;
    public final String IS_SUPER_ADMIN;
    public final String IS_VISITOR_USER;
    public final String SDK_USER_ID;
    public final String SPNAME;
    public final String TOKEN;
    public final String USER_AVATAR;
    public final String USER_NICKNAME;
    public final String USER_NOBITLITY_TYPE;
    public final String USER_SEX;

    /* renamed from: com.slzhibo.library.utils.UserInfoManager$b */
    /* loaded from: classes2.dex */
    public static class C3122b {

        /* renamed from: a */
        public static final UserInfoManager f9732a = new UserInfoManager();
    }

    public static UserInfoManager getInstance() {
        return C3122b.f9732a;
    }

    public void clearLoginInfo() {
        setLogin(false);
        setVisitorUser(false);
        setToken(null);
        setAppOpenId(null);
        setNobilityType(-1);
        SPUtils.getInstance("fq_user").remove("token", true);
        SPUtils.getInstance("fq_user").remove("isLogin", true);
        SPUtils.getInstance("fq_user").remove("isVisitorUser", true);
        SPUtils.getInstance("fq_user").remove("userId", true);
        SPUtils.getInstance("fq_user").remove("userNobitlityType", true);
    }

    public void clearTokenInfo() {
        setLogin(false);
        setVisitorUser(false);
        setToken(null);
        SPUtils.getInstance("fq_user").remove("token", true);
        SPUtils.getInstance("fq_user").remove("isLogin", true);
        SPUtils.getInstance("fq_user").remove("isVisitorUser", true);
    }

    public String getAppId() {
        return SPUtils.getInstance("fq_user").getString("appId", "");
    }

    public String getAppOpenId() {
        return SPUtils.getInstance("fq_user").getString("userId", "");
    }

    public String getAvatar() {
        return SPUtils.getInstance("fq_user").getString("userAvatar");
    }

    public String getChannelToken() {
        return SPUtils.getInstance("fq_user").getString("channelToken", "");
    }

    public String getExpGrade() {
        return SPUtils.getInstance("fq_user").getString("expGrade", "");
    }

    public int getNobilityType() {
        return SPUtils.getInstance("fq_user").getInt("userNobitlityType", -1);
    }

    public String getRisk() {
        return SPUtils.getInstance("fq_user").getString("IS_RISK", "");
    }

    public String getToken() {
        return SPUtils.getInstance("fq_user").getBoolean("isLogin", false) ? SPUtils.getInstance("fq_user").getString("token", "") : "";
    }

    public String getUserId() {
        return SPUtils.getInstance("fq_user").getBoolean("isLogin", false) ? SPUtils.getInstance("fq_user").getString("sdkUserId", "") : "";
    }

    public String getUserNickname() {
        return SPUtils.getInstance("fq_user").getString("userNickname", "");
    }

    public String getUserSex() {
        return SPUtils.getInstance("fq_user").getString("userSex");
    }

    public boolean isEnterHide() {
        return SPUtils.getInstance("fq_user").getBoolean("isEnterHide", false);
    }

    public boolean isEnterLivePermission() {
        return SPUtils.getInstance("fq_user").getBoolean("isEnterLivePermission", true);
    }

    public boolean isInBanGroup() {
        return SPUtils.getInstance("fq_user").getBoolean("isInBanGroup", false);
    }

    public boolean isLogin() {
        return SPUtils.getInstance("fq_user").getBoolean("isLogin", false) && !TextUtils.isEmpty(getAppOpenId()) && !TextUtils.isEmpty(getUserId()) && !TextUtils.isEmpty(getToken());
    }

    public boolean isNoLogin() {
        return !SPUtils.getInstance("fq_user").getBoolean("isLogin", false);
    }

    public boolean isSuperAdmin() {
        return SPUtils.getInstance("fq_user").getBoolean("isSuperAdmin", false);
    }

    public boolean isVisitorUser() {
        return SPUtils.getInstance("fq_user").getBoolean("isVisitorUser", false);
    }

    public void loadUserInfo(UserEntity userEntity) {
        if (userEntity != null) {
            setLogin(true);
            setAppOpenId(userEntity.getUserId());
            setNickname(userEntity.getName());
            setAvatar(userEntity.getAvatar());
            setSex(userEntity.getSex());
            setChannelToken(userEntity.getToken());
            setRisk(userEntity.getIsRisk());
        }
    }

    public void setAppId(String str) {
        SPUtils.getInstance("fq_user").put("appId", str);
    }

    public void setAppOpenId(String str) {
        SPUtils.getInstance("fq_user").put("userId", str);
    }

    public void setAvatar(String str) {
        SPUtils.getInstance("fq_user").put("userAvatar", str);
    }

    public void setChannelToken(String str) {
        SPUtils.getInstance("fq_user").put("channelToken", str);
    }

    public void setEnterHide(boolean z) {
        SPUtils.getInstance("fq_user").put("isEnterHide", z);
    }

    public void setEnterLivePermission(boolean z) {
        SPUtils.getInstance("fq_user").put("isEnterLivePermission", z);
    }

    public void setExpGrade(String str) {
        SPUtils.getInstance("fq_user").put("expGrade", str);
    }

    public void setInBanGroup(boolean z) {
        SPUtils.getInstance("fq_user").put("isInBanGroup", z);
    }

    public void setLogin(boolean z) {
        SPUtils.getInstance("fq_user").put("isLogin", z);
    }

    public void setNickname(String str) {
        if (!TextUtils.isEmpty(str)) {
            SPUtils.getInstance("fq_user").put("userNickname", str.replaceAll("\"", "口"));
        }
    }

    public void setNobilityType(int i) {
        SPUtils.getInstance("fq_user").put("userNobitlityType", i);
    }

    public void setRisk(String str) {
        SPUtils.getInstance("fq_user").put("IS_RISK", str);
    }

    public void setSex(String str) {
        SPUtils.getInstance("fq_user").put("userSex", str);
    }

    public void setSuperAdmin(boolean z) {
        SPUtils.getInstance("fq_user").put("isSuperAdmin", z);
    }

    public void setToken(String str) {
        SPUtils.getInstance("fq_user").put("token", str);
    }

    public void setUserId(String str) {
        SPUtils.getInstance("fq_user").put("sdkUserId", str);
    }

    public void setVisitorUser(boolean z) {
        SPUtils.getInstance("fq_user").put("isVisitorUser", z);
    }

    public UserInfoManager() {
        this.SPNAME = "fq_user";
        this.IS_LOGIN = "isLogin";
        this.APP_OPEN_ID = "userId";
        this.APP_ID = "appId";
        this.TOKEN = "token";
        this.CHANNEL_TOKEN = "channelToken";
        this.SDK_USER_ID = "sdkUserId";
        this.USER_NICKNAME = "userNickname";
        this.USER_AVATAR = "userAvatar";
        this.USER_SEX = "userSex";
        this.USER_NOBITLITY_TYPE = "userNobitlityType";
        this.IS_INBANGROUP = "isInBanGroup";
        this.IS_ENTER_HIDE = "isEnterHide";
        this.IS_SUPER_ADMIN = "isSuperAdmin";
        this.IS_VISITOR_USER = "isVisitorUser";
        this.IS_ENTER_LIVE_PERMISSION = "isEnterLivePermission";
        this.EXP_GRADE = "expGrade";
        this.IS_RISK = "IS_RISK";
    }
}

