package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class LotteryTurntableInfoEntity implements Parcelable {
    public static final Creator<LotteryTurntableInfoEntity> CREATOR = new Creator<LotteryTurntableInfoEntity>() { // from class: com.slzhibo.library.model.LotteryTurntableInfoEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LotteryTurntableInfoEntity createFromParcel(Parcel parcel) {
            return new LotteryTurntableInfoEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LotteryTurntableInfoEntity[] newArray(int i2) {
            return new LotteryTurntableInfoEntity[i2];
        }
    };
    public LotteryBoomDetailEntity boomDetail;
    public int lotteryTicketNum;
    public int luckGiftGold;
    public int luckValue;
    public Map<String, LotteryPrizeEntity> turntableAward;
    public TurntableMode turntableInfoData;
    public String version;

    public LotteryTurntableInfoEntity() {
        this.luckGiftGold = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isBoomStatus() {
        LotteryBoomDetailEntity lotteryBoomDetailEntity = this.boomDetail;
        return lotteryBoomDetailEntity != null && lotteryBoomDetailEntity.boomStatus > -1 && lotteryBoomDetailEntity.boomRemainTime > 0;
    }

    public String toString() {
        return "LotteryTurntableInfoEntity{boomDetail=" + this.boomDetail + ", luckValue='" + this.luckValue + "', version='" + this.version + "', turntableAward=" + this.turntableAward + ", turntableInfoData=" + this.turntableInfoData + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeParcelable(this.boomDetail, i2);
        parcel.writeInt(this.luckValue);
        parcel.writeInt(this.lotteryTicketNum);
        parcel.writeInt(this.luckGiftGold);
        parcel.writeString(this.version);
        Map<String, LotteryPrizeEntity> map = this.turntableAward;
        parcel.writeInt(map == null ? 0 : map.size());
        Map<String, LotteryPrizeEntity> map2 = this.turntableAward;
        if (map2 != null) {
            for (Map.Entry<String, LotteryPrizeEntity> entry : map2.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeParcelable(entry.getValue(), i2);
            }
        }
        parcel.writeParcelable(this.turntableInfoData, i2);
    }

    public LotteryTurntableInfoEntity(Parcel parcel) {
        this.luckGiftGold = -1;
        this.boomDetail = (LotteryBoomDetailEntity) parcel.readParcelable(LotteryBoomDetailEntity.class.getClassLoader());
        this.luckValue = parcel.readInt();
        this.lotteryTicketNum = parcel.readInt();
        this.luckGiftGold = parcel.readInt();
        this.version = parcel.readString();
        int readInt = parcel.readInt();
        this.turntableAward = new HashMap(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            this.turntableAward.put(parcel.readString(), (LotteryPrizeEntity) parcel.readParcelable(LotteryPrizeEntity.class.getClassLoader()));
        }
        this.turntableInfoData = (TurntableMode) parcel.readParcelable(TurntableMode.class.getClassLoader());
    }
}
