package com.slzhibo.library.ui.view.widget.guideview;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* loaded from: classes2.dex */
public class Configuration implements Parcelable {
    public static final Creator<Configuration> CREATOR = new a();

    /* renamed from: c  reason: collision with root package name */
    public Bitmap f5185c;

    /* renamed from: b  reason: collision with root package name */
    public View f5184b = null;

    /* renamed from: d  reason: collision with root package name */
    public int f5186d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f5187e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f5188f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int f5189g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f5190h = 0;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5191i = false;
    public int j = 255;
    public int k = -1;
    public int l = -1;
    public int m = 0;
    public int n = 0;
    public int o = 17170444;
    public boolean p = true;
    public boolean q = false;
    public int r = -1;
    public int s = -1;

    /* loaded from: classes2.dex */
    public static class a implements Creator<Configuration> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Configuration createFromParcel(Parcel parcel) {
            Configuration configuration = new Configuration();
            configuration.j = parcel.readInt();
            configuration.k = parcel.readInt();
            configuration.l = parcel.readInt();
            configuration.o = parcel.readInt();
            configuration.m = parcel.readInt();
            configuration.f5186d = parcel.readInt();
            configuration.f5187e = parcel.readInt();
            configuration.f5188f = parcel.readInt();
            configuration.f5189g = parcel.readInt();
            configuration.f5190h = parcel.readInt();
            configuration.n = parcel.readInt();
            boolean z = false;
            configuration.p = parcel.readByte() == 1;
            if (parcel.readByte() == 1) {
                z = true;
            }
            configuration.q = z;
            return configuration;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Configuration[] newArray(int i2) {
            return new Configuration[i2];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.o);
        parcel.writeInt(this.m);
        parcel.writeInt(this.f5186d);
        parcel.writeInt(this.f5187e);
        parcel.writeInt(this.f5188f);
        parcel.writeInt(this.f5189g);
        parcel.writeInt(this.f5190h);
        parcel.writeInt(this.n);
        parcel.writeByte(this.p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.q ? (byte) 1 : (byte) 0);
    }
}
