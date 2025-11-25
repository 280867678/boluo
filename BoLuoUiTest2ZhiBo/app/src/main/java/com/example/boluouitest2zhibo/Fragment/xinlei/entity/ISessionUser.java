package com.example.boluouitest2zhibo.Fragment.xinlei.entity;



import androidx.annotation.Nullable;

/* loaded from: classes10.dex */
public interface ISessionUser {
    void cleanSessionUser();

    void clearWalletData();

    String getInvitationCode();

    @Nullable
    SessionUser getSessionUser();

    int getUserId();

    int getVipType(Integer num);

    boolean isForeverSVIP();

    boolean isFreePlayPermissions();

    boolean isLogin();

    boolean isMoneyVipPermissions();

    boolean isNomalUser();

    boolean isNormalTouristUser();

    boolean isPromotion();

    boolean isSSVIP();

    boolean isSSVipUser();

    boolean isSVIP();

    boolean isSVIPUP();

    boolean isSVipUser();

    boolean isTouristAndSSVipUser();

    boolean isTouristAndSVipUser();

    boolean isTouristAndVipUser();

    boolean isTouristUser();

    boolean isVipPermissions();

    boolean isVipUser();

    boolean isYearCardVipUser();

    void setInvitationCode(String str);

    void setLongVideoCount(int i);

    void setSessionUser(SessionUser sessionUser);

    void setShortVideoCount(int i);

    void setUserId(int i);
}

