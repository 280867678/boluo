package com.blmvl.blvl.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.comod.baselib.list.BaseListViewAdapter;
import java.util.List;

/* loaded from: classes.dex */
public class GameProductBean extends BaseListViewAdapter.c implements Parcelable {
    public static final Creator<GameProductBean> CREATOR = new Creator<GameProductBean>() { // from class: com.blmvl.blvl.bean.GameProductBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GameProductBean createFromParcel(Parcel parcel) {
            return new GameProductBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GameProductBean[] newArray(int i2) {
            return new GameProductBean[i2];
        }
    };
    public String gift_number;
    public String gift_type;
    public String name;
    public String price;
    public String tips;
    public String type;
    public List<GamePayWayBean> way;

    public GameProductBean() {
        this.type = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getGift_number() {
        return this.gift_number;
    }

    public String getGift_type() {
        return this.gift_type;
    }

    public String getName() {
        return this.name;
    }

    public String getPrice() {
        return this.price;
    }

    public String getTips() {
        return this.tips;
    }

    public String getType() {
        return this.type;
    }

    public List<GamePayWayBean> getWay() {
        return this.way;
    }

    public void setGift_number(String str) {
        this.gift_number = str;
    }

    public void setGift_type(String str) {
        this.gift_type = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPrice(String str) {
        this.price = str;
    }

    public void setTips(String str) {
        this.tips = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setWay(List<GamePayWayBean> list) {
        this.way = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.gift_number);
        parcel.writeString(this.price);
        parcel.writeString(this.name);
        parcel.writeString(this.gift_type);
        parcel.writeString(this.tips);
        parcel.writeString(this.type);
    }

    public GameProductBean(Parcel parcel) {
        this.type = "";
        this.gift_number = parcel.readString();
        this.price = parcel.readString();
        this.name = parcel.readString();
        this.gift_type = parcel.readString();
        this.tips = parcel.readString();
        this.type = parcel.readString();
    }
}
