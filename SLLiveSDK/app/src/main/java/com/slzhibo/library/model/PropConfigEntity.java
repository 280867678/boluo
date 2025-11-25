package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;

public class PropConfigEntity implements Parcelable {
    public static final Parcelable.Creator<PropConfigEntity> CREATOR = new Parcelable.Creator<PropConfigEntity>() {
        /* class com.slzhibo.library.model.PropConfigEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public PropConfigEntity createFromParcel(Parcel parcel) {
            return new PropConfigEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public PropConfigEntity[] newArray(int i) {
            return new PropConfigEntity[i];
        }
    };
    public String createTime;
    public String propCount;
    public String propGold;
    public String propId;
    public String propName;
    public String propUrl;

    public int describeContents() {
        return 0;
    }

    public PropConfigEntity() {
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.propId);
        parcel.writeString(this.propUrl);
        parcel.writeString(this.propCount);
        parcel.writeString(this.propName);
        parcel.writeString(this.propGold);
        parcel.writeString(this.createTime);
    }

    protected PropConfigEntity(Parcel parcel) {
        this.propId = parcel.readString();
        this.propUrl = parcel.readString();
        this.propCount = parcel.readString();
        this.propName = parcel.readString();
        this.propGold = parcel.readString();
        this.createTime = parcel.readString();
    }
}
