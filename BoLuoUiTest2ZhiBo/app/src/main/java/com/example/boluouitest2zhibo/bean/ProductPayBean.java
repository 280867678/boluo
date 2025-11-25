package com.example.boluouitest2zhibo.bean;



import android.os.Parcel;
import android.os.Parcelable;

import com.example.boluouitest2zhibo.ViewHelper.BaseListViewAdapter;

import java.util.List;

/* loaded from: classes.dex */
public class ProductPayBean extends BaseListViewAdapter.C0890c implements Parcelable {
    public static final Parcelable.Creator<ProductPayBean> CREATOR = new Parcelable.Creator<ProductPayBean>() { // from class: com.blmvl.blvl.bean.ProductPayBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductPayBean createFromParcel(Parcel parcel) {
            return new ProductPayBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductPayBean[] newArray(int i) {
            return new ProductPayBean[i];
        }
    };
    public String description;

    /* renamed from: id */
    public int f1047id;
    public String img;
    public boolean isSelected;

    /* renamed from: op */
    public int f1048op;

    /* renamed from: p */
    public int f1049p;
    public String pname;

    /* renamed from: pt */
    public String f1050pt;

    /* renamed from: pw */
    public List<String> f1051pw;
    public String time;
    public String valid_date;

    public ProductPayBean() {
    }

    public int describeContents() {
        return 0;
    }

    public String getDescription() {
        return this.description;
    }

    public int getId() {
        return this.f1047id;
    }

    public String getImg() {
        return this.img;
    }

    public int getOp() {
        return this.f1048op;
    }

    public int getP() {
        return this.f1049p;
    }

    public String getPname() {
        return this.pname;
    }

    public String getPt() {
        return this.f1050pt;
    }

    public List<String> getPw() {
        return this.f1051pw;
    }

    public String getTime() {
        return this.time;
    }

    public String getValid_date() {
        return this.valid_date;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setId(int i) {
        this.f1047id = i;
    }

    public void setImg(String str) {
        this.img = str;
    }

    public void setOp(int i) {
        this.f1048op = i;
    }

    public void setP(int i) {
        this.f1049p = i;
    }

    public void setPname(String str) {
        this.pname = str;
    }

    public void setPt(String str) {
        this.f1050pt = str;
    }

    public void setPw(List<String> list) {
        this.f1051pw = list;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public void setTime(String str) {
        this.time = str;
    }

    public void setValid_date(String str) {
        this.valid_date = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1047id);
        parcel.writeString(this.img);
        parcel.writeInt(this.f1049p);
        parcel.writeInt(this.f1048op);
        parcel.writeString(this.pname);
        parcel.writeString(this.time);
        parcel.writeString(this.description);
        parcel.writeStringList(this.f1051pw);
        parcel.writeString(this.valid_date);
        parcel.writeString(this.f1050pt);
        parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
    }

    public ProductPayBean(Parcel parcel) {
        this.f1047id = parcel.readInt();
        this.img = parcel.readString();
        this.f1049p = parcel.readInt();
        this.f1048op = parcel.readInt();
        this.pname = parcel.readString();
        this.time = parcel.readString();
        this.description = parcel.readString();
        this.f1051pw = parcel.createStringArrayList();
        this.valid_date = parcel.readString();
        this.f1050pt = parcel.readString();
        this.isSelected = parcel.readByte() != 0;
    }
}

