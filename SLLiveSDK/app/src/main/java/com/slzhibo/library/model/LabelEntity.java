package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;

public class LabelEntity implements Parcelable {
    public static final Parcelable.Creator<LabelEntity> CREATOR = new Parcelable.Creator<LabelEntity>() {
        /* class com.slzhibo.library.model.LabelEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public LabelEntity createFromParcel(Parcel parcel) {
            return new LabelEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public LabelEntity[] newArray(int i) {
            return new LabelEntity[i];
        }
    };
    public String id;
    public boolean isSelected = false;
    public String keyword;
    public String name;

    public int describeContents() {
        return 0;
    }

    public LabelEntity() {
    }

    public LabelEntity(String str) {
        this.name = str;
    }

    public LabelEntity(String str, boolean z) {
        this.name = str;
        this.isSelected = z;
    }

    public LabelEntity(String str, String str2, boolean z) {
        this.id = str;
        this.name = str2;
        this.isSelected = z;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.keyword);
        parcel.writeByte(this.isSelected ? (byte) 1 : 0);
    }

    protected LabelEntity(Parcel parcel) {
        boolean z = false;
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.keyword = parcel.readString();
        this.isSelected = parcel.readByte() != 0 || z;
    }
}
