package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.HJProductSectionEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseSectionQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.i;
import java.util.List;

/* loaded from: classes2.dex */
public class HJProductDynamicAdapter extends BaseSectionQuickAdapter<HJProductSectionEntity, BaseViewHolder> {
    public HJProductDynamicAdapter(int i2, int i3, List<HJProductSectionEntity> list) {
        super(i2, i3, list);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, HJProductSectionEntity hJProductSectionEntity) {
        HJProductEntity hJProductEntity = (HJProductEntity) hJProductSectionEntity.t;
        baseViewHolder.setText(R$id.tv_product_name, a(hJProductEntity));
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_cover), hJProductEntity.image, 6, R$drawable.fq_ic_hj_cover_default);
    }

    /* renamed from: b */
    public void convertHead(BaseViewHolder baseViewHolder, HJProductSectionEntity hJProductSectionEntity) {
        long j = hJProductSectionEntity.sectionCreateTime;
        String str = hJProductSectionEntity.header;
        if (j > 0) {
            str = i.b(this.mContext, j);
        }
        baseViewHolder.setText(R$id.tv_time, str);
    }

    public final String a(HJProductEntity hJProductEntity) {
        if (!hJProductEntity.isSubscribeFlag() && hJProductEntity.isFollowAnchorFlag()) {
            return this.mContext.getString(R$string.fq_hj_dynamic_follow_tips, hJProductEntity.anchorName, hJProductEntity.productName);
        }
        return this.mContext.getString(R$string.fq_hj_dynamic_subscribe_tips, hJProductEntity.productName);
    }
}
