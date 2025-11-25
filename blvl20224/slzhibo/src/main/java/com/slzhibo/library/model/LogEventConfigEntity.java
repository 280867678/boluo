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
        public LogEventConfigEntity[] newArray(int i2) {
            return new LogEventConfigEntity[i2];
        }
    };
    public String events;
    public String id;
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
        return this.id;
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
        this.id = str;
    }

    public void setQuantityLimit(int i2) {
        this.quantityLimit = i2;
    }

    public void setTimeLimit(int i2) {
        this.timeLimit = i2;
    }

    public String toString() {
        return "LogEventConfigEntity{id='" + this.id + "', timeLimit=" + this.timeLimit + ", quantityLimit=" + this.quantityLimit + ", events='" + this.events + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.id);
        parcel.writeInt(this.timeLimit);
        parcel.writeInt(this.quantityLimit);
        parcel.writeString(this.events);
    }

    public LogEventConfigEntity(Parcel parcel) {
        this.id = parcel.readString();
        this.timeLimit = parcel.readInt();
        this.quantityLimit = parcel.readInt();
        this.events = parcel.readString();
    }
}
