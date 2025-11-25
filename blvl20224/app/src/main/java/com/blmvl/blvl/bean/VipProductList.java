package com.blmvl.blvl.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes.dex */
public class VipProductList implements Parcelable {
    public static final Creator<VipProductList> CREATOR = new Creator<VipProductList>() { // from class: com.blmvl.blvl.bean.VipProductList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VipProductList createFromParcel(Parcel parcel) {
            return new VipProductList(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VipProductList[] newArray(int i2) {
            return new VipProductList[i2];
        }
    };
    public List<ProductPayBean> agent;
    public List<ProductPayBean> online;

    public VipProductList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<ProductPayBean> getAgent() {
        return this.agent;
    }

    public List<ProductPayBean> getOnline() {
        return this.online;
    }

    public void setAgent(List<ProductPayBean> list) {
        this.agent = list;
    }

    public void setOnline(List<ProductPayBean> list) {
        this.online = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeTypedList(this.agent);
        parcel.writeTypedList(this.online);
    }

    public VipProductList(Parcel parcel) {
        this.agent = parcel.createTypedArrayList(ProductPayBean.CREATOR);
        this.online = parcel.createTypedArrayList(ProductPayBean.CREATOR);
    }
}
