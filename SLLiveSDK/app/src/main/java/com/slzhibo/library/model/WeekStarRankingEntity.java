package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.slzhibo.library.utils.adapter.entity.MultiItemEntity;
import java.util.ArrayList;
import java.util.List;

public class WeekStarRankingEntity implements MultiItemEntity, Parcelable {
    public static final Parcelable.Creator<WeekStarRankingEntity> CREATOR = new Parcelable.Creator<WeekStarRankingEntity>() {
        /* class com.slzhibo.library.model.WeekStarRankingEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public WeekStarRankingEntity createFromParcel(Parcel parcel) {
            return new WeekStarRankingEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public WeekStarRankingEntity[] newArray(int i) {
            return new WeekStarRankingEntity[i];
        }
    };
    public List<MenuEntity> anchorRewardList;
    public List<GiftDownloadItemEntity> giftLabelList;
    public int itemType;
    public List<WeekStarAnchorEntity> shineList;
    public List<MenuEntity> userRewardList;

    public int describeContents() {
        return 0;
    }

    @Override // com.slzhibo.library.utils.adapter.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public WeekStarRankingEntity() {
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.itemType);
        parcel.writeTypedList(this.shineList);
        parcel.writeList(this.anchorRewardList);
        parcel.writeList(this.userRewardList);
        parcel.writeList(this.giftLabelList);
    }

    protected WeekStarRankingEntity(Parcel parcel) {
        this.itemType = parcel.readInt();
        this.shineList = parcel.createTypedArrayList(WeekStarAnchorEntity.CREATOR);
        this.anchorRewardList = new ArrayList();
        parcel.readList(this.anchorRewardList, MenuEntity.class.getClassLoader());
        this.userRewardList = new ArrayList();
        parcel.readList(this.userRewardList, MenuEntity.class.getClassLoader());
        this.giftLabelList = new ArrayList();
        parcel.readList(this.giftLabelList, GiftDownloadItemEntity.class.getClassLoader());
    }
}
