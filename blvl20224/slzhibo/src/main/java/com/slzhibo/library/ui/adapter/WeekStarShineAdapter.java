package com.slzhibo.library.ui.adapter;

import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.b0;

/* loaded from: classes2.dex */
public class WeekStarShineAdapter extends BaseQuickAdapter<WeekStarAnchorEntity, BaseViewHolder> {
    public WeekStarShineAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, WeekStarAnchorEntity weekStarAnchorEntity) {
        baseViewHolder.setText(R$id.tv_gift_name, b0.a(weekStarAnchorEntity.giftName, 4)).setText(R$id.tv_anchor_name, a(weekStarAnchorEntity.anchorName)).setText(R$id.tv_contribution, this.mContext.getString(R$string.fq_week_star_receive, weekStarAnchorEntity.starGiftNum)).setVisible(R$id.iv_live, AppUtils.isLiving(weekStarAnchorEntity.liveStatus));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_avatar), weekStarAnchorEntity.avatar, 6, ContextCompat.getColor(this.mContext, R$color.fq_colorWhite));
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_gift), weekStarAnchorEntity.imgurl, R$drawable.fq_ic_gift_default);
        if (AppUtils.isLiving(weekStarAnchorEntity.liveStatus)) {
            GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_live));
        }
    }

    public final String a(String str) {
        return TextUtils.isEmpty(str) ? this.mContext.getString(R$string.fq_text_list_empty_waiting) : AppUtils.formatUserNickName(str);
    }
}
