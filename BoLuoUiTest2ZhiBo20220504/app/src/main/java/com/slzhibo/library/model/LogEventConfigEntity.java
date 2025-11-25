package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class LogEventConfigEntity implements Parcelable {
    public static final Creator<LogEventConfigEntity> CREATOR = new Creator<LogEventConfigEntity>() { // from class: com.slzhibo.library.model.LogEventConfigEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LogEventConfigEntity createFromParcel(Parcel parcel) {
            return new LogEventConfigEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LogEventConfigEntity[] newArray(int i) {
            return new LogEventConfigEntity[i];
        }
    };
    public String events;

    /* renamed from: id */
    public String f4643id;
    public int quantityLimit;
    public int timeLimit;

    public LogEventConfigEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getEvents() {
        return this.events;
    }

    public String getId() {
        return this.f4643id;
    }

    public int getQuantityLimit() {
        return this.quantityLimit;
    }

    public int getTimeLimit() {
        return this.timeLimit;
    }

    public void setEvents(String str) {
        this.events = str;
    }

    public void setId(String str) {
        this.f4643id = str;
    }

    public void setQuantityLimit(int i) {
        this.quantityLimit = i;
    }

    public void setTimeLimit(int i) {
        this.timeLimit = i;
    }

    public String toString() {
        return "LogEventConfigEntity{id='" + this.f4643id + "', timeLimit=" + this.timeLimit + ", quantityLimit=" + this.quantityLimit + ", events='" + this.events + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4643id);
        parcel.writeInt(this.timeLimit);
        parcel.writeInt(this.quantityLimit);
        parcel.writeString(this.events);
    }

    public LogEventConfigEntity(Parcel parcel) {
        this.f4643id = parcel.readString();
        this.timeLimit = parcel.readInt();
        this.quantityLimit = parcel.readInt();
        this.events = parcel.readString();
    }
}
