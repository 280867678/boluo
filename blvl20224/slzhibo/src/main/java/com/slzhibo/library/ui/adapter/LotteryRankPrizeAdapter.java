package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class LotteryRankPrizeAdapter extends BaseQuickAdapter<LotteryPrizeEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3488a;

    public LotteryRankPrizeAdapter(boolean z, int i2) {
        super(i2);
        this.f3488a = true;
        this.f3488a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LotteryPrizeEntity lotteryPrizeEntity) {
        if (lotteryPrizeEntity != null) {
            String str = lotteryPrizeEntity.propNum;
            boolean z = true;
            BaseViewHolder visible = baseViewHolder.setText(R$id.tv_top_num, str).setText(R$id.tv_bottom_num, str).setBackgroundRes(R$id.tv_top_num, str.length() > 2 ? R$drawable.fq_shape_lottery_red_dot : R$drawable.fq_shape_lottery_red_dot_oval).setBackgroundRes(R$id.tv_bottom_num, str.length() > 2 ? R$drawable.fq_shape_lottery_red_dot : R$drawable.fq_shape_lottery_red_dot_oval).setVisible(R$id.tv_top_num, this.f3488a && NumberUtils.string2int(str, 0) > 0);
            int i2 = R$id.tv_bottom_num;
            if (this.f3488a || NumberUtils.string2int(str, 0) <= 0) {
                z = false;
            }
            visible.setVisible(i2, z);
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_prize), lotteryPrizeEntity.propUrl, R$drawable.fq_ic_gift_default);
        }
    }
}
