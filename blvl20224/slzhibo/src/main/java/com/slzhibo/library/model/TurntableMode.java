package com.slzhibo.library.model;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class TurntableMode implements Parcelable {
    public static final Creator<TurntableMode> CREATOR = new Creator<TurntableMode>() { // from class: com.slzhibo.library.model.TurntableMode.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TurntableMode createFromParcel(Parcel parcel) {
            return new TurntableMode(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TurntableMode[] newArray(int i2) {
            return new TurntableMode[i2];
        }
    };
    public Integer[] bgColors;
    public List<Bitmap> bitmaps;
    public List<Integer> codes;
    public String[] prizeNames;
    public String[] prizeNum;

    public TurntableMode() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "TurntableMode{bgColors=" + Arrays.toString(this.bgColors) + ", prizeNames=" + Arrays.toString(this.prizeNames) + ", bitmaps.size()=" + this.bitmaps.size() + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeArray(this.bgColors);
        parcel.writeStringArray(this.prizeNames);
        parcel.writeStringArray(this.prizeNum);
        parcel.writeTypedList(this.bitmaps);
        parcel.writeList(this.codes);
    }

    public TurntableMode(Integer[] numArr, String[] strArr, List<Bitmap> list) {
        this.bgColors = numArr;
        this.prizeNames = strArr;
        this.bitmaps = list;
    }

    public TurntableMode(Parcel parcel) {
        this.bgColors = (Integer[]) parcel.readArray(Integer[].class.getClassLoader());
        this.prizeNames = parcel.createStringArray();
        this.prizeNum = parcel.createStringArray();
        this.bitmaps = parcel.createTypedArrayList(Bitmap.CREATOR);
        this.codes = new ArrayList();
        parcel.readList(this.codes, Integer.class.getClassLoader());
    }
}
