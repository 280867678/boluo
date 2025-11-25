package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class PagerData implements Parcelable {
    public static final Parcelable.Creator<PagerData> CREATOR = new Parcelable.Creator<PagerData>() { // from class: com.seven.movie.commondata.entity.PagerData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PagerData createFromParcel(Parcel parcel) {
            return new PagerData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PagerData[] newArray(int i) {
            return new PagerData[i];
        }
    };
    public static final int PAGE_TYPE_BEFORE_IS_ACTIVITY = 5;
    public static final int PAGE_TYPE_NONE = -1;
    public static final int PAGE_TYPE_NO_PLAYER = 0;
    public static final int PAGE_TYPE_PLAY_FULL = 2;
    public static final int PAGE_TYPE_PLAY_MINI = 3;
    public static final int PAGE_TYPE_PLAY_NORMAL = 1;
    public static final int PAGE_TYPE_PLAY_SCROLL = 4;
    Bundle bundle;
    int pageType;
    String routerName;
    String tag;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public PagerData(String str, Bundle bundle) {
        this.pageType = -1;
        this.routerName = str;
        this.bundle = bundle;
    }

    public String getRouterName() {
        return this.routerName;
    }

    public void setRouterName(String str) {
        this.routerName = str;
    }

    public Bundle getBundle() {
        return this.bundle;
    }

    public void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    public int getPageType() {
        return this.pageType;
    }

    public void setPageType(int i) {
        this.pageType = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.routerName);
        parcel.writeString(this.tag);
        parcel.writeBundle(this.bundle);
        parcel.writeInt(this.pageType);
    }

    protected PagerData(Parcel parcel) {
        this.pageType = -1;
        this.routerName = parcel.readString();
        this.tag = parcel.readString();
        this.bundle = parcel.readBundle();
        this.pageType = parcel.readInt();
    }
}

