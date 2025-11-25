package com.blmvl.blvl.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CoinVideoTabBean implements Parcelable {
    public static final Creator<CoinVideoTabBean> CREATOR = new Creator<CoinVideoTabBean>() { // from class: com.blmvl.blvl.bean.CoinVideoTabBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CoinVideoTabBean createFromParcel(Parcel parcel) {
            return new CoinVideoTabBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CoinVideoTabBean[] newArray(int i2) {
            return new CoinVideoTabBean[i2];
        }
    };
    public boolean current;
    public String name;
    public String params;
    public String type;

    public CoinVideoTabBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.name;
    }

    public String getParams() {
        return this.params;
    }

    public String getType() {
        return this.type;
    }

    public boolean isCurrent() {
        return this.current;
    }

    public void setCurrent(boolean z) {
        this.current = z;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParams(String str) {
        this.params = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeByte(this.current ? (byte) 1 : (byte) 0);
        parcel.writeString(this.name);
        parcel.writeString(this.type);
        parcel.writeString(this.params);
    }

    public CoinVideoTabBean(Parcel parcel) {
        this.current = parcel.readByte() != 0;
        this.name = parcel.readString();
        this.type = parcel.readString();
        this.params = parcel.readString();
    }
}
