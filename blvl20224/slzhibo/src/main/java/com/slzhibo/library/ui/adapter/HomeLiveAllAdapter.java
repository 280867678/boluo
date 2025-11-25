package com.slzhibo.library.ui.adapter;

import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveListItemEntity;
import com.slzhibo.library.ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseMultiItemQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.k0.h;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeLiveAllAdapter extends BaseMultiItemQuickAdapter<LiveEntity, BaseViewHolder> {

    /* loaded from: classes2.dex */
    public class a implements BGABanner.d {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.d
        public void a(BGABanner bGABanner, View view, @Nullable Object obj, int i2) {
            LiveListItemEntity liveListItemEntity;
            if ((obj instanceof LiveListItemEntity) && (liveListItemEntity = (LiveListItemEntity) obj) != null) {
                AppUtils.startSLLiveActivity(HomeLiveAllAdapter.this.mContext, HomeLiveAllAdapter.this.a(liveListItemEntity), "1", HomeLiveAllAdapter.this.mContext.getString(R$string.fq_hot_list));
            }
        }
    }

    public HomeLiveAllAdapter(List<LiveEntity> list) {
        super(list);
        a();
    }

    public /* synthetic */ void b(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i2) {
        AppUtils.clickBannerEvent(this.mContext, bannerEntity);
    }

    public final void a() {
        addItemType(1, R$layout.fq_item_list_live_view_new);
        addItemType(2, R$layout.fq_layout_home_all_banner_view);
        addItemType(3, R$layout.fq_layout_home_all_dynamic_view);
        addItemType(4, R$layout.fq_item_list_live_view_new_empty);
        addItemType(5, R$layout.fq_layout_home_all_live_banner_view);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LiveEntity liveEntity) {
        if (liveEntity != null) {
            int itemViewType = baseViewHolder.getItemViewType();
            boolean z = true;
            if (itemViewType == 1) {
                h.a(this.mContext, baseViewHolder, liveEntity);
            } else if (itemViewType == 2) {
                BGABanner bGABanner = (BGABanner) baseViewHolder.getView(R$id.iv_banner);
                List<BannerEntity> imgBannerItem = AppUtils.getImgBannerItem(liveEntity.bannerList);
                if (imgBannerItem != null && !imgBannerItem.isEmpty()) {
                    bGABanner.setAdapter(new BGABanner.b() { // from class: e.t.a.h.b.b
                        @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.b
                        public final void a(BGABanner bGABanner2, View view, Object obj, int i2) {
                            HomeLiveAllAdapter.this.a(bGABanner2, (ImageView) view, (BannerEntity) obj, i2);
                        }
                    });
                    bGABanner.setData(imgBannerItem, null);
                    if (imgBannerItem.size() <= 1) {
                        z = false;
                    }
                    bGABanner.setAutoPlayAble(z);
                    bGABanner.setDelegate(new BGABanner.d() { // from class: e.t.a.h.b.c
                        @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.d
                        public final void a(BGABanner bGABanner2, View view, Object obj, int i2) {
                            HomeLiveAllAdapter.this.b(bGABanner2, (ImageView) view, (BannerEntity) obj, i2);
                        }
                    });
                }
            } else if (itemViewType == 3) {
                List<BannerEntity> list = liveEntity.bannerList;
                TextView textView = (TextView) baseViewHolder.getView(R$id.tv_dynamic_content);
                TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_dynamic_content_2);
                TextView textView3 = (TextView) baseViewHolder.getView(R$id.tv_dynamic_empty);
                TextView textView4 = (TextView) baseViewHolder.getView(R$id.tv_dynamic_more);
                if (list == null || list.isEmpty()) {
                    textView.setVisibility(4);
                    textView2.setVisibility(4);
                    textView4.setVisibility(4);
                    textView3.setVisibility(0);
                } else {
                    textView4.setVisibility(0);
                    textView.setVisibility(0);
                    textView2.setVisibility(4);
                    textView3.setVisibility(4);
                    textView.setText(list.get(0).content);
                    if (list.size() >= 2) {
                        textView2.setVisibility(0);
                        textView2.setText(list.get(1).content);
                    }
                }
                baseViewHolder.addOnClickListener(R$id.tv_dynamic_content);
                baseViewHolder.addOnClickListener(R$id.tv_dynamic_content_2);
                baseViewHolder.addOnClickListener(R$id.tv_dynamic_more);
            } else if (itemViewType == 5) {
                BGABanner bGABanner2 = (BGABanner) baseViewHolder.getView(R$id.iv_live_banner);
                List<LiveListItemEntity> list2 = liveEntity.liveCarousel;
                if (list2 != null && !list2.isEmpty()) {
                    bGABanner2.setIndicatorVisibility(false);
                    bGABanner2.setAllowUserScrollable(false);
                    if (list2.size() <= 1) {
                        z = false;
                    }
                    bGABanner2.setAutoPlayAble(z);
                    bGABanner2.setData(R$layout.fq_item_list_live_view_new, list2, (List<String>) null);
                    bGABanner2.setAdapter(new e.t.a.h.b.h(this.mContext));
                    bGABanner2.setDelegate(new a());
                }
            }
        }
    }

    public /* synthetic */ void a(BGABanner bGABanner, ImageView imageView, BannerEntity bannerEntity, int i2) {
        GlideUtils.loadAdBannerImageForRoundView(this.mContext, imageView, bannerEntity.img, R$drawable.fq_shape_default_banner_cover_bg);
    }

    public final LiveEntity a(LiveListItemEntity liveListItemEntity) {
        LiveEntity liveEntity = new LiveEntity();
        liveEntity.markerUrl = liveListItemEntity.markerUrl;
        liveEntity.expGrade = liveListItemEntity.expGrade;
        liveEntity.openId = liveListItemEntity.openId;
        liveEntity.liveType = liveListItemEntity.liveType;
        liveEntity.chargeType = liveListItemEntity.chargeType;
        liveEntity.coverIdentityUrl = liveListItemEntity.coverIdentityUrl;
        liveEntity.liveCount = liveListItemEntity.liveCount;
        liveEntity.pullStreamUrl = liveListItemEntity.pullStreamUrl;
        liveEntity.appId = liveListItemEntity.appId;
        liveEntity.popularity = liveListItemEntity.popularity;
        liveEntity.nickname = liveListItemEntity.nickname;
        liveEntity.tag = liveListItemEntity.tag;
        liveEntity.liveStatus = liveListItemEntity.liveStatus;
        liveEntity.ticketPrice = liveListItemEntity.ticketPrice;
        liveEntity.sex = liveListItemEntity.sex;
        liveEntity.avatar = liveListItemEntity.avatar;
        liveEntity.userId = liveListItemEntity.userId;
        liveEntity.liveId = liveListItemEntity.liveId;
        liveEntity.topic = liveListItemEntity.topic;
        liveEntity.liveCoverUrl = liveListItemEntity.liveCoverUrl;
        liveEntity.otherChannelCoverIdentityUrl = liveListItemEntity.otherChannelCoverIdentityUrl;
        liveEntity.isPrivateAnchor = liveListItemEntity.isPrivateAnchor;
        liveEntity.privateAnchorPrice = liveListItemEntity.privateAnchorPrice;
        return liveEntity;
    }
}
