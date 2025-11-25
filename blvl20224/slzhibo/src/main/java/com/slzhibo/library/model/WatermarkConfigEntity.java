package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public class WatermarkConfigEntity implements Parcelable {
    public static final Creator<WatermarkConfigEntity> CREATOR = new Creator<WatermarkConfigEntity>() { // from class: com.slzhibo.library.model.WatermarkConfigEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WatermarkConfigEntity createFromParcel(Parcel parcel) {
            return new WatermarkConfigEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WatermarkConfigEntity[] newArray(int i2) {
            return new WatermarkConfigEntity[i2];
        }
    };
    public String dateState;
    public String downloadUrl;
    public String liveIdState;
    public String logoUrl;
    public String platform;

    public WatermarkConfigEntity() {
        this.platform = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isEnableDate() {
        return TextUtils.equals(this.dateState, "1");
    }

    public boolean isEnableLiveRoom() {
        return TextUtils.equals(this.liveIdState, "1");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.dateState);
        parcel.writeString(this.liveIdState);
        parcel.writeString(this.platform);
        parcel.writeString(this.logoUrl);
        parcel.writeString(this.downloadUrl);
    }

    public WatermarkConfigEntity(Parcel parcel) {
        this.platform = "";
        this.dateState = parcel.readString();
        this.liveIdState = parcel.readString();
        this.platform = parcel.readString();
        this.logoUrl = parcel.readString();
        this.downloadUrl = parcel.readString();
    }
}
