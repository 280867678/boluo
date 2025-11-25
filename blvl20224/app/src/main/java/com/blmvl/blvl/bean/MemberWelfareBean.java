package com.blmvl.blvl.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.fastjson.annotation.JSONField;
import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public class MemberWelfareBean extends BaseListViewAdapter.c implements Parcelable {
    public static final Creator<MemberWelfareBean> CREATOR = new Creator<MemberWelfareBean>() { // from class: com.blmvl.blvl.bean.MemberWelfareBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MemberWelfareBean createFromParcel(Parcel parcel) {
            return new MemberWelfareBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MemberWelfareBean[] newArray(int i2) {
            return new MemberWelfareBean[i2];
        }
    };
    public String coins_url;
    public String name;

    public MemberWelfareBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @JSONField(name = "coins_url")
    public String getImgUrl() {
        return this.coins_url;
    }

    public String getName() {
        return this.name;
    }

    @JSONField(name = "coins_url")
    public void setImgUrl(String str) {
        this.coins_url = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.name);
        parcel.writeString(this.coins_url);
    }

    public MemberWelfareBean(Parcel parcel) {
        this.name = parcel.readString();
        this.coins_url = parcel.readString();
    }
}
