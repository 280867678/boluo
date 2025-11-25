package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

public class GiftWallEntity implements Parcelable {
    public static final Parcelable.Creator<GiftWallEntity> CREATOR = new Parcelable.Creator<GiftWallEntity>() {
        /* class com.slzhibo.library.model.GiftWallEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public GiftWallEntity createFromParcel(Parcel parcel) {
            return new GiftWallEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public GiftWallEntity[] newArray(int i) {
            return new GiftWallEntity[i];
        }
    };
    public String avatar;
    public List<GiftWallGiftItemEntity> giftList;
    public String markIds;
    public String name;
    public String num = "";
    public int rank = 0;

    public int describeContents() {
        return 0;
    }

    public String getUnitCommaStr() {
        return ",";
    }

    public int getGiftLightCount() {
        if (TextUtils.isEmpty(this.markIds)) {
            return 0;
        }
        if (!this.markIds.contains(getUnitCommaStr())) {
            return 1;
        }
        return this.markIds.split(getUnitCommaStr()).length;
    }

    public String getRankStr() {
        int i = this.rank;
        if (i == 0) {
            return "--";
        }
        if (i > 50) {
            return "50+";
        }
        return String.valueOf(i);
    }

    public GiftWallEntity() {
    }

    public static class GiftWallGiftItemEntity implements Parcelable {
        public static final Parcelable.Creator<GiftWallGiftItemEntity> CREATOR = new Parcelable.Creator<GiftWallGiftItemEntity>() {
            /* class com.slzhibo.library.model.GiftWallEntity.GiftWallGiftItemEntity.AnonymousClass1 */

            @Override // android.os.Parcelable.Creator
            public GiftWallGiftItemEntity createFromParcel(Parcel parcel) {
                return new GiftWallGiftItemEntity(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public GiftWallGiftItemEntity[] newArray(int i) {
                return new GiftWallGiftItemEntity[i];
            }
        };
        public String imgurl;
        public boolean isLight = false;
        public String markId;
        public String name;

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.name);
            parcel.writeString(this.imgurl);
            parcel.writeString(this.markId);
            parcel.writeByte(this.isLight ? (byte) 1 : 0);
        }

        public GiftWallGiftItemEntity() {
        }

        protected GiftWallGiftItemEntity(Parcel parcel) {
            boolean z = false;
            this.name = parcel.readString();
            this.imgurl = parcel.readString();
            this.markId = parcel.readString();
            this.isLight = parcel.readByte() != 0 || z;
        }
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.avatar);
        parcel.writeString(this.markIds);
        parcel.writeInt(this.rank);
        parcel.writeString(this.num);
        parcel.writeTypedList(this.giftList);
    }

    protected GiftWallEntity(Parcel parcel) {
        this.name = parcel.readString();
        this.avatar = parcel.readString();
        this.markIds = parcel.readString();
        this.rank = parcel.readInt();
        this.num = parcel.readString();
        this.giftList = parcel.createTypedArrayList(GiftWallGiftItemEntity.CREATOR);
    }
}
