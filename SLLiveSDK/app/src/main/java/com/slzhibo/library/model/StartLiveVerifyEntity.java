package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.slzhibo.library.utils.AppUtils;

public class StartLiveVerifyEntity implements Parcelable {
    public static final Parcelable.Creator<StartLiveVerifyEntity> CREATOR = new Parcelable.Creator<StartLiveVerifyEntity>() {
        /* class com.slzhibo.library.model.StartLiveVerifyEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public StartLiveVerifyEntity createFromParcel(Parcel parcel) {
            return new StartLiveVerifyEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public StartLiveVerifyEntity[] newArray(int i) {
            return new StartLiveVerifyEntity[i];
        }
    };
    public int anchorLevelLimit;
    public int anchorPercent;
    public long maxMinutePrice;
    public long maxTicketPrice = 0;
    public long minMinutePrice;
    public long minTicketPrice = 0;

    public int describeContents() {
        return 0;
    }

    public String getTicketPriceIntervalTips() {
        if (this.minTicketPrice == 0 || this.maxTicketPrice == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String formatDisplayPrice = AppUtils.formatDisplayPrice(String.valueOf(this.minTicketPrice), false);
        String formatDisplayPrice2 = AppUtils.formatDisplayPrice(String.valueOf(this.maxTicketPrice), false);
        sb.append("(");
        sb.append(formatDisplayPrice);
        sb.append("~");
        sb.append(formatDisplayPrice2);
        sb.append(")");
        return sb.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.minTicketPrice);
        parcel.writeLong(this.maxTicketPrice);
        parcel.writeLong(this.minMinutePrice);
        parcel.writeLong(this.maxMinutePrice);
        parcel.writeInt(this.anchorPercent);
        parcel.writeInt(this.anchorLevelLimit);
    }

    public StartLiveVerifyEntity() {
    }

    protected StartLiveVerifyEntity(Parcel parcel) {
        this.minTicketPrice = parcel.readLong();
        this.maxTicketPrice = parcel.readLong();
        this.minMinutePrice = parcel.readLong();
        this.maxMinutePrice = parcel.readLong();
        this.anchorPercent = parcel.readInt();
        this.anchorLevelLimit = parcel.readInt();
    }
}
