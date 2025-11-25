package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.slzhibo.library.utils.NumberUtils;

public class MyAccountEntity implements Parcelable {
    public static final Parcelable.Creator<MyAccountEntity> CREATOR = new Parcelable.Creator<MyAccountEntity>() {
        /* class com.slzhibo.library.model.MyAccountEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public MyAccountEntity createFromParcel(Parcel parcel) {
            return new MyAccountEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public MyAccountEntity[] newArray(int i) {
            return new MyAccountEntity[i];
        }
    };
    public String nobilityGoldFrozenStatus;
    public String nobilityPrice = "0";
    public String price = "0";
    public String score = "0";

    public int describeContents() {
        return 0;
    }

    public boolean isFrozen() {
        return TextUtils.equals(this.nobilityGoldFrozenStatus, "1");
    }

    public String getAccountBalance() {
        if (isFrozen()) {
            return this.price;
        }
        return String.valueOf(NumberUtils.string2long(this.price) + NumberUtils.string2long(this.nobilityPrice));
    }

    public MyAccountEntity() {
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.score);
        parcel.writeString(this.nobilityGoldFrozenStatus);
        parcel.writeString(this.price);
        parcel.writeString(this.nobilityPrice);
    }

    protected MyAccountEntity(Parcel parcel) {
        this.score = parcel.readString();
        this.nobilityGoldFrozenStatus = parcel.readString();
        this.price = parcel.readString();
        this.nobilityPrice = parcel.readString();
    }
}
