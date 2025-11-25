package com.example.boluouitest2zhibo.Fragment.xinlei.entity;



import androidx.annotation.Nullable;

/* loaded from: classes10.dex */
public interface ISessionToken {
    void clearToken();

    String getPromotionToken();

    @Nullable
    SessionToken getSessionToken();

    void setPromotionToken(String str);

    void setSessionToken(SessionToken sessionToken);
}

