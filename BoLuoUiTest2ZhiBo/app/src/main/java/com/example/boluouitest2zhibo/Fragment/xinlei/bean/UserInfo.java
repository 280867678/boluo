package com.example.boluouitest2zhibo.Fragment.xinlei.bean;



import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;


/* loaded from: classes10.dex */
public final class UserInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @Nullable
    private Integer attestType;
    @Nullable
    private String avatarUrl;
    private boolean createFlag;
    @Nullable
    private String gender;
    @Nullable
    private String nickName;
    @Nullable
    private Integer relation;
    @Nullable
    private Integer upUid;
    @Nullable
    private Integer vipType;


    /* loaded from: classes10.dex */
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object createFromParcel(@NotNull Parcel in) {
            Intrinsics.checkNotNullParameter(in, "in");
            return new UserInfo(in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readString(), in.readString(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null, in.readInt() != 0, in.readString(), in.readInt() != 0 ? Integer.valueOf(in.readInt()) : null);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final Object[] newArray(int i) {
            return new UserInfo[i];
        }
    }

    @Nullable
    public final Integer component1() {
        return this.upUid;
    }

    @Nullable
    public final String component2() {
        return this.nickName;
    }

    @Nullable
    public final String component3() {
        return this.avatarUrl;
    }

    @Nullable
    public final Integer component4() {
        return this.relation;
    }

    @Nullable
    public final Integer component5() {
        return this.attestType;
    }

    public final boolean component6() {
        return this.createFlag;
    }

    @Nullable
    public final String component7() {
        return this.gender;
    }

    @Nullable
    public final Integer component8() {
        return this.vipType;
    }

    @NotNull
    public final UserInfo copy(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Integer num2, @Nullable Integer num3, boolean z, @Nullable String str3, @Nullable Integer num4) {
        return new UserInfo(num, str, str2, num2, num3, z, str3, num4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) obj;
        return Intrinsics.areEqual(this.upUid, userInfo.upUid) && Intrinsics.areEqual(this.nickName, userInfo.nickName) && Intrinsics.areEqual(this.avatarUrl, userInfo.avatarUrl) && Intrinsics.areEqual(this.relation, userInfo.relation) && Intrinsics.areEqual(this.attestType, userInfo.attestType) && this.createFlag == userInfo.createFlag && Intrinsics.areEqual(this.gender, userInfo.gender) && Intrinsics.areEqual(this.vipType, userInfo.vipType);
    }

    public int hashCode() {
        Integer num = this.upUid;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.nickName;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.avatarUrl;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num2 = this.relation;
        int hashCode4 = (hashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.attestType;
        int hashCode5 = (hashCode4 + (num3 != null ? num3.hashCode() : 0)) * 31;
        boolean z = this.createFlag;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = (hashCode5 + i2) * 31;
        String str3 = this.gender;
        int hashCode6 = (i4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num4 = this.vipType;
        if (num4 != null) {
            i = num4.hashCode();
        }
        return hashCode6 + i;
    }

    @NotNull
    public String toString() {
        return "UserInfo(upUid=" + this.upUid + ", nickName=" + this.nickName + ", avatarUrl=" + this.avatarUrl + ", relation=" + this.relation + ", attestType=" + this.attestType + ", createFlag=" + this.createFlag + ", gender=" + this.gender + ", vipType=" + this.vipType + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Integer num = this.upUid;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.nickName);
        parcel.writeString(this.avatarUrl);
        Integer num2 = this.relation;
        if (num2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        } else {
            parcel.writeInt(0);
        }
        Integer num3 = this.attestType;
        if (num3 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.createFlag ? 1 : 0);
        parcel.writeString(this.gender);
        Integer num4 = this.vipType;
        if (num4 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
            return;
        }
        parcel.writeInt(0);
    }

    public UserInfo(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Integer num2, @Nullable Integer num3, boolean z, @Nullable String str3, @Nullable Integer num4) {
        this.upUid = num;
        this.nickName = str;
        this.avatarUrl = str2;
        this.relation = num2;
        this.attestType = num3;
        this.createFlag = z;
        this.gender = str3;
        this.vipType = num4;
    }

    @Nullable
    public final Integer getUpUid() {
        return this.upUid;
    }

    public final void setUpUid(@Nullable Integer num) {
        this.upUid = num;
    }

    @Nullable
    public final String getNickName() {
        return this.nickName;
    }

    public final void setNickName(@Nullable String str) {
        this.nickName = str;
    }

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final void setAvatarUrl(@Nullable String str) {
        this.avatarUrl = str;
    }

    @Nullable
    public final Integer getRelation() {
        return this.relation;
    }

    public final void setRelation(@Nullable Integer num) {
        this.relation = num;
    }

    @Nullable
    public final Integer getAttestType() {
        return this.attestType;
    }

    public final void setAttestType(@Nullable Integer num) {
        this.attestType = num;
    }

    public final boolean getCreateFlag() {
        return this.createFlag;
    }

    public final void setCreateFlag(boolean z) {
        this.createFlag = z;
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    public final void setGender(@Nullable String str) {
        this.gender = str;
    }

    public /* synthetic */ UserInfo(Integer num, String str, String str2, Integer num2, Integer num3, boolean z, String str3, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3, z, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : num4);
    }

    @Nullable
    public final Integer getVipType() {
        return this.vipType;
    }

    public final void setVipType(@Nullable Integer num) {
        this.vipType = num;
    }

    public final int checkVip() {
        Integer num = this.vipType;
        if ((num != null && num.intValue() == 1) || ((num != null && num.intValue() == 2) || ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 6)))) {
            return 1;
        }
        if ((num != null && num.intValue() == 7) || (num != null && num.intValue() == 8)) {
            return 2;
        }
        if (num != null && num.intValue() == 9) {
            return 3;
        }
        return (num != null && num.intValue() == 10) ? 3 : 0;
    }

    public final boolean checkFellow() {
        Integer num = this.relation;
        if (num != null && num.intValue() == -1) {
            return true;
        }
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return num != null && num.intValue() == 3;
    }

    public final boolean checkShowFellow() {
        Integer num = this.relation;
        return (num == null || num.intValue() != -1) && (num == null || num.intValue() != 1) && (num == null || num.intValue() != 3);
    }

    public final boolean checkSelf(int i) {
        Integer num = this.upUid;
        return num == null || num.intValue() != i;
    }
}

