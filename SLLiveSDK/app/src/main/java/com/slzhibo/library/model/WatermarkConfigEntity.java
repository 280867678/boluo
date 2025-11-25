package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

public class WatermarkConfigEntity implements Parcelable {
    public static final Parcelable.Creator<WatermarkConfigEntity> CREATOR = new Parcelable.Creator<WatermarkConfigEntity>() {
        /* class com.slzhibo.library.model.WatermarkConfigEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public WatermarkConfigEntity createFromParcel(Parcel parcel) {
            return new WatermarkConfigEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public WatermarkConfigEntity[] newArray(int i) {
            return new WatermarkConfigEntity[i];
        }
    };
    public String dateState;
    public String downloadUrl;
    public String liveIdState;
    public String logoUrl;
    public String platform = "";

    public int describeContents() {
        return 0;
    }

    public boolean isEnableLiveRoom() {
        return TextUtils.equals(this.liveIdState, "1");
    }

    public boolean isEnableDate() {
        return TextUtils.equals(this.dateState, "1");
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.dateState);
        parcel.writeString(this.liveIdState);
        parcel.writeString(this.platform);
        parcel.writeString(this.logoUrl);
        parcel.writeString(this.downloadUrl);
    }

    public WatermarkConfigEntity() {
    }

    protected WatermarkConfigEntity(Parcel parcel) {
        this.dateState = parcel.readString();
        this.liveIdState = parcel.readString();
        this.platform = parcel.readString();
        this.logoUrl = parcel.readString();
        this.downloadUrl = parcel.readString();
    }
}
