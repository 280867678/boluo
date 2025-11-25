package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;

public class LotteryBoomDetailEntity implements Parcelable {
    public static final Parcelable.Creator<LotteryBoomDetailEntity> CREATOR = new Parcelable.Creator<LotteryBoomDetailEntity>() {
        /* class com.slzhibo.library.model.LotteryBoomDetailEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public LotteryBoomDetailEntity createFromParcel(Parcel parcel) {
            return new LotteryBoomDetailEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public LotteryBoomDetailEntity[] newArray(int i) {
            return new LotteryBoomDetailEntity[i];
        }
    };
    public int boomMultiple;
    public String boomPropUrl;
    public int boomRemainTime;
    public int boomStatus = -1;
    public int boomTotalTime;

    public int describeContents() {
        return 0;
    }

    public String getBoomMultipleStr() {
        return "x" + this.boomMultiple;
    }

    public String toString() {
        return "LotteryBoomDetailEntity{boomStatus=" + this.boomStatus + ", boomRemainTime=" + this.boomRemainTime + ", boomTotalTime=" + this.boomTotalTime + '}';
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.boomStatus);
        parcel.writeInt(this.boomMultiple);
        parcel.writeString(this.boomPropUrl);
        parcel.writeInt(this.boomRemainTime);
        parcel.writeInt(this.boomTotalTime);
    }

    public LotteryBoomDetailEntity() {
    }

    protected LotteryBoomDetailEntity(Parcel parcel) {
        this.boomStatus = parcel.readInt();
        this.boomMultiple = parcel.readInt();
        this.boomPropUrl = parcel.readString();
        this.boomRemainTime = parcel.readInt();
        this.boomTotalTime = parcel.readInt();
    }
}
