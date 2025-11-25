package com.example.boluouitest2zhibo.Fragment.xinlei.entity;



import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class SessionToken implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: com.seven.movie.commonservice.cache.entity.SessionToken.1
        @Override // android.os.Parcelable.Creator
        public SessionToken createFromParcel(Parcel parcel) {
            return new SessionToken(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public SessionToken[] newArray(int i) {
            return new SessionToken[i];
        }
    };
    private String accessToken;
    private long accessTokenExpired;
    private boolean isLogouting;
    private String refreshToken;
    private long refreshTokenExpired;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SessionToken() {
    }

    public SessionToken(String str, long j, String str2, long j2) {
        this.accessToken = str;
        this.accessTokenExpired = j;
        this.refreshToken = str2;
        this.refreshTokenExpired = j2;
    }

    public SessionToken(Parcel parcel) {
        this.accessToken = parcel.readString();
        this.accessTokenExpired = parcel.readLong();
        this.refreshToken = parcel.readString();
        this.refreshTokenExpired = parcel.readLong();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.isLogouting = zArr[0];
    }

    public String getAccessToken() {
        String str = this.accessToken;
        return str == null ? "" : str;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public long getAccessTokenExpired() {
        return this.accessTokenExpired;
    }

    public void setAccessTokenExpired(long j) {
        this.accessTokenExpired = j;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public long getRefreshTokenExpired() {
        return this.refreshTokenExpired;
    }

    public void setRefreshTokenExpired(long j) {
        this.refreshTokenExpired = j;
    }

    public boolean getIsLogouting() {
        return this.isLogouting;
    }

    public void setIsLogouting(boolean z) {
        this.isLogouting = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.accessToken);
        parcel.writeLong(this.accessTokenExpired);
        parcel.writeString(this.refreshToken);
        parcel.writeLong(this.refreshTokenExpired);
        parcel.writeBooleanArray(new boolean[]{this.isLogouting});
    }
}

