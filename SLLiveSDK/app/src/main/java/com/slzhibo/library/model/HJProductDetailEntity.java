package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;

public class HJProductDetailEntity implements Parcelable {
    public static final Parcelable.Creator<HJProductDetailEntity> CREATOR = new Parcelable.Creator<HJProductDetailEntity>() {
        /* class com.slzhibo.library.model.HJProductDetailEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public HJProductDetailEntity createFromParcel(Parcel parcel) {
            return new HJProductDetailEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public HJProductDetailEntity[] newArray(int i) {
            return new HJProductDetailEntity[i];
        }
    };
    public String createTime;
    public String duration;
    public String fileName;
    public String id;
    public String imgUrl;
    public String productId;

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.productId);
        parcel.writeString(this.fileName);
        parcel.writeString(this.duration);
        parcel.writeString(this.createTime);
        parcel.writeString(this.imgUrl);
    }

    public HJProductDetailEntity() {
    }

    protected HJProductDetailEntity(Parcel parcel) {
        this.id = parcel.readString();
        this.productId = parcel.readString();
        this.fileName = parcel.readString();
        this.duration = parcel.readString();
        this.createTime = parcel.readString();
        this.imgUrl = parcel.readString();
    }
}
