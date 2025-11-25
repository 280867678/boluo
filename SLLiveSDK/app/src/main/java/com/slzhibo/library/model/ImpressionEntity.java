package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;

public class ImpressionEntity implements Parcelable {
    public static final Parcelable.Creator<ImpressionEntity> CREATOR = new Parcelable.Creator<ImpressionEntity>() {
        /* class com.slzhibo.library.model.ImpressionEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public ImpressionEntity createFromParcel(Parcel parcel) {
            return new ImpressionEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ImpressionEntity[] newArray(int i) {
            return new ImpressionEntity[i];
        }
    };
    public String anchorAppId;
    public String anchorId;
    public String anchorName;
    public String anchorOpenId;
    public String impressionCount;
    public String impressionId;
    public String impressionName;

    public int describeContents() {
        return 0;
    }

    public ImpressionEntity() {
    }

    public ImpressionEntity(String str, String str2) {
        this.impressionId = str;
        this.impressionName = str2;
    }

    public ImpressionEntity(String str) {
        this.impressionName = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.anchorId);
        parcel.writeString(this.anchorName);
        parcel.writeString(this.anchorOpenId);
        parcel.writeString(this.anchorAppId);
        parcel.writeString(this.impressionId);
        parcel.writeString(this.impressionName);
        parcel.writeString(this.impressionCount);
    }

    protected ImpressionEntity(Parcel parcel) {
        this.anchorId = parcel.readString();
        this.anchorName = parcel.readString();
        this.anchorOpenId = parcel.readString();
        this.anchorAppId = parcel.readString();
        this.impressionId = parcel.readString();
        this.impressionName = parcel.readString();
        this.impressionCount = parcel.readString();
    }
}
