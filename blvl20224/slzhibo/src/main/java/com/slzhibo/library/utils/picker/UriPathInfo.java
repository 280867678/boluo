package com.slzhibo.library.utils.picker;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class UriPathInfo implements Serializable, Parcelable {
    public static final Creator<UriPathInfo> CREATOR = new a();
    public String absolutePath;
    public Uri uri;

    /* loaded from: classes2.dex */
    public static class a implements Creator<UriPathInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UriPathInfo createFromParcel(Parcel parcel) {
            return new UriPathInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UriPathInfo[] newArray(int i2) {
            return new UriPathInfo[i2];
        }
    }

    public UriPathInfo(Uri uri, String str) {
        this.uri = uri;
        this.absolutePath = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeParcelable(this.uri, i2);
        parcel.writeString(this.absolutePath);
    }

    public UriPathInfo(Parcel parcel) {
        this.uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.absolutePath = parcel.readString();
    }
}
