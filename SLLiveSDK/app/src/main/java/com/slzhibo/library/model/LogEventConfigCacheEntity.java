package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public class LogEventConfigCacheEntity implements Parcelable {
    public static final Parcelable.Creator<LogEventConfigCacheEntity> CREATOR = new Parcelable.Creator<LogEventConfigCacheEntity>() {
        /* class com.slzhibo.library.model.LogEventConfigCacheEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public LogEventConfigCacheEntity createFromParcel(Parcel parcel) {
            return new LogEventConfigCacheEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public LogEventConfigCacheEntity[] newArray(int i) {
            return new LogEventConfigCacheEntity[i];
        }
    };
    private List<LogEventConfigEntity> eventList;

    public int describeContents() {
        return 0;
    }

    public List<LogEventConfigEntity> getEventList() {
        return this.eventList;
    }

    public void setEventList(List<LogEventConfigEntity> list) {
        this.eventList = list;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.eventList);
    }

    public LogEventConfigCacheEntity() {
    }

    protected LogEventConfigCacheEntity(Parcel parcel) {
        this.eventList = parcel.createTypedArrayList(LogEventConfigEntity.CREATOR);
    }
}
