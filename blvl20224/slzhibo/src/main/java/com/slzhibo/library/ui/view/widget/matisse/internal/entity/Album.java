package com.slzhibo.library.ui.view.widget.matisse.internal.entity;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.slzhibo.library.R$string;

/* loaded from: classes2.dex */
public class Album implements Parcelable {
    public static final Creator<Album> CREATOR = new a();

    /* renamed from: f  reason: collision with root package name */
    public static final String f5336f = String.valueOf(-1);

    /* renamed from: b  reason: collision with root package name */
    public final String f5337b;

    /* renamed from: c  reason: collision with root package name */
    public final Uri f5338c;

    /* renamed from: d  reason: collision with root package name */
    public final String f5339d;

    /* renamed from: e  reason: collision with root package name */
    public long f5340e;

    /* loaded from: classes2.dex */
    public static class a implements Creator<Album> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @Nullable
        public Album createFromParcel(Parcel parcel) {
            return new Album(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Album[] newArray(int i2) {
            return new Album[i2];
        }
    }

    public /* synthetic */ Album(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static Album a(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("uri"));
        String string2 = cursor.getString(cursor.getColumnIndex("bucket_id"));
        if (string == null) {
            string = "";
        }
        return new Album(string2, Uri.parse(string), cursor.getString(cursor.getColumnIndex("bucket_display_name")), cursor.getLong(cursor.getColumnIndex("count")));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void n() {
        this.f5340e++;
    }

    public long o() {
        return this.f5340e;
    }

    public Uri p() {
        return this.f5338c;
    }

    public String q() {
        return this.f5337b;
    }

    public boolean r() {
        return f5336f.equals(this.f5337b);
    }

    public boolean s() {
        return this.f5340e == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f5337b);
        parcel.writeParcelable(this.f5338c, 0);
        parcel.writeString(this.f5339d);
        parcel.writeLong(this.f5340e);
    }

    public Album(String str, Uri uri, String str2, long j) {
        this.f5337b = str;
        this.f5338c = uri;
        this.f5339d = str2;
        this.f5340e = j;
    }

    public Album(Parcel parcel) {
        this.f5337b = parcel.readString();
        this.f5338c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f5339d = parcel.readString();
        this.f5340e = parcel.readLong();
    }

    public String a(Context context) {
        if (r()) {
            return context.getString(R$string.fq_album_name_all);
        }
        return this.f5339d;
    }
}
