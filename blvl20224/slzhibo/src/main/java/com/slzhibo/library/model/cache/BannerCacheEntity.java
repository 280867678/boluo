package com.slzhibo.library.model.cache;

import android.os.Parcel;
import android.os.Parcelable;
import com.slzhibo.library.model.BannerEntity;
import java.util.List;

/* loaded from: classes2.dex */
public class BannerCacheEntity implements Parcelable {
    public static final Creator<BannerCacheEntity> CREATOR = new Creator<BannerCacheEntity>() { // from class: com.slzhibo.library.model.cache.BannerCacheEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BannerCacheEntity createFromParcel(Parcel parcel) {
            return new BannerCacheEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BannerCacheEntity[] newArray(int i2) {
            return new BannerCacheEntity[i2];
        }
    };
    public List<BannerEntity> dataList;

    public BannerCacheEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<BannerEntity> getDataList() {
        return this.dataList;
    }

    public void setDataList(List<BannerEntity> list) {
        this.dataList = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeTypedList(this.dataList);
    }

    public BannerCacheEntity(Parcel parcel) {
        this.dataList = parcel.createTypedArrayList(BannerEntity.CREATOR);
    }
}
