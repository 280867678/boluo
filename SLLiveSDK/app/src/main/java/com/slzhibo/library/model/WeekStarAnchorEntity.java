package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;

public class WeekStarAnchorEntity extends BaseUserEntity {
    public static final Parcelable.Creator<WeekStarAnchorEntity> CREATOR = new Parcelable.Creator<WeekStarAnchorEntity>() {
        /* class com.slzhibo.library.model.WeekStarAnchorEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public WeekStarAnchorEntity createFromParcel(Parcel parcel) {
            return new WeekStarAnchorEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public WeekStarAnchorEntity[] newArray(int i) {
            return new WeekStarAnchorEntity[i];
        }
    };
    public String anchorId;
    public String anchorName;
    public String anchorStarGiftNum = "0";
    public String giftName;
    public String giftNum = "0";
    public String imgurl;
    public int rank = -1;
    public String starGiftNum = "0";
    public String userStarGiftNum = "0";

    @Override // com.slzhibo.library.model.BaseUserEntity
    public int describeContents() {
        return 0;
    }

    public WeekStarAnchorEntity() {
    }

    @Override // com.slzhibo.library.model.BaseUserEntity
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.anchorId);
        parcel.writeString(this.anchorName);
        parcel.writeString(this.giftName);
        parcel.writeString(this.giftNum);
        parcel.writeString(this.imgurl);
        parcel.writeString(this.anchorStarGiftNum);
        parcel.writeString(this.userStarGiftNum);
        parcel.writeString(this.starGiftNum);
        parcel.writeInt(this.rank);
    }

    protected WeekStarAnchorEntity(Parcel parcel) {
        super(parcel);
        this.anchorId = parcel.readString();
        this.anchorName = parcel.readString();
        this.giftName = parcel.readString();
        this.giftNum = parcel.readString();
        this.imgurl = parcel.readString();
        this.anchorStarGiftNum = parcel.readString();
        this.userStarGiftNum = parcel.readString();
        this.starGiftNum = parcel.readString();
        this.rank = parcel.readInt();
    }
}
