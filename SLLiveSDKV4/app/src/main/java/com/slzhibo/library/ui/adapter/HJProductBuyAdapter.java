package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes3.dex */
public class HJProductBuyAdapter extends BaseQuickAdapter<HJProductEntity, BaseViewHolder> {
    public HJProductBuyAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HJProductEntity hJProductEntity) {
        BaseViewHolder text = baseViewHolder.setText(R$id.tv_anchor_name, hJProductEntity.shopUserName).setText(R$id.tv_product_name, hJProductEntity.productName).setText(R$id.tv_buy_time, this.mContext.getString(R$string.fq_hj_buy_time_tips, DateUtils.formatSecondToDateFormat(hJProductEntity.createTime, "yyyy-MM-dd")));
        int i = R$id.tv_buy_price;
        Context context = this.mContext;
        BaseViewHolder text2 = text.setText(i, context.getString(R$string.fq_hj_buy_paid_price, AppUtils.formatMoneyUnitStr(context, hJProductEntity.purchasedPrice, false)));
        int i2 = R$id.tv_original_price;
        Context context2 = this.mContext;
        text2.setText(i2, context2.getString(R$string.fq_hj_buy_original_price, AppUtils.formatMoneyUnitStr(context2, hJProductEntity.getOriginalPrice(), false))).setVisible(R$id.tv_product_update, hJProductEntity.isUpdateFlag()).setVisible(R$id.rl_disable_bg, hJProductEntity.isForbiddenFlag()).addOnClickListener(R$id.tv_anchor_name);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_anchor_avatar), hJProductEntity.shopUserAvatar, R$drawable.fq_ic_placeholder_avatar);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_cover), hJProductEntity.productImage, 6, R$drawable.fq_ic_hj_cover_default);
    }
}
