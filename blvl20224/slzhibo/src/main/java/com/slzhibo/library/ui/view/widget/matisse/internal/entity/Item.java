package com.slzhibo.library.ui.view.widget.matisse.internal.entity;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.support.annotation.Nullable;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.utils.picker.MimeType;

/* loaded from: classes2.dex */
public class Item implements Parcelable {
    public static final Creator<Item> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    public final long f5341b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5342c;

    /* renamed from: d  reason: collision with root package name */
    public final Uri f5343d;

    /* renamed from: e  reason: collision with root package name */
    public final long f5344e;

    /* renamed from: f  reason: collision with root package name */
    public final long f5345f;

    /* loaded from: classes2.dex */
    public static class a implements Creator<Item> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @Nullable
        public Item createFromParcel(Parcel parcel) {
            return new Item(parcel, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Item[] newArray(int i2) {
            return new Item[i2];
        }
    }

    public /* synthetic */ Item(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static Item a(Cursor cursor) {
        return new Item(cursor.getLong(cursor.getColumnIndex("_id")), cursor.getString(cursor.getColumnIndex("mime_type")), cursor.getLong(cursor.getColumnIndex("_size")), cursor.getLong(cursor.getColumnIndex(LocalMediaLoader.DURATION)));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Item)) {
            return false;
        }
        Item item = (Item) obj;
        if (this.f5341b != item.f5341b) {
            return false;
        }
        String str = this.f5342c;
        if ((str == null || !str.equals(item.f5342c)) && (this.f5342c != null || item.f5342c != null)) {
            return false;
        }
        Uri uri = this.f5343d;
        return ((uri != null && uri.equals(item.f5343d)) || (this.f5343d == null && item.f5343d == null)) && this.f5344e == item.f5344e && this.f5345f == item.f5345f;
    }

    public int hashCode() {
        int hashCode = Long.valueOf(this.f5341b).hashCode() + 31;
        String str = this.f5342c;
        if (str != null) {
            hashCode = (hashCode * 31) + str.hashCode();
        }
        return (((((hashCode * 31) + this.f5343d.hashCode()) * 31) + Long.valueOf(this.f5344e).hashCode()) * 31) + Long.valueOf(this.f5345f).hashCode();
    }

    public Uri n() {
        return this.f5343d;
    }

    public boolean o() {
        return this.f5341b == -1;
    }

    public boolean p() {
        return MimeType.isGif(this.f5342c);
    }

    public boolean q() {
        return MimeType.isImage(this.f5342c);
    }

    public boolean r() {
        return MimeType.isVideo(this.f5342c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f5341b);
        parcel.writeString(this.f5342c);
        parcel.writeParcelable(this.f5343d, 0);
        parcel.writeLong(this.f5344e);
        parcel.writeLong(this.f5345f);
    }

    public Item(long j, String str, long j2, long j3) {
        Uri uri;
        this.f5341b = j;
        this.f5342c = str;
        if (q()) {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (r()) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MediaStore.Files.getContentUri("external");
        }
        this.f5343d = ContentUris.withAppendedId(uri, j);
        this.f5344e = j2;
        this.f5345f = j3;
    }

    public Item(Parcel parcel) {
        this.f5341b = parcel.readLong();
        this.f5342c = parcel.readString();
        this.f5343d = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f5344e = parcel.readLong();
        this.f5345f = parcel.readLong();
    }
}
