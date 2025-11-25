package com.slzhibo.library.model.db;

/* renamed from: com.slzhibo.library.model.db.GiftBoxEntity */
/* loaded from: classes2.dex */
public class GiftBoxEntity extends BaseDBEntity {
    public long expirationTime;
    public String giftBoxUniqueCode;
    public volatile long incrementTime;
    public String liveId;
    public long openTime;
    public String presenterAvatar;
    public String presenterId;
    public String presenterName;
    public String userId;

    public String toString() {
        return "GiftBoxEntity{, giftBoxUniqueCode='" + this.giftBoxUniqueCode + '}';
    }
}
