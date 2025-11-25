package com.blmvl.blvl.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.comod.baselib.bean.AdBannerBean;
import java.util.List;

/* loaded from: classes.dex */
public class MemberInfoBean implements Parcelable {
    public static final Creator<MemberInfoBean> CREATOR = new Creator<MemberInfoBean>() { // from class: com.blmvl.blvl.bean.MemberInfoBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MemberInfoBean createFromParcel(Parcel parcel) {
            return new MemberInfoBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MemberInfoBean[] newArray(int i2) {
            return new MemberInfoBean[i2];
        }
    };
    public List<AdBannerBean> ads;
    public String desc;
    public VipProductList list;
    public List<MemberWelfareBean> privilege;
    public UserBean user;

    public MemberInfoBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<AdBannerBean> getAds() {
        return this.ads;
    }

    public String getDesc() {
        return this.desc;
    }

    public VipProductList getList() {
        return this.list;
    }

    public List<MemberWelfareBean> getPrivilege() {
        return this.privilege;
    }

    public UserBean getUser() {
        return this.user;
    }

    public void setAds(List<AdBannerBean> list) {
        this.ads = list;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setList(VipProductList vipProductList) {
        this.list = vipProductList;
    }

    public void setPrivilege(List<MemberWelfareBean> list) {
        this.privilege = list;
    }

    public void setUser(UserBean userBean) {
        this.user = userBean;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.desc);
        parcel.writeTypedList(this.privilege);
        parcel.writeParcelable(this.list, i2);
        parcel.writeParcelable(this.user, i2);
        parcel.writeTypedList(this.ads);
    }

    public MemberInfoBean(Parcel parcel) {
        this.desc = parcel.readString();
        this.privilege = parcel.createTypedArrayList(MemberWelfareBean.CREATOR);
        this.list = (VipProductList) parcel.readParcelable(VipProductList.class.getClassLoader());
        this.user = (UserBean) parcel.readParcelable(UserBean.class.getClassLoader());
        this.ads = parcel.createTypedArrayList(AdBannerBean.CREATOR);
    }
}
