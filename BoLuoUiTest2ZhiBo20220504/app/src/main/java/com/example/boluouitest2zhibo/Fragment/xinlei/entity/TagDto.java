package com.example.boluouitest2zhibo.Fragment.xinlei.entity;



import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

import com.slzhibo.library.utils.ConstantUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;


/* loaded from: classes10.dex */
public final class TagDto implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    private int tagId;
    @NotNull
    private String tagName;

    /* loaded from: classes10.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new TagDto(in.readInt(), in.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new TagDto[i];
        }
    }

    public static /* synthetic */ TagDto copy$default(TagDto tagDto, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tagDto.tagId;
        }
        if ((i2 & 2) != 0) {
            str = tagDto.tagName;
        }
        return tagDto.copy(i, str);
    }

    public final int component1() {
        return this.tagId;
    }

    @NotNull
    public final String component2() {
        return this.tagName;
    }

    @NotNull
    public final TagDto copy(int i, @NotNull String tagName) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        return new TagDto(i, tagName);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagDto)) {
            return false;
        }
        TagDto tagDto = (TagDto) obj;
        return this.tagId == tagDto.tagId && Intrinsics.areEqual(this.tagName, tagDto.tagName);
    }

    public int hashCode() {
        int i = this.tagId * 31;
        String str = this.tagName;
        return i + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TagDto(tagId=" + this.tagId + ", tagName=" + this.tagName + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.tagId);
        parcel.writeString(this.tagName);
    }

    public TagDto(int i, @NotNull String tagName) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.tagId = i;
        this.tagName = tagName;
    }

    public final int getTagId() {
        return this.tagId;
    }

    @NotNull
    public final String getTagName() {
        return this.tagName;
    }

    public final void setTagId(int i) {
        this.tagId = i;
    }

    public final void setTagName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tagName = str;
    }
}

