package com.example.boluouitest2zhibo.Fragment.xinlei.app;

//package com.seven.movie.commonservice.svideo.bean;

import android.os.Parcel;
import android.os.Parcelable;
//import com.common.use.util.StringUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;
//import com.seven.movie.commonservice.cache.session.SessionManager;

/* loaded from: classes10.dex */
public class ShortAuthorRep implements Parcelable {
    public static final Parcelable.Creator<ShortAuthorRep> CREATOR = new Parcelable.Creator<ShortAuthorRep>() { // from class: com.seven.movie.commonservice.svideo.bean.ShortAuthorRep.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShortAuthorRep createFromParcel(Parcel parcel) {
            return new ShortAuthorRep(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ShortAuthorRep[] newArray(int i) {
            return new ShortAuthorRep[i];
        }
    };
    private boolean createFlag;
    private String invitationCode;
    private int relation;
    private String upAvatar;
    private int upId;
    private String upName;
    private int upUid;
    private int updated;
    private Integer vipType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getInvitationCode() {
        return this.invitationCode;
    }

    public void setInvitationCode(String str) {
        this.invitationCode = str;
    }

    public int getUserType() {
        return SessionManager.getDefault().getVipType(this.vipType);
    }

    public ShortAuthorRep() {
    }

    public ShortAuthorRep(String str, int i, String str2) {
        this.upAvatar = str;
        this.upId = i;
        this.upUid = i;
        this.upName = str2;
        this.relation = 0;
    }

    public int getRelation() {
        return this.relation;
    }

    public void setRelation(int i) {
        this.relation = i;
    }

    public String getUpAvatar() {
        return this.upAvatar;
    }

    public void setUpAvatar(String str) {
        this.upAvatar = str;
    }

    public int getUpId() {
        return this.upId;
    }

    public void setUpId(int i) {
        this.upId = i;
    }

    public int getUpUid() {
        return this.upUid;
    }

    public void setUpUid(int i) {
        this.upUid = i;
    }

    public String getUpName() {
        return StringUtils.emptyString(this.upName);
    }

    public void setUpName(String str) {
        this.upName = str;
    }

    public int getUpdated() {
        return this.updated;
    }

    public void setUpdated(int i) {
        this.updated = i;
    }

    public boolean isNotice() {
        return getRelation() == 1 || getRelation() == 3 || getRelation() == -1;
    }

    public boolean isCreateFlag() {
        return this.createFlag;
    }

    public void setCreateFlag(boolean z) {
        this.createFlag = z;
    }

    public boolean isAuthor() {
        return this.upUid == SessionManager.getDefault().getUserId();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.relation);
        parcel.writeString(this.upAvatar);
        parcel.writeInt(this.upId);
        parcel.writeString(this.upName);
        parcel.writeInt(this.updated);
        parcel.writeInt(this.upUid);
        parcel.writeByte(this.createFlag ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.vipType);
    }

    protected ShortAuthorRep(Parcel parcel) {
        this.relation = parcel.readInt();
        this.upAvatar = parcel.readString();
        this.upId = parcel.readInt();
        this.upName = parcel.readString();
        this.updated = parcel.readInt();
        this.upUid = parcel.readInt();
        this.createFlag = parcel.readByte() != 0;
        this.vipType = (Integer) parcel.readValue(Integer.class.getClassLoader());
    }
}

