package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.slzhibo.library.model.UserEntity;
import e.b.a.b.m;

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

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final UserInfoManager f5849a = new UserInfoManager();
    }

    public static UserInfoManager getInstance() {
        return b.f5849a;
    }

    public void clearLoginInfo() {
        setLogin(false);
        setVisitorUser(false);
        setToken(null);
        setAppOpenId(null);
        setNobilityType(-1);
        m.d("fq_user").c("token", true);
        m.d("fq_user").c("isLogin", true);
        m.d("fq_user").c("isVisitorUser", true);
        m.d("fq_user").c("userId", true);
        m.d("fq_user").c("userNobitlityType", true);
    }

    public void clearTokenInfo() {
        setLogin(false);
        setVisitorUser(false);
        setToken(null);
        m.d("fq_user").c("token", true);
        m.d("fq_user").c("isLogin", true);
        m.d("fq_user").c("isVisitorUser", true);
    }

    public String getAppId() {
        return m.d("fq_user").a("appId", "");
    }

    public String getAppOpenId() {
        return m.d("fq_user").a("userId", "");
    }

    public String getAvatar() {
        return m.d("fq_user").c("userAvatar");
    }

    public String getChannelToken() {
        return m.d("fq_user").a("channelToken", "");
    }

    public String getExpGrade() {
        return m.d("fq_user").a(ConstantUtils.EXP_GRADE_ICON_KEY, "");
    }

    public int getNobilityType() {
        return m.d("fq_user").a("userNobitlityType", -1);
    }

    public String getRisk() {
        return m.d("fq_user").a("IS_RISK", "");
    }

    public String getToken() {
        return m.d("fq_user").a("isLogin", false) ? m.d("fq_user").a("token", "") : "";
    }

    public String getUserId() {
        return m.d("fq_user").a("isLogin", false) ? m.d("fq_user").a("sdkUserId", "") : "";
    }

    public String getUserNickname() {
        return m.d("fq_user").a("userNickname", "");
    }

    public String getUserSex() {
        return m.d("fq_user").c("userSex");
    }

    public boolean isEnterHide() {
        return m.d("fq_user").a("isEnterHide", false);
    }

    public boolean isEnterLivePermission() {
        return m.d("fq_user").a("isEnterLivePermission", true);
    }

    public boolean isInBanGroup() {
        return m.d("fq_user").a("isInBanGroup", false);
    }

    public boolean isLogin() {
        return m.d("fq_user").a("isLogin", false) && !TextUtils.isEmpty(getAppOpenId()) && !TextUtils.isEmpty(getUserId()) && !TextUtils.isEmpty(getToken());
    }

    public boolean isNoLogin() {
        return !m.d("fq_user").a("isLogin", false);
    }

    public boolean isSuperAdmin() {
        return m.d("fq_user").a("isSuperAdmin", false);
    }

    public boolean isVisitorUser() {
        return m.d("fq_user").a("isVisitorUser", false);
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
        m.d("fq_user").b("appId", str);
    }

    public void setAppOpenId(String str) {
        m.d("fq_user").b("userId", str);
    }

    public void setAvatar(String str) {
        m.d("fq_user").b("userAvatar", str);
    }

    public void setChannelToken(String str) {
        m.d("fq_user").b("channelToken", str);
    }

    public void setEnterHide(boolean z) {
        m.d("fq_user").b("isEnterHide", z);
    }

    public void setEnterLivePermission(boolean z) {
        m.d("fq_user").b("isEnterLivePermission", z);
    }

    public void setExpGrade(String str) {
        m.d("fq_user").b(ConstantUtils.EXP_GRADE_ICON_KEY, str);
    }

    public void setInBanGroup(boolean z) {
        m.d("fq_user").b("isInBanGroup", z);
    }

    public void setLogin(boolean z) {
        m.d("fq_user").b("isLogin", z);
    }

    public void setNickname(String str) {
        if (!TextUtils.isEmpty(str)) {
            m.d("fq_user").b("userNickname", str.replaceAll("\"", "口"));
        }
    }

    public void setNobilityType(int i2) {
        m.d("fq_user").b("userNobitlityType", i2);
    }

    public void setRisk(String str) {
        m.d("fq_user").b("IS_RISK", str);
    }

    public void setSex(String str) {
        m.d("fq_user").b("userSex", str);
    }

    public void setSuperAdmin(boolean z) {
        m.d("fq_user").b("isSuperAdmin", z);
    }

    public void setToken(String str) {
        m.d("fq_user").b("token", str);
    }

    public void setUserId(String str) {
        m.d("fq_user").b("sdkUserId", str);
    }

    public void setVisitorUser(boolean z) {
        m.d("fq_user").b("isVisitorUser", z);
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
        this.EXP_GRADE = ConstantUtils.EXP_GRADE_ICON_KEY;
        this.IS_RISK = "IS_RISK";
    }
}
