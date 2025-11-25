package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public class LotteryTurntableDrawEntity implements Parcelable {
    public static final Parcelable.Creator<LotteryTurntableDrawEntity> CREATOR = new Parcelable.Creator<LotteryTurntableDrawEntity>() {
        /* class com.slzhibo.library.model.LotteryTurntableDrawEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public LotteryTurntableDrawEntity createFromParcel(Parcel parcel) {
            return new LotteryTurntableDrawEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public LotteryTurntableDrawEntity[] newArray(int i) {
            return new LotteryTurntableDrawEntity[i];
        }
    };
    public List<LotteryPrizeEntity> awardList;
    public int code = 0;
    public int luckTicket = 0;
    public int luckValue = 0;

    public int describeContents() {
        return 0;
    }

    public LotteryTurntableDrawEntity() {
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.luckTicket);
        parcel.writeInt(this.luckValue);
        parcel.writeInt(this.code);
        parcel.writeTypedList(this.awardList);
    }

    protected LotteryTurntableDrawEntity(Parcel parcel) {
        this.luckTicket = parcel.readInt();
        this.luckValue = parcel.readInt();
        this.code = parcel.readInt();
        this.awardList = parcel.createTypedArrayList(LotteryPrizeEntity.CREATOR);
    }
}
