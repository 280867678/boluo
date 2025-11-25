package com.slzhibo.library.model.cache;

import android.os.Parcel;
import android.os.Parcelable;

public class VersionCacheEntity implements Parcelable {
    public static final Parcelable.Creator<VersionCacheEntity> CREATOR = new Parcelable.Creator<VersionCacheEntity>() {
        /* class com.slzhibo.library.model.cache.VersionCacheEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public VersionCacheEntity createFromParcel(Parcel parcel) {
            return new VersionCacheEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public VersionCacheEntity[] newArray(int i) {
            return new VersionCacheEntity[i];
        }
    };
    private long createTime;
    private String v;

    public int describeContents() {
        return 0;
    }

    public String getVersion() {
        return this.v;
    }

    public void setVersion(String str) {
        this.v = str;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public String toString() {
        return "VersionCacheEntity{v='" + this.v + '\'' + '}';
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.v);
        parcel.writeLong(this.createTime);
    }

    public VersionCacheEntity() {
    }

    protected VersionCacheEntity(Parcel parcel) {
        this.v = parcel.readString();
        this.createTime = parcel.readLong();
    }
}
