package com.example.boluouitest2zhibo.bean;



import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CoinPayBean extends ProductPayBean implements Parcelable {
    public static final Parcelable.Creator<CoinPayBean> CREATOR = new Parcelable.Creator<CoinPayBean>() { // from class: com.blmvl.blvl.bean.CoinPayBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CoinPayBean createFromParcel(Parcel parcel) {
            return new CoinPayBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CoinPayBean[] newArray(int i) {
            return new CoinPayBean[i];
        }
    };
    public int coins;
    public int free_coins;

    /* renamed from: pt */
    public String f1035pt;
    public String tips;

    public CoinPayBean() {
    }

    @Override // com.blmvl.blvl.bean.ProductPayBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCoins() {
        return this.coins;
    }

    public int getFree_coins() {
        return this.free_coins;
    }

    @Override // com.blmvl.blvl.bean.ProductPayBean
    public String getPt() {
        return this.f1035pt;
    }

    public String getTips() {
        return this.tips;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public void setFree_coins(int i) {
        this.free_coins = i;
    }

    @Override // com.blmvl.blvl.bean.ProductPayBean
    public void setPt(String str) {
        this.f1035pt = str;
    }

    public void setTips(String str) {
        this.tips = str;
    }

    @Override // com.blmvl.blvl.bean.ProductPayBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.free_coins);
        parcel.writeInt(this.coins);
        parcel.writeString(this.f1035pt);
        parcel.writeString(this.tips);
    }

    public CoinPayBean(Parcel parcel) {
        this.free_coins = parcel.readInt();
        this.coins = parcel.readInt();
        this.f1035pt = parcel.readString();
        this.tips = parcel.readString();
    }
}

