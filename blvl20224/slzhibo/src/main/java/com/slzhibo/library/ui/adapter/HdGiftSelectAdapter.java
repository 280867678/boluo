package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.b0;

/* loaded from: classes2.dex */
public class HdGiftSelectAdapter extends BaseQuickAdapter<GiftDownloadItemEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public int f3477a = -1;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3478b;

    public HdGiftSelectAdapter(int i2, boolean z) {
        super(i2);
        this.f3478b = false;
        this.f3478b = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity != null) {
            int i2 = 0;
            boolean z = this.f3477a == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(R$id.tv_item_title, giftDownloadItemEntity.name).setText(R$id.tv_item_desc, AppUtils.getLiveMoneyUnitStr(this.mContext, AppUtils.formatDisplayPrice(giftDownloadItemEntity.price, false)));
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_item_logo), giftDownloadItemEntity.imgurl, R$drawable.fq_ic_gift_default);
            RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R$id.ll_item_layout);
            relativeLayout.setBackgroundResource(this.f3478b ? R$drawable.fq_qm_shape_gift_item_bg : R$drawable.fq_hd_shape_gift_item_bg);
            relativeLayout.setSelected(z);
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_selected);
            imageView.setImageResource(this.f3478b ? R$drawable.fq_ic_qm_check_selected : R$drawable.fq_ic_hd_lottery_check_selected);
            if (!z) {
                i2 = 4;
            }
            imageView.setVisibility(i2);
        }
    }

    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter, android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        return i2;
    }

    public void a(int i2) {
        this.f3477a = i2;
        notifyDataSetChanged();
    }

    public String a(GiftDownloadItemEntity giftDownloadItemEntity) {
        return b0.a(giftDownloadItemEntity.name, 5) + "   " + AppUtils.getLiveMoneyUnitStr(this.mContext, AppUtils.formatDisplayPrice(giftDownloadItemEntity.price, false));
    }
}
