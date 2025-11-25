package com.slzhibo.library.model.cache;

import android.os.Parcel;
import android.os.Parcelable;
import com.slzhibo.library.model.BannerEntity;
import java.util.List;

public class BannerCacheEntity implements Parcelable {
    public static final Parcelable.Creator<BannerCacheEntity> CREATOR = new Parcelable.Creator<BannerCacheEntity>() {
        /* class com.slzhibo.library.model.cache.BannerCacheEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public BannerCacheEntity createFromParcel(Parcel parcel) {
            return new BannerCacheEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public BannerCacheEntity[] newArray(int i) {
            return new BannerCacheEntity[i];
        }
    };
    private List<BannerEntity> dataList;

    public int describeContents() {
        return 0;
    }

    public List<BannerEntity> getDataList() {
        return this.dataList;
    }

    public void setDataList(List<BannerEntity> list) {
        this.dataList = list;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.dataList);
    }

    public BannerCacheEntity() {
    }

    protected BannerCacheEntity(Parcel parcel) {
        this.dataList = parcel.createTypedArrayList(BannerEntity.CREATOR);
    }
}
