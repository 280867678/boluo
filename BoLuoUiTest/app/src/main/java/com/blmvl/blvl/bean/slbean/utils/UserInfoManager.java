package com.blmvl.blvl.bean.slbean.utils;



import android.text.TextUtils;

import com.blmvl.blvl.bean.slbean.UserEntity;
//import com.slzhibo.library.model.UserEntity;
//import p067e.p099b.p100a.p102b.SPUtils;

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
        SPUtils.m10234d("fq_user").m10235c("token", true);
        SPUtils.m10234d("fq_user").m10235c("isLogin", true);
        SPUtils.m10234d("fq_user").m10235c("isVisitorUser", true);
        SPUtils.m10234d("fq_user").m10235c("userId", true);
        SPUtils.m10234d("fq_user").m10235c("userNobitlityType", true);
    }

    public void clearTokenInfo() {
        setLogin(false);
        setVisitorUser(false);
        setToken(null);
        SPUtils.m10234d("fq_user").m10235c("token", true);
        SPUtils.m10234d("fq_user").m10235c("isLogin", true);
        SPUtils.m10234d("fq_user").m10235c("isVisitorUser", true);
    }

    public String getAppId() {
        return SPUtils.m10234d("fq_user").m10246a("appId", "");
    }

    public String getAppOpenId() {
        return SPUtils.m10234d("fq_user").m10246a("userId", "");
    }

    public String getAvatar() {
        return SPUtils.m10234d("fq_user").m10237c("userAvatar");
    }

    public String getChannelToken() {
        return SPUtils.m10234d("fq_user").m10246a("channelToken", "");
    }

    public String getExpGrade() {
        return SPUtils.m10234d("fq_user").m10246a("expGrade", "");
    }

    public int getNobilityType() {
        return SPUtils.m10234d("fq_user").m10250a("userNobitlityType", -1);
    }

    public String getRisk() {
        return SPUtils.m10234d("fq_user").m10246a("IS_RISK", "");
    }

    public String getToken() {
        return SPUtils.m10234d("fq_user").m10244a("isLogin", false) ? SPUtils.m10234d("fq_user").m10246a("token", "") : "";
    }

    public String getUserId() {
        return SPUtils.m10234d("fq_user").m10244a("isLogin", false) ? SPUtils.m10234d("fq_user").m10246a("sdkUserId", "") : "";
    }

    public String getUserNickname() {
        return SPUtils.m10234d("fq_user").m10246a("userNickname", "");
    }

    public String getUserSex() {
        return SPUtils.m10234d("fq_user").m10237c("userSex");
    }

    public boolean isEnterHide() {
        return SPUtils.m10234d("fq_user").m10244a("isEnterHide", false);
    }

    public boolean isEnterLivePermission() {
        return SPUtils.m10234d("fq_user").m10244a("isEnterLivePermission", true);
    }

    public boolean isInBanGroup() {
        return SPUtils.m10234d("fq_user").m10244a("isInBanGroup", false);
    }

    public boolean isLogin() {
        return SPUtils.m10234d("fq_user").m10244a("isLogin", false) && !TextUtils.isEmpty(getAppOpenId()) && !TextUtils.isEmpty(getUserId()) && !TextUtils.isEmpty(getToken());
    }

    public boolean isNoLogin() {
        return !SPUtils.m10234d("fq_user").m10244a("isLogin", false);
    }

    public boolean isSuperAdmin() {
        return SPUtils.m10234d("fq_user").m10244a("isSuperAdmin", false);
    }

    public boolean isVisitorUser() {
        return SPUtils.m10234d("fq_user").m10244a("isVisitorUser", false);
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
        SPUtils.m10234d("fq_user").m10239b("appId", str);
    }

    public void setAppOpenId(String str) {
        SPUtils.m10234d("fq_user").m10239b("userId", str);
    }

    public void setAvatar(String str) {
        SPUtils.m10234d("fq_user").m10239b("userAvatar", str);
    }

    public void setChannelToken(String str) {
        SPUtils.m10234d("fq_user").m10239b("channelToken", str);
    }

    public void setEnterHide(boolean z) {
        SPUtils.m10234d("fq_user").m10238b("isEnterHide", z);
    }

    public void setEnterLivePermission(boolean z) {
        SPUtils.m10234d("fq_user").m10238b("isEnterLivePermission", z);
    }

    public void setExpGrade(String str) {
        SPUtils.m10234d("fq_user").m10239b("expGrade", str);
    }

    public void setInBanGroup(boolean z) {
        SPUtils.m10234d("fq_user").m10238b("isInBanGroup", z);
    }

    public void setLogin(boolean z) {
        SPUtils.m10234d("fq_user").m10238b("isLogin", z);
    }

    public void setNickname(String str) {
        if (!TextUtils.isEmpty(str)) {
            SPUtils.m10234d("fq_user").m10239b("userNickname", str.replaceAll("\"", "口"));
        }
    }

    public void setNobilityType(int i) {
        SPUtils.m10234d("fq_user").m10241b("userNobitlityType", i);
    }

    public void setRisk(String str) {
        SPUtils.m10234d("fq_user").m10239b("IS_RISK", str);
    }

    public void setSex(String str) {
        SPUtils.m10234d("fq_user").m10239b("userSex", str);
    }

    public void setSuperAdmin(boolean z) {
        SPUtils.m10234d("fq_user").m10238b("isSuperAdmin", z);
    }

    public void setToken(String str) {
        SPUtils.m10234d("fq_user").m10239b("token", str);
    }

    public void setUserId(String str) {
        SPUtils.m10234d("fq_user").m10239b("sdkUserId", str);
    }

    public void setVisitorUser(boolean z) {
        SPUtils.m10234d("fq_user").m10238b("isVisitorUser", z);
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

