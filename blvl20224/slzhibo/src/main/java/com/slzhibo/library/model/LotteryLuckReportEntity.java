package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class LotteryLuckReportEntity extends PropConfigEntity {
    public static final Creator<LotteryLuckReportEntity> CREATOR = new Creator<LotteryLuckReportEntity>() { // from class: com.slzhibo.library.model.LotteryLuckReportEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LotteryLuckReportEntity createFromParcel(Parcel parcel) {
            return new LotteryLuckReportEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LotteryLuckReportEntity[] newArray(int i2) {
            return new LotteryLuckReportEntity[i2];
        }
    };
    public String drawWay;
    public String userName;

    public LotteryLuckReportEntity() {
    }

    @Override // com.slzhibo.library.model.PropConfigEntity, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "LotteryLuckReportEntity{userName='" + this.userName + "', drawWay='" + this.drawWay + "'}";
    }

    @Override // com.slzhibo.library.model.PropConfigEntity, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeString(this.userName);
        parcel.writeString(this.drawWay);
    }

    public LotteryLuckReportEntity(Parcel parcel) {
        super(parcel);
        this.userName = parcel.readString();
        this.drawWay = parcel.readString();
    }
}
