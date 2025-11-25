package com.slzhibo.library.utils.picker;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

public class UriPathInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<UriPathInfo> CREATOR = new Parcelable.Creator<UriPathInfo>() {
        /* class com.slzhibo.library.utils.picker.UriPathInfo.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public UriPathInfo createFromParcel(Parcel parcel) {
            return new UriPathInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public UriPathInfo[] newArray(int i) {
            return new UriPathInfo[i];
        }
    };
    public String absolutePath;
    public Uri uri;

    public int describeContents() {
        return 0;
    }

    public UriPathInfo(Uri uri2, String str) {
        this.uri = uri2;
        this.absolutePath = str;
    }

    protected UriPathInfo(Parcel parcel) {
        this.uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.absolutePath = parcel.readString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.uri, i);
        parcel.writeString(this.absolutePath);
    }
}
